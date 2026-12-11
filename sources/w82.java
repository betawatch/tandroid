// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class w82 extends qa6 {
    public final /* synthetic */ d42 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w82(d42 d42Var, Context context) {
        super(context);
        this.r = d42Var;
    }

    @Override // qa6
    public final int k(int i, View view) {
        int k = super.k(i, view);
        a92 a92Var = (a92) this.r.V;
        return gp9.f(8.0f, a92Var.L.getPaddingTop() - a92Var.d.T.c, k);
    }

    @Override // qa6
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
