// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class vva extends j5b {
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
    public final /* synthetic */ jwa k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vva(jwa jwaVar, Context context) {
        super(context, null);
        this.k0 = jwaVar;
        this.a0 = false;
        this.b0 = new RectF();
        this.L = new uva(this, this);
        cn.B(d7c.u0(d7c.b5, jwaVar.K0));
        this.j0 = new io(this, 0L, 350L, k93.h);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        float paddingTop = getPaddingTop();
        jwa jwaVar = this.k0;
        canvas.clipRect(0.0f, paddingTop + jwaVar.n2, getMeasuredWidth(), getMeasuredHeight() + jwaVar.n2 + cn.M(50.0f));
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        ho0 ho0Var = this.k0.O2;
        if (!(view instanceof n94) || ho0Var == null) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        ho0Var.setBounds(0, view.getTop(), getMeasuredWidth(), getMeasuredHeight());
        canvas.clipPath(ho0Var.m());
        ho0Var.draw(canvas);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // j5b, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        kb kbVar = this.L;
        kbVar.b = this;
        kbVar.c();
    }

    @Override // j5b, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.L.d();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        canvas.save();
        jwa jwaVar = this.k0;
        Drawable drawable = jwaVar.L1;
        FrameLayout frameLayout = jwaVar.v1;
        canvas.translate(0.0f, jwaVar.n2);
        int M = cn.M(6.0f) + (jwaVar.j2 - jwaVar.u0) + this.d0;
        int M2 = ((jwaVar.j2 - jwaVar.u0) - cn.M(13.0f)) + this.d0;
        jwaVar.R1 = M2;
        int M3 = cn.M(60.0f) + getMeasuredHeight();
        int i = jwaVar.u0;
        int i2 = M3 + i;
        if (jwaVar.Y) {
            f = 0.0f;
        } else {
            int i3 = jwaVar.A2.b;
            M += i3;
            f = this.j0.e(this.c0 && M2 + i < i3);
            M2 = cn.Y1(f, M2 + i3, -i);
        }
        drawable.setBounds(0, M2, getMeasuredWidth(), i2);
        drawable.draw(canvas);
        float f2 = jwaVar.u0 + M2 + jwaVar.n2;
        if (jwaVar.q1 != f2) {
            jwaVar.q1 = f2;
            jwaVar.k1.invalidate();
        }
        if (frameLayout != null) {
            if (M2 > jwaVar.A2.b || frameLayout.getChildCount() <= 0) {
                frameLayout.setTranslationY(Math.max(0, ((M2 + jwaVar.u0) - frameLayout.getTop()) - frameLayout.getMeasuredHeight()));
            } else {
                frameLayout.setTranslationY(0.0f);
                u51 u51Var = u51.x;
                if (u51Var != null) {
                    y41 y41Var = u51Var.e;
                    if (y41Var != null) {
                        y41Var.setTop(true);
                    }
                    u51Var.b();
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
            d7c.q0.setColor(d7c.u0(d7c.rj, jwaVar.K0));
            d7c.q0.setAlpha((int) ((1.0f - f) * r2.getAlpha()));
            canvas.drawRoundRect(rectF, cn.M(2.0f), cn.M(2.0f), d7c.q0);
        }
        int systemUiVisibility = getSystemUiVisibility();
        boolean z = cn.B(d7c.u0(d7c.b5, jwaVar.K0)) > 0.721f && 0.0f > ((float) jwaVar.A2.b) * 0.5f;
        if (z != ((systemUiVisibility & TLObject.FLAG_13) > 0)) {
            setSystemUiVisibility(z ? systemUiVisibility | TLObject.FLAG_13 : systemUiVisibility & (-8193));
        }
        canvas.restore();
        this.e0 = this.d0;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z = this.c0;
        jwa jwaVar = this.k0;
        if (z) {
            if (motionEvent.getAction() == 0 && jwaVar.j2 != 0 && motionEvent.getY() < jwaVar.j2 - cn.M(30.0f)) {
                jwaVar.dismiss();
                return true;
            }
        } else if (motionEvent.getAction() == 0 && motionEvent.getY() < this.d0 - cn.M(30.0f)) {
            jwaVar.dismiss();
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
    @Override // j5b, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
        jwa jwaVar = this.k0;
        ova ovaVar = jwaVar.m1;
        int max = (jwaVar.d || J > cn.M(20.0f) || cn.E) ? 0 : Math.max(jwaVar.A2.d, ovaVar.getEmojiPadding());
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
                int i13 = i12 & v28.w1;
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
                        if (ovaVar != null && ovaVar.n(childAt)) {
                            if (cn.S1()) {
                                measuredHeight = getMeasuredHeight() + J;
                                measuredHeight2 = childAt.getMeasuredHeight();
                            } else {
                                measuredHeight = getMeasuredHeight();
                                measuredHeight2 = childAt.getMeasuredHeight();
                            }
                            i10 = measuredHeight - measuredHeight2;
                        }
                        if (childAt == jwaVar.r1) {
                            i10 += jwaVar.A2.d;
                        }
                        childAt.layout(i7, i10, measuredWidth + i7, measuredHeight3 + i10);
                    } else {
                        i8 = ((((i4 - max) - (this.d0 + i2)) - measuredHeight3) / 2) + layoutParams.topMargin;
                        i9 = layoutParams.bottomMargin;
                    }
                    i10 = i8 - i9;
                    if (ovaVar != null) {
                        if (cn.S1()) {
                        }
                        i10 = measuredHeight - measuredHeight2;
                    }
                    if (childAt == jwaVar.r1) {
                    }
                    childAt.layout(i7, i10, measuredWidth + i7, measuredHeight3 + i10);
                } else {
                    i5 = (((i3 - i) - measuredWidth) - layoutParams.rightMargin) - getPaddingRight();
                    i6 = jwaVar.v0;
                }
                i7 = i5 - i6;
                if (i13 == 16) {
                }
                i10 = i8 - i9;
                if (ovaVar != null) {
                }
                if (childAt == jwaVar.r1) {
                }
                childAt.layout(i7, i10, measuredWidth + i7, measuredHeight3 + i10);
            }
        }
        K();
        jwaVar.P0();
        jwaVar.Q0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        vva vvaVar = this;
        jwa jwaVar = vvaVar.k0;
        kva kvaVar = jwaVar.A1;
        FrameLayout frameLayout = jwaVar.W1;
        kva kvaVar2 = jwaVar.z1;
        un9 un9Var = jwaVar.y1;
        int size = vvaVar.getLayoutParams().height > 0 ? vvaVar.getLayoutParams().height : View.MeasureSpec.getSize(i2);
        int i4 = 0;
        jwaVar.B1.G = vvaVar.getLayoutParams().height <= 0;
        jwaVar.D1.G = vvaVar.getLayoutParams().height <= 0;
        if (!jwaVar.Y) {
            vvaVar.a0 = true;
            int i5 = jwaVar.v0;
            vvaVar.setPadding(i5, jwaVar.A2.b, i5, 0);
            vvaVar.a0 = false;
        }
        int paddingTop = size - vvaVar.getPaddingTop();
        int x = hd9.x(103.0f, Math.max(2, (int) Math.ceil(Math.max(jwaVar.G1.b(), jwaVar.E1.b() - 1) / 4.0f)), cn.M(48.0f) + cn.M(103.0f)) + jwaVar.u0;
        if (un9Var.getVisibility() != 8) {
            int x2 = hd9.x(103.0f, Math.max(2, (int) Math.ceil((jwaVar.F1.b() - 1) / 4.0f)), cn.M(48.0f) + cn.M(103.0f)) + jwaVar.u0;
            if (x2 > x) {
                x = cn.Y1(un9Var.getAlpha(), x, x2);
            }
        }
        int i6 = x < paddingTop ? 0 : paddingTop - ((paddingTop / 5) * 3);
        int M = cn.M((frameLayout != null ? 48 : 0) + 100) + jwaVar.A2.d;
        if (kvaVar2.getPaddingTop() != i6 || kvaVar2.getPaddingBottom() != M) {
            vvaVar.a0 = true;
            kvaVar2.setPadding(0, i6, 0, M);
            un9Var.setPadding(0, i6, 0, M);
            vvaVar.a0 = false;
        }
        if (jwaVar.d && vvaVar.getLayoutParams().height <= 0 && kvaVar.getPaddingTop() != i6) {
            vvaVar.a0 = true;
            kvaVar.setPadding(0, 0, 0, cn.M((frameLayout == null ? 0 : 48) + 60) + jwaVar.A2.d);
            vvaVar.a0 = false;
        }
        boolean z = x >= size;
        vvaVar.c0 = z;
        vvaVar.d0 = z ? 0 : size - x;
        vvaVar.a0 = true;
        jwaVar.z0(false);
        vvaVar.a0 = false;
        vvaVar.setMeasuredDimension(View.MeasureSpec.getSize(i), size);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
        int size2 = View.MeasureSpec.getSize(i);
        int size3 = View.MeasureSpec.getSize(makeMeasureSpec);
        int i7 = jwaVar.v0;
        FrameLayout frameLayout2 = jwaVar.s1;
        ova ovaVar = jwaVar.m1;
        int i8 = size2 - (i7 << 1);
        int J = vvaVar.J();
        jwaVar.H2 = J;
        if (!ovaVar.Q && J <= cn.M(20.0f) && !ovaVar.e && !ovaVar.R) {
            vvaVar.a0 = true;
            ovaVar.k();
            vvaVar.a0 = false;
        }
        vvaVar.a0 = true;
        if (jwaVar.H2 <= cn.M(20.0f)) {
            if (!cn.E) {
                size3 -= jwaVar.d ? 0 : ovaVar.getEmojiPadding();
                makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30);
            }
            int i9 = ovaVar.e ? 8 : 0;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(i9);
            }
            i3 = 8;
        } else {
            if (!ovaVar.o()) {
                ovaVar.k();
            }
            i3 = 8;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(8);
            }
        }
        int i10 = makeMeasureSpec;
        int i11 = size3;
        vvaVar.a0 = false;
        int childCount = vvaVar.getChildCount();
        while (i4 < childCount) {
            View childAt = vvaVar.getChildAt(i4);
            if (childAt != null && childAt.getVisibility() != i3) {
                if (!ovaVar.n(childAt)) {
                    vvaVar.measureChildWithMargins(childAt, i, 0, i10, 0);
                } else if (!cn.E && !cn.S1()) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                } else if (cn.S1()) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(cn.M(200.0f), vvaVar.getPaddingTop() + (i11 - jwaVar.A2.b)), TLObject.FLAG_30));
                } else {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(vvaVar.getPaddingTop() + (i11 - jwaVar.A2.b), TLObject.FLAG_30));
                }
            }
            i4++;
            vvaVar = this;
        }
        jwaVar.P0();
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
