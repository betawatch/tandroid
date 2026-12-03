// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class x52 extends v86 {
    public final /* synthetic */ y32 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x52(y32 y32Var, Context context) {
        super(context);
        this.r = y32Var;
    }

    @Override // v86
    public final int k(int i, View view) {
        int k = super.k(i, view);
        c62 c62Var = (c62) this.r.V;
        return k - (c62Var.g0.getPaddingTop() - (c62Var.I0 - c62Var.H0));
    }

    @Override // v86
    public final int m(int i) {
        return super.m(i) << 2;
    }
}
