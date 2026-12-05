// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class x52 extends h96 {
    public final /* synthetic */ y32 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x52(y32 y32Var, Context context) {
        super(context);
        this.r = y32Var;
    }

    @Override // h96
    public final int k(int i, View view) {
        int k = super.k(i, view);
        c62 c62Var = (c62) this.r.V;
        return k - (c62Var.g0.getPaddingTop() - (c62Var.I0 - c62Var.H0));
    }

    @Override // h96
    public final int m(int i) {
        return super.m(i) << 2;
    }
}
