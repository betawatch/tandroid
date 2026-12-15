// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class w82 extends mb6 {
    public final /* synthetic */ d42 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w82(d42 d42Var, Context context) {
        super(context);
        this.r = d42Var;
    }

    @Override // mb6
    public final int k(int i, View view) {
        int k = super.k(i, view);
        a92 a92Var = (a92) this.r.V;
        return ms9.f(8.0f, a92Var.L.getPaddingTop() - a92Var.d.T.c, k);
    }

    @Override // mb6
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
