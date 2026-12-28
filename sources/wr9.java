// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class wr9 extends c3f {
    public static final /* synthetic */ int b = 0;

    static {
        c3f.h(new wr9());
    }

    @Override // c3f
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        xr9 xr9Var = (xr9) view;
        xr9Var.set((ylc) d3fVar.H);
        xr9Var.setTranslationLoading(d3fVar.e);
    }

    @Override // c3f
    public final boolean c(d3f d3fVar, d3f d3fVar2) {
        return d3fVar.d == d3fVar2.d && d3fVar.H == d3fVar2.H && d3fVar.e == d3fVar2.e;
    }

    @Override // c3f
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        xr9 xr9Var = new xr9(i, wieVar, context);
        xr9Var.setPadding(nm.M(20.0f), 0, nm.M(20.0f), nm.M(16.0f));
        return xr9Var;
    }

    @Override // c3f
    public final boolean e(d3f d3fVar, d3f d3fVar2) {
        return d3fVar.d == d3fVar2.d;
    }
}
