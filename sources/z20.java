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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class z20 extends FrameLayout {
    public final RectF a;
    public boolean b;
    public int c;
    public int d;
    public final /* synthetic */ l30 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z20(l30 l30Var, Activity activity) {
        super(activity);
        this.e = l30Var;
        this.a = new RectF();
        this.b = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setTag(R.id.bulletin_delegate_tag, new yy(this, (byte) 1));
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
        l30 l30Var = this.e;
        t20 t20Var = l30Var.n1;
        a30 a30Var = l30Var.i1;
        boolean z = l30Var.j2;
        if (l30Var.m2.size() <= 1) {
            l30Var.q0.setBounds(0, (getMeasuredHeight() - l30Var.t1.getMeasuredHeight()) - l30Var.r0, getMeasuredWidth(), getMeasuredHeight());
            l30Var.q0.draw(canvas);
            if (z) {
                a30Var.setVisibility(8);
                return;
            }
            return;
        }
        if (t20Var.getVisibility() == 0) {
            int M = ul.M(13.0f);
            int translationY = (int) (t20Var.getTranslationY() + ((l30Var.p2 - l30Var.r0) - M));
            if (z) {
                translationY = (translationY - a.getCurrentActionBarHeight()) + ul.M(10.0f);
            }
            int M2 = ul.M(20.0f) + translationY;
            int M3 = ul.M(15.0f) + getMeasuredHeight();
            int i = l30Var.r0;
            int i2 = M3 + i;
            if (z || i + translationY >= a.getCurrentActionBarHeight()) {
                f = 0.0f;
                f2 = 1.0f;
            } else {
                float M4 = ul.M(4.0f) + M;
                f = Math.min(1.0f, ((a.getCurrentActionBarHeight() - translationY) - l30Var.r0) / M4);
                int currentActionBarHeight = (int) ((a.getCurrentActionBarHeight() - M4) * f);
                translationY -= currentActionBarHeight;
                M2 -= currentActionBarHeight;
                i2 += currentActionBarHeight;
                f2 = 1.0f - f;
            }
            int i3 = (int) ((1.0f - f) * ul.m);
            int i4 = translationY + i3;
            int i5 = M2 + i3;
            l30Var.q0.setBounds(0, i4, getMeasuredWidth(), i2);
            l30Var.q0.draw(canvas);
            RectF rectF = this.a;
            if (z || f2 == 1.0f) {
                f3 = 20.0f;
                f4 = 4.0f;
            } else {
                f3 = 20.0f;
                svb.s0.setColor(svb.w0(svb.h5, l30Var.H0));
                f4 = 4.0f;
                rectF.set(l30Var.s0, l30Var.r0 + i4, getMeasuredWidth() - l30Var.s0, ul.M(24.0f) + l30Var.r0 + i4);
                canvas.drawRoundRect(rectF, ul.M(12.0f) * f2, ul.M(12.0f) * f2, svb.s0);
            }
            if (!z && f2 != 0.0f) {
                int M5 = ul.M(36.0f);
                rectF.set((getMeasuredWidth() - M5) / 2, i5, (getMeasuredWidth() + M5) / 2, ul.M(f4) + i5);
                int w0 = svb.w0(svb.xj, l30Var.H0);
                int alpha = Color.alpha(w0);
                svb.s0.setColor(w0);
                svb.s0.setAlpha((int) (alpha * 1.0f * f2));
                canvas.drawRoundRect(rectF, ul.M(2.0f), ul.M(2.0f), svb.s0);
            }
            if (z) {
                a30Var.setVisibility(0);
                float max = Math.max(0.0f, xg4.A(1.0f, l30Var.G2, ul.M(6.0f), ul.M(f3) + ((i4 - ul.m) - l30Var.r0)) - a30Var.getTop());
                a30Var.setTranslationY(max);
                l30Var.j1.setTranslationY(max);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002f, code lost:
    
        if (r5.getY() < (ul.M(12.0f) + r0.p2)) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0055, code lost:
    
        r0.dismiss();
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0059, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0053, code lost:
    
        if (r5.getY() < (getMeasuredHeight() - ul.M(((r0.D0() || r0.o2) ? 0 : 52) + yt7.U2))) goto L21;
     */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            l30 l30Var = this.e;
            if (l30Var.p2 != 0 && l30Var.i1.getAlpha() == 0.0f) {
                if (l30Var.p1.b() > 0) {
                }
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        l30 l30Var = this.e;
        l30Var.P0();
        l30Var.O0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int M;
        l30 l30Var = this.e;
        o20 o20Var = l30Var.t1;
        o20 o20Var2 = l30Var.X1;
        t20 t20Var = l30Var.n1;
        int size = View.MeasureSpec.getSize(i2);
        int size2 = View.MeasureSpec.getSize(i);
        if (size != this.c || size2 != this.d) {
            if (o20Var2.getTag() != null) {
                l30Var.L0(false, false);
            }
            this.d = size2;
            this.c = size;
        }
        this.b = true;
        o20Var.setVisibility((l30Var.l1 || l30Var.d) ? 4 : 0);
        l30Var.k1.setVisibility(o20Var.getVisibility());
        int paddingTop = size - getPaddingTop();
        ((FrameLayout.LayoutParams) t20Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + ul.m;
        ((FrameLayout.LayoutParams) l30Var.j1.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + ul.m;
        ((FrameLayout.LayoutParams) o20Var2.getLayoutParams()).topMargin = -getPaddingTop();
        int M2 = ul.M(yt7.I2 + ((l30Var.D0() || l30Var.o2) ? 0 : 52));
        if (l30Var.m2.size() > 1) {
            M2 += (ul.M(56.0f) * l30Var.m2.size()) + l30Var.r0;
        }
        if (l30Var.m1 || l30Var.d) {
            M = ul.M(8.0f);
        } else {
            if (M2 >= paddingTop) {
                M2 = (int) ((paddingTop / 5) * 3.5f);
            }
            M = ul.M(8.0f) + (paddingTop - M2);
            if (M > paddingTop - ul.M(((l30Var.D0() || l30Var.o2) ? 0 : 52) + yt7.z5)) {
                M = paddingTop - ul.M(((l30Var.D0() || l30Var.o2) ? 0 : 52) + yt7.z5);
            }
            if (M < 0) {
                M = 0;
            }
        }
        if (l30Var.k2) {
            M = 0;
        }
        if (t20Var.getPaddingTop() != M) {
            t20Var.setPadding(0, M, 0, (l30Var.m1 && l30Var.d) ? 0 : t20Var.getPaddingBottom());
        }
        this.b = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
        getMeasuredHeight();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.e.I && super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.b) {
            return;
        }
        super.requestLayout();
    }
}
