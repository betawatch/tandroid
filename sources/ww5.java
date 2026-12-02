// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ww5 implements k8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hx5 b;

    public /* synthetic */ ww5(hx5 hx5Var, byte b) {
        this.a = b;
        this.b = hx5Var;
    }

    @Override // k8
    public final void m(KeyEvent keyEvent) {
        bx5 bx5Var;
        bx5 bx5Var2;
        byte b = this.a;
        hx5 hx5Var = this.b;
        switch (b) {
            case 0:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (bx5Var = hx5Var.m) != null && bx5Var.isShowing()) {
                    hx5Var.v();
                    break;
                }
                break;
            default:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (bx5Var2 = hx5Var.m) != null && bx5Var2.isShowing()) {
                    hx5Var.v();
                    break;
                }
                break;
        }
    }
}
