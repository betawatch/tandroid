// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class xd5 extends FrameLayout {
    public int a;
    public of5 b;
    public qe5 c;
    public fd2 d;
    public boolean e;
    public final boolean f;

    public xd5(Context context, boolean z) {
        super(context);
        this.f = z;
    }

    public float getItemHeight() {
        return this.b != null ? r0.F() : getMeasuredHeight();
    }

    public fd2 getParticipant() {
        return this.d;
    }

    public qe5 getRenderer() {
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
            float f = rd5.t5 ? 3.0f : 2.0f;
            float M = (pm.q.x - (pm.M(14.0f) << 1)) + (rd5.t5 ? -pm.M(90.0f) : 0);
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) ((rd5.u5 ? M / 2.0f : M / f) + pm.M(4.0f)), TLObject.FLAG_30));
        }
    }

    public void setRenderer(qe5 qe5Var) {
        this.c = qe5Var;
    }
}
