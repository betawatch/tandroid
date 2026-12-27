// default package

import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xk1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ el1 b;

    public /* synthetic */ xk1(el1 el1Var, byte b) {
        this.a = b;
        this.b = el1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        byte b2 = 1;
        el1 el1Var = this.b;
        switch (b) {
            case 0:
                el1Var.n0(view);
                break;
            case 1:
                el1Var.w.n(el1Var.y != null, new uk1(el1Var, b2), new n1(el1Var, (byte) 11), 0);
                el1Var.N.I(0);
                el1Var.N.L(43);
                el1Var.h.d();
                break;
            case 2:
                if (!el1Var.n0) {
                    el1Var.s0();
                    break;
                } else if (el1Var.e0) {
                    el1Var.e0 = false;
                    el1Var.u0();
                    break;
                }
                break;
            default:
                if (!el1Var.e0) {
                    el1Var.e0 = true;
                    el1Var.u0();
                    break;
                }
                break;
        }
    }
}
