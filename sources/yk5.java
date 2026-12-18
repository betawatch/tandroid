// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public abstract class yk5 extends FrameLayout {
    public int a;
    public ym5 b;
    public rl5 c;
    public cg2 d;
    public boolean e;
    public final boolean f;

    public yk5(Context context, boolean z) {
        super(context);
        this.f = z;
    }

    public float getItemHeight() {
        return this.b != null ? r0.F() : getMeasuredHeight();
    }

    public cg2 getParticipant() {
        return this.d;
    }

    public rl5 getRenderer() {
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
            float f = rk5.t5 ? 3.0f : 2.0f;
            float M = (cm.q.x - (cm.M(14.0f) << 1)) + (rk5.t5 ? -cm.M(90.0f) : 0);
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) ((rk5.u5 ? M / 2.0f : M / f) + cm.M(4.0f)), TLObject.FLAG_30));
        }
    }

    public void setRenderer(rl5 rl5Var) {
        this.c = rl5Var;
    }
}
