// default package

import java.util.Timer;
import java.util.TimerTask;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class x23 extends TimerTask {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ x23(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                try {
                    ((Timer) ((q62) this.c).h).cancel();
                    ((q62) this.c).h = null;
                } catch (Exception e) {
                    lk4.g(e, true);
                }
                Utilities.g.b(new rz2((q62) this.c, (String) this.b, (byte) 3));
                return;
            case 1:
                t46 t46Var = (t46) this.c;
                try {
                    t46Var.f.cancel();
                    t46Var.f = null;
                } catch (Exception e2) {
                    lk4.g(e2, true);
                }
                an.h3(new s46(this, (String) this.b, (byte) 0));
                return;
            case 2:
                synchronized (((MediaController) this.c).u1) {
                    an.h3(new bt6((Object) this, this.b, (byte) 17));
                }
                return;
            default:
                ica icaVar = (ica) this.c;
                try {
                    icaVar.n.cancel();
                    icaVar.n = null;
                } catch (Exception e3) {
                    lk4.g(e3, true);
                }
                String str = (String) this.b;
                icaVar.getClass();
                an.h3(new wz9(icaVar, str, (byte) 18));
                return;
        }
    }
}
