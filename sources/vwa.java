// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class vwa extends i6b {
    public boolean a0;
    public final RectF b0;
    public boolean c0;
    public int d0;
    public int e0;
    public int f0;
    public int g0;
    public int h0;
    public int i0;
    public final io j0;
    public final /* synthetic */ jxa k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vwa(jxa jxaVar, Context context) {
        super(context, null);
        this.k0 = jxaVar;
        this.a0 = false;
        this.b0 = new RectF();
        this.L = new uwa(this, this);
        cn.B(l8c.u0(l8c.b5, jxaVar.K0));
        this.j0 = new io(this, 0L, 350L, m93.h);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        float paddingTop = getPaddingTop();
        jxa jxaVar = this.k0;
        canvas.clipRect(0.0f, paddingTop + jxaVar.n2, getMeasuredWidth(), getMeasuredHeight() + jxaVar.n2 + cn.M(50.0f));
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        io0 io0Var = this.k0.O2;
        if (!(view instanceof p94) || io0Var == null) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        io0Var.setBounds(0, view.getTop(), getMeasuredWidth(), getMeasuredHeight());
        canvas.clipPath(io0Var.m());
        io0Var.draw(canvas);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // i6b, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        kb kbVar = this.L;
        kbVar.b = this;
        kbVar.c();
    }

    @Override // i6b, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.L.d();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        canvas.save();
        jxa jxaVar = this.k0;
        Drawable drawable = jxaVar.L1;
        FrameLayout frameLayout = jxaVar.v1;
        canvas.translate(0.0f, jxaVar.n2);
        int M = cn.M(6.0f) + (jxaVar.j2 - jxaVar.u0) + this.d0;
        int M2 = ((jxaVar.j2 - jxaVar.u0) - cn.M(13.0f)) + this.d0;
        jxaVar.R1 = M2;
        int M3 = cn.M(60.0f) + getMeasuredHeight();
        int i = jxaVar.u0;
        int i2 = M3 + i;
        if (jxaVar.Y) {
            f = 0.0f;
        } else {
            int i3 = jxaVar.A2.b;
            M += i3;
            f = this.j0.e(this.c0 && M2 + i < i3);
            M2 = cn.Y1(f, M2 + i3, -i);
        }
        drawable.setBounds(0, M2, getMeasuredWidth(), i2);
        drawable.draw(canvas);
        float f2 = jxaVar.u0 + M2 + jxaVar.n2;
        if (jxaVar.q1 != f2) {
            jxaVar.q1 = f2;
            jxaVar.k1.invalidate();
        }
        if (frameLayout != null) {
            if (M2 > jxaVar.A2.b || frameLayout.getChildCount() <= 0) {
                frameLayout.setTranslationY(Math.max(0, ((M2 + jxaVar.u0) - frameLayout.getTop()) - frameLayout.getMeasuredHeight()));
            } else {
                frameLayout.setTranslationY(0.0f);
                w51 w51Var = w51.x;
                if (w51Var != null) {
                    a51 a51Var = w51Var.e;
                    if (a51Var != null) {
                        a51Var.setTop(true);
                    }
                    w51Var.b();
                }
            }
        }
        if (f < 1.0f) {
            int M4 = cn.M(36.0f);
            float measuredWidth = (getMeasuredWidth() - M4) / 2;
            float f3 = M;
            float measuredWidth2 = (getMeasuredWidth() + M4) / 2;
            float M5 = cn.M(4.0f) + M;
            RectF rectF = this.b0;
            rectF.set(measuredWidth, f3, measuredWidth2, M5);
            l8c.q0.setColor(l8c.u0(l8c.rj, jxaVar.K0));
            l8c.q0.setAlpha((int) ((1.0f - f) * r2.getAlpha()));
            canvas.drawRoundRect(rectF, cn.M(2.0f), cn.M(2.0f), l8c.q0);
        }
        int systemUiVisibility = getSystemUiVisibility();
        boolean z = cn.B(l8c.u0(l8c.b5, jxaVar.K0)) > 0.721f && 0.0f > ((float) jxaVar.A2.b) * 0.5f;
        if (z != ((systemUiVisibility & TLObject.FLAG_13) > 0)) {
            setSystemUiVisibility(z ? systemUiVisibility | TLObject.FLAG_13 : systemUiVisibility & (-8193));
        }
        canvas.restore();
        this.e0 = this.d0;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z = this.c0;
        jxa jxaVar = this.k0;
        if (z) {
            if (motionEvent.getAction() == 0 && jxaVar.j2 != 0 && motionEvent.getY() < jxaVar.j2 - cn.M(30.0f)) {
                jxaVar.dismiss();
                return true;
            }
        } else if (motionEvent.getAction() == 0 && motionEvent.getY() < this.d0 - cn.M(30.0f)) {
            jxaVar.dismiss();
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a1  */
    @Override // i6b, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int measuredHeight;
        int measuredHeight2;
        int childCount = getChildCount();
        int J = J();
        jxa jxaVar = this.k0;
        owa owaVar = jxaVar.m1;
        int max = (jxaVar.d || J > cn.M(20.0f) || cn.E) ? 0 : Math.max(jxaVar.A2.d, owaVar.getEmojiPadding());
        setBottomClip(max);
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight3 = childAt.getMeasuredHeight();
                int i12 = layoutParams.gravity;
                if (i12 == -1) {
                    i12 = 51;
                }
                int i13 = i12 & j38.w1;
                int i14 = i12 & 7;
                if (i14 == 1) {
                    i5 = (((i3 - i) - measuredWidth) / 2) + layoutParams.leftMargin;
                    i6 = layoutParams.rightMargin;
                } else if (i14 != 5) {
                    i7 = getPaddingLeft() + layoutParams.leftMargin;
                    if (i13 == 16) {
                        if (i13 == 48) {
                            i10 = this.d0 + getPaddingTop() + layoutParams.topMargin;
                        } else if (i13 != 80) {
                            i10 = layoutParams.topMargin;
                        } else {
                            i8 = ((i4 - max) - i2) - measuredHeight3;
                            i9 = layoutParams.bottomMargin;
                        }
                        if (owaVar != null && owaVar.n(childAt)) {
                            if (cn.S1()) {
                                measuredHeight = getMeasuredHeight() + J;
                                measuredHeight2 = childAt.getMeasuredHeight();
                            } else {
                                measuredHeight = getMeasuredHeight();
                                measuredHeight2 = childAt.getMeasuredHeight();
                            }
                            i10 = measuredHeight - measuredHeight2;
                        }
                        if (childAt == jxaVar.r1) {
                            i10 += jxaVar.A2.d;
                        }
                        childAt.layout(i7, i10, measuredWidth + i7, measuredHeight3 + i10);
                    } else {
                        i8 = ((((i4 - max) - (this.d0 + i2)) - measuredHeight3) / 2) + layoutParams.topMargin;
                        i9 = layoutParams.bottomMargin;
                    }
                    i10 = i8 - i9;
                    if (owaVar != null) {
                        if (cn.S1()) {
                        }
                        i10 = measuredHeight - measuredHeight2;
                    }
                    if (childAt == jxaVar.r1) {
                    }
                    childAt.layout(i7, i10, measuredWidth + i7, measuredHeight3 + i10);
                } else {
                    i5 = (((i3 - i) - measuredWidth) - layoutParams.rightMargin) - getPaddingRight();
                    i6 = jxaVar.v0;
                }
                i7 = i5 - i6;
                if (i13 == 16) {
                }
                i10 = i8 - i9;
                if (owaVar != null) {
                }
                if (childAt == jxaVar.r1) {
                }
                childAt.layout(i7, i10, measuredWidth + i7, measuredHeight3 + i10);
            }
        }
        K();
        jxaVar.P0();
        jxaVar.Q0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        vwa vwaVar = this;
        jxa jxaVar = vwaVar.k0;
        kwa kwaVar = jxaVar.A1;
        FrameLayout frameLayout = jxaVar.W1;
        kwa kwaVar2 = jxaVar.z1;
        uo9 uo9Var = jxaVar.y1;
        int size = vwaVar.getLayoutParams().height > 0 ? vwaVar.getLayoutParams().height : View.MeasureSpec.getSize(i2);
        int i4 = 0;
        jxaVar.B1.G = vwaVar.getLayoutParams().height <= 0;
        jxaVar.D1.G = vwaVar.getLayoutParams().height <= 0;
        if (!jxaVar.Y) {
            vwaVar.a0 = true;
            int i5 = jxaVar.v0;
            vwaVar.setPadding(i5, jxaVar.A2.b, i5, 0);
            vwaVar.a0 = false;
        }
        int paddingTop = size - vwaVar.getPaddingTop();
        int y = dg9.y(103.0f, Math.max(2, (int) Math.ceil(Math.max(jxaVar.G1.b(), jxaVar.E1.b() - 1) / 4.0f)), cn.M(48.0f) + cn.M(103.0f)) + jxaVar.u0;
        if (uo9Var.getVisibility() != 8) {
            int y2 = dg9.y(103.0f, Math.max(2, (int) Math.ceil((jxaVar.F1.b() - 1) / 4.0f)), cn.M(48.0f) + cn.M(103.0f)) + jxaVar.u0;
            if (y2 > y) {
                y = cn.Y1(uo9Var.getAlpha(), y, y2);
            }
        }
        int i6 = y < paddingTop ? 0 : paddingTop - ((paddingTop / 5) * 3);
        int M = cn.M((frameLayout != null ? 48 : 0) + 100) + jxaVar.A2.d;
        if (kwaVar2.getPaddingTop() != i6 || kwaVar2.getPaddingBottom() != M) {
            vwaVar.a0 = true;
            kwaVar2.setPadding(0, i6, 0, M);
            uo9Var.setPadding(0, i6, 0, M);
            vwaVar.a0 = false;
        }
        if (jxaVar.d && vwaVar.getLayoutParams().height <= 0 && kwaVar.getPaddingTop() != i6) {
            vwaVar.a0 = true;
            kwaVar.setPadding(0, 0, 0, cn.M((frameLayout == null ? 0 : 48) + 60) + jxaVar.A2.d);
            vwaVar.a0 = false;
        }
        boolean z = y >= size;
        vwaVar.c0 = z;
        vwaVar.d0 = z ? 0 : size - y;
        vwaVar.a0 = true;
        jxaVar.z0(false);
        vwaVar.a0 = false;
        vwaVar.setMeasuredDimension(View.MeasureSpec.getSize(i), size);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
        int size2 = View.MeasureSpec.getSize(i);
        int size3 = View.MeasureSpec.getSize(makeMeasureSpec);
        int i7 = jxaVar.v0;
        FrameLayout frameLayout2 = jxaVar.s1;
        owa owaVar = jxaVar.m1;
        int i8 = size2 - (i7 << 1);
        int J = vwaVar.J();
        jxaVar.H2 = J;
        if (!owaVar.Q && J <= cn.M(20.0f) && !owaVar.e && !owaVar.R) {
            vwaVar.a0 = true;
            owaVar.k();
            vwaVar.a0 = false;
        }
        vwaVar.a0 = true;
        if (jxaVar.H2 <= cn.M(20.0f)) {
            if (!cn.E) {
                size3 -= jxaVar.d ? 0 : owaVar.getEmojiPadding();
                makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30);
            }
            int i9 = owaVar.e ? 8 : 0;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(i9);
            }
            i3 = 8;
        } else {
            if (!owaVar.o()) {
                owaVar.k();
            }
            i3 = 8;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(8);
            }
        }
        int i10 = makeMeasureSpec;
        int i11 = size3;
        vwaVar.a0 = false;
        int childCount = vwaVar.getChildCount();
        while (i4 < childCount) {
            View childAt = vwaVar.getChildAt(i4);
            if (childAt != null && childAt.getVisibility() != i3) {
                if (!owaVar.n(childAt)) {
                    vwaVar.measureChildWithMargins(childAt, i, 0, i10, 0);
                } else if (!cn.E && !cn.S1()) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                } else if (cn.S1()) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(cn.M(200.0f), vwaVar.getPaddingTop() + (i11 - jxaVar.A2.b)), TLObject.FLAG_30));
                } else {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(vwaVar.getPaddingTop() + (i11 - jxaVar.A2.b), TLObject.FLAG_30));
                }
            }
            i4++;
            vwaVar = this;
        }
        jxaVar.P0();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.k0.L && super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.a0) {
            return;
        }
        super.requestLayout();
    }
}
