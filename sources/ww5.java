// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
