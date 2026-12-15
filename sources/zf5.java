// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public abstract class zf5 extends FrameLayout {
    public int a;
    public ai5 b;
    public tg5 c;
    public af2 d;
    public boolean e;
    public final boolean f;

    public zf5(Context context, boolean z) {
        super(context);
        this.f = z;
    }

    public float getItemHeight() {
        return this.b != null ? r0.F() : getMeasuredHeight();
    }

    public af2 getParticipant() {
        return this.d;
    }

    public tg5 getRenderer() {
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
            float f = sf5.q5 ? 3.0f : 2.0f;
            float M = (bm.q.x - (bm.M(14.0f) << 1)) + (sf5.q5 ? -bm.M(90.0f) : 0);
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) ((sf5.r5 ? M / 2.0f : M / f) + bm.M(4.0f)), TLObject.FLAG_30));
        }
    }

    public void setRenderer(tg5 tg5Var) {
        this.c = tg5Var;
    }
}
