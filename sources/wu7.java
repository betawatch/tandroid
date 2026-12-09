// default package

import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class wu7 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ vu7 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ dv7 c;

    public wu7(dv7 dv7Var, vu7 vu7Var, int i) {
        this.c = dv7Var;
        this.a = vu7Var;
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
