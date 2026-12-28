// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class wa4 extends c3f {
    static {
        c3f.h(new wa4());
    }

    public static d3f i(String str, CharSequence charSequence, int i) {
        d3f M = d3f.M(wa4.class);
        M.b = false;
        M.A = i;
        M.m = str;
        M.n = charSequence;
        return M;
    }

    @Override // c3f
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        ((xa4) view).a(d3fVar.A, d3fVar.m, d3fVar.n);
    }

    @Override // c3f
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        return new xa4(0, wieVar, context);
    }
}
