// default package

import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class wr7 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ vr7 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ ds7 c;

    public wr7(ds7 ds7Var, vr7 vr7Var, int i) {
        this.c = ds7Var;
        this.a = vr7Var;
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
