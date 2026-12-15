// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class zf8 extends FrameLayout {
    public final RectF a;
    public boolean b;
    public final /* synthetic */ Activity c;
    public final /* synthetic */ hg8 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zf8(hg8 hg8Var, Activity activity, Activity activity2) {
        super(activity);
        this.d = hg8Var;
        this.c = activity2;
        this.a = new RectF();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        hg8 hg8Var = this.d;
        Paint paint = hg8Var.q1;
        int i = hg8Var.r1 - hg8Var.r0;
        int M = bm.M(30.0f) + getMeasuredHeight() + hg8Var.r0;
        float M2 = bm.M(12.0f);
        int i2 = hg8Var.r0;
        float min = ((float) (i + i2)) < M2 ? 1.0f - Math.min(1.0f, ((M2 - i) - i2) / M2) : 1.0f;
        int i3 = bm.m;
        int i4 = i + i3;
        hg8Var.q0.setBounds(0, i4, getMeasuredWidth(), M - i3);
        hg8Var.q0.draw(canvas);
        if (min != 1.0f) {
            paint.setColor(cyb.u0(cyb.b5, hg8Var.H0));
            float f = hg8Var.s0;
            float f2 = hg8Var.r0 + i4;
            float measuredWidth = getMeasuredWidth() - hg8Var.s0;
            float M3 = bm.M(24.0f) + hg8Var.r0 + i4;
            RectF rectF = this.a;
            rectF.set(f, f2, measuredWidth, M3);
            float f3 = M2 * min;
            canvas.drawRoundRect(rectF, f3, f3, paint);
        }
        int u0 = cyb.u0(cyb.b5, hg8Var.H0);
        paint.setColor(Color.argb((int) (hg8Var.k1.getAlpha() * 255.0f), (int) (Color.red(u0) * 0.8f), (int) (Color.green(u0) * 0.8f), (int) (Color.blue(u0) * 0.8f)));
        canvas.drawRect(hg8Var.s0, 0.0f, getMeasuredWidth() - hg8Var.s0, bm.m, paint);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            hg8 hg8Var = this.d;
            if (hg8Var.r1 != 0 && motionEvent.getY() < hg8Var.r1 && hg8Var.k1.getAlpha() == 0.0f) {
                hg8Var.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        hg8 hg8Var = this.d;
        hg8Var.p1 = true;
        super.onLayout(z, i, i2, i3, i4);
        hg8Var.p1 = false;
        hg8Var.z0(false);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        this.b = true;
        hg8 hg8Var = this.d;
        ag8 ag8Var = hg8Var.i1;
        int i3 = hg8Var.s0;
        setPadding(i3, bm.m, i3, 0);
        this.b = false;
        int paddingTop = size - getPaddingTop();
        View.MeasureSpec.getSize(i);
        ((FrameLayout.LayoutParams) hg8Var.l1.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        this.b = true;
        int M = bm.M(80.0f);
        v64 v64Var = hg8Var.h1;
        int i4 = ((hg8) v64Var.a).u1;
        for (int i5 = 0; i5 < i4; i5++) {
            ViewGroup l0 = v64Var.l0(this.c, i5);
            l0.measure(i, 0);
            M += l0.getMeasuredHeight();
        }
        int i6 = M < paddingTop ? paddingTop - M : paddingTop / 5;
        if (ag8Var.getPaddingTop() != i6) {
            ag8Var.getPaddingTop();
            ag8Var.setPadding(0, i6, 0, 0);
        }
        this.b = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.d.I && super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.b) {
            return;
        }
        super.requestLayout();
    }
}
