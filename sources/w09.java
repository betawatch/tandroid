// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import java.lang.reflect.Field;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class w09 extends y3d {
    public long A0;
    public boolean B0;
    public final v09 C0;
    public final /* synthetic */ a19 D0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w09(a19 a19Var, Context context) {
        super(context);
        this.D0 = a19Var;
        try {
            Field declaredField = y3d.class.getDeclaredField("r");
            declaredField.setAccessible(true);
            v09 v09Var = new v09(this, getContext());
            this.C0 = v09Var;
            declaredField.set(this, v09Var);
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    public final boolean A(MotionEvent motionEvent) {
        v09 v09Var;
        if (motionEvent.getAction() == 0) {
            this.A0 = System.currentTimeMillis();
            return true;
        }
        if (motionEvent.getAction() == 1) {
            if (System.currentTimeMillis() - this.A0 <= ViewConfiguration.getTapTimeout() && (v09Var = this.C0) != null && v09Var.isFinished()) {
                this.B0 = true;
                float x = motionEvent.getX();
                float width = getWidth() * 0.45f;
                a19 a19Var = this.D0;
                int i = a19Var.z1;
                if (x <= width) {
                    int i2 = i - 1;
                    if (i2 >= 0) {
                        x(i2, true);
                    }
                } else if (i + 1 < a19Var.m1.size()) {
                    x(a19Var.z1 + 1, true);
                }
                this.B0 = false;
                return false;
            }
        } else if (motionEvent.getAction() == 3) {
            this.A0 = -1L;
        }
        return false;
    }

    @Override // y3d, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        try {
            A(motionEvent);
            return super.onInterceptTouchEvent(motionEvent);
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // y3d, android.view.View
    public final void onMeasure(int i, int i2) {
        int M = cn.M(100.0f);
        if (getChildCount() > 0) {
            getChildAt(0).measure(i, 0);
            M = getChildAt(0).getMeasuredHeight();
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(M + this.D0.E1, TLObject.FLAG_30));
    }

    @Override // y3d, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.D0.u1) {
            return false;
        }
        return super.onTouchEvent(motionEvent) || A(motionEvent);
    }
}
