// default package

import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yi5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jj5 b;

    public /* synthetic */ yi5(jj5 jj5Var, byte b) {
        this.a = b;
        this.b = jj5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        jj5 jj5Var = this.b;
        switch (b) {
            case 0:
                jj5Var.b0 = null;
                jj5Var.d0.b();
                jj5Var.h.b();
                jj5Var.u0();
                jj5Var.E0();
                jj5Var.F0();
                break;
            case 1:
                jj5Var.f.r.clearFocus();
                jj5Var.f.r.requestFocus();
                nm.J3(jj5Var.f.r);
                break;
            case 2:
                jj5Var.A0();
                break;
            case 3:
                jj5Var.z0(jj5Var.w0());
                break;
            default:
                jj5Var.z0(jj5Var.w0());
                break;
        }
    }
}
