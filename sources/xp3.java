// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.Property;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class xp3 extends j5b {
    public final Paint a0;
    public int b0;
    public int c0;
    public int d0;
    public VelocityTracker e0;
    public final Rect f0;
    public boolean g0;
    public final rn2 h0;
    public final /* synthetic */ eq3 i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xp3(eq3 eq3Var, Context context) {
        super(context, null);
        this.i0 = eq3Var;
        this.a0 = new Paint(1);
        this.f0 = new Rect();
        this.h0 = new rn2(new bw6(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean R() {
        AnimatorSet animatorSet;
        eq3 eq3Var = this.i0;
        if (!eq3Var.m3) {
            return false;
        }
        boolean z = eq3Var.p3;
        dq3[] dq3VarArr = eq3Var.i0;
        if (!z) {
            if (Math.abs(dq3VarArr[1].getTranslationX()) < 1.0f) {
                eq3Var.i0[0].setTranslationX(r0.getMeasuredWidth() * (eq3Var.n3 ? -1 : 1));
                eq3Var.i0[1].setTranslationX(0.0f);
                eq3Var.r5(true);
                animatorSet = eq3Var.l3;
                if (animatorSet != null) {
                }
                eq3Var.m3 = false;
            }
            return eq3Var.m3;
        }
        if (Math.abs(dq3VarArr[0].getTranslationX()) < 1.0f) {
            eq3Var.i0[0].setTranslationX(0.0f);
            eq3Var.i0[1].setTranslationX(r0[0].getMeasuredWidth() * (eq3Var.n3 ? 1 : -1));
            eq3Var.r5(true);
            animatorSet = eq3Var.l3;
            if (animatorSet != null) {
                animatorSet.cancel();
                eq3Var.l3 = null;
            }
            eq3Var.m3 = false;
        }
        return eq3Var.m3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0028, code lost:
    
        if (r0.a() == false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0036, code lost:
    
        r0 = v28.H2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0033, code lost:
    
        r0 = v28.s3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0031, code lost:
    
        if (d7c.I.o() == false) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void S(Canvas canvas, float f, Rect rect, Paint paint) {
        int i;
        z6c z6cVar;
        z6c z6cVar2;
        int i2;
        z6c z6cVar3;
        if (xwa.f()) {
            eq3 eq3Var = this.i0;
            if (eq3Var.v4 != null) {
                i = ((e) eq3Var).currentAccount;
                z6cVar = ((e) eq3Var).resourceProvider;
                if (che.d(i, z6cVar)) {
                    z6cVar2 = ((e) eq3Var).resourceProvider;
                    if (z6cVar2 != null) {
                        z6cVar3 = ((e) eq3Var).resourceProvider;
                    }
                    canvas.save();
                    canvas.translate(0.0f, -f);
                    eq3Var.v4.h(rect.left, rect.top + f, rect.right, rect.bottom + f, canvas);
                    canvas.restore();
                    int alpha = paint.getAlpha();
                    paint.setAlpha(i2);
                    canvas.drawRect(rect, paint);
                    paint.setAlpha(alpha);
                    return;
                }
            }
        }
        canvas.drawRect(rect, paint);
    }

    public final int T() {
        a aVar;
        eq3 eq3Var = this.i0;
        aVar = ((e) eq3Var).actionBar;
        float height = aVar.getHeight();
        wo3 wo3Var = eq3Var.K3;
        float f = (wo3Var == null || !wo3Var.c()) ? 0.0f : eq3Var.K3.e;
        if (eq3Var.O) {
            height = pl4.z(1.0f, eq3Var.z3, (1.0f - f) * (1.0f - eq3Var.C1) * cn.M(81.0f), height);
        }
        return (int) pl4.z(1.0f, f, (1.0f - eq3Var.C1) * (1.0f - eq3Var.z3) * cn.M(48.0f), height + eq3Var.X);
    }

    public final int U() {
        eq3 eq3Var = this.i0;
        float f = eq3Var.R;
        wo3 wo3Var = eq3Var.K3;
        return (int) pl4.z(1.0f, eq3Var.C1, pl4.h(1.0f, (wo3Var == null || !wo3Var.c()) ? 0.0f : eq3Var.K3.e, 1.0f - eq3Var.z3, f), -getY());
    }

    public final boolean V(MotionEvent motionEvent, boolean z) {
        a aVar;
        eq3 eq3Var = this.i0;
        sp3 sp3Var = eq3Var.D0;
        int i = sp3Var.o0.get(sp3Var.O + (z ? 1 : -1), -1);
        if (i < 0) {
            return false;
        }
        getParent().requestDisallowInterceptTouchEvent(true);
        eq3Var.s3 = false;
        eq3Var.r3 = true;
        this.c0 = (int) (motionEvent.getX() + eq3Var.o3);
        aVar = ((e) eq3Var).actionBar;
        aVar.setEnabled(false);
        eq3Var.D0.setEnabled(false);
        dq3 dq3Var = eq3Var.i0[1];
        dq3Var.h = i;
        dq3Var.setVisibility(0);
        eq3Var.n3 = z;
        eq3Var.r5(false);
        eq3Var.v5(true);
        dq3[] dq3VarArr = eq3Var.i0;
        if (z) {
            dq3VarArr[1].setTranslationX(dq3VarArr[0].getMeasuredWidth());
            return true;
        }
        dq3VarArr[1].setTranslationX(-dq3VarArr[0].getMeasuredWidth());
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x007d, code lost:
    
        if (r3 == 1) goto L35;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        ia5 ia5Var;
        boolean z;
        boolean z2;
        float f;
        float f2;
        rp3 rp3Var;
        a aVar;
        wo3 wo3Var;
        eq3 eq3Var = this.i0;
        Paint paint = eq3Var.k1;
        ia5Var = ((e) eq3Var).glassEngine;
        ia5Var.g();
        if (eq3Var.U && (((wo3Var = eq3Var.K3) == null || !wo3Var.c()) && eq3Var.z3 == 0.0f)) {
            eq3Var.U = false;
            int i = (eq3Var.F3() && eq3Var.i0[0].s == 0) ? 1 : 0;
            aq3 aq3Var = eq3Var.i0[0].a;
            boolean z3 = eq3Var.V;
            if (z3) {
                if (!eq3Var.g1) {
                    if (i == 0) {
                        eq3Var.V = false;
                        z3 = false;
                    }
                    if (z3) {
                        vo9 O = aq3Var.O(0, false);
                        if (O == null) {
                            eq3Var.V = false;
                        } else {
                            View view = O.a;
                            if (view.getBottom() <= aq3Var.getPaddingTop() - cn.M(81.0f)) {
                                eq3Var.V = false;
                            } else if (view.getTop() >= aq3Var.getPaddingTop()) {
                                eq3Var.V = false;
                            }
                        }
                        if (eq3Var.V) {
                        }
                    }
                }
                i = 0;
            }
            vo9 O2 = aq3Var.O(i, false);
            if (O2 != null) {
                float paddingTop = aq3Var.getPaddingTop() - O2.a.getTop();
                if (paddingTop >= 0.0f) {
                    float f3 = -paddingTop;
                    float f4 = -eq3Var.x3();
                    if (f3 < f4) {
                        f3 = f4;
                    } else if (f3 > 0.0f) {
                        f3 = 0.0f;
                    }
                    eq3Var.e5(f3);
                } else {
                    eq3Var.e5(0.0f);
                }
            } else {
                eq3Var.e5(-eq3Var.x3());
            }
        }
        int T = T();
        z = ((e) eq3Var).inPreviewMode;
        int U = z ? cn.m : U();
        int i2 = T + U;
        eq3Var.K3.setCurrentTop(i2);
        boolean z4 = eq3Var.x3;
        Paint paint2 = this.a0;
        Rect rect = this.f0;
        if (z4) {
            float f5 = eq3Var.C1;
            if (f5 == 1.0f) {
                paint2.setColor(eq3Var.getThemedColor(d7c.X5));
            } else if (f5 == 0.0f && (rp3Var = eq3Var.b0) != null) {
                rp3Var.setTranslationY(eq3Var.B3() + eq3Var.R);
            }
            rect.set(0, U, getMeasuredWidth(), i2 - cn.M(eq3Var.C1 * 2.0f));
            float f6 = eq3Var.C1;
            if (f6 < 0.0f) {
                if (f6 == 1.0f) {
                    paint = paint2;
                }
                S(canvas, 0.0f, rect, paint);
            }
            float f7 = eq3Var.C1;
            if (f7 > 0.0f && f7 < 1.0f) {
                paint2.setColor(eq3Var.getThemedColor(d7c.X5));
                if (!eq3Var.v3 && eq3Var.w3) {
                    rect.set(0, U, getMeasuredWidth(), i2 - cn.M(eq3Var.C1 * 2.0f));
                    S(canvas, 0.0f, rect, paint2);
                }
                rp3 rp3Var2 = eq3Var.b0;
                if (rp3Var2 != null) {
                    aVar = ((e) eq3Var).actionBar;
                    int height = aVar.getHeight();
                    rp3Var2.setTranslationY(eq3Var.B3() + (i2 - (height + (eq3Var.D0 != null ? r10.getMeasuredHeight() : 0))));
                }
            }
        } else {
            z2 = ((e) eq3Var).inPreviewMode;
            if (!z2) {
                if (eq3Var.z3 > 0.0f) {
                    paint2.setColor(eq3Var.getThemedColor(d7c.X5));
                    rect.set(0, Math.max(0, U), getMeasuredWidth(), i2 - cn.M(eq3Var.C1 * 2.0f));
                    S(canvas, 0.0f, rect, paint2);
                } else {
                    rect.set(0, Math.max(0, U), getMeasuredWidth(), i2 - cn.M(eq3Var.C1 * 2.0f));
                    S(canvas, 0.0f, rect, paint);
                }
            }
        }
        eq3Var.C3 = 0.0f;
        eq3Var.B3 = 0.0f;
        float min = 0.0f - Math.min((cn.M(48.0f) + cn.M(eq3Var.O ? 81.0f : 0.0f)) + eq3Var.R, eq3Var.z3 * (cn.M(48.0f) + cn.M(eq3Var.O ? 81.0f : 0.0f)));
        eq3Var.C3 = min;
        eq3Var.B3 = min;
        wo3 wo3Var2 = eq3Var.K3;
        if (wo3Var2 == null || !wo3Var2.c()) {
            rp3 rp3Var3 = eq3Var.b0;
            if (rp3Var3 != null) {
                rp3Var3.setTranslationY(cn.V1(((eq3Var.R + eq3Var.C3) + eq3Var.X) - cn.M(4.0f), -cn.M((eq3Var.O ? 81 : 0) + 48), eq3Var.C1));
            }
            f = 1.0f;
        } else {
            float f8 = eq3Var.K3.e;
            float x3 = eq3Var.C3 - ((eq3Var.x3() + eq3Var.R) * f8);
            eq3Var.C3 = x3;
            eq3Var.B3 = x3;
            f = eq3Var.K0 ? 1.0f - Utilities.i(f8 / 0.5f, 1.0f, 0.0f) : 1.0f;
            sp3 sp3Var = eq3Var.D0;
            if (sp3Var != null && sp3Var.getVisibility() == 0) {
                eq3Var.C3 -= (1.0f - eq3Var.r.e) * eq3Var.D0.getMeasuredHeight();
            }
            rp3 rp3Var4 = eq3Var.b0;
            if (rp3Var4 != null) {
                rp3Var4.setTranslationY(eq3Var.B3() + cn.V1(eq3Var.R + eq3Var.C3, -cn.M(eq3Var.O ? 81.0f : 0.0f), f8));
            }
            if (eq3Var.H) {
                float f9 = eq3Var.I ? 0.0f : eq3Var.R;
                f2 = -cn.V1(-f9, f9, eq3Var.K3.e);
            } else {
                f2 = 0.0f;
            }
            eq3Var.i0[0].setTranslationY(f2 - (((eq3Var.O ? cn.M(81.0f) + 0.0f : 0.0f) + cn.M(48.0f)) * eq3Var.K3.e));
        }
        eq3Var.w5();
        eq3Var.L5(f);
        super.dispatchDraw(canvas);
        eq3Var.s3(canvas, i2);
        wb wbVar = eq3Var.O0;
        if (wbVar != null && wbVar.getVisibility() == 0) {
            float alpha = eq3Var.O0.getAlpha();
            wb wbVar2 = eq3Var.O0;
            if (alpha == 1.0f) {
                wbVar2.draw(canvas);
            } else if (wbVar2.getAlpha() != 0.0f) {
                canvas.saveLayerAlpha(eq3Var.O0.getLeft(), eq3Var.O0.getTop(), eq3Var.O0.getRight(), eq3Var.O0.getBottom(), (int) (eq3Var.O0.getAlpha() * 255.0f), 31);
                canvas.translate(eq3Var.O0.getLeft(), eq3Var.O0.getTop());
                eq3Var.O0.draw(canvas);
                canvas.restore();
            }
        }
        if (!eq3Var.a0 && eq3Var.d3 == 0) {
            cn.P(canvas, this, eq3Var.getThemedColor(d7c.X5), eq3Var.p4, 1.0f);
        }
        eq3Var.Z = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return this.h0.a(this, motionEvent) || super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a aVar;
        a aVar2;
        eq3 eq3Var = this.i0;
        if (view == eq3Var.O0) {
            return true;
        }
        dq3[] dq3VarArr = eq3Var.i0;
        if (view == dq3VarArr[0] || ((dq3VarArr.length > 1 && view == dq3VarArr[1]) || view == eq3Var.O1 || view == eq3Var.D0)) {
            canvas.save();
            if (view != eq3Var.O1 && view != eq3Var.D0) {
                canvas.clipRect(0.0f, (-getY()) + U() + T(), getMeasuredWidth(), getMeasuredHeight());
            }
            float f = eq3Var.g4;
            if (f != 1.0f) {
                if (eq3Var.h4) {
                    canvas.translate((1.0f - eq3Var.g4) * cn.M(40.0f) * (-1), 0.0f);
                } else {
                    float d = hd9.d(1.0f, f, 0.05f, 1.0f);
                    canvas.translate((1.0f - eq3Var.g4) * (-cn.M(4.0f)), 0.0f);
                    canvas.scale(d, d, 0.0f, (-getY()) + eq3Var.R + T());
                }
            }
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        aVar = ((e) eq3Var).actionBar;
        if (view != aVar || eq3Var.g4 == 1.0f) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        if (eq3Var.h4) {
            canvas.translate((1.0f - eq3Var.g4) * cn.M(40.0f) * (-1), 0.0f);
        } else {
            float d2 = hd9.d(1.0f, eq3Var.g4, 0.05f, 1.0f);
            canvas.translate((1.0f - eq3Var.g4) * (-cn.M(4.0f)), 0.0f);
            aVar2 = ((e) eq3Var).actionBar;
            canvas.scale(d2, d2, 0.0f, (a.getCurrentActionBarHeight() / 2.0f) + (aVar2.getOccupyStatusBar() ? cn.m : 0));
        }
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild2;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // j5b, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        pn pnVar = this.i0.I3;
        if (pnVar != null) {
            pnVar.a();
        }
    }

    @Override // j5b, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        pn pnVar = this.i0.I3;
        if (pnVar != null) {
            pnVar.b();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        a aVar;
        sp3 sp3Var;
        int actionMasked = motionEvent.getActionMasked();
        eq3 eq3Var = this.i0;
        if (actionMasked == 1 || actionMasked == 3) {
            aVar = ((e) eq3Var).actionBar;
            if (aVar.E()) {
                eq3Var.d1 = true;
            }
        }
        return R() || ((sp3Var = eq3Var.D0) != null && sp3Var.T) || onTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0079  */
    @Override // j5b, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        eq3 eq3Var;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        a aVar;
        to3 to3Var;
        to3 to3Var2;
        a aVar2;
        a aVar3;
        xp3 xp3Var = this;
        int childCount = xp3Var.getChildCount();
        int J = xp3Var.J();
        int i11 = 0;
        xp3Var.setBottomClip(0);
        int measuredWidth = xp3Var.getMeasuredWidth();
        int measuredHeight = xp3Var.getMeasuredHeight();
        int i12 = 0;
        while (true) {
            eq3Var = xp3Var.i0;
            if (i12 >= childCount) {
                break;
            }
            View childAt = xp3Var.getChildAt(i12);
            if (childAt != null && childAt.getVisibility() != 8) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                int measuredWidth2 = childAt.getMeasuredWidth();
                int measuredHeight2 = childAt.getMeasuredHeight();
                int i13 = layoutParams.gravity;
                if (i13 == -1) {
                    i13 = 51;
                }
                int i14 = i13 & v28.w1;
                int i15 = i13 & 7;
                if (i15 == 1) {
                    i5 = ((measuredWidth - measuredWidth2) / 2) + layoutParams.leftMargin;
                    i6 = layoutParams.rightMargin;
                } else if (i15 != 5) {
                    i7 = layoutParams.leftMargin;
                    if (i14 == 16) {
                        if (i14 == 48) {
                            i10 = layoutParams.topMargin + xp3Var.getPaddingTop();
                        } else if (i14 != 80) {
                            i10 = layoutParams.topMargin;
                        } else {
                            i8 = measuredHeight - measuredHeight2;
                            i9 = layoutParams.bottomMargin;
                        }
                        if (childAt != eq3Var.b0 || childAt == eq3Var.d0 || childAt == (to3Var2 = eq3Var.I0)) {
                            aVar = ((e) eq3Var).actionBar;
                            i10 = aVar.getMeasuredHeight();
                            if (childAt != eq3Var.b0 && childAt != eq3Var.I0 && childAt != eq3Var.d0) {
                                i10 += cn.M(48.0f);
                            }
                            if (eq3Var.O && childAt == eq3Var.b0) {
                                i10 = cn.M(81.0f) + i10;
                            }
                            to3Var = eq3Var.I0;
                            if (childAt == to3Var && to3Var.getPremiumHint() != null) {
                                eq3Var.I0.getPremiumHint().layout(i7, bs1.h(54.0f, i10, measuredHeight2), i7 + measuredWidth2, eq3Var.I0.getPremiumHint().getMeasuredHeight() + bs1.h(54.0f, i10, measuredHeight2));
                            }
                            if (childAt == eq3Var.b0) {
                                i10 += cn.M(2.0f);
                            }
                        } else if (childAt == eq3Var.G0) {
                            i10 = -cn.M(eq3Var.a);
                        } else if (childAt instanceof ge3) {
                            aVar3 = ((e) eq3Var).actionBar;
                            i10 = aVar3.getMeasuredHeight();
                        } else if (childAt instanceof dq3) {
                            i10 = i11;
                        } else if (childAt == eq3Var.O1 || childAt == eq3Var.P1 || childAt == eq3Var.D0) {
                            aVar2 = ((e) eq3Var).actionBar;
                            i10 = cn.M(48.0f) + aVar2.getMeasuredHeight() + i10;
                        } else if (to3Var2 != null && to3Var2.getPremiumHint() == childAt) {
                        }
                        childAt.layout(i7, i10, measuredWidth2 + i7, measuredHeight2 + i10);
                    } else {
                        i8 = ((measuredHeight - measuredHeight2) / 2) + layoutParams.topMargin;
                        i9 = layoutParams.bottomMargin;
                    }
                    i10 = i8 - i9;
                    if (childAt != eq3Var.b0) {
                    }
                    aVar = ((e) eq3Var).actionBar;
                    i10 = aVar.getMeasuredHeight();
                    if (childAt != eq3Var.b0) {
                        i10 += cn.M(48.0f);
                    }
                    if (eq3Var.O) {
                        i10 = cn.M(81.0f) + i10;
                    }
                    to3Var = eq3Var.I0;
                    if (childAt == to3Var) {
                        eq3Var.I0.getPremiumHint().layout(i7, bs1.h(54.0f, i10, measuredHeight2), i7 + measuredWidth2, eq3Var.I0.getPremiumHint().getMeasuredHeight() + bs1.h(54.0f, i10, measuredHeight2));
                    }
                    if (childAt == eq3Var.b0) {
                    }
                    childAt.layout(i7, i10, measuredWidth2 + i7, measuredHeight2 + i10);
                } else {
                    i5 = measuredWidth - measuredWidth2;
                    i6 = layoutParams.rightMargin;
                }
                i7 = i5 - i6;
                if (i14 == 16) {
                }
                i10 = i8 - i9;
                if (childAt != eq3Var.b0) {
                }
                aVar = ((e) eq3Var).actionBar;
                i10 = aVar.getMeasuredHeight();
                if (childAt != eq3Var.b0) {
                }
                if (eq3Var.O) {
                }
                to3Var = eq3Var.I0;
                if (childAt == to3Var) {
                }
                if (childAt == eq3Var.b0) {
                }
                childAt.layout(i7, i10, measuredWidth2 + i7, measuredHeight2 + i10);
            }
            i12++;
            i11 = 0;
            xp3Var = this;
        }
        lp3 lp3Var = eq3Var.G0;
        if (lp3Var != null) {
            lp3Var.setKeyboardHeight(J);
        }
        K();
        eq3Var.C5();
        eq3Var.w5();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        a aVar;
        a aVar2;
        a aVar3;
        a aVar4;
        a aVar5;
        eq3 eq3Var = this.i0;
        byte b = eq3Var.a;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        boolean z = size2 > size;
        setMeasuredDimension(size, size2);
        t7 t7Var = eq3Var.q0;
        if (t7Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) t7Var.getLayoutParams();
            aVar5 = ((e) eq3Var).actionBar;
            layoutParams.topMargin = aVar5.getOccupyStatusBar() ? cn.m : 0;
            layoutParams.height = a.getCurrentActionBarHeight();
        }
        aVar = ((e) eq3Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        int J = J();
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt != null && childAt.getVisibility() != 8) {
                aVar2 = ((e) eq3Var).actionBar;
                if (childAt != aVar2) {
                    if (childAt instanceof ge3) {
                        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
                        int size3 = View.MeasureSpec.getSize(i2);
                        int M = cn.M(10.0f);
                        int M2 = cn.M(2.0f) + size3;
                        aVar4 = ((e) eq3Var).actionBar;
                        childAt.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.max(M, M2 - aVar4.getMeasuredHeight()), TLObject.FLAG_30));
                    } else if (childAt instanceof dq3) {
                        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
                        int M3 = cn.M(2.0f) + size2;
                        if (eq3Var.K3.c()) {
                            if (eq3Var.x) {
                                M3 = cn.M(50.0f) + M3;
                            }
                            if (eq3Var.O) {
                                M3 = cn.M(81.0f) + M3;
                            }
                            M3 = cn.M(48.0f) + M3;
                        }
                        int i4 = M3 + eq3Var.T;
                        if (eq3Var.A3 == null) {
                            childAt.setTranslationY(0.0f);
                        }
                        int i5 = eq3Var.i4 ? (int) (i4 * 0.05f) : 0;
                        childAt.setPadding(childAt.getPaddingLeft(), childAt.getPaddingTop(), childAt.getPaddingRight(), i5);
                        childAt.measure(makeMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.max(cn.M(10.0f), i4 + i5), TLObject.FLAG_30));
                        childAt.setPivotX(childAt.getMeasuredWidth() / 2.0f);
                    } else {
                        lp3 lp3Var = eq3Var.G0;
                        if (childAt == lp3Var) {
                            lp3Var.setTranslationY(eq3Var.M0);
                            eq3Var.G0.v0.setKeyboardHeight(J);
                            int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
                            int makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(cn.M(b) + View.MeasureSpec.getSize(i2), TLObject.FLAG_30);
                            eq3Var.j3(true);
                            childAt.measure(makeMeasureSpec3, makeMeasureSpec4);
                            childAt.setPivotX(childAt.getMeasuredWidth() / 2.0f);
                            Rect rect = cn.Q;
                            aVar3 = ((e) eq3Var).actionBar;
                            rect.set(0, (cn.M(b) + aVar3.getMeasuredHeight()) - cn.M(2.0f), childAt.getMeasuredWidth(), childAt.getMeasuredHeight());
                        } else {
                            mo3 mo3Var = eq3Var.G1;
                            if (mo3Var == null || !mo3Var.a1(childAt)) {
                                if (childAt == eq3Var.K3) {
                                    int size4 = View.MeasureSpec.getSize(i2);
                                    int i6 = eq3Var.i4 ? (int) (size4 * 0.05f) : 0;
                                    eq3Var.K3.setTransitionPaddingBottom(i6);
                                    childAt.measure(i, View.MeasureSpec.makeMeasureSpec(Math.max(cn.M(10.0f), size4 + i6), TLObject.FLAG_30));
                                } else {
                                    measureChildWithMargins(childAt, i, 0, i2, 0);
                                }
                            } else if (!cn.E) {
                                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                            } else if (cn.S1()) {
                                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(cn.M(320.0f), getPaddingTop() + (size2 - cn.m)), TLObject.FLAG_30));
                            } else {
                                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (size2 - cn.m), TLObject.FLAG_30));
                            }
                        }
                    }
                }
            }
        }
        if (z != this.g0) {
            post(new wp3(this, (byte) 1));
            this.g0 = z;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x009d, code lost:
    
        if (r3 == 8) goto L41;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        dx5 dx5Var;
        sp3 sp3Var;
        dx5 dx5Var2;
        dx5 dx5Var3;
        dx5 dx5Var4;
        float f;
        float f2;
        a aVar;
        boolean z;
        float measuredWidth;
        int i;
        int i2;
        de2 de2Var;
        eq3 eq3Var = this.i0;
        dx5Var = ((e) eq3Var).parentLayout;
        Object[] objArr = 0;
        if (dx5Var != null && (sp3Var = eq3Var.D0) != null && !sp3Var.n && !eq3Var.o2 && !eq3Var.K3.c()) {
            dx5Var2 = ((e) eq3Var).parentLayout;
            if (!((ActionBarLayout) dx5Var2).i()) {
                dx5Var3 = ((e) eq3Var).parentLayout;
                if (!((ActionBarLayout) dx5Var3).w()) {
                    dx5Var4 = ((e) eq3Var).parentLayout;
                    if (!((ActionBarLayout) dx5Var4).n && (motionEvent == null || eq3Var.r3 || (motionEvent.getY() > T() + U() && ((de2Var = eq3Var.D1) == null || de2Var.getVisibility() != 0 || motionEvent.getY() < eq3Var.D1.getY())))) {
                        if (eq3Var.W0 != 3) {
                            i = ((e) eq3Var).currentAccount;
                            if (xwa.m(i) != 5) {
                                i2 = ((e) eq3Var).currentAccount;
                                if (xwa.m(i2) == 2) {
                                    dq3 dq3Var = eq3Var.i0[0];
                                    if (dq3Var != null) {
                                        int i3 = dq3Var.d.h;
                                        if (i3 != 7) {
                                        }
                                    }
                                }
                            }
                        }
                        if (motionEvent != null) {
                            VelocityTracker velocityTracker = this.e0;
                            if (velocityTracker == null) {
                                velocityTracker = VelocityTracker.obtain();
                                this.e0 = velocityTracker;
                            }
                            velocityTracker.addMovement(motionEvent);
                        }
                        if (motionEvent != null && motionEvent.getAction() == 0 && R()) {
                            eq3Var.r3 = true;
                            this.b0 = motionEvent.getPointerId(0);
                            int x = (int) motionEvent.getX();
                            this.c0 = x;
                            boolean z2 = eq3Var.n3;
                            dq3[] dq3VarArr = eq3Var.i0;
                            float f3 = x;
                            if (z2) {
                                float translationX = eq3Var.i0[0].getTranslationX() + dq3VarArr[0].getMeasuredWidth();
                                dq3[] dq3VarArr2 = eq3Var.i0;
                                if (f3 < translationX) {
                                    eq3Var.o3 = dq3VarArr2[0].getTranslationX();
                                } else {
                                    dq3 dq3Var2 = dq3VarArr2[0];
                                    dq3 dq3Var3 = dq3VarArr2[1];
                                    dq3VarArr2[0] = dq3Var3;
                                    dq3VarArr2[1] = dq3Var2;
                                    eq3Var.n3 = false;
                                    eq3Var.o3 = dq3Var3.getTranslationX();
                                    eq3Var.D0.j(1.0f, eq3Var.i0[0].h);
                                    eq3Var.D0.j(eq3Var.o3 / r10[0].getMeasuredWidth(), eq3Var.i0[1].h);
                                    eq3Var.v5(true);
                                    eq3Var.i0[0].d.getClass();
                                    eq3Var.i0[1].d.getClass();
                                }
                            } else {
                                float translationX2 = eq3Var.i0[1].getTranslationX() + dq3VarArr[1].getMeasuredWidth();
                                dq3[] dq3VarArr3 = eq3Var.i0;
                                if (f3 < translationX2) {
                                    dq3 dq3Var4 = dq3VarArr3[0];
                                    dq3 dq3Var5 = dq3VarArr3[1];
                                    dq3VarArr3[0] = dq3Var5;
                                    dq3VarArr3[1] = dq3Var4;
                                    eq3Var.n3 = true;
                                    eq3Var.o3 = dq3Var5.getTranslationX();
                                    eq3Var.D0.j(1.0f, eq3Var.i0[0].h);
                                    eq3Var.D0.j((-eq3Var.o3) / r10[0].getMeasuredWidth(), eq3Var.i0[1].h);
                                    eq3Var.v5(true);
                                    eq3Var.i0[0].d.getClass();
                                    eq3Var.i0[1].d.getClass();
                                } else {
                                    eq3Var.o3 = dq3VarArr3[0].getTranslationX();
                                }
                            }
                            eq3Var.l3.removeAllListeners();
                            eq3Var.l3.cancel();
                            eq3Var.m3 = false;
                        } else if (motionEvent != null && motionEvent.getAction() == 0) {
                            eq3Var.o3 = 0.0f;
                        }
                        if (motionEvent != null && motionEvent.getAction() == 0 && !eq3Var.r3 && !eq3Var.s3 && eq3Var.D0.getVisibility() == 0) {
                            this.b0 = motionEvent.getPointerId(0);
                            eq3Var.s3 = true;
                            this.c0 = (int) motionEvent.getX();
                            this.d0 = (int) motionEvent.getY();
                            this.e0.clear();
                        } else if (motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.b0) {
                            int x2 = (int) ((motionEvent.getX() - this.c0) + eq3Var.o3);
                            int abs = Math.abs(((int) motionEvent.getY()) - this.d0);
                            if (eq3Var.r3 && (!eq3Var.n3 ? x2 < 0 : x2 > 0)) {
                                if (!V(motionEvent, x2 < 0)) {
                                    eq3Var.s3 = true;
                                    eq3Var.r3 = false;
                                    eq3Var.i0[0].setTranslationX(0.0f);
                                    eq3Var.i0[1].setTranslationX(eq3Var.n3 ? r6[0].getMeasuredWidth() : -r6[0].getMeasuredWidth());
                                    eq3Var.D0.j(0.0f, eq3Var.i0[1].h);
                                }
                            }
                            if (eq3Var.s3 && !eq3Var.r3) {
                                float d1 = cn.d1(true, 0.3f);
                                int x3 = (int) (motionEvent.getX() - this.c0);
                                if (Math.abs(x3) >= d1 && Math.abs(x3) > abs) {
                                    V(motionEvent, x2 < 0);
                                }
                            } else if (eq3Var.r3) {
                                eq3Var.i0[0].setTranslationX(x2);
                                boolean z3 = eq3Var.n3;
                                dq3[] dq3VarArr4 = eq3Var.i0;
                                if (z3) {
                                    dq3VarArr4[1].setTranslationX(dq3VarArr4[0].getMeasuredWidth() + x2);
                                } else {
                                    dq3VarArr4[1].setTranslationX(x2 - dq3VarArr4[0].getMeasuredWidth());
                                }
                                float abs2 = Math.abs(x2) / eq3Var.i0[0].getMeasuredWidth();
                                dq3 dq3Var6 = eq3Var.i0[1];
                                if (dq3Var6.I && abs2 > 0.3f) {
                                    dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                                    eq3Var.D0.n(eq3Var.i0[1].h);
                                    cn.h3(new wp3(this, objArr == true ? 1 : 0), 200L);
                                    return false;
                                }
                                eq3Var.D0.j(abs2, dq3Var6.h);
                            }
                        } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.b0 && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
                            this.e0.computeCurrentVelocity(1000, eq3Var.q3);
                            if (motionEvent == null || motionEvent.getAction() == 3) {
                                f = 0.0f;
                                f2 = 0.0f;
                            } else {
                                f = this.e0.getXVelocity();
                                f2 = this.e0.getYVelocity();
                                if (!eq3Var.r3 && Math.abs(f) >= 3000.0f && Math.abs(f) > Math.abs(f2)) {
                                    V(motionEvent, f < 0.0f);
                                }
                            }
                            if (eq3Var.r3) {
                                float x4 = eq3Var.i0[0].getX();
                                eq3Var.l3 = new AnimatorSet();
                                if (eq3Var.i0[1].I) {
                                    eq3Var.p3 = true;
                                    z = true;
                                } else if (eq3Var.o3 != 0.0f) {
                                    float abs3 = Math.abs(f);
                                    boolean z4 = eq3Var.n3;
                                    if (abs3 > 1500.0f) {
                                        z = !z4 ? f >= 0.0f : f <= 0.0f;
                                        eq3Var.p3 = z;
                                    } else {
                                        dq3[] dq3VarArr5 = eq3Var.i0;
                                        if (z4) {
                                            z = dq3VarArr5[1].getX() > ((float) (eq3Var.i0[0].getMeasuredWidth() >> 1));
                                            eq3Var.p3 = z;
                                        } else {
                                            z = dq3VarArr5[0].getX() < ((float) (eq3Var.i0[0].getMeasuredWidth() >> 1));
                                            eq3Var.p3 = z;
                                        }
                                    }
                                } else {
                                    z = Math.abs(x4) < ((float) eq3Var.i0[0].getMeasuredWidth()) / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2));
                                    eq3Var.p3 = z;
                                }
                                Property property = View.TRANSLATION_X;
                                if (z) {
                                    measuredWidth = Math.abs(x4);
                                    boolean z5 = eq3Var.n3;
                                    AnimatorSet animatorSet = eq3Var.l3;
                                    if (z5) {
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(eq3Var.i0[0], (Property<dq3, Float>) property, 0.0f), ObjectAnimator.ofFloat(eq3Var.i0[1], (Property<dq3, Float>) property, r12.getMeasuredWidth()));
                                    } else {
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(eq3Var.i0[0], (Property<dq3, Float>) property, 0.0f), ObjectAnimator.ofFloat(eq3Var.i0[1], (Property<dq3, Float>) property, -r12.getMeasuredWidth()));
                                    }
                                } else {
                                    measuredWidth = eq3Var.i0[0].getMeasuredWidth() - Math.abs(x4);
                                    eq3Var.N5(eq3Var.i0[1].h, true);
                                    boolean z6 = eq3Var.n3;
                                    AnimatorSet animatorSet2 = eq3Var.l3;
                                    if (z6) {
                                        animatorSet2.playTogether(ObjectAnimator.ofFloat(eq3Var.i0[0], (Property<dq3, Float>) property, -r9.getMeasuredWidth()), ObjectAnimator.ofFloat(eq3Var.i0[1], (Property<dq3, Float>) property, 0.0f));
                                    } else {
                                        animatorSet2.playTogether(ObjectAnimator.ofFloat(eq3Var.i0[0], (Property<dq3, Float>) property, r9.getMeasuredWidth()), ObjectAnimator.ofFloat(eq3Var.i0[1], (Property<dq3, Float>) property, 0.0f));
                                    }
                                }
                                eq3Var.l3.setInterpolator(eq3.K4);
                                int measuredWidth2 = getMeasuredWidth();
                                float f4 = measuredWidth2 / 2;
                                float J = (cn.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth2)) * f4) + f4;
                                eq3Var.l3.setDuration(Math.max(v28.f2, Math.min(Math.abs(f) > 0.0f ? Math.round(Math.abs(J / r5) * 1000.0f) << 2 : (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f), 600)));
                                eq3Var.l3.addListener(new xi2((Object) this, (byte) 14));
                                eq3Var.l3.start();
                                eq3Var.m3 = true;
                                eq3Var.r3 = false;
                            } else {
                                eq3Var.s3 = false;
                                aVar = ((e) eq3Var).actionBar;
                                aVar.setEnabled(true);
                                eq3Var.D0.setEnabled(true);
                            }
                            VelocityTracker velocityTracker2 = this.e0;
                            if (velocityTracker2 != null) {
                                velocityTracker2.recycle();
                                this.e0 = null;
                            }
                        }
                        return eq3Var.r3;
                    }
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        eq3 eq3Var = this.i0;
        if (eq3Var.s3 && !eq3Var.r3) {
            onTouchEvent(null);
        }
        super.requestDisallowInterceptTouchEvent(z);
    }
}
