// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class x32 extends yb6 {
    public final /* synthetic */ y32 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x32(y32 y32Var, Context context) {
        super(context);
        this.r = y32Var;
    }

    @Override // yb6
    public final int k(int i, View view) {
        int k = super.k(i, view);
        j42 j42Var = (j42) this.r.V;
        return y69.f(8.0f, j42Var.O.getPaddingTop() - j42Var.d.W.c, k);
    }

    @Override // yb6
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
