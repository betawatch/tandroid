// default package

import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class wm6 implements View.OnAttachStateChangeListener {
    public boolean b;
    public final /* synthetic */ xm6 d;
    public long a = System.currentTimeMillis();
    public final vm6 c = new vm6(this, (byte) 0);

    public wm6(xm6 xm6Var) {
        this.d = xm6Var;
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
