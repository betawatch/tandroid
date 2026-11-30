// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import java.lang.reflect.Field;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class wm8 extends wkc {
    public final /* synthetic */ an8 A0;
    public long x0;
    public boolean y0;
    public final vm8 z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wm8(an8 an8Var, Context context) {
        super(context);
        this.A0 = an8Var;
        try {
            Field declaredField = wkc.class.getDeclaredField("r");
            declaredField.setAccessible(true);
            vm8 vm8Var = new vm8(this, getContext());
            this.z0 = vm8Var;
            declaredField.set(this, vm8Var);
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    public final boolean A(MotionEvent motionEvent) {
        vm8 vm8Var;
        if (motionEvent.getAction() == 0) {
            this.x0 = System.currentTimeMillis();
            return true;
        }
        if (motionEvent.getAction() == 1) {
            if (System.currentTimeMillis() - this.x0 <= ViewConfiguration.getTapTimeout() && (vm8Var = this.z0) != null && vm8Var.isFinished()) {
                this.y0 = true;
                float x = motionEvent.getX();
                float width = getWidth() * 0.45f;
                an8 an8Var = this.A0;
                int i = an8Var.A1;
                if (x <= width) {
                    int i2 = i - 1;
                    if (i2 >= 0) {
                        x(i2, true);
                    }
                } else if (i + 1 < an8Var.n1.size()) {
                    x(an8Var.A1 + 1, true);
                }
                this.y0 = false;
                return false;
            }
        } else if (motionEvent.getAction() == 3) {
            this.x0 = -1L;
        }
        return false;
    }

    @Override // wkc, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        try {
            A(motionEvent);
            return super.onInterceptTouchEvent(motionEvent);
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // wkc, android.view.View
    public final void onMeasure(int i, int i2) {
        int M = gl.M(100.0f);
        if (getChildCount() > 0) {
            getChildAt(0).measure(i, 0);
            M = getChildAt(0).getMeasuredHeight();
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(M + this.A0.F1, TLObject.FLAG_30));
    }

    @Override // wkc, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.A0.v1) {
            return false;
        }
        return super.onTouchEvent(motionEvent) || A(motionEvent);
    }
}
