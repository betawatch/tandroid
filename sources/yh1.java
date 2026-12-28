// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class yh1 extends c3f {
    public static final /* synthetic */ int b = 0;

    static {
        c3f.h(new yh1());
    }

    @Override // c3f
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        zh1 zh1Var = (zh1) view;
        CharSequence charSequence = d3fVar.m;
        CharSequence charSequence2 = d3fVar.n;
        zh1Var.setText(charSequence);
        zh1Var.r.setText(charSequence2);
    }

    @Override // c3f
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        return new zh1(context, wieVar);
    }

    @Override // c3f
    public final boolean f() {
        return false;
    }
}
