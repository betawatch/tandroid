// default package

import android.media.AudioManager;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.messenger.voip.VoipAudioManager;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class ytc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ AudioManager b;

    public /* synthetic */ ytc(AudioManager audioManager, byte b) {
        this.a = b;
        this.b = audioManager;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        AudioManager audioManager = this.b;
        switch (b) {
            case 0:
                VoIPService.lambda$onDestroy$95(audioManager);
                break;
            default:
                VoipAudioManager.lambda$stopBluetooth$2(audioManager);
                break;
        }
    }
}
