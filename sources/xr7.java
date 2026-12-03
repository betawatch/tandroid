// default package

import android.view.View;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class xr7 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ wr7 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ es7 c;

    public xr7(es7 es7Var, wr7 wr7Var, int i) {
        this.c = es7Var;
        this.a = wr7Var;
        this.b = i;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.c.a(this.a, this.b);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.c.n(this.a, this.b);
    }
}
