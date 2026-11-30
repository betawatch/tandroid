// default package

import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class xo7 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ wo7 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ ep7 c;

    public xo7(ep7 ep7Var, wo7 wo7Var, int i) {
        this.c = ep7Var;
        this.a = wo7Var;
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
