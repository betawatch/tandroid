// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import java.lang.reflect.Field;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class yp8 extends foc {
    public final /* synthetic */ cq8 A0;
    public long x0;
    public boolean y0;
    public final xp8 z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yp8(cq8 cq8Var, Context context) {
        super(context);
        this.A0 = cq8Var;
        try {
            Field declaredField = foc.class.getDeclaredField("r");
            declaredField.setAccessible(true);
            xp8 xp8Var = new xp8(this, getContext());
            this.z0 = xp8Var;
            declaredField.set(this, xp8Var);
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    public final boolean A(MotionEvent motionEvent) {
        xp8 xp8Var;
        if (motionEvent.getAction() == 0) {
            this.x0 = System.currentTimeMillis();
            return true;
        }
        if (motionEvent.getAction() == 1) {
            if (System.currentTimeMillis() - this.x0 <= ViewConfiguration.getTapTimeout() && (xp8Var = this.z0) != null && xp8Var.isFinished()) {
                this.y0 = true;
                float x = motionEvent.getX();
                float width = getWidth() * 0.45f;
                cq8 cq8Var = this.A0;
                int i = cq8Var.w1;
                if (x <= width) {
                    int i2 = i - 1;
                    if (i2 >= 0) {
                        x(i2, true);
                    }
                } else if (i + 1 < cq8Var.j1.size()) {
                    x(cq8Var.w1 + 1, true);
                }
                this.y0 = false;
                return false;
            }
        } else if (motionEvent.getAction() == 3) {
            this.x0 = -1L;
        }
        return false;
    }

    @Override // foc, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        try {
            A(motionEvent);
            return super.onInterceptTouchEvent(motionEvent);
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // foc, android.view.View
    public final void onMeasure(int i, int i2) {
        int M = ol.M(100.0f);
        if (getChildCount() > 0) {
            getChildAt(0).measure(i, 0);
            M = getChildAt(0).getMeasuredHeight();
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(M + this.A0.B1, TLObject.FLAG_30));
    }

    @Override // foc, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.A0.r1) {
            return false;
        }
        return super.onTouchEvent(motionEvent) || A(motionEvent);
    }
}
