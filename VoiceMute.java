package hide;

import de.maxhenkel.voicechat.api.VoicechatPlugin;
import de.maxhenkel.voicechat.api.events.ClientReceiveSoundEvent;
import de.maxhenkel.voicechat.api.events.EventRegistration;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.PlayerInfo;

public class VoiceMute implements VoicechatPlugin {
    @Override
    public String getPluginId() {
        return "hidenikusar";
    }

    @Override
    public void registerEvents(EventRegistration reg) {
        reg.registerEvent(ClientReceiveSoundEvent.EntitySound.class, this::mute);
        reg.registerEvent(ClientReceiveSoundEvent.LocationalSound.class, this::mute);
        reg.registerEvent(ClientReceiveSoundEvent.StaticSound.class, this::mute);
    }

    private void mute(ClientReceiveSoundEvent event) {
        ClientPacketListener net = Minecraft.getInstance().getConnection();
        if (net == null || event.getRawAudio() == null) return;
        PlayerInfo info = net.getPlayerInfo(event.getId());
        if (info != null && info.getProfile().name().equalsIgnoreCase("Nikusar")) {
            event.setRawAudio(new short[event.getRawAudio().length]);
        }
    }
}
