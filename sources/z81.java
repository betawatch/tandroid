// default package

import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class z81 implements ye9 {
    public final /* synthetic */ kf9 a;
    public final /* synthetic */ a91 b;

    public z81(a91 a91Var, kf9 kf9Var) {
        this.b = a91Var;
        this.a = kf9Var;
    }

    @Override // ye9
    public final void f(int i, View view) {
        p91 p91Var = this.b.f;
        kf9 kf9Var = this.a;
        b91 b91Var = (b91) kf9Var.getAdapter();
        i91 i91Var = (i91) b91Var.e.get(i);
        if (view instanceof xqa) {
            int i2 = p91.K;
            p91Var.c(i91Var, (k91) b91Var, kf9Var);
        } else {
            e91 e91Var = p91Var.J;
            if (e91Var != null) {
                e91Var.a(i91Var.c, i91Var.d, false);
            }
        }
    }
}
