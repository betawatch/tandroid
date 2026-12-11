// default package

import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class yl6 implements View.OnAttachStateChangeListener {
    public boolean b;
    public final /* synthetic */ zl6 d;
    public long a = System.currentTimeMillis();
    public final xl6 c = new xl6(this, (byte) 0);

    public yl6(zl6 zl6Var) {
        this.d = zl6Var;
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
