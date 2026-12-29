// default package

import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class wn6 implements View.OnAttachStateChangeListener {
    public boolean b;
    public final /* synthetic */ xn6 d;
    public long a = System.currentTimeMillis();
    public final vn6 c = new vn6(this, (byte) 0);

    public wn6(xn6 xn6Var) {
        this.d = xn6Var;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.b = true;
        view.post(this.c);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.b = false;
        view.removeCallbacks(this.c);
    }
}
