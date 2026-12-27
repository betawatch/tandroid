// default package

import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class x28 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ w28 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ e38 c;

    public x28(e38 e38Var, w28 w28Var, int i) {
        this.c = e38Var;
        this.a = w28Var;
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
