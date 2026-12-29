// default package

import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class xw7 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ ww7 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ ex7 c;

    public xw7(ex7 ex7Var, ww7 ww7Var, int i) {
        this.c = ex7Var;
        this.a = ww7Var;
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
