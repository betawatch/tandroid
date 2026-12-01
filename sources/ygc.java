// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public class ygc extends FrameLayout {
    public ValueAnimator a;
    public float b;
    public boolean c;
    public Boolean d;
    public final /* synthetic */ ahc e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ygc(ahc ahcVar, Context context) {
        super(context);
        this.e = ahcVar;
        this.c = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.clipRect(0, getPaddingTop(), getMeasuredWidth(), getMeasuredHeight());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        canvas.save();
        ahc ahcVar = this.e;
        Drawable drawable = ahcVar.m1;
        RectF rectF = ahcVar.s1;
        int M = gl.M(6.0f) + (ahcVar.t1 - ahcVar.r0);
        int M2 = (ahcVar.t1 - ahcVar.r0) - gl.M(13.0f);
        int M3 = gl.M(50.0f) + getMeasuredHeight();
        int i = ahcVar.r0;
        int i2 = gl.m;
        int i3 = M2 + i2;
        int i4 = M + i2;
        int i5 = (M3 + i) - i2;
        float translationY = getTranslationY() + i + i3;
        int i6 = gl.m;
        if (translationY < (i6 << 1)) {
            int min = (int) Math.min(i6, ((r8 - i3) - ahcVar.r0) - getTranslationY());
            i3 -= min;
            i5 += min;
            f = 1.0f - Math.min(1.0f, (min << 1) / gl.m);
        } else {
            f = 1.0f;
        }
        float translationY2 = getTranslationY() + ahcVar.r0 + i3;
        float f2 = gl.m;
        int min2 = translationY2 < f2 ? (int) Math.min(f2, ((r7 - i3) - ahcVar.r0) - getTranslationY()) : 0;
        drawable.setBounds(0, i3, getMeasuredWidth(), i5);
        drawable.draw(canvas);
        if (!ahcVar.I1) {
            if (f != 1.0f) {
                ctb.s0.setColor(ahcVar.v1);
                rectF.set(ahcVar.s0, ahcVar.r0 + i3, getMeasuredWidth() - ahcVar.s0, gl.M(24.0f) + ahcVar.r0 + i3);
                canvas.drawRoundRect(rectF, gl.M(12.0f) * f, gl.M(12.0f) * f, ctb.s0);
            }
            int M4 = gl.M(36.0f);
            rectF.set((getMeasuredWidth() - M4) / 2, i4, (getMeasuredWidth() + M4) / 2, gl.M(4.0f) + i4);
            ctb.s0.setColor(ctb.w0(null, ahcVar.y1, false));
            canvas.drawRoundRect(rectF, gl.M(2.0f), gl.M(2.0f), ctb.s0);
        }
        if (min2 > 0) {
            ctb.s0.setColor(ahcVar.v1);
        }
        boolean z = min2 > gl.m / 2;
        Boolean bool = this.d;
        if (bool == null || bool.booleanValue() != z) {
            boolean z2 = gl.B(ctb.v0(ctb.h5, ahcVar.H0)) > 0.721f;
            boolean z3 = gl.B(ctb.v(ctb.v0(ctb.s8, ahcVar.H0), 855638016)) > 0.721f;
            this.d = Boolean.valueOf(z);
            if (!z) {
                z2 = z3;
            }
            gl.o3(ahcVar.getWindow(), z2);
        }
        canvas.restore();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            ahc ahcVar = this.e;
            if (y < ahcVar.t1) {
                ahcVar.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.e.G0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int M;
        int size = View.MeasureSpec.getSize(i2);
        this.c = true;
        ahc ahcVar = this.e;
        b1a b1aVar = ahcVar.j1;
        int i3 = ahcVar.s0;
        setPadding(i3, gl.m, i3, 0);
        this.c = false;
        int paddingTop = size - getPaddingTop();
        if (ahcVar.d) {
            M = gl.M(8.0f);
            ahcVar.n0(false);
            int i4 = ahcVar.t1;
            if (i4 != 0) {
                float f = i4;
                this.b = f;
                setTranslationY(f);
                ValueAnimator valueAnimator = this.a;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    this.a.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.b, 0.0f);
                this.a = ofFloat;
                ofFloat.addUpdateListener(new y1c(this, (byte) 9));
                this.a.setDuration(250L);
                this.a.setInterpolator(gb.w);
                this.a.addListener(new qeb(this, (byte) 15));
                this.a.start();
            } else if (this.a != null) {
                setTranslationY(this.b);
            }
        } else {
            M = (paddingTop - ((paddingTop / 5) * 3)) + gl.M(8.0f);
            ahcVar.p0 = true;
        }
        if (b1aVar.getPaddingTop() != M) {
            this.c = true;
            b1aVar.setPadding(0, M, 0, 0);
            this.c = false;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.e.I && super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.c) {
            return;
        }
        super.requestLayout();
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        invalidate();
    }
}
