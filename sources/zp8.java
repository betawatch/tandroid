// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import java.lang.reflect.Field;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class zp8 extends goc {
    public final /* synthetic */ dq8 A0;
    public long x0;
    public boolean y0;
    public final yp8 z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zp8(dq8 dq8Var, Context context) {
        super(context);
        this.A0 = dq8Var;
        try {
            Field declaredField = goc.class.getDeclaredField("r");
            declaredField.setAccessible(true);
            yp8 yp8Var = new yp8(this, getContext());
            this.z0 = yp8Var;
            declaredField.set(this, yp8Var);
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    public final boolean A(MotionEvent motionEvent) {
        yp8 yp8Var;
        if (motionEvent.getAction() == 0) {
            this.x0 = System.currentTimeMillis();
            return true;
        }
        if (motionEvent.getAction() == 1) {
            if (System.currentTimeMillis() - this.x0 <= ViewConfiguration.getTapTimeout() && (yp8Var = this.z0) != null && yp8Var.isFinished()) {
                this.y0 = true;
                float x = motionEvent.getX();
                float width = getWidth() * 0.45f;
                dq8 dq8Var = this.A0;
                int i = dq8Var.w1;
                if (x <= width) {
                    int i2 = i - 1;
                    if (i2 >= 0) {
                        x(i2, true);
                    }
                } else if (i + 1 < dq8Var.j1.size()) {
                    x(dq8Var.w1 + 1, true);
                }
                this.y0 = false;
                return false;
            }
        } else if (motionEvent.getAction() == 3) {
            this.x0 = -1L;
        }
        return false;
    }

    @Override // goc, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        try {
            A(motionEvent);
            return super.onInterceptTouchEvent(motionEvent);
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // goc, android.view.View
    public final void onMeasure(int i, int i2) {
        int M = ol.M(100.0f);
        if (getChildCount() > 0) {
            getChildAt(0).measure(i, 0);
            M = getChildAt(0).getMeasuredHeight();
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(M + this.A0.B1, TLObject.FLAG_30));
    }

    @Override // goc, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.A0.r1) {
            return false;
        }
        return super.onTouchEvent(motionEvent) || A(motionEvent);
    }
}
