// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xw5 implements k8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ix5 b;

    public /* synthetic */ xw5(ix5 ix5Var, byte b) {
        this.a = b;
        this.b = ix5Var;
    }

    @Override // k8
    public final void n(KeyEvent keyEvent) {
        cx5 cx5Var;
        cx5 cx5Var2;
        byte b = this.a;
        ix5 ix5Var = this.b;
        switch (b) {
            case 0:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (cx5Var = ix5Var.m) != null && cx5Var.isShowing()) {
                    ix5Var.v();
                    break;
                }
                break;
            default:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (cx5Var2 = ix5Var.m) != null && cx5Var2.isShowing()) {
                    ix5Var.v();
                    break;
                }
                break;
        }
    }
}
