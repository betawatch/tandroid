// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class wd0 extends c5b {
    public final bh9 a0;
    public final /* synthetic */ ge0 b0;
    public boolean c0;
    public boolean d0;
    public float e0;
    public float f0;
    public final /* synthetic */ ge0 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wd0(ge0 ge0Var, Context context) {
        super(context, null);
        this.g0 = ge0Var;
        this.b0 = ge0Var;
        this.a0 = new bh9((byte) 3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        o3b o3bVar;
        o3b o3bVar2;
        da5 da5Var;
        o3b o3bVar3;
        int save = canvas.save();
        super.dispatchDraw(canvas);
        ge0 ge0Var = this.g0;
        if (!ge0Var.W) {
            float f = ge0Var.Q;
            Paint paint = ge0Var.R;
            if (f > 0.0f) {
                paint.setColor(ge0Var.getThemedColor(fqd.U6));
                paint.setAlpha((int) (ge0Var.Q * 255.0f));
                float measuredWidth = getMeasuredWidth();
                o3bVar3 = ((e) ge0Var).simpleActionBar;
                canvas.drawRect(0.0f, 0.0f, measuredWidth, o3bVar3.getMeasuredHeight(), paint);
            }
            if (!ge0Var.h) {
                canvas.save();
                float x = ge0Var.a.getX() + ge0Var.r.getX();
                float y = ge0Var.a.getY() + ge0Var.r.getY();
                int i = ge0Var.d - ge0Var.c;
                float V1 = an.V1(y, an.m + ((a.getCurrentActionBarHeight() - ge0Var.c) >> 1), ge0Var.Q);
                canvas.translate(x, V1);
                ge0Var.a.draw(canvas);
                xd0 xd0Var = ge0Var.a;
                ge0 ge0Var2 = xd0Var.S;
                xd0Var.J = x;
                xd0Var.K = V1;
                float f2 = xd0Var.s.c;
                if (xd0Var.L != x || xd0Var.M != V1 || xd0Var.N != xd0Var.H || xd0Var.O != xd0Var.y || xd0Var.P != f2 || xd0Var.Q != xd0Var.f || xd0Var.R != xd0Var.h) {
                    xd0Var.L = x;
                    xd0Var.M = V1;
                    xd0Var.N = xd0Var.H;
                    xd0Var.O = xd0Var.y;
                    xd0Var.P = f2;
                    xd0Var.Q = xd0Var.f;
                    xd0Var.R = xd0Var.h;
                    da5Var = ((e) ge0Var2).glassEngine;
                    da5Var.g();
                }
                ge0Var2.C0();
                RectF rectF = an.P;
                float f3 = i / 2.0f;
                rectF.set(x, V1 - (ge0Var.I * f3), ge0Var.a.getMeasuredWidth() + x, (f3 * ge0Var.I) + ge0Var.a.getMeasuredHeight() + V1);
                xd0 xd0Var2 = ge0Var.a;
                float f4 = x + xd0Var2.H;
                float f5 = V1 + xd0Var2.I;
                wd1 wd1Var = ge0Var.N;
                float f6 = xd0Var2.y;
                wd1Var.getClass();
                rectF.set((int) (f4 - f6), (int) (f5 - f6), (int) (f4 + f6), (int) (f5 + f6));
                wd1Var.i = false;
                wd1Var.c = 0;
                wd1Var.a(rectF);
                canvas.restore();
            }
            canvas.restoreToCount(save);
            float alpha = 1.0f - (ge0Var.e.getVisibility() == 0 ? ge0Var.e.getAlpha() : 0.0f);
            if (alpha > 0.0f && !ge0Var.h) {
                if (alpha < 1.0f) {
                    float measuredWidth2 = getMeasuredWidth();
                    o3bVar2 = ((e) ge0Var).simpleActionBar;
                    canvas.saveLayerAlpha(0.0f, 0.0f, measuredWidth2, o3bVar2.getBottom(), (int) (alpha * 255.0f));
                }
                o3bVar = ((e) ge0Var).simpleActionBar;
                super.drawChild(canvas, o3bVar, getDrawingTime());
                if (alpha < 1.0f) {
                    canvas.restore();
                }
            }
        }
        if (ge0Var.f) {
            invalidate();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        o3b o3bVar;
        ge0 ge0Var = this.g0;
        o3bVar = ((e) ge0Var).simpleActionBar;
        if (view != o3bVar || ge0Var.W) {
            return super.drawChild(canvas, view, j);
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public final int getNestedScrollAxes() {
        return this.a0.b();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.g0.Q == 0.0f) {
            return false;
        }
        return onTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        o3b o3bVar;
        J();
        boolean z = View.MeasureSpec.getSize(i) > View.MeasureSpec.getSize(i2) + this.f;
        ge0 ge0Var = this.g0;
        float f = 0.0f;
        if (z != ge0Var.W) {
            ge0Var.W = z;
            an.F2(ge0Var.a);
            an.Z2(ge0Var.getParentActivity(), ge0Var.getClassGuid());
            if (ge0Var.W) {
                ge0Var.x0(false, 0.0f);
                ge0Var.a.setExpanded(false);
                addView(ge0Var.a, 0, hyg.c(-1.0f, -1));
            } else {
                ge0Var.r.addView(ge0Var.a, 0, hyg.c(-2.0f, -1));
            }
            an.a3(ge0Var.getParentActivity(), ge0Var.getClassGuid());
        }
        if (ge0Var.W) {
            int size = (int) (View.MeasureSpec.getSize(i) * 0.55f);
            ((ViewGroup.MarginLayoutParams) ge0Var.r.getLayoutParams()).bottomMargin = 0;
            ((ViewGroup.MarginLayoutParams) ge0Var.r.getLayoutParams()).leftMargin = (int) (View.MeasureSpec.getSize(i) * 0.45f);
            ((ViewGroup.MarginLayoutParams) ge0Var.a.getLayoutParams()).rightMargin = size;
            ((ViewGroup.MarginLayoutParams) ge0Var.y.getLayoutParams()).rightMargin = an.M(16.0f) + size;
            ((ViewGroup.MarginLayoutParams) ge0Var.Y.getLayoutParams()).topMargin = 0;
            ((ViewGroup.MarginLayoutParams) ge0Var.X.getLayoutParams()).topMargin = an.M(10.0f);
        } else {
            ((ViewGroup.MarginLayoutParams) ge0Var.r.getLayoutParams()).bottomMargin = an.M(64.0f);
            ((ViewGroup.MarginLayoutParams) ge0Var.r.getLayoutParams()).leftMargin = 0;
            ((ViewGroup.MarginLayoutParams) ge0Var.a.getLayoutParams()).rightMargin = 0;
            ((ViewGroup.MarginLayoutParams) ge0Var.y.getLayoutParams()).rightMargin = an.M(16.0f);
            ((ViewGroup.MarginLayoutParams) ge0Var.Y.getLayoutParams()).topMargin = an.M(10.0f);
            ((ViewGroup.MarginLayoutParams) ge0Var.X.getLayoutParams()).topMargin = an.M(18.0f);
        }
        boolean z2 = ge0Var.O;
        boolean z3 = this.f >= an.M(20.0f);
        ge0Var.O = z3;
        if (z2 != z3) {
            super.onMeasure(i, i2);
            if (ge0Var.O) {
                int i4 = -ge0Var.b.getTop();
                o3bVar = ((e) ge0Var).simpleActionBar;
                i3 = an.M(8.0f) + o3bVar.getMeasuredHeight() + i4;
            } else {
                i3 = 0;
            }
            tqd tqdVar = ge0Var.r;
            tqdVar.setTranslationY((tqdVar.getTranslationY() + ((ViewGroup.MarginLayoutParams) ge0Var.r.getLayoutParams()).topMargin) - i3);
            ((ViewGroup.MarginLayoutParams) ge0Var.r.getLayoutParams()).topMargin = i3;
            boolean z4 = ge0Var.O;
            if (!ge0Var.W) {
                ge0Var.P = ValueAnimator.ofFloat(ge0Var.Q, z4 ? 1.0f : 0.0f);
                float f2 = ((ge0Var.d - ge0Var.c) - an.m) * ge0Var.I;
                if (z4) {
                    ge0Var.a.setExpanded(false);
                    f2 = ge0Var.r.getTranslationY();
                } else {
                    f = ge0Var.r.getTranslationY();
                }
                if (!ge0Var.J || z4) {
                    ge0Var.J = false;
                } else {
                    ge0Var.a.setExpanded(true);
                }
                ge0Var.P.addUpdateListener(new ae0(ge0Var, f2, f, z4));
                ge0Var.P.addListener(new ud0(ge0Var, (byte) 1));
                ge0Var.P.setDuration(250L);
                ge0Var.P.setInterpolator(kb.w);
                ge0Var.P.start();
            }
        }
        super.onMeasure(i, i2);
        ge0Var.c = ge0Var.a.getMeasuredHeight();
        ge0Var.d = ge0Var.a.getMeasuredWidth();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        ge0 ge0Var = this.b0;
        if (ge0Var.Q > 0.0f || ge0Var.W || i2 <= 0 || ge0Var.I <= 0.0f) {
            return;
        }
        ge0Var.s0();
        ge0Var.x0(true, Utilities.i(ge0Var.I - (i2 / ge0Var.d), 1.0f, 0.0f));
        iArr[1] = i2;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        ge0 ge0Var = this.b0;
        if (ge0Var.Q > 0.0f || ge0Var.W || i4 == 0) {
            return;
        }
        ge0Var.s0();
        ge0Var.x0(true, Utilities.i(ge0Var.I - (i4 / ge0Var.d), 1.0f, 0.0f));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        this.a0.b = i;
        this.b0.s0();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        ge0 ge0Var = this.b0;
        return ge0Var.Q <= 0.0f && !ge0Var.W;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        this.a0.b = 0;
        ge0 ge0Var = this.b0;
        ge0Var.v0(ge0Var.I > 0.5f, false, false);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        ge0 ge0Var = this.g0;
        if (!ge0Var.N.b(motionEvent)) {
            if (!ge0Var.W) {
                if (motionEvent.getAction() == 0) {
                    zd0 zd0Var = ge0Var.b;
                    Rect rect = an.Q;
                    zd0Var.getHitRect(rect);
                    rect.offset(0, (int) ge0Var.r.getY());
                    if (ge0Var.Q == 0.0f && !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        this.c0 = true;
                        motionEvent.getX();
                        this.f0 = motionEvent.getY();
                    }
                } else if (motionEvent.getAction() == 2 && ((z = this.c0) || this.d0)) {
                    float f = this.f0;
                    if (!z) {
                        ge0Var.x0(true, Utilities.i(((-(f - motionEvent.getY())) / ge0Var.d) + this.e0, 1.0f, 0.0f));
                    } else if (Math.abs(f - motionEvent.getY()) > an.e) {
                        this.c0 = false;
                        this.d0 = true;
                        this.e0 = ge0Var.I;
                        motionEvent.getX();
                        this.f0 = motionEvent.getY();
                    }
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    if (this.d0) {
                        ge0Var.v0(ge0Var.I > 0.5f, false, false);
                    }
                    this.c0 = false;
                    this.d0 = false;
                }
            }
            if (!this.d0 && !super.onTouchEvent(motionEvent) && !this.c0) {
                return false;
            }
        }
        return true;
    }
}
