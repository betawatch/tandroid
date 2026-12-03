// default package

import android.view.View;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
