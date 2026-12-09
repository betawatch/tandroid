// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class va6 implements vd, m8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cb6 b;

    public /* synthetic */ va6(cb6 cb6Var, byte b) {
        this.a = b;
        this.b = cb6Var;
    }

    @Override // m8
    public final void h(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0) {
            cb6 cb6Var = this.b;
            if (cb6Var.s.isShowing()) {
                cb6Var.s.d(true);
            }
        }
    }

    @Override // vd
    public final void m(de deVar, int i) {
        byte b = this.a;
        cb6 cb6Var = this.b;
        switch (b) {
            case 0:
                bb6 bb6Var = cb6Var.r;
                if (bb6Var != null) {
                    bb6Var.j();
                    break;
                }
                break;
            default:
                bb6 bb6Var2 = cb6Var.r;
                if (bb6Var2 != null) {
                    bb6Var2.e();
                    break;
                }
                break;
        }
    }
}
