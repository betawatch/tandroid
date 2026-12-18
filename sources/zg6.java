// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zg6 implements m8, wd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gh6 b;

    public /* synthetic */ zg6(gh6 gh6Var, byte b) {
        this.a = b;
        this.b = gh6Var;
    }

    @Override // m8
    public final void o(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0) {
            gh6 gh6Var = this.b;
            if (gh6Var.s.isShowing()) {
                gh6Var.s.d(true);
            }
        }
    }

    @Override // wd
    public final void p(ee eeVar, int i) {
        byte b = this.a;
        gh6 gh6Var = this.b;
        switch (b) {
            case 1:
                fh6 fh6Var = gh6Var.r;
                if (fh6Var != null) {
                    fh6Var.e();
                    break;
                }
                break;
            default:
                fh6 fh6Var2 = gh6Var.r;
                if (fh6Var2 != null) {
                    fh6Var2.g();
                    break;
                }
                break;
        }
    }
}
