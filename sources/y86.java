// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y86 implements md, k8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f96 b;

    public /* synthetic */ y86(f96 f96Var, byte b) {
        this.a = b;
        this.b = f96Var;
    }

    @Override // k8
    public final void j(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0) {
            f96 f96Var = this.b;
            if (f96Var.s.isShowing()) {
                f96Var.s.d(true);
            }
        }
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        f96 f96Var = this.b;
        switch (b) {
            case 0:
                e96 e96Var = f96Var.r;
                if (e96Var != null) {
                    e96Var.i();
                    break;
                }
                break;
            default:
                e96 e96Var2 = f96Var.r;
                if (e96Var2 != null) {
                    e96Var2.e();
                    break;
                }
                break;
        }
    }
}
