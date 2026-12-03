// default package

import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zf5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lg5 b;

    public /* synthetic */ zf5(lg5 lg5Var, byte b) {
        this.a = b;
        this.b = lg5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        lg5 lg5Var = this.b;
        switch (b) {
            case 0:
                lg5Var.Y = null;
                lg5Var.a0.b();
                lg5Var.h.b();
                lg5Var.m0();
                lg5Var.w0();
                lg5Var.x0();
                break;
            case 1:
                lg5Var.f.r.clearFocus();
                lg5Var.f.r.requestFocus();
                ol.F3(lg5Var.f.r);
                break;
            case 2:
                lg5Var.s0();
                break;
            case 3:
                lg5Var.r0(lg5Var.o0());
                break;
            default:
                lg5Var.r0(lg5Var.o0());
                break;
        }
    }
}
