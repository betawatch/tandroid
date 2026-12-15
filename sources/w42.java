// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class w42 extends pb6 {
    public final /* synthetic */ d42 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w42(d42 d42Var, Context context) {
        super(context);
        this.r = d42Var;
    }

    @Override // pb6
    public final int k(int i, View view) {
        int k = super.k(i, view);
        h52 h52Var = (h52) this.r.V;
        return qs9.f(56.0f, h52Var.K.getPaddingTop() - h52Var.d.T.c, k);
    }

    @Override // pb6
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
