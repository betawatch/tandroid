// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
                    sc9 adapter = r44Var.E0.getAdapter();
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
