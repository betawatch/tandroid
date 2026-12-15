// default package

import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class xm6 implements View.OnAttachStateChangeListener {
    public boolean b;
    public final /* synthetic */ ym6 d;
    public long a = System.currentTimeMillis();
    public final wm6 c = new wm6(this, (byte) 0);

    public xm6(ym6 ym6Var) {
        this.d = ym6Var;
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
