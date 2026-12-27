// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class wl5 extends FrameLayout {
    public int a;
    public wn5 b;
    public pm5 c;
    public xg2 d;
    public boolean e;
    public final boolean f;

    public wl5(Context context, boolean z) {
        super(context);
        this.f = z;
    }

    public float getItemHeight() {
        return this.b != null ? r0.F() : getMeasuredHeight();
    }

    public xg2 getParticipant() {
        return this.d;
    }

    public pm5 getRenderer() {
        return this.c;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.e = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.e = false;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.f) {
            ((View) getParent()).getMeasuredWidth();
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(this.b.F(), TLObject.FLAG_30));
        } else {
            float f = pl5.t5 ? 3.0f : 2.0f;
            float M = (an.q.x - (an.M(14.0f) << 1)) + (pl5.t5 ? -an.M(90.0f) : 0);
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) ((pl5.u5 ? M / 2.0f : M / f) + an.M(4.0f)), TLObject.FLAG_30));
        }
    }

    public void setRenderer(pm5 pm5Var) {
        this.c = pm5Var;
    }
}
