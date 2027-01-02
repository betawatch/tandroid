// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class yca extends gla {
    public boolean a0;
    public final RectF b0;
    public boolean c0;
    public int d0;
    public int e0;
    public int f0;
    public int g0;
    public int h0;
    public int i0;
    public final un j0;
    public final /* synthetic */ lda k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yca(lda ldaVar, Context context) {
        super(context, null);
        this.k0 = ldaVar;
        this.a0 = false;
        this.b0 = new RectF();
        this.L = new xca(this, this);
        pm.B(eve.u0(eve.b5, ldaVar.K0));
        this.j0 = new un(this, 0L, 350L, q33.h);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        float paddingTop = getPaddingTop();
        lda ldaVar = this.k0;
        canvas.clipRect(0.0f, paddingTop + ldaVar.n2, getMeasuredWidth(), getMeasuredHeight() + ldaVar.n2 + pm.M(50.0f));
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        zm0 zm0Var = this.k0.O2;
        if (!(view instanceof d24) || zm0Var == null) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        zm0Var.setBounds(0, view.getTop(), getMeasuredWidth(), getMeasuredHeight());
        canvas.clipPath(zm0Var.m());
        zm0Var.draw(canvas);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // gla, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        kb kbVar = this.L;
        kbVar.b = this;
        kbVar.c();
    }

    @Override // gla, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.L.d();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        canvas.save();
        lda ldaVar = this.k0;
        Drawable drawable = ldaVar.L1;
        FrameLayout frameLayout = ldaVar.v1;
        canvas.translate(0.0f, ldaVar.n2);
        int M = pm.M(6.0f) + (ldaVar.j2 - ldaVar.u0) + this.d0;
        int M2 = ((ldaVar.j2 - ldaVar.u0) - pm.M(13.0f)) + this.d0;
        ldaVar.R1 = M2;
        int M3 = pm.M(60.0f) + getMeasuredHeight();
        int i = ldaVar.u0;
        int i2 = M3 + i;
        if (ldaVar.Y) {
            f = 0.0f;
        } else {
            int i3 = ldaVar.A2.b;
            M += i3;
            f = this.j0.e(this.c0 && M2 + i < i3);
            M2 = pm.Y1(f, M2 + i3, -i);
        }
        drawable.setBounds(0, M2, getMeasuredWidth(), i2);
        drawable.draw(canvas);
        float f2 = ldaVar.u0 + M2 + ldaVar.n2;
        if (ldaVar.q1 != f2) {
            ldaVar.q1 = f2;
            ldaVar.k1.invalidate();
        }
        if (frameLayout != null) {
            if (M2 > ldaVar.A2.b || frameLayout.getChildCount() <= 0) {
                frameLayout.setTranslationY(Math.max(0, ((M2 + ldaVar.u0) - frameLayout.getTop()) - frameLayout.getMeasuredHeight()));
            } else {
                frameLayout.setTranslationY(0.0f);
                w31 w31Var = w31.x;
                if (w31Var != null) {
                    c31 c31Var = w31Var.e;
                    if (c31Var != null) {
                        c31Var.setTop(true);
                    }
                    w31Var.b();
                }
            }
        }
        if (f < 1.0f) {
            int M4 = pm.M(36.0f);
            float measuredWidth = (getMeasuredWidth() - M4) / 2;
            float f3 = M;
            float measuredWidth2 = (getMeasuredWidth() + M4) / 2;
            float M5 = pm.M(4.0f) + M;
            RectF rectF = this.b0;
            rectF.set(measuredWidth, f3, measuredWidth2, M5);
            eve.q0.setColor(eve.u0(eve.rj, ldaVar.K0));
            eve.q0.setAlpha((int) ((1.0f - f) * r2.getAlpha()));
            canvas.drawRoundRect(rectF, pm.M(2.0f), pm.M(2.0f), eve.q0);
        }
        int systemUiVisibility = getSystemUiVisibility();
        boolean z = pm.B(eve.u0(eve.b5, ldaVar.K0)) > 0.721f && 0.0f > ((float) ldaVar.A2.b) * 0.5f;
        if (z != ((systemUiVisibility & TLObject.FLAG_13) > 0)) {
            setSystemUiVisibility(z ? systemUiVisibility | TLObject.FLAG_13 : systemUiVisibility & (-8193));
        }
        canvas.restore();
        this.e0 = this.d0;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z = this.c0;
        lda ldaVar = this.k0;
        if (z) {
            if (motionEvent.getAction() == 0 && ldaVar.j2 != 0 && motionEvent.getY() < ldaVar.j2 - pm.M(30.0f)) {
                ldaVar.dismiss();
                return true;
            }
        } else if (motionEvent.getAction() == 0 && motionEvent.getY() < this.d0 - pm.M(30.0f)) {
            ldaVar.dismiss();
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
    @Override // gla, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
        lda ldaVar = this.k0;
        f02 f02Var = ldaVar.m1;
        int max = (ldaVar.d || J > pm.M(20.0f) || pm.E) ? 0 : Math.max(ldaVar.A2.d, f02Var.getEmojiPadding());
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
                int i13 = i12 & jq7.w1;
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
                        if (f02Var != null && f02Var.n(childAt)) {
                            if (pm.S1()) {
                                measuredHeight = getMeasuredHeight() + J;
                                measuredHeight2 = childAt.getMeasuredHeight();
                            } else {
                                measuredHeight = getMeasuredHeight();
                                measuredHeight2 = childAt.getMeasuredHeight();
                            }
                            i10 = measuredHeight - measuredHeight2;
                        }
                        if (childAt == ldaVar.r1) {
                            i10 += ldaVar.A2.d;
                        }
                        childAt.layout(i7, i10, measuredWidth + i7, measuredHeight3 + i10);
                    } else {
                        i8 = ((((i4 - max) - (this.d0 + i2)) - measuredHeight3) / 2) + layoutParams.topMargin;
                        i9 = layoutParams.bottomMargin;
                    }
                    i10 = i8 - i9;
                    if (f02Var != null) {
                        if (pm.S1()) {
                        }
                        i10 = measuredHeight - measuredHeight2;
                    }
                    if (childAt == ldaVar.r1) {
                    }
                    childAt.layout(i7, i10, measuredWidth + i7, measuredHeight3 + i10);
                } else {
                    i5 = (((i3 - i) - measuredWidth) - layoutParams.rightMargin) - getPaddingRight();
                    i6 = ldaVar.v0;
                }
                i7 = i5 - i6;
                if (i13 == 16) {
                }
                i10 = i8 - i9;
                if (f02Var != null) {
                }
                if (childAt == ldaVar.r1) {
                }
                childAt.layout(i7, i10, measuredWidth + i7, measuredHeight3 + i10);
            }
        }
        K();
        ldaVar.P0();
        ldaVar.Q0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        yca ycaVar = this;
        lda ldaVar = ycaVar.k0;
        pca pcaVar = ldaVar.A1;
        FrameLayout frameLayout = ldaVar.W1;
        pca pcaVar2 = ldaVar.z1;
        a89 a89Var = ldaVar.y1;
        int size = ycaVar.getLayoutParams().height > 0 ? ycaVar.getLayoutParams().height : View.MeasureSpec.getSize(i2);
        int i4 = 0;
        ldaVar.B1.G = ycaVar.getLayoutParams().height <= 0;
        ldaVar.D1.G = ycaVar.getLayoutParams().height <= 0;
        if (!ldaVar.Y) {
            ycaVar.a0 = true;
            int i5 = ldaVar.v0;
            ycaVar.setPadding(i5, ldaVar.A2.b, i5, 0);
            ycaVar.a0 = false;
        }
        int paddingTop = size - ycaVar.getPaddingTop();
        int w = s98.w(103.0f, Math.max(2, (int) Math.ceil(Math.max(ldaVar.G1.b(), ldaVar.E1.b() - 1) / 4.0f)), pm.M(48.0f) + pm.M(103.0f)) + ldaVar.u0;
        if (a89Var.getVisibility() != 8) {
            int w2 = s98.w(103.0f, Math.max(2, (int) Math.ceil((ldaVar.F1.b() - 1) / 4.0f)), pm.M(48.0f) + pm.M(103.0f)) + ldaVar.u0;
            if (w2 > w) {
                w = pm.Y1(a89Var.getAlpha(), w, w2);
            }
        }
        int i6 = w < paddingTop ? 0 : paddingTop - ((paddingTop / 5) * 3);
        int M = pm.M((frameLayout != null ? 48 : 0) + 100) + ldaVar.A2.d;
        if (pcaVar2.getPaddingTop() != i6 || pcaVar2.getPaddingBottom() != M) {
            ycaVar.a0 = true;
            pcaVar2.setPadding(0, i6, 0, M);
            a89Var.setPadding(0, i6, 0, M);
            ycaVar.a0 = false;
        }
        if (ldaVar.d && ycaVar.getLayoutParams().height <= 0 && pcaVar.getPaddingTop() != i6) {
            ycaVar.a0 = true;
            pcaVar.setPadding(0, 0, 0, pm.M((frameLayout == null ? 0 : 48) + 60) + ldaVar.A2.d);
            ycaVar.a0 = false;
        }
        boolean z = w >= size;
        ycaVar.c0 = z;
        ycaVar.d0 = z ? 0 : size - w;
        ycaVar.a0 = true;
        ldaVar.z0(false);
        ycaVar.a0 = false;
        ycaVar.setMeasuredDimension(View.MeasureSpec.getSize(i), size);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
        int size2 = View.MeasureSpec.getSize(i);
        int size3 = View.MeasureSpec.getSize(makeMeasureSpec);
        int i7 = ldaVar.v0;
        FrameLayout frameLayout2 = ldaVar.s1;
        f02 f02Var = ldaVar.m1;
        int i8 = size2 - (i7 << 1);
        int J = ycaVar.J();
        ldaVar.H2 = J;
        if (!f02Var.Q && J <= pm.M(20.0f) && !f02Var.e && !f02Var.R) {
            ycaVar.a0 = true;
            f02Var.k();
            ycaVar.a0 = false;
        }
        ycaVar.a0 = true;
        if (ldaVar.H2 <= pm.M(20.0f)) {
            if (!pm.E) {
                size3 -= ldaVar.d ? 0 : f02Var.getEmojiPadding();
                makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30);
            }
            int i9 = f02Var.e ? 8 : 0;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(i9);
            }
            i3 = 8;
        } else {
            if (!f02Var.o()) {
                f02Var.k();
            }
            i3 = 8;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(8);
            }
        }
        int i10 = makeMeasureSpec;
        int i11 = size3;
        ycaVar.a0 = false;
        int childCount = ycaVar.getChildCount();
        while (i4 < childCount) {
            View childAt = ycaVar.getChildAt(i4);
            if (childAt != null && childAt.getVisibility() != i3) {
                if (!f02Var.n(childAt)) {
                    ycaVar.measureChildWithMargins(childAt, i, 0, i10, 0);
                } else if (!pm.E && !pm.S1()) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                } else if (pm.S1()) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(pm.M(200.0f), ycaVar.getPaddingTop() + (i11 - ldaVar.A2.b)), TLObject.FLAG_30));
                } else {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ycaVar.getPaddingTop() + (i11 - ldaVar.A2.b), TLObject.FLAG_30));
                }
            }
            i4++;
            ycaVar = this;
        }
        ldaVar.P0();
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
