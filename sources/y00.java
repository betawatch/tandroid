// default package

import android.media.AudioManager;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final /* synthetic */ class y00 implements AudioManager.OnAudioFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ y00(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i) {
        o00 o00Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                b10 b10Var = (b10) obj;
                b10Var.getClass();
                if (i != -3 && i != -2) {
                    if (i == -1) {
                        e94 e94Var = b10Var.c;
                        if (e94Var != null) {
                            e94Var.h.b(33, -1, 0).b();
                        }
                        b10Var.a();
                        b10Var.b(1);
                        break;
                    } else if (i == 1) {
                        b10Var.b(2);
                        e94 e94Var2 = b10Var.c;
                        if (e94Var2 != null) {
                            e94Var2.h.b(33, 1, 0).b();
                            break;
                        }
                    } else {
                        a10.p(i, "Unknown focus change type: ", "AudioFocusManager");
                        break;
                    }
                } else if (i != -2 && ((o00Var = b10Var.d) == null || o00Var.a != 1)) {
                    b10Var.b(4);
                    break;
                } else {
                    e94 e94Var3 = b10Var.c;
                    if (e94Var3 != null) {
                        e94Var3.h.b(33, 0, 0).b();
                    }
                    b10Var.b(3);
                    break;
                }
                break;
            default:
                MediaController mediaController = (MediaController) obj;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                if (i != 1) {
                    mediaController.W = false;
                    break;
                }
                break;
        }
    }
}
