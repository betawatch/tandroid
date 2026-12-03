// default package

import android.view.View;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
