// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y89 implements qmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g99 b;
    public final /* synthetic */ String c;

    public /* synthetic */ y89(g99 g99Var, String str, byte b) {
        this.a = b;
        this.b = g99Var;
        this.c = str;
    }

    @Override // qmc
    public final void a(Object obj) {
        byte b = this.a;
        String str = this.c;
        g99 g99Var = this.b;
        r79 r79Var = (r79) obj;
        switch (b) {
            case 0:
                if (TextUtils.equals(g99Var.d, str)) {
                    boolean z = g99Var.u0 == null;
                    g99Var.u0 = r79Var;
                    if (!g99Var.w0) {
                        if (!z) {
                            g99Var.i1(r79Var);
                            break;
                        } else {
                            g99Var.t0.a(r79Var);
                            g99Var.invalidate();
                            break;
                        }
                    }
                }
                break;
            default:
                if (TextUtils.equals(g99Var.e, str)) {
                    g99Var.v0 = r79Var;
                    if (g99Var.w0 && g99Var.x0 && g99Var.B0) {
                        g99Var.B0 = false;
                        g99Var.A0 = System.currentTimeMillis() + 60000;
                        g99Var.C2 = -1;
                    }
                    if (g99Var.w0) {
                        g99Var.i1(r79Var);
                        break;
                    }
                }
                break;
        }
    }
}
