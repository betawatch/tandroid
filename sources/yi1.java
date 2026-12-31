// default package

import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class yi1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ej1 b;

    public /* synthetic */ yi1(ej1 ej1Var, byte b) {
        this.a = b;
        this.b = ej1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        ej1 ej1Var = this.b;
        switch (b) {
            case 0:
                ej1Var.m0(view);
                break;
            case 1:
                ej1Var.w.n(ej1Var.y != null, new vi1(ej1Var, (byte) 0), new n1(ej1Var, (byte) 11), 0);
                ej1Var.N.I(0);
                ej1Var.N.L(43);
                ej1Var.h.d();
                break;
            case 2:
                if (!ej1Var.n0) {
                    ej1Var.r0();
                    break;
                } else if (ej1Var.e0) {
                    ej1Var.e0 = false;
                    ej1Var.t0();
                    break;
                }
                break;
            default:
                if (!ej1Var.e0) {
                    ej1Var.e0 = true;
                    ej1Var.t0();
                    break;
                }
                break;
        }
    }
}
