// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class w82 extends ob6 {
    public final /* synthetic */ d42 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w82(d42 d42Var, Context context) {
        super(context);
        this.r = d42Var;
    }

    @Override // ob6
    public final int k(int i, View view) {
        int k = super.k(i, view);
        a92 a92Var = (a92) this.r.V;
        return ps9.f(8.0f, a92Var.L.getPaddingTop() - a92Var.d.T.c, k);
    }

    @Override // ob6
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
