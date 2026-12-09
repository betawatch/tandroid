// default package

import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class zl6 implements View.OnAttachStateChangeListener {
    public boolean b;
    public final /* synthetic */ am6 d;
    public long a = System.currentTimeMillis();
    public final yl6 c = new yl6(this, (byte) 0);

    public zl6(am6 am6Var) {
        this.d = am6Var;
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
