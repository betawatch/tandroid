// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yb6 implements k8, re {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fc6 b;

    public /* synthetic */ yb6(fc6 fc6Var, byte b) {
        this.a = b;
        this.b = fc6Var;
    }

    @Override // k8
    public final void n(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0) {
            fc6 fc6Var = this.b;
            if (fc6Var.s.isShowing()) {
                fc6Var.s.d(true);
            }
        }
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        fc6 fc6Var = this.b;
        switch (b) {
            case 1:
                ec6 ec6Var = fc6Var.r;
                if (ec6Var != null) {
                    ec6Var.e();
                    break;
                }
                break;
            default:
                ec6 ec6Var2 = fc6Var.r;
                if (ec6Var2 != null) {
                    ec6Var2.m();
                    break;
                }
                break;
        }
    }
}
