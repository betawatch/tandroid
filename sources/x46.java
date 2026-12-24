// default package

import android.view.View;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x46 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y56 b;

    public /* synthetic */ x46(y56 y56Var, byte b) {
        this.a = b;
        this.b = y56Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        byte b2 = 0;
        byte b3 = 1;
        y56 y56Var = this.b;
        switch (b) {
            case 0:
                if (!y56Var.u0) {
                    y56Var.z0(0);
                    break;
                } else {
                    y56Var.o0(null, true);
                    break;
                }
            case 1:
                int i = y56Var.H0;
                y56Var.z0(1);
                y56Var.postDelayed(new b56(y56Var, b3), 350L);
                m56 m56Var = new m56(y56Var, y56Var.getContext(), y56Var.s1);
                y56Var.C1 = m56Var;
                m56Var.u1 = new e56(y56Var);
                m56Var.F0(new w22(y56Var, (byte) 4));
                m56Var.setOnDismissListener(new g56(y56Var, m56Var, i, b2));
                m56Var.show();
                y56Var.l0(true);
                break;
            case 2:
                y56Var.a0();
                o8 o8Var = y56Var.t1;
                if (o8Var != null && o8Var.isShowing()) {
                    y56Var.t1.d(true);
                    break;
                }
                break;
            case 3:
                y56Var.i0();
                break;
            default:
                y56Var.z0(2);
                if (!(y56Var.t0 instanceof hyb)) {
                    y56Var.Z(true);
                    break;
                }
                break;
        }
    }
}
