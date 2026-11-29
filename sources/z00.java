// default package

import android.media.AudioManager;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class z00 implements AudioManager.OnAudioFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ z00(Object obj, byte b) {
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
                c10 c10Var = (c10) obj;
                c10Var.getClass();
                if (i != -3 && i != -2) {
                    if (i == -1) {
                        f84 f84Var = c10Var.c;
                        if (f84Var != null) {
                            f84Var.h.b(33, -1, 0).b();
                        }
                        c10Var.a();
                        c10Var.b(1);
                        break;
                    } else if (i == 1) {
                        c10Var.b(2);
                        f84 f84Var2 = c10Var.c;
                        if (f84Var2 != null) {
                            f84Var2.h.b(33, 1, 0).b();
                            break;
                        }
                    } else {
                        b10.p(i, "Unknown focus change type: ", "AudioFocusManager");
                        break;
                    }
                } else if (i != -2 && ((o00Var = c10Var.d) == null || o00Var.a != 1)) {
                    c10Var.b(4);
                    break;
                } else {
                    f84 f84Var3 = c10Var.c;
                    if (f84Var3 != null) {
                        f84Var3.h.b(33, 0, 0).b();
                    }
                    c10Var.b(3);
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
