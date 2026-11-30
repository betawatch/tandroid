// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xa8 implements fv4, k8, hj {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bb8 b;

    public /* synthetic */ xa8(bb8 bb8Var, byte b) {
        this.a = b;
        this.b = bb8Var;
    }

    @Override // fv4
    public final boolean c(uq6 uq6Var) {
        byte b = this.a;
        bb8 bb8Var = this.b;
        switch (b) {
        }
        return bb8Var.b.containsValue(uq6Var);
    }

    @Override // k8
    public final void q(KeyEvent keyEvent) {
        bb8 bb8Var;
        m8 m8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = (bb8Var = this.b).L) != null && m8Var.isShowing()) {
            bb8Var.L.d(true);
        }
    }

    @Override // hj
    public final void y(int i, int i2, boolean z) {
        byte b = this.a;
        bb8 bb8Var = this.b;
        switch (b) {
            case 3:
                bb8Var.Z(bb8Var.b, bb8Var.c, z, i);
                bb8Var.finishFragment();
                break;
            default:
                bb8Var.Z(bb8Var.b, bb8Var.c, z, i);
                bb8Var.finishFragment();
                break;
        }
    }
}
