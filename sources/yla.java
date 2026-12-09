// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class yla extends hva {
    public boolean T;
    public final RectF U;
    public boolean V;
    public int W;
    public int a0;
    public int b0;
    public int c0;
    public int d0;
    public int e0;
    public final gn f0;
    public final /* synthetic */ nma g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yla(nma nmaVar, Context context) {
        super(context, null);
        this.g0 = nmaVar;
        this.T = false;
        this.U = new RectF();
        this.I = new xla(this, this);
        bm.B(nwb.w0(nwb.h5, nmaVar.H0));
        this.f0 = new gn(this, 0L, 350L, t63.h);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        float paddingTop = getPaddingTop();
        nma nmaVar = this.g0;
        canvas.clipRect(0.0f, paddingTop + nmaVar.k2, getMeasuredWidth(), getMeasuredHeight() + nmaVar.k2 + bm.M(50.0f));
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        qm0 qm0Var = this.g0.L2;
        if (!(view instanceof a54) || qm0Var == null) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        qm0Var.setBounds(0, view.getTop(), getMeasuredWidth(), getMeasuredHeight());
        canvas.clipPath(qm0Var.m());
        qm0Var.draw(canvas);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // hva, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        kb kbVar = this.I;
        kbVar.b = this;
        kbVar.c();
    }

    @Override // hva, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.I.d();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        canvas.save();
        nma nmaVar = this.g0;
        Drawable drawable = nmaVar.I1;
        FrameLayout frameLayout = nmaVar.s1;
        canvas.translate(0.0f, nmaVar.k2);
        int M = bm.M(6.0f) + (nmaVar.g2 - nmaVar.r0) + this.W;
        int M2 = ((nmaVar.g2 - nmaVar.r0) - bm.M(13.0f)) + this.W;
        nmaVar.O1 = M2;
        int M3 = bm.M(60.0f) + getMeasuredHeight();
        int i = nmaVar.r0;
        int i2 = M3 + i;
        if (nmaVar.V) {
            f = 0.0f;
        } else {
            int i3 = nmaVar.x2.b;
            M += i3;
            f = this.f0.d(this.V && M2 + i < i3);
            M2 = bm.X1(f, M2 + i3, -i);
        }
        drawable.setBounds(0, M2, getMeasuredWidth(), i2);
        drawable.draw(canvas);
        float f2 = nmaVar.r0 + M2 + nmaVar.k2;
        if (nmaVar.n1 != f2) {
            nmaVar.n1 = f2;
            nmaVar.h1.invalidate();
        }
        if (frameLayout != null) {
            if (M2 > nmaVar.x2.b || frameLayout.getChildCount() <= 0) {
                frameLayout.setTranslationY(Math.max(0, ((M2 + nmaVar.r0) - frameLayout.getTop()) - frameLayout.getMeasuredHeight()));
            } else {
                frameLayout.setTranslationY(0.0f);
                e41 e41Var = e41.x;
                if (e41Var != null) {
                    i31 i31Var = e41Var.e;
                    if (i31Var != null) {
                        i31Var.setTop(true);
                    }
                    e41Var.b();
                }
            }
        }
        if (f < 1.0f) {
            int M4 = bm.M(36.0f);
            float measuredWidth = (getMeasuredWidth() - M4) / 2;
            float f3 = M;
            float measuredWidth2 = (getMeasuredWidth() + M4) / 2;
            float M5 = bm.M(4.0f) + M;
            RectF rectF = this.U;
            rectF.set(measuredWidth, f3, measuredWidth2, M5);
            nwb.s0.setColor(nwb.w0(nwb.xj, nmaVar.H0));
            nwb.s0.setAlpha((int) ((1.0f - f) * r2.getAlpha()));
            canvas.drawRoundRect(rectF, bm.M(2.0f), bm.M(2.0f), nwb.s0);
        }
        int systemUiVisibility = getSystemUiVisibility();
        boolean z = bm.B(nwb.w0(nwb.h5, nmaVar.H0)) > 0.721f && 0.0f > ((float) nmaVar.x2.b) * 0.5f;
        if (z != ((systemUiVisibility & TLObject.FLAG_13) > 0)) {
            setSystemUiVisibility(z ? systemUiVisibility | TLObject.FLAG_13 : systemUiVisibility & (-8193));
        }
        canvas.restore();
        this.a0 = this.W;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z = this.V;
        nma nmaVar = this.g0;
        if (z) {
            if (motionEvent.getAction() == 0 && nmaVar.g2 != 0 && motionEvent.getY() < nmaVar.g2 - bm.M(30.0f)) {
                nmaVar.dismiss();
                return true;
            }
        } else if (motionEvent.getAction() == 0 && motionEvent.getY() < this.W - bm.M(30.0f)) {
            nmaVar.dismiss();
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a7  */
    @Override // hva, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
        nma nmaVar = this.g0;
        rla rlaVar = nmaVar.j1;
        int max = (nmaVar.d || J > bm.M(20.0f) || bm.E) ? 0 : Math.max(nmaVar.x2.d, rlaVar.getEmojiPadding());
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
                int i13 = i12 & dv7.w1;
                int i14 = i12 & 7;
                if (i14 == 1) {
                    i5 = (((i3 - i) - measuredWidth) / 2) + layoutParams.leftMargin;
                    i6 = layoutParams.rightMargin;
                } else if (i14 != 5) {
                    i7 = getPaddingLeft() + layoutParams.leftMargin;
                    if (i13 == 16) {
                        if (i13 == 48) {
                            i10 = this.W + getPaddingTop() + layoutParams.topMargin;
                        } else if (i13 != 80) {
                            i10 = layoutParams.topMargin;
                        } else {
                            i8 = bh4.f(i4, max, i2, measuredHeight3);
                            i9 = layoutParams.bottomMargin;
                        }
                        if (rlaVar != null && rlaVar.n(childAt)) {
                            if (bm.R1()) {
                                measuredHeight = getMeasuredHeight() + J;
                                measuredHeight2 = childAt.getMeasuredHeight();
                            } else {
                                measuredHeight = getMeasuredHeight();
                                measuredHeight2 = childAt.getMeasuredHeight();
                            }
                            i10 = measuredHeight - measuredHeight2;
                        }
                        if (childAt == nmaVar.o1) {
                            i10 += nmaVar.x2.d;
                        }
                        childAt.layout(i7, i10, measuredWidth + i7, measuredHeight3 + i10);
                    } else {
                        i8 = ((((i4 - max) - (this.W + i2)) - measuredHeight3) / 2) + layoutParams.topMargin;
                        i9 = layoutParams.bottomMargin;
                    }
                    i10 = i8 - i9;
                    if (rlaVar != null) {
                        if (bm.R1()) {
                        }
                        i10 = measuredHeight - measuredHeight2;
                    }
                    if (childAt == nmaVar.o1) {
                    }
                    childAt.layout(i7, i10, measuredWidth + i7, measuredHeight3 + i10);
                } else {
                    i5 = (((i3 - i) - measuredWidth) - layoutParams.rightMargin) - getPaddingRight();
                    i6 = nmaVar.s0;
                }
                i7 = i5 - i6;
                if (i13 == 16) {
                }
                i10 = i8 - i9;
                if (rlaVar != null) {
                }
                if (childAt == nmaVar.o1) {
                }
                childAt.layout(i7, i10, measuredWidth + i7, measuredHeight3 + i10);
            }
        }
        K();
        nmaVar.O0();
        nmaVar.P0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        yla ylaVar = this;
        nma nmaVar = ylaVar.g0;
        nla nlaVar = nmaVar.x1;
        FrameLayout frameLayout = nmaVar.T1;
        nla nlaVar2 = nmaVar.w1;
        hf9 hf9Var = nmaVar.v1;
        int size = ylaVar.getLayoutParams().height > 0 ? ylaVar.getLayoutParams().height : View.MeasureSpec.getSize(i2);
        int i4 = 0;
        nmaVar.y1.G = ylaVar.getLayoutParams().height <= 0;
        nmaVar.A1.G = ylaVar.getLayoutParams().height <= 0;
        if (!nmaVar.V) {
            ylaVar.T = true;
            int i5 = nmaVar.s0;
            ylaVar.setPadding(i5, nmaVar.x2.b, i5, 0);
            ylaVar.T = false;
        }
        int paddingTop = size - ylaVar.getPaddingTop();
        int y = op9.y(103.0f, Math.max(2, (int) Math.ceil(Math.max(nmaVar.D1.b(), nmaVar.B1.b() - 1) / 4.0f)), bm.M(48.0f) + bm.M(103.0f)) + nmaVar.r0;
        if (hf9Var.getVisibility() != 8) {
            int y2 = op9.y(103.0f, Math.max(2, (int) Math.ceil((nmaVar.C1.b() - 1) / 4.0f)), bm.M(48.0f) + bm.M(103.0f)) + nmaVar.r0;
            if (y2 > y) {
                y = bm.X1(hf9Var.getAlpha(), y, y2);
            }
        }
        int i6 = y < paddingTop ? 0 : paddingTop - ((paddingTop / 5) * 3);
        int M = bm.M((frameLayout != null ? 48 : 0) + 100) + nmaVar.x2.d;
        if (nlaVar2.getPaddingTop() != i6 || nlaVar2.getPaddingBottom() != M) {
            ylaVar.T = true;
            nlaVar2.setPadding(0, i6, 0, M);
            hf9Var.setPadding(0, i6, 0, M);
            ylaVar.T = false;
        }
        if (nmaVar.d && ylaVar.getLayoutParams().height <= 0 && nlaVar.getPaddingTop() != i6) {
            ylaVar.T = true;
            nlaVar.setPadding(0, 0, 0, bm.M((frameLayout == null ? 0 : 48) + 60) + nmaVar.x2.d);
            ylaVar.T = false;
        }
        boolean z = y >= size;
        ylaVar.V = z;
        ylaVar.W = z ? 0 : size - y;
        ylaVar.T = true;
        nmaVar.y0(false);
        ylaVar.T = false;
        ylaVar.setMeasuredDimension(View.MeasureSpec.getSize(i), size);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
        int size2 = View.MeasureSpec.getSize(i);
        int size3 = View.MeasureSpec.getSize(makeMeasureSpec);
        int i7 = nmaVar.s0;
        FrameLayout frameLayout2 = nmaVar.p1;
        rla rlaVar = nmaVar.j1;
        int i8 = size2 - (i7 << 1);
        int J = ylaVar.J();
        nmaVar.E2 = J;
        if (!rlaVar.N && J <= bm.M(20.0f) && !rlaVar.e && !rlaVar.O) {
            ylaVar.T = true;
            rlaVar.k();
            ylaVar.T = false;
        }
        ylaVar.T = true;
        if (nmaVar.E2 <= bm.M(20.0f)) {
            if (!bm.E) {
                size3 -= nmaVar.d ? 0 : rlaVar.getEmojiPadding();
                makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30);
            }
            int i9 = rlaVar.e ? 8 : 0;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(i9);
            }
            i3 = 8;
        } else {
            if (!rlaVar.o()) {
                rlaVar.k();
            }
            i3 = 8;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(8);
            }
        }
        int i10 = makeMeasureSpec;
        int i11 = size3;
        ylaVar.T = false;
        int childCount = ylaVar.getChildCount();
        while (i4 < childCount) {
            View childAt = ylaVar.getChildAt(i4);
            if (childAt != null && childAt.getVisibility() != i3) {
                if (!rlaVar.n(childAt)) {
                    ylaVar.measureChildWithMargins(childAt, i, 0, i10, 0);
                } else if (!bm.E && !bm.R1()) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                } else if (bm.R1()) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(bm.M(200.0f), ylaVar.getPaddingTop() + (i11 - nmaVar.x2.b)), TLObject.FLAG_30));
                } else {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ylaVar.getPaddingTop() + (i11 - nmaVar.x2.b), TLObject.FLAG_30));
                }
            }
            i4++;
            ylaVar = this;
        }
        nmaVar.O0();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.g0.I && super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.T) {
            return;
        }
        super.requestLayout();
    }
}
