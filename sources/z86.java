// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z86 implements md, k8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g96 b;

    public /* synthetic */ z86(g96 g96Var, byte b) {
        this.a = b;
        this.b = g96Var;
    }

    @Override // k8
    public final void j(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0) {
            g96 g96Var = this.b;
            if (g96Var.s.isShowing()) {
                g96Var.s.d(true);
            }
        }
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        g96 g96Var = this.b;
        switch (b) {
            case 0:
                f96 f96Var = g96Var.r;
                if (f96Var != null) {
                    f96Var.i();
                    break;
                }
                break;
            default:
                f96 f96Var2 = g96Var.r;
                if (f96Var2 != null) {
                    f96Var2.e();
                    break;
                }
                break;
        }
    }
}
