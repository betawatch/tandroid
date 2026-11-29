// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z66 implements fe, k8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g76 b;

    public /* synthetic */ z66(g76 g76Var, byte b) {
        this.a = b;
        this.b = g76Var;
    }

    @Override // k8
    public final void q(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0) {
            g76 g76Var = this.b;
            if (g76Var.s.isShowing()) {
                g76Var.s.d(true);
            }
        }
    }

    @Override // fe
    public final void v(ie ieVar, int i) {
        byte b = this.a;
        g76 g76Var = this.b;
        switch (b) {
            case 0:
                f76 f76Var = g76Var.r;
                if (f76Var != null) {
                    f76Var.g();
                    break;
                }
                break;
            default:
                f76 f76Var2 = g76Var.r;
                if (f76Var2 != null) {
                    f76Var2.e();
                    break;
                }
                break;
        }
    }
}
