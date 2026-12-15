// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class w42 extends mb6 {
    public final /* synthetic */ d42 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w42(d42 d42Var, Context context) {
        super(context);
        this.r = d42Var;
    }

    @Override // mb6
    public final int k(int i, View view) {
        int k = super.k(i, view);
        h52 h52Var = (h52) this.r.V;
        return ms9.f(56.0f, h52Var.K.getPaddingTop() - h52Var.d.T.c, k);
    }

    @Override // mb6
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
