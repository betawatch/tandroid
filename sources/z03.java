// default package

import java.util.Timer;
import java.util.TimerTask;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class z03 extends TimerTask {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ z03(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                try {
                    ((Timer) ((z42) this.c).h).cancel();
                    ((z42) this.c).h = null;
                } catch (Exception e) {
                    cg4.g(e, true);
                }
                Utilities.g.b(new ty2((z42) this.c, (String) this.b, (byte) 1));
                return;
            case 1:
                qy5 qy5Var = (qy5) this.c;
                try {
                    qy5Var.f.cancel();
                    qy5Var.f = null;
                } catch (Exception e2) {
                    cg4.g(e2, true);
                }
                bm.f3(new py5(this, (String) this.b, (byte) 0));
                return;
            case 2:
                synchronized (((MediaController) this.c).r1) {
                    bm.f3(new oo6((Object) this, this.b, (byte) 7));
                }
                return;
            default:
                j4a j4aVar = (j4a) this.c;
                try {
                    j4aVar.n.cancel();
                    j4aVar.n = null;
                } catch (Exception e3) {
                    cg4.g(e3, true);
                }
                String str = (String) this.b;
                j4aVar.getClass();
                bm.f3(new uy9((Object) j4aVar, (Object) str, (byte) 6));
                return;
        }
    }
}
