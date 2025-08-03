package com.example.service;

import com.example.model.GameSession;
import com.example.model.SpinResult;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
@RequiredArgsConstructor
public class SlotService {

    private final Random random = new Random();
    private final String[] symbols = {"🍒", "🔔", "💎", "7️⃣", "🍋"};
    private final GameSession session;

    public SpinResult spin() {
        if (!session.spendCredits(10)) {
            return new SpinResult(new String[]{"❌", "❌", "❌"}, false, session.getCredits());
        }

        String[] result = new String[3];
        for (int i = 0; i < 3; i++) {
            result[i] = symbols[random.nextInt(symbols.length)];
        }
        boolean win = result[0].equals(result[1]) && result[1].equals(result[2]);
        if (win) session.addCredits(50);

        return new SpinResult(result, win, session.getCredits());
    }
}
