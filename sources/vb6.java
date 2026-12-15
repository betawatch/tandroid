// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vb6 implements m8, vd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cc6 b;

    public /* synthetic */ vb6(cc6 cc6Var, byte b) {
        this.a = b;
        this.b = cc6Var;
    }

    @Override // m8
    public final void n(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0) {
            cc6 cc6Var = this.b;
            if (cc6Var.s.isShowing()) {
                cc6Var.s.d(true);
            }
        }
    }

    @Override // vd
    public final void o(de deVar, int i) {
        byte b = this.a;
        cc6 cc6Var = this.b;
        switch (b) {
            case 1:
                bc6 bc6Var = cc6Var.r;
                if (bc6Var != null) {
                    bc6Var.e();
                    break;
                }
                break;
            default:
                bc6 bc6Var2 = cc6Var.r;
                if (bc6Var2 != null) {
                    bc6Var2.h();
                    break;
                }
                break;
        }
    }
}
