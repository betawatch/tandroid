// default package

import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class zm6 implements View.OnAttachStateChangeListener {
    public boolean b;
    public final /* synthetic */ an6 d;
    public long a = System.currentTimeMillis();
    public final ym6 c = new ym6(this, (byte) 0);

    public zm6(an6 an6Var) {
        this.d = an6Var;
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
