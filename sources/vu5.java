// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vu5 implements k8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gv5 b;

    public /* synthetic */ vu5(gv5 gv5Var, byte b) {
        this.a = b;
        this.b = gv5Var;
    }

    @Override // k8
    public final void o(KeyEvent keyEvent) {
        av5 av5Var;
        av5 av5Var2;
        byte b = this.a;
        gv5 gv5Var = this.b;
        switch (b) {
            case 0:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (av5Var = gv5Var.m) != null && av5Var.isShowing()) {
                    gv5Var.v();
                    break;
                }
                break;
            default:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (av5Var2 = gv5Var.m) != null && av5Var2.isShowing()) {
                    gv5Var.v();
                    break;
                }
                break;
        }
    }
}
