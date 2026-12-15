// default package

import java.util.Timer;
import java.util.TimerTask;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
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
                    bg4.g(e, true);
                }
                Utilities.g.b(new ty2((z42) this.c, (String) this.b, (byte) 1));
                return;
            case 1:
                py5 py5Var = (py5) this.c;
                try {
                    py5Var.f.cancel();
                    py5Var.f = null;
                } catch (Exception e2) {
                    bg4.g(e2, true);
                }
                bm.f3(new oy5(this, (String) this.b, (byte) 0));
                return;
            case 2:
                synchronized (((MediaController) this.c).r1) {
                    bm.f3(new no6((Object) this, this.b, (byte) 7));
                }
                return;
            default:
                i4a i4aVar = (i4a) this.c;
                try {
                    i4aVar.n.cancel();
                    i4aVar.n = null;
                } catch (Exception e3) {
                    bg4.g(e3, true);
                }
                String str = (String) this.b;
                i4aVar.getClass();
                bm.f3(new ty9((Object) i4aVar, (Object) str, (byte) 6));
                return;
        }
    }
}
