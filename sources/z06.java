// default package

import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z06 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z16 b;

    public /* synthetic */ z06(z16 z16Var, byte b) {
        this.a = b;
        this.b = z16Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        byte b2 = 0;
        byte b3 = 1;
        z16 z16Var = this.b;
        switch (b) {
            case 0:
                if (!z16Var.J0) {
                    z16Var.F0(0);
                    break;
                } else {
                    z16Var.u0(null, true);
                    break;
                }
            case 1:
                int i = z16Var.W0;
                z16Var.F0(1);
                z16Var.postDelayed(new d16(z16Var, b3), 350L);
                n16 n16Var = new n16(z16Var, z16Var.getContext(), z16Var.G1);
                z16Var.Q1 = n16Var;
                n16Var.u1 = new g16(z16Var);
                n16Var.E0(new l22(z16Var, (byte) 4));
                n16Var.setOnDismissListener(new i16(z16Var, n16Var, i, b2));
                n16Var.show();
                z16Var.r0(true);
                break;
            case 2:
                z16Var.g0();
                m8 m8Var = z16Var.H1;
                if (m8Var != null && m8Var.isShowing()) {
                    z16Var.H1.d(true);
                    break;
                }
                break;
            case 3:
                z16Var.o0();
                break;
            default:
                z16Var.F0(2);
                if (!(z16Var.I0 instanceof vqb)) {
                    z16Var.f0(true);
                    break;
                }
                break;
        }
    }
}
