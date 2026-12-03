// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y14 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l44 b;

    public /* synthetic */ y14(l44 l44Var, byte b) {
        this.a = b;
        this.b = l44Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        l44 l44Var = this.b;
        byte b2 = 0;
        switch (b) {
            case 0:
                d24 d24Var = l44Var.x.R.H0;
                if (!d24Var.G) {
                    d24Var.d(true);
                    Utilities.B(new y14(l44Var, (byte) 1), new k44(l44Var, b2));
                    break;
                }
                break;
            default:
                ArrayList arrayList = l44Var.r;
                ArrayList arrayList2 = l44Var.h;
                m44 m44Var = l44Var.x;
                r44 r44Var = m44Var.R;
                if (m44Var.N == l44Var.b) {
                    arrayList2.remove(arrayList);
                    m44Var.F = l44Var.c;
                    m44Var.G = l44Var.d;
                    m44Var.H = l44Var.e;
                    m44Var.I = l44Var.f;
                    m44Var.J = arrayList2;
                    m44Var.K = l44Var.n;
                    m44Var.L = new ArrayList(arrayList);
                    r44Var.H0.d(false);
                    rc9 adapter = r44Var.E0.getAdapter();
                    m44 m44Var2 = r44Var.A0;
                    if (adapter != m44Var2) {
                        r44Var.E0.setAdapter(m44Var2);
                    }
                    m44Var.f();
                    break;
                }
                break;
        }
    }
}
