package br.com.ceneged.localizamarica.bot;

import br.com.ceneged.localizamarica.config.TelegramBotConfig;
import br.com.ceneged.localizamarica.model.InstalacaoModel;
import br.com.ceneged.localizamarica.service.InstalacaoService;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;

@Component
public class LocalizaMaricaBot extends TelegramLongPollingBot {

    private final InstalacaoService instalacaoService;
    private final TelegramBotConfig telegramBotConfig;

    public LocalizaMaricaBot(InstalacaoService instalacaoService, TelegramBotConfig telegramBotConfig) {
        this.instalacaoService = instalacaoService;
        this.telegramBotConfig = telegramBotConfig;
    }

    @Override
    public void onUpdateReceived(Update update) {
        if (update.hasMessage() && update.getMessage().hasText()) {
            enviar(update, "Bot ativo ✅");
        }
    }


    private void enviar(Update update, String texto) {
        try {
            SendMessage msg = new SendMessage();
            msg.setChatId(update.getMessage().getChatId().toString());
            msg.setText(texto);
            msg.setParseMode("Markdown");
            execute(msg);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    @Override
    public String getBotUsername() {
        return telegramBotConfig.getUsername();
    }

    @Override
    public String getBotToken() {
        return telegramBotConfig.getToken();
    }

}
