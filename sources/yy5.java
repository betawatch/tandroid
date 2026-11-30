// default package

import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yy5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yz5 b;

    public /* synthetic */ yy5(yz5 yz5Var, byte b) {
        this.a = b;
        this.b = yz5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        byte b2 = 0;
        byte b3 = 1;
        yz5 yz5Var = this.b;
        switch (b) {
            case 0:
                if (!yz5Var.D0) {
                    yz5Var.E0(0);
                    break;
                } else {
                    yz5Var.t0(null, true);
                    break;
                }
            case 1:
                int i = yz5Var.Q0;
                yz5Var.E0(1);
                yz5Var.postDelayed(new cz5(yz5Var, b3), 350L);
                mz5 mz5Var = new mz5(yz5Var, yz5Var.getContext(), yz5Var.A1);
                yz5Var.K1 = mz5Var;
                mz5Var.y1 = new fz5(yz5Var);
                mz5Var.K0(new u12(yz5Var, (byte) 4));
                mz5Var.setOnDismissListener(new hz5(yz5Var, mz5Var, i, b2));
                mz5Var.show();
                yz5Var.q0(true);
                break;
            case 2:
                yz5Var.g0();
                m8 m8Var = yz5Var.B1;
                if (m8Var != null && m8Var.isShowing()) {
                    yz5Var.B1.d(true);
                    break;
                }
                break;
            case 3:
                yz5Var.n0();
                break;
            default:
                yz5Var.E0(2);
                if (!(yz5Var.C0 instanceof hob)) {
                    yz5Var.f0(true);
                    break;
                }
                break;
        }
    }
}
