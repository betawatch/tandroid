// default package

import java.util.Timer;
import java.util.TimerTask;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class w03 extends TimerTask {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ w03(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                try {
                    ((Timer) ((t42) this.c).h).cancel();
                    ((t42) this.c).h = null;
                } catch (Exception e) {
                    zf4.g(e, true);
                }
                Utilities.g.b(new qy2((t42) this.c, (String) this.b, (byte) 1));
                return;
            case 1:
                dz5 dz5Var = (dz5) this.c;
                try {
                    dz5Var.f.cancel();
                    dz5Var.f = null;
                } catch (Exception e2) {
                    zf4.g(e2, true);
                }
                bm.g3(new cz5(this, (String) this.b, (byte) 0));
                return;
            case 2:
                synchronized (((MediaController) this.c).r1) {
                    bm.g3(new xo6((Object) this, this.b, (byte) 9));
                }
                return;
            default:
                f6a f6aVar = (f6a) this.c;
                try {
                    f6aVar.n.cancel();
                    f6aVar.n = null;
                } catch (Exception e3) {
                    zf4.g(e3, true);
                }
                String str = (String) this.b;
                f6aVar.getClass();
                bm.g3(new ay9(f6aVar, str, (byte) 11));
                return;
        }
    }
}
