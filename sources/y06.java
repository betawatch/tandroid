// default package

import android.view.View;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y06 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y16 b;

    public /* synthetic */ y06(y16 y16Var, byte b) {
        this.a = b;
        this.b = y16Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        byte b2 = 0;
        byte b3 = 1;
        y16 y16Var = this.b;
        switch (b) {
            case 0:
                if (!y16Var.J0) {
                    y16Var.E0(0);
                    break;
                } else {
                    y16Var.t0(null, true);
                    break;
                }
            case 1:
                int i = y16Var.W0;
                y16Var.E0(1);
                y16Var.postDelayed(new c16(y16Var, b3), 350L);
                m16 m16Var = new m16(y16Var, y16Var.getContext(), y16Var.G1);
                y16Var.Q1 = m16Var;
                m16Var.u1 = new f16(y16Var);
                m16Var.E0(new l22(y16Var, (byte) 4));
                m16Var.setOnDismissListener(new h16(y16Var, m16Var, i, b2));
                m16Var.show();
                y16Var.q0(true);
                break;
            case 2:
                y16Var.g0();
                m8 m8Var = y16Var.H1;
                if (m8Var != null && m8Var.isShowing()) {
                    y16Var.H1.d(true);
                    break;
                }
                break;
            case 3:
                y16Var.n0();
                break;
            default:
                y16Var.E0(2);
                if (!(y16Var.I0 instanceof xqb)) {
                    y16Var.f0(true);
                    break;
                }
                break;
        }
    }
}
