// default package

import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yk1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fl1 b;

    public /* synthetic */ yk1(fl1 fl1Var, byte b) {
        this.a = b;
        this.b = fl1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        byte b2 = 1;
        fl1 fl1Var = this.b;
        switch (b) {
            case 0:
                fl1Var.n0(view);
                break;
            case 1:
                fl1Var.w.n(fl1Var.y != null, new vk1(fl1Var, b2), new n1(fl1Var, (byte) 11), 0);
                fl1Var.N.I(0);
                fl1Var.N.L(43);
                fl1Var.h.d();
                break;
            case 2:
                if (!fl1Var.n0) {
                    fl1Var.s0();
                    break;
                } else if (fl1Var.e0) {
                    fl1Var.e0 = false;
                    fl1Var.u0();
                    break;
                }
                break;
            default:
                if (!fl1Var.e0) {
                    fl1Var.e0 = true;
                    fl1Var.u0();
                    break;
                }
                break;
        }
    }
}
