// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yv5 implements k8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jw5 b;

    public /* synthetic */ yv5(jw5 jw5Var, byte b) {
        this.a = b;
        this.b = jw5Var;
    }

    @Override // k8
    public final void q(KeyEvent keyEvent) {
        dw5 dw5Var;
        dw5 dw5Var2;
        byte b = this.a;
        jw5 jw5Var = this.b;
        switch (b) {
            case 0:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (dw5Var = jw5Var.m) != null && dw5Var.isShowing()) {
                    jw5Var.v();
                    break;
                }
                break;
            default:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (dw5Var2 = jw5Var.m) != null && dw5Var2.isShowing()) {
                    jw5Var.v();
                    break;
                }
                break;
        }
    }
}
