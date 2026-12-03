// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class y52 extends x86 {
    public final /* synthetic */ z32 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y52(z32 z32Var, Context context) {
        super(context);
        this.r = z32Var;
    }

    @Override // x86
    public final int k(int i, View view) {
        int k = super.k(i, view);
        d62 d62Var = (d62) this.r.V;
        return k - (d62Var.g0.getPaddingTop() - (d62Var.I0 - d62Var.H0));
    }

    @Override // x86
    public final int m(int i) {
        return super.m(i) << 2;
    }
}
