// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class v72 extends yh6 {
    public final /* synthetic */ v52 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v72(v52 v52Var, Context context) {
        super(context);
        this.r = v52Var;
    }

    @Override // yh6
    public final int k(int i, View view) {
        int k = super.k(i, view);
        a82 a82Var = (a82) this.r.V;
        return k - (a82Var.j0.getPaddingTop() - (a82Var.L0 - a82Var.K0));
    }

    @Override // yh6
    public final int m(int i) {
        return super.m(i) << 2;
    }
}
