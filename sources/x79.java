// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class x79 implements xkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f89 b;
    public final /* synthetic */ String c;

    public /* synthetic */ x79(f89 f89Var, String str, byte b) {
        this.a = b;
        this.b = f89Var;
        this.c = str;
    }

    @Override // xkc
    public final void a(Object obj) {
        byte b = this.a;
        String str = this.c;
        f89 f89Var = this.b;
        q69 q69Var = (q69) obj;
        switch (b) {
            case 0:
                if (TextUtils.equals(f89Var.d, str)) {
                    boolean z = f89Var.u0 == null;
                    f89Var.u0 = q69Var;
                    if (!f89Var.w0) {
                        if (!z) {
                            f89Var.i1(q69Var);
                            break;
                        } else {
                            f89Var.t0.a(q69Var);
                            f89Var.invalidate();
                            break;
                        }
                    }
                }
                break;
            default:
                if (TextUtils.equals(f89Var.e, str)) {
                    f89Var.v0 = q69Var;
                    if (f89Var.w0 && f89Var.x0 && f89Var.B0) {
                        f89Var.B0 = false;
                        f89Var.A0 = System.currentTimeMillis() + 60000;
                        f89Var.C2 = -1;
                    }
                    if (f89Var.w0) {
                        f89Var.i1(q69Var);
                        break;
                    }
                }
                break;
        }
    }
}
