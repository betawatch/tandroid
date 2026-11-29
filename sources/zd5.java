// default package

import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zd5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ le5 b;

    public /* synthetic */ zd5(le5 le5Var, byte b) {
        this.a = b;
        this.b = le5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        le5 le5Var = this.b;
        switch (b) {
            case 0:
                le5Var.Y = null;
                le5Var.a0.b();
                le5Var.h.b();
                le5Var.m0();
                le5Var.w0();
                le5Var.x0();
                break;
            case 1:
                le5Var.f.r.clearFocus();
                le5Var.f.r.requestFocus();
                hm.E3(le5Var.f.r);
                break;
            case 2:
                le5Var.s0();
                break;
            case 3:
                le5Var.r0(le5Var.o0());
                break;
            default:
                le5Var.r0(le5Var.o0());
                break;
        }
    }
}
