// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class zna extends uwa {
    public boolean a0;
    public final RectF b0;
    public boolean c0;
    public int d0;
    public int e0;
    public int f0;
    public int g0;
    public int h0;
    public int i0;
    public final sn j0;
    public final /* synthetic */ noa k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zna(noa noaVar, Context context) {
        super(context, null);
        this.k0 = noaVar;
        this.a0 = false;
        this.b0 = new RectF();
        this.L = new yna(this, this);
        nm.B(yle.u0(yle.b5, noaVar.K0));
        this.j0 = new sn(this, 0L, 350L, i63.h);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        float paddingTop = getPaddingTop();
        noa noaVar = this.k0;
        canvas.clipRect(0.0f, paddingTop + noaVar.n2, getMeasuredWidth(), getMeasuredHeight() + noaVar.n2 + nm.M(50.0f));
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        in0 in0Var = this.k0.O2;
        if (!(view instanceof u54) || in0Var == null) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        in0Var.setBounds(0, view.getTop(), getMeasuredWidth(), getMeasuredHeight());
        canvas.clipPath(in0Var.m());
        in0Var.draw(canvas);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // uwa, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ib ibVar = this.L;
        ibVar.b = this;
        ibVar.c();
    }

    @Override // uwa, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.L.d();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        canvas.save();
        noa noaVar = this.k0;
        Drawable drawable = noaVar.L1;
        FrameLayout frameLayout = noaVar.v1;
        canvas.translate(0.0f, noaVar.n2);
        int M = nm.M(6.0f) + (noaVar.j2 - noaVar.u0) + this.d0;
        int M2 = ((noaVar.j2 - noaVar.u0) - nm.M(13.0f)) + this.d0;
        noaVar.R1 = M2;
        int M3 = nm.M(60.0f) + getMeasuredHeight();
        int i = noaVar.u0;
        int i2 = M3 + i;
        if (noaVar.Y) {
            f = 0.0f;
        } else {
            int i3 = noaVar.A2.b;
            M += i3;
            f = this.j0.e(this.c0 && M2 + i < i3);
            M2 = nm.Y1(f, M2 + i3, -i);
        }
        drawable.setBounds(0, M2, getMeasuredWidth(), i2);
        drawable.draw(canvas);
        float f2 = noaVar.u0 + M2 + noaVar.n2;
        if (noaVar.q1 != f2) {
            noaVar.q1 = f2;
            noaVar.k1.invalidate();
        }
        if (frameLayout != null) {
            if (M2 > noaVar.A2.b || frameLayout.getChildCount() <= 0) {
                frameLayout.setTranslationY(Math.max(0, ((M2 + noaVar.u0) - frameLayout.getTop()) - frameLayout.getMeasuredHeight()));
            } else {
                frameLayout.setTranslationY(0.0f);
                o41 o41Var = o41.x;
                if (o41Var != null) {
                    t31 t31Var = o41Var.e;
                    if (t31Var != null) {
                        t31Var.setTop(true);
                    }
                    o41Var.b();
                }
            }
        }
        if (f < 1.0f) {
            int M4 = nm.M(36.0f);
            float measuredWidth = (getMeasuredWidth() - M4) / 2;
            float f3 = M;
            float measuredWidth2 = (getMeasuredWidth() + M4) / 2;
            float M5 = nm.M(4.0f) + M;
            RectF rectF = this.b0;
            rectF.set(measuredWidth, f3, measuredWidth2, M5);
            yle.q0.setColor(yle.u0(yle.rj, noaVar.K0));
            yle.q0.setAlpha((int) ((1.0f - f) * r2.getAlpha()));
            canvas.drawRoundRect(rectF, nm.M(2.0f), nm.M(2.0f), yle.q0);
        }
        int systemUiVisibility = getSystemUiVisibility();
        boolean z = nm.B(yle.u0(yle.b5, noaVar.K0)) > 0.721f && 0.0f > ((float) noaVar.A2.b) * 0.5f;
        if (z != ((systemUiVisibility & TLObject.FLAG_13) > 0)) {
            setSystemUiVisibility(z ? systemUiVisibility | TLObject.FLAG_13 : systemUiVisibility & (-8193));
        }
        canvas.restore();
        this.e0 = this.d0;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z = this.c0;
        noa noaVar = this.k0;
        if (z) {
            if (motionEvent.getAction() == 0 && noaVar.j2 != 0 && motionEvent.getY() < noaVar.j2 - nm.M(30.0f)) {
                noaVar.dismiss();
                return true;
            }
        } else if (motionEvent.getAction() == 0 && motionEvent.getY() < this.d0 - nm.M(30.0f)) {
            noaVar.dismiss();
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
    @Override // uwa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
        noa noaVar = this.k0;
        sna snaVar = noaVar.m1;
        int max = (noaVar.d || J > nm.M(20.0f) || nm.E) ? 0 : Math.max(noaVar.A2.d, snaVar.getEmojiPadding());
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
                int i13 = i12 & ex7.w1;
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
                        if (snaVar != null && snaVar.n(childAt)) {
                            if (nm.S1()) {
                                measuredHeight = getMeasuredHeight() + J;
                                measuredHeight2 = childAt.getMeasuredHeight();
                            } else {
                                measuredHeight = getMeasuredHeight();
                                measuredHeight2 = childAt.getMeasuredHeight();
                            }
                            i10 = measuredHeight - measuredHeight2;
                        }
                        if (childAt == noaVar.r1) {
                            i10 += noaVar.A2.d;
                        }
                        childAt.layout(i7, i10, measuredWidth + i7, measuredHeight3 + i10);
                    } else {
                        i8 = ((((i4 - max) - (this.d0 + i2)) - measuredHeight3) / 2) + layoutParams.topMargin;
                        i9 = layoutParams.bottomMargin;
                    }
                    i10 = i8 - i9;
                    if (snaVar != null) {
                        if (nm.S1()) {
                        }
                        i10 = measuredHeight - measuredHeight2;
                    }
                    if (childAt == noaVar.r1) {
                    }
                    childAt.layout(i7, i10, measuredWidth + i7, measuredHeight3 + i10);
                } else {
                    i5 = (((i3 - i) - measuredWidth) - layoutParams.rightMargin) - getPaddingRight();
                    i6 = noaVar.v0;
                }
                i7 = i5 - i6;
                if (i13 == 16) {
                }
                i10 = i8 - i9;
                if (snaVar != null) {
                }
                if (childAt == noaVar.r1) {
                }
                childAt.layout(i7, i10, measuredWidth + i7, measuredHeight3 + i10);
            }
        }
        K();
        noaVar.P0();
        noaVar.Q0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        zna znaVar = this;
        noa noaVar = znaVar.k0;
        ona onaVar = noaVar.A1;
        FrameLayout frameLayout = noaVar.W1;
        ona onaVar2 = noaVar.z1;
        ch9 ch9Var = noaVar.y1;
        int size = znaVar.getLayoutParams().height > 0 ? znaVar.getLayoutParams().height : View.MeasureSpec.getSize(i2);
        int i4 = 0;
        noaVar.B1.G = znaVar.getLayoutParams().height <= 0;
        noaVar.D1.G = znaVar.getLayoutParams().height <= 0;
        if (!noaVar.Y) {
            znaVar.a0 = true;
            int i5 = noaVar.v0;
            znaVar.setPadding(i5, noaVar.A2.b, i5, 0);
            znaVar.a0 = false;
        }
        int paddingTop = size - znaVar.getPaddingTop();
        int x = y69.x(103.0f, Math.max(2, (int) Math.ceil(Math.max(noaVar.G1.b(), noaVar.E1.b() - 1) / 4.0f)), nm.M(48.0f) + nm.M(103.0f)) + noaVar.u0;
        if (ch9Var.getVisibility() != 8) {
            int x2 = y69.x(103.0f, Math.max(2, (int) Math.ceil((noaVar.F1.b() - 1) / 4.0f)), nm.M(48.0f) + nm.M(103.0f)) + noaVar.u0;
            if (x2 > x) {
                x = nm.Y1(ch9Var.getAlpha(), x, x2);
            }
        }
        int i6 = x < paddingTop ? 0 : paddingTop - ((paddingTop / 5) * 3);
        int M = nm.M((frameLayout != null ? 48 : 0) + 100) + noaVar.A2.d;
        if (onaVar2.getPaddingTop() != i6 || onaVar2.getPaddingBottom() != M) {
            znaVar.a0 = true;
            onaVar2.setPadding(0, i6, 0, M);
            ch9Var.setPadding(0, i6, 0, M);
            znaVar.a0 = false;
        }
        if (noaVar.d && znaVar.getLayoutParams().height <= 0 && onaVar.getPaddingTop() != i6) {
            znaVar.a0 = true;
            onaVar.setPadding(0, 0, 0, nm.M((frameLayout == null ? 0 : 48) + 60) + noaVar.A2.d);
            znaVar.a0 = false;
        }
        boolean z = x >= size;
        znaVar.c0 = z;
        znaVar.d0 = z ? 0 : size - x;
        znaVar.a0 = true;
        noaVar.z0(false);
        znaVar.a0 = false;
        znaVar.setMeasuredDimension(View.MeasureSpec.getSize(i), size);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
        int size2 = View.MeasureSpec.getSize(i);
        int size3 = View.MeasureSpec.getSize(makeMeasureSpec);
        int i7 = noaVar.v0;
        FrameLayout frameLayout2 = noaVar.s1;
        sna snaVar = noaVar.m1;
        int i8 = size2 - (i7 << 1);
        int J = znaVar.J();
        noaVar.H2 = J;
        if (!snaVar.Q && J <= nm.M(20.0f) && !snaVar.e && !snaVar.R) {
            znaVar.a0 = true;
            snaVar.k();
            znaVar.a0 = false;
        }
        znaVar.a0 = true;
        if (noaVar.H2 <= nm.M(20.0f)) {
            if (!nm.E) {
                size3 -= noaVar.d ? 0 : snaVar.getEmojiPadding();
                makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30);
            }
            int i9 = snaVar.e ? 8 : 0;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(i9);
            }
            i3 = 8;
        } else {
            if (!snaVar.o()) {
                snaVar.k();
            }
            i3 = 8;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(8);
            }
        }
        int i10 = makeMeasureSpec;
        int i11 = size3;
        znaVar.a0 = false;
        int childCount = znaVar.getChildCount();
        while (i4 < childCount) {
            View childAt = znaVar.getChildAt(i4);
            if (childAt != null && childAt.getVisibility() != i3) {
                if (!snaVar.n(childAt)) {
                    znaVar.measureChildWithMargins(childAt, i, 0, i10, 0);
                } else if (!nm.E && !nm.S1()) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                } else if (nm.S1()) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(nm.M(200.0f), znaVar.getPaddingTop() + (i11 - noaVar.A2.b)), TLObject.FLAG_30));
                } else {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(znaVar.getPaddingTop() + (i11 - noaVar.A2.b), TLObject.FLAG_30));
                }
            }
            i4++;
            znaVar = this;
        }
        noaVar.P0();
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
