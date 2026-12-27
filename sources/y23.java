// default package

import java.util.Timer;
import java.util.TimerTask;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class y23 extends TimerTask {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ y23(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                try {
                    ((Timer) ((r62) this.c).h).cancel();
                    ((r62) this.c).h = null;
                } catch (Exception e) {
                    mk4.g(e, true);
                }
                Utilities.g.b(new sz2((r62) this.c, (String) this.b, (byte) 3));
                return;
            case 1:
                v46 v46Var = (v46) this.c;
                try {
                    v46Var.f.cancel();
                    v46Var.f = null;
                } catch (Exception e2) {
                    mk4.g(e2, true);
                }
                an.h3(new u46(this, (String) this.b, (byte) 0));
                return;
            case 2:
                synchronized (((MediaController) this.c).u1) {
                    an.h3(new dt6((Object) this, this.b, (byte) 18));
                }
                return;
            default:
                hda hdaVar = (hda) this.c;
                try {
                    hdaVar.n.cancel();
                    hdaVar.n = null;
                } catch (Exception e3) {
                    mk4.g(e3, true);
                }
                String str = (String) this.b;
                hdaVar.getClass();
                an.h3(new wy9(hdaVar, str, (byte) 21));
                return;
        }
    }
}
