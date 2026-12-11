// default package

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class x75 implements Runnable, nu7 {
    public boolean a;
    public final /* synthetic */ ru7 b;
    public final /* synthetic */ jn6 c;
    public final /* synthetic */ c d;

    public x75(ru7 ru7Var, jn6 jn6Var, c cVar) {
        this.b = ru7Var;
        this.c = jn6Var;
        this.d = cVar;
    }

    public final void a() {
        if (this.a) {
            return;
        }
        c cVar = this.d;
        if (cVar.e != null) {
            ArrayList arrayList = cVar.J;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (((f85) obj).d) {
                    return;
                }
            }
            run();
        }
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.e4) {
            a();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a) {
            return;
        }
        this.a = true;
        am.r(this);
        this.b.n(this, ru7.e4);
        this.c.run();
    }
}
