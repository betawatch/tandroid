// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class x30 extends FrameLayout {
    public final RectF a;
    public boolean b;
    public int c;
    public int d;
    public final /* synthetic */ j40 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x30(j40 j40Var, Activity activity) {
        super(activity);
        this.e = j40Var;
        this.a = new RectF();
        this.b = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setTag(R.id.bulletin_delegate_tag, new tz(this, (byte) 1));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTag(R.id.bulletin_delegate_tag, null);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        float f4;
        j40 j40Var = this.e;
        r30 r30Var = j40Var.q1;
        y30 y30Var = j40Var.l1;
        boolean z = j40Var.m2;
        if (j40Var.p2.size() <= 1) {
            j40Var.t0.setBounds(0, (getMeasuredHeight() - j40Var.w1.getMeasuredHeight()) - j40Var.u0, getMeasuredWidth(), getMeasuredHeight());
            j40Var.t0.draw(canvas);
            if (z) {
                y30Var.setVisibility(8);
                return;
            }
            return;
        }
        if (r30Var.getVisibility() == 0) {
            int M = nm.M(13.0f);
            int translationY = (int) (r30Var.getTranslationY() + ((j40Var.s2 - j40Var.u0) - M));
            if (z) {
                translationY = (translationY - a.getCurrentActionBarHeight()) + nm.M(10.0f);
            }
            int M2 = nm.M(20.0f) + translationY;
            int M3 = nm.M(15.0f) + getMeasuredHeight();
            int i = j40Var.u0;
            int i2 = M3 + i;
            if (z || i + translationY >= a.getCurrentActionBarHeight()) {
                f = 0.0f;
                f2 = 1.0f;
            } else {
                float M4 = nm.M(4.0f) + M;
                f = Math.min(1.0f, ((a.getCurrentActionBarHeight() - translationY) - j40Var.u0) / M4);
                int currentActionBarHeight = (int) ((a.getCurrentActionBarHeight() - M4) * f);
                translationY -= currentActionBarHeight;
                M2 -= currentActionBarHeight;
                i2 += currentActionBarHeight;
                f2 = 1.0f - f;
            }
            int i3 = (int) ((1.0f - f) * nm.m);
            int i4 = translationY + i3;
            int i5 = M2 + i3;
            j40Var.t0.setBounds(0, i4, getMeasuredWidth(), i2);
            j40Var.t0.draw(canvas);
            RectF rectF = this.a;
            if (z || f2 == 1.0f) {
                f3 = 20.0f;
                f4 = 4.0f;
            } else {
                f3 = 20.0f;
                aje.q0.setColor(aje.u0(aje.b5, j40Var.K0));
                f4 = 4.0f;
                rectF.set(j40Var.v0, j40Var.u0 + i4, getMeasuredWidth() - j40Var.v0, nm.M(24.0f) + j40Var.u0 + i4);
                canvas.drawRoundRect(rectF, nm.M(12.0f) * f2, nm.M(12.0f) * f2, aje.q0);
            }
            if (!z && f2 != 0.0f) {
                int M5 = nm.M(36.0f);
                rectF.set((getMeasuredWidth() - M5) / 2, i5, (getMeasuredWidth() + M5) / 2, nm.M(f4) + i5);
                int u0 = aje.u0(aje.rj, j40Var.K0);
                int alpha = Color.alpha(u0);
                aje.q0.setColor(u0);
                aje.q0.setAlpha((int) (alpha * 1.0f * f2));
                canvas.drawRoundRect(rectF, nm.M(2.0f), nm.M(2.0f), aje.q0);
            }
            if (z) {
                y30Var.setVisibility(0);
                float max = Math.max(0.0f, rh4.z(1.0f, j40Var.J2, nm.M(6.0f), nm.M(f3) + ((i4 - nm.m) - j40Var.u0)) - y30Var.getTop());
                y30Var.setTranslationY(max);
                j40Var.m1.setTranslationY(max);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002f, code lost:
    
        if (r5.getY() < (nm.M(12.0f) + r0.s2)) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0055, code lost:
    
        r0.dismiss();
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0059, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0053, code lost:
    
        if (r5.getY() < (getMeasuredHeight() - nm.M(((r0.E0() || r0.r2) ? 0 : 52) + yv7.U2))) goto L21;
     */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            j40 j40Var = this.e;
            if (j40Var.s2 != 0 && j40Var.l1.getAlpha() == 0.0f) {
                if (j40Var.s1.b() > 0) {
                }
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        j40 j40Var = this.e;
        j40Var.Q0();
        j40Var.P0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int M;
        j40 j40Var = this.e;
        m30 m30Var = j40Var.w1;
        m30 m30Var2 = j40Var.a2;
        r30 r30Var = j40Var.q1;
        int size = View.MeasureSpec.getSize(i2);
        int size2 = View.MeasureSpec.getSize(i);
        if (size != this.c || size2 != this.d) {
            if (m30Var2.getTag() != null) {
                j40Var.M0(false, false);
            }
            this.d = size2;
            this.c = size;
        }
        this.b = true;
        m30Var.setVisibility((j40Var.o1 || j40Var.d) ? 4 : 0);
        j40Var.n1.setVisibility(m30Var.getVisibility());
        int paddingTop = size - getPaddingTop();
        ((FrameLayout.LayoutParams) r30Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + nm.m;
        ((FrameLayout.LayoutParams) j40Var.m1.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + nm.m;
        ((FrameLayout.LayoutParams) m30Var2.getLayoutParams()).topMargin = -getPaddingTop();
        int M2 = nm.M(yv7.I2 + ((j40Var.E0() || j40Var.r2) ? 0 : 52));
        if (j40Var.p2.size() > 1) {
            M2 += (nm.M(56.0f) * j40Var.p2.size()) + j40Var.u0;
        }
        if (j40Var.p1 || j40Var.d) {
            M = nm.M(8.0f);
        } else {
            if (M2 >= paddingTop) {
                M2 = (int) ((paddingTop / 5) * 3.5f);
            }
            M = nm.M(8.0f) + (paddingTop - M2);
            if (M > paddingTop - nm.M(((j40Var.E0() || j40Var.r2) ? 0 : 52) + yv7.z5)) {
                M = paddingTop - nm.M(((j40Var.E0() || j40Var.r2) ? 0 : 52) + yv7.z5);
            }
            if (M < 0) {
                M = 0;
            }
        }
        if (j40Var.n2) {
            M = 0;
        }
        if (r30Var.getPaddingTop() != M) {
            r30Var.setPadding(0, M, 0, (j40Var.p1 && j40Var.d) ? 0 : r30Var.getPaddingBottom());
        }
        this.b = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
        getMeasuredHeight();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.e.L && super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.b) {
            return;
        }
        super.requestLayout();
    }
}
