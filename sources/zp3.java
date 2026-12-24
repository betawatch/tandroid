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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class zp3 extends i6b {
    public final Paint a0;
    public int b0;
    public int c0;
    public int d0;
    public VelocityTracker e0;
    public final Rect f0;
    public boolean g0;
    public final tn2 h0;
    public final /* synthetic */ gq3 i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zp3(gq3 gq3Var, Context context) {
        super(context, null);
        this.i0 = gq3Var;
        this.a0 = new Paint(1);
        this.f0 = new Rect();
        this.h0 = new tn2(new ew6(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean R() {
        AnimatorSet animatorSet;
        gq3 gq3Var = this.i0;
        if (!gq3Var.m3) {
            return false;
        }
        boolean z = gq3Var.p3;
        fq3[] fq3VarArr = gq3Var.i0;
        if (!z) {
            if (Math.abs(fq3VarArr[1].getTranslationX()) < 1.0f) {
                gq3Var.i0[0].setTranslationX(r0.getMeasuredWidth() * (gq3Var.n3 ? -1 : 1));
                gq3Var.i0[1].setTranslationX(0.0f);
                gq3Var.r5(true);
                animatorSet = gq3Var.l3;
                if (animatorSet != null) {
                }
                gq3Var.m3 = false;
            }
            return gq3Var.m3;
        }
        if (Math.abs(fq3VarArr[0].getTranslationX()) < 1.0f) {
            gq3Var.i0[0].setTranslationX(0.0f);
            gq3Var.i0[1].setTranslationX(r0[0].getMeasuredWidth() * (gq3Var.n3 ? 1 : -1));
            gq3Var.r5(true);
            animatorSet = gq3Var.l3;
            if (animatorSet != null) {
                animatorSet.cancel();
                gq3Var.l3 = null;
            }
            gq3Var.m3 = false;
        }
        return gq3Var.m3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0028, code lost:
    
        if (r0.a() == false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0036, code lost:
    
        r0 = j38.H2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0033, code lost:
    
        r0 = j38.s3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0031, code lost:
    
        if (l8c.I.o() == false) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void S(Canvas canvas, float f, Rect rect, Paint paint) {
        int i;
        h8c h8cVar;
        h8c h8cVar2;
        int i2;
        h8c h8cVar3;
        if (yxa.f()) {
            gq3 gq3Var = this.i0;
            if (gq3Var.v4 != null) {
                i = ((e) gq3Var).currentAccount;
                h8cVar = ((e) gq3Var).resourceProvider;
                if (fie.d(i, h8cVar)) {
                    h8cVar2 = ((e) gq3Var).resourceProvider;
                    if (h8cVar2 != null) {
                        h8cVar3 = ((e) gq3Var).resourceProvider;
                    }
                    canvas.save();
                    canvas.translate(0.0f, -f);
                    gq3Var.v4.h(rect.left, rect.top + f, rect.right, rect.bottom + f, canvas);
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
        gq3 gq3Var = this.i0;
        aVar = ((e) gq3Var).actionBar;
        float height = aVar.getHeight();
        yo3 yo3Var = gq3Var.K3;
        float f = (yo3Var == null || !yo3Var.c()) ? 0.0f : gq3Var.K3.e;
        if (gq3Var.O) {
            height = rl4.z(1.0f, gq3Var.z3, (1.0f - f) * (1.0f - gq3Var.C1) * cn.M(81.0f), height);
        }
        return (int) rl4.z(1.0f, f, (1.0f - gq3Var.C1) * (1.0f - gq3Var.z3) * cn.M(48.0f), height + gq3Var.X);
    }

    public final int U() {
        gq3 gq3Var = this.i0;
        float f = gq3Var.R;
        yo3 yo3Var = gq3Var.K3;
        return (int) rl4.z(1.0f, gq3Var.C1, rl4.h(1.0f, (yo3Var == null || !yo3Var.c()) ? 0.0f : gq3Var.K3.e, 1.0f - gq3Var.z3, f), -getY());
    }

    public final boolean V(MotionEvent motionEvent, boolean z) {
        a aVar;
        gq3 gq3Var = this.i0;
        up3 up3Var = gq3Var.D0;
        int i = up3Var.o0.get(up3Var.O + (z ? 1 : -1), -1);
        if (i < 0) {
            return false;
        }
        getParent().requestDisallowInterceptTouchEvent(true);
        gq3Var.s3 = false;
        gq3Var.r3 = true;
        this.c0 = (int) (motionEvent.getX() + gq3Var.o3);
        aVar = ((e) gq3Var).actionBar;
        aVar.setEnabled(false);
        gq3Var.D0.setEnabled(false);
        fq3 fq3Var = gq3Var.i0[1];
        fq3Var.h = i;
        fq3Var.setVisibility(0);
        gq3Var.n3 = z;
        gq3Var.r5(false);
        gq3Var.v5(true);
        fq3[] fq3VarArr = gq3Var.i0;
        if (z) {
            fq3VarArr[1].setTranslationX(fq3VarArr[0].getMeasuredWidth());
            return true;
        }
        fq3VarArr[1].setTranslationX(-fq3VarArr[0].getMeasuredWidth());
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
        ka5 ka5Var;
        boolean z;
        boolean z2;
        float f;
        float f2;
        tp3 tp3Var;
        a aVar;
        yo3 yo3Var;
        gq3 gq3Var = this.i0;
        Paint paint = gq3Var.k1;
        ka5Var = ((e) gq3Var).glassEngine;
        ka5Var.g();
        if (gq3Var.U && (((yo3Var = gq3Var.K3) == null || !yo3Var.c()) && gq3Var.z3 == 0.0f)) {
            gq3Var.U = false;
            int i = (gq3Var.F3() && gq3Var.i0[0].s == 0) ? 1 : 0;
            cq3 cq3Var = gq3Var.i0[0].a;
            boolean z3 = gq3Var.V;
            if (z3) {
                if (!gq3Var.g1) {
                    if (i == 0) {
                        gq3Var.V = false;
                        z3 = false;
                    }
                    if (z3) {
                        vp9 O = cq3Var.O(0, false);
                        if (O == null) {
                            gq3Var.V = false;
                        } else {
                            View view = O.a;
                            if (view.getBottom() <= cq3Var.getPaddingTop() - cn.M(81.0f)) {
                                gq3Var.V = false;
                            } else if (view.getTop() >= cq3Var.getPaddingTop()) {
                                gq3Var.V = false;
                            }
                        }
                        if (gq3Var.V) {
                        }
                    }
                }
                i = 0;
            }
            vp9 O2 = cq3Var.O(i, false);
            if (O2 != null) {
                float paddingTop = cq3Var.getPaddingTop() - O2.a.getTop();
                if (paddingTop >= 0.0f) {
                    float f3 = -paddingTop;
                    float f4 = -gq3Var.x3();
                    if (f3 < f4) {
                        f3 = f4;
                    } else if (f3 > 0.0f) {
                        f3 = 0.0f;
                    }
                    gq3Var.e5(f3);
                } else {
                    gq3Var.e5(0.0f);
                }
            } else {
                gq3Var.e5(-gq3Var.x3());
            }
        }
        int T = T();
        z = ((e) gq3Var).inPreviewMode;
        int U = z ? cn.m : U();
        int i2 = T + U;
        gq3Var.K3.setCurrentTop(i2);
        boolean z4 = gq3Var.x3;
        Paint paint2 = this.a0;
        Rect rect = this.f0;
        if (z4) {
            float f5 = gq3Var.C1;
            if (f5 == 1.0f) {
                paint2.setColor(gq3Var.getThemedColor(l8c.X5));
            } else if (f5 == 0.0f && (tp3Var = gq3Var.b0) != null) {
                tp3Var.setTranslationY(gq3Var.B3() + gq3Var.R);
            }
            rect.set(0, U, getMeasuredWidth(), i2 - cn.M(gq3Var.C1 * 2.0f));
            float f6 = gq3Var.C1;
            if (f6 < 0.0f) {
                if (f6 == 1.0f) {
                    paint = paint2;
                }
                S(canvas, 0.0f, rect, paint);
            }
            float f7 = gq3Var.C1;
            if (f7 > 0.0f && f7 < 1.0f) {
                paint2.setColor(gq3Var.getThemedColor(l8c.X5));
                if (!gq3Var.v3 && gq3Var.w3) {
                    rect.set(0, U, getMeasuredWidth(), i2 - cn.M(gq3Var.C1 * 2.0f));
                    S(canvas, 0.0f, rect, paint2);
                }
                tp3 tp3Var2 = gq3Var.b0;
                if (tp3Var2 != null) {
                    aVar = ((e) gq3Var).actionBar;
                    int height = aVar.getHeight();
                    tp3Var2.setTranslationY(gq3Var.B3() + (i2 - (height + (gq3Var.D0 != null ? r10.getMeasuredHeight() : 0))));
                }
            }
        } else {
            z2 = ((e) gq3Var).inPreviewMode;
            if (!z2) {
                if (gq3Var.z3 > 0.0f) {
                    paint2.setColor(gq3Var.getThemedColor(l8c.X5));
                    rect.set(0, Math.max(0, U), getMeasuredWidth(), i2 - cn.M(gq3Var.C1 * 2.0f));
                    S(canvas, 0.0f, rect, paint2);
                } else {
                    rect.set(0, Math.max(0, U), getMeasuredWidth(), i2 - cn.M(gq3Var.C1 * 2.0f));
                    S(canvas, 0.0f, rect, paint);
                }
            }
        }
        gq3Var.C3 = 0.0f;
        gq3Var.B3 = 0.0f;
        float min = 0.0f - Math.min((cn.M(48.0f) + cn.M(gq3Var.O ? 81.0f : 0.0f)) + gq3Var.R, gq3Var.z3 * (cn.M(48.0f) + cn.M(gq3Var.O ? 81.0f : 0.0f)));
        gq3Var.C3 = min;
        gq3Var.B3 = min;
        yo3 yo3Var2 = gq3Var.K3;
        if (yo3Var2 == null || !yo3Var2.c()) {
            tp3 tp3Var3 = gq3Var.b0;
            if (tp3Var3 != null) {
                tp3Var3.setTranslationY(cn.V1(((gq3Var.R + gq3Var.C3) + gq3Var.X) - cn.M(4.0f), -cn.M((gq3Var.O ? 81 : 0) + 48), gq3Var.C1));
            }
            f = 1.0f;
        } else {
            float f8 = gq3Var.K3.e;
            float x3 = gq3Var.C3 - ((gq3Var.x3() + gq3Var.R) * f8);
            gq3Var.C3 = x3;
            gq3Var.B3 = x3;
            f = gq3Var.K0 ? 1.0f - Utilities.i(f8 / 0.5f, 1.0f, 0.0f) : 1.0f;
            up3 up3Var = gq3Var.D0;
            if (up3Var != null && up3Var.getVisibility() == 0) {
                gq3Var.C3 -= (1.0f - gq3Var.r.e) * gq3Var.D0.getMeasuredHeight();
            }
            tp3 tp3Var4 = gq3Var.b0;
            if (tp3Var4 != null) {
                tp3Var4.setTranslationY(gq3Var.B3() + cn.V1(gq3Var.R + gq3Var.C3, -cn.M(gq3Var.O ? 81.0f : 0.0f), f8));
            }
            if (gq3Var.H) {
                float f9 = gq3Var.I ? 0.0f : gq3Var.R;
                f2 = -cn.V1(-f9, f9, gq3Var.K3.e);
            } else {
                f2 = 0.0f;
            }
            gq3Var.i0[0].setTranslationY(f2 - (((gq3Var.O ? cn.M(81.0f) + 0.0f : 0.0f) + cn.M(48.0f)) * gq3Var.K3.e));
        }
        gq3Var.w5();
        gq3Var.L5(f);
        super.dispatchDraw(canvas);
        gq3Var.s3(canvas, i2);
        wb wbVar = gq3Var.O0;
        if (wbVar != null && wbVar.getVisibility() == 0) {
            float alpha = gq3Var.O0.getAlpha();
            wb wbVar2 = gq3Var.O0;
            if (alpha == 1.0f) {
                wbVar2.draw(canvas);
            } else if (wbVar2.getAlpha() != 0.0f) {
                canvas.saveLayerAlpha(gq3Var.O0.getLeft(), gq3Var.O0.getTop(), gq3Var.O0.getRight(), gq3Var.O0.getBottom(), (int) (gq3Var.O0.getAlpha() * 255.0f), 31);
                canvas.translate(gq3Var.O0.getLeft(), gq3Var.O0.getTop());
                gq3Var.O0.draw(canvas);
                canvas.restore();
            }
        }
        if (!gq3Var.a0 && gq3Var.d3 == 0) {
            cn.P(canvas, this, gq3Var.getThemedColor(l8c.X5), gq3Var.p4, 1.0f);
        }
        gq3Var.Z = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return this.h0.a(this, motionEvent) || super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a aVar;
        a aVar2;
        gq3 gq3Var = this.i0;
        if (view == gq3Var.O0) {
            return true;
        }
        fq3[] fq3VarArr = gq3Var.i0;
        if (view == fq3VarArr[0] || ((fq3VarArr.length > 1 && view == fq3VarArr[1]) || view == gq3Var.O1 || view == gq3Var.D0)) {
            canvas.save();
            if (view != gq3Var.O1 && view != gq3Var.D0) {
                canvas.clipRect(0.0f, (-getY()) + U() + T(), getMeasuredWidth(), getMeasuredHeight());
            }
            float f = gq3Var.g4;
            if (f != 1.0f) {
                if (gq3Var.h4) {
                    canvas.translate((1.0f - gq3Var.g4) * cn.M(40.0f) * (-1), 0.0f);
                } else {
                    float d = dg9.d(1.0f, f, 0.05f, 1.0f);
                    canvas.translate((1.0f - gq3Var.g4) * (-cn.M(4.0f)), 0.0f);
                    canvas.scale(d, d, 0.0f, (-getY()) + gq3Var.R + T());
                }
            }
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        aVar = ((e) gq3Var).actionBar;
        if (view != aVar || gq3Var.g4 == 1.0f) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        if (gq3Var.h4) {
            canvas.translate((1.0f - gq3Var.g4) * cn.M(40.0f) * (-1), 0.0f);
        } else {
            float d2 = dg9.d(1.0f, gq3Var.g4, 0.05f, 1.0f);
            canvas.translate((1.0f - gq3Var.g4) * (-cn.M(4.0f)), 0.0f);
            aVar2 = ((e) gq3Var).actionBar;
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

    @Override // i6b, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        pn pnVar = this.i0.I3;
        if (pnVar != null) {
            pnVar.a();
        }
    }

    @Override // i6b, android.view.ViewGroup, android.view.View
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
        up3 up3Var;
        int actionMasked = motionEvent.getActionMasked();
        gq3 gq3Var = this.i0;
        if (actionMasked == 1 || actionMasked == 3) {
            aVar = ((e) gq3Var).actionBar;
            if (aVar.D()) {
                gq3Var.d1 = true;
            }
        }
        return R() || ((up3Var = gq3Var.D0) != null && up3Var.T) || onTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0079  */
    @Override // i6b, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        gq3 gq3Var;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        a aVar;
        vo3 vo3Var;
        vo3 vo3Var2;
        a aVar2;
        a aVar3;
        zp3 zp3Var = this;
        int childCount = zp3Var.getChildCount();
        int J = zp3Var.J();
        int i11 = 0;
        zp3Var.setBottomClip(0);
        int measuredWidth = zp3Var.getMeasuredWidth();
        int measuredHeight = zp3Var.getMeasuredHeight();
        int i12 = 0;
        while (true) {
            gq3Var = zp3Var.i0;
            if (i12 >= childCount) {
                break;
            }
            View childAt = zp3Var.getChildAt(i12);
            if (childAt != null && childAt.getVisibility() != 8) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                int measuredWidth2 = childAt.getMeasuredWidth();
                int measuredHeight2 = childAt.getMeasuredHeight();
                int i13 = layoutParams.gravity;
                if (i13 == -1) {
                    i13 = 51;
                }
                int i14 = i13 & j38.w1;
                int i15 = i13 & 7;
                if (i15 == 1) {
                    i5 = ((measuredWidth - measuredWidth2) / 2) + layoutParams.leftMargin;
                    i6 = layoutParams.rightMargin;
                } else if (i15 != 5) {
                    i7 = layoutParams.leftMargin;
                    if (i14 == 16) {
                        if (i14 == 48) {
                            i10 = layoutParams.topMargin + zp3Var.getPaddingTop();
                        } else if (i14 != 80) {
                            i10 = layoutParams.topMargin;
                        } else {
                            i8 = measuredHeight - measuredHeight2;
                            i9 = layoutParams.bottomMargin;
                        }
                        if (childAt != gq3Var.b0 || childAt == gq3Var.d0 || childAt == (vo3Var2 = gq3Var.I0)) {
                            aVar = ((e) gq3Var).actionBar;
                            i10 = aVar.getMeasuredHeight();
                            if (childAt != gq3Var.b0 && childAt != gq3Var.I0 && childAt != gq3Var.d0) {
                                i10 += cn.M(48.0f);
                            }
                            if (gq3Var.O && childAt == gq3Var.b0) {
                                i10 = cn.M(81.0f) + i10;
                            }
                            vo3Var = gq3Var.I0;
                            if (childAt == vo3Var && vo3Var.getPremiumHint() != null) {
                                gq3Var.I0.getPremiumHint().layout(i7, ds1.h(54.0f, i10, measuredHeight2), i7 + measuredWidth2, gq3Var.I0.getPremiumHint().getMeasuredHeight() + ds1.h(54.0f, i10, measuredHeight2));
                            }
                            if (childAt == gq3Var.b0) {
                                i10 += cn.M(2.0f);
                            }
                        } else if (childAt == gq3Var.G0) {
                            i10 = -cn.M(gq3Var.a);
                        } else if (childAt instanceof ie3) {
                            aVar3 = ((e) gq3Var).actionBar;
                            i10 = aVar3.getMeasuredHeight();
                        } else if (childAt instanceof fq3) {
                            i10 = i11;
                        } else if (childAt == gq3Var.O1 || childAt == gq3Var.P1 || childAt == gq3Var.D0) {
                            aVar2 = ((e) gq3Var).actionBar;
                            i10 = cn.M(48.0f) + aVar2.getMeasuredHeight() + i10;
                        } else if (vo3Var2 != null && vo3Var2.getPremiumHint() == childAt) {
                        }
                        childAt.layout(i7, i10, measuredWidth2 + i7, measuredHeight2 + i10);
                    } else {
                        i8 = ((measuredHeight - measuredHeight2) / 2) + layoutParams.topMargin;
                        i9 = layoutParams.bottomMargin;
                    }
                    i10 = i8 - i9;
                    if (childAt != gq3Var.b0) {
                    }
                    aVar = ((e) gq3Var).actionBar;
                    i10 = aVar.getMeasuredHeight();
                    if (childAt != gq3Var.b0) {
                        i10 += cn.M(48.0f);
                    }
                    if (gq3Var.O) {
                        i10 = cn.M(81.0f) + i10;
                    }
                    vo3Var = gq3Var.I0;
                    if (childAt == vo3Var) {
                        gq3Var.I0.getPremiumHint().layout(i7, ds1.h(54.0f, i10, measuredHeight2), i7 + measuredWidth2, gq3Var.I0.getPremiumHint().getMeasuredHeight() + ds1.h(54.0f, i10, measuredHeight2));
                    }
                    if (childAt == gq3Var.b0) {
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
                if (childAt != gq3Var.b0) {
                }
                aVar = ((e) gq3Var).actionBar;
                i10 = aVar.getMeasuredHeight();
                if (childAt != gq3Var.b0) {
                }
                if (gq3Var.O) {
                }
                vo3Var = gq3Var.I0;
                if (childAt == vo3Var) {
                }
                if (childAt == gq3Var.b0) {
                }
                childAt.layout(i7, i10, measuredWidth2 + i7, measuredHeight2 + i10);
            }
            i12++;
            i11 = 0;
            zp3Var = this;
        }
        np3 np3Var = gq3Var.G0;
        if (np3Var != null) {
            np3Var.setKeyboardHeight(J);
        }
        K();
        gq3Var.C5();
        gq3Var.w5();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        a aVar;
        a aVar2;
        a aVar3;
        a aVar4;
        a aVar5;
        gq3 gq3Var = this.i0;
        byte b = gq3Var.a;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        boolean z = size2 > size;
        setMeasuredDimension(size, size2);
        t7 t7Var = gq3Var.q0;
        if (t7Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) t7Var.getLayoutParams();
            aVar5 = ((e) gq3Var).actionBar;
            layoutParams.topMargin = aVar5.getOccupyStatusBar() ? cn.m : 0;
            layoutParams.height = a.getCurrentActionBarHeight();
        }
        aVar = ((e) gq3Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        int J = J();
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt != null && childAt.getVisibility() != 8) {
                aVar2 = ((e) gq3Var).actionBar;
                if (childAt != aVar2) {
                    if (childAt instanceof ie3) {
                        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
                        int size3 = View.MeasureSpec.getSize(i2);
                        int M = cn.M(10.0f);
                        int M2 = cn.M(2.0f) + size3;
                        aVar4 = ((e) gq3Var).actionBar;
                        childAt.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.max(M, M2 - aVar4.getMeasuredHeight()), TLObject.FLAG_30));
                    } else if (childAt instanceof fq3) {
                        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
                        int M3 = cn.M(2.0f) + size2;
                        if (gq3Var.K3.c()) {
                            if (gq3Var.x) {
                                M3 = cn.M(50.0f) + M3;
                            }
                            if (gq3Var.O) {
                                M3 = cn.M(81.0f) + M3;
                            }
                            M3 = cn.M(48.0f) + M3;
                        }
                        int i4 = M3 + gq3Var.T;
                        if (gq3Var.A3 == null) {
                            childAt.setTranslationY(0.0f);
                        }
                        int i5 = gq3Var.i4 ? (int) (i4 * 0.05f) : 0;
                        childAt.setPadding(childAt.getPaddingLeft(), childAt.getPaddingTop(), childAt.getPaddingRight(), i5);
                        childAt.measure(makeMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.max(cn.M(10.0f), i4 + i5), TLObject.FLAG_30));
                        childAt.setPivotX(childAt.getMeasuredWidth() / 2.0f);
                    } else {
                        np3 np3Var = gq3Var.G0;
                        if (childAt == np3Var) {
                            np3Var.setTranslationY(gq3Var.M0);
                            gq3Var.G0.v0.setKeyboardHeight(J);
                            int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
                            int makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(cn.M(b) + View.MeasureSpec.getSize(i2), TLObject.FLAG_30);
                            gq3Var.j3(true);
                            childAt.measure(makeMeasureSpec3, makeMeasureSpec4);
                            childAt.setPivotX(childAt.getMeasuredWidth() / 2.0f);
                            Rect rect = cn.Q;
                            aVar3 = ((e) gq3Var).actionBar;
                            rect.set(0, (cn.M(b) + aVar3.getMeasuredHeight()) - cn.M(2.0f), childAt.getMeasuredWidth(), childAt.getMeasuredHeight());
                        } else {
                            oo3 oo3Var = gq3Var.G1;
                            if (oo3Var == null || !oo3Var.a1(childAt)) {
                                if (childAt == gq3Var.K3) {
                                    int size4 = View.MeasureSpec.getSize(i2);
                                    int i6 = gq3Var.i4 ? (int) (size4 * 0.05f) : 0;
                                    gq3Var.K3.setTransitionPaddingBottom(i6);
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
            post(new yp3(this, (byte) 1));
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
        hx5 hx5Var;
        up3 up3Var;
        hx5 hx5Var2;
        hx5 hx5Var3;
        hx5 hx5Var4;
        float f;
        float f2;
        a aVar;
        boolean z;
        float measuredWidth;
        int i;
        int i2;
        ee2 ee2Var;
        gq3 gq3Var = this.i0;
        hx5Var = ((e) gq3Var).parentLayout;
        Object[] objArr = 0;
        if (hx5Var != null && (up3Var = gq3Var.D0) != null && !up3Var.n && !gq3Var.o2 && !gq3Var.K3.c()) {
            hx5Var2 = ((e) gq3Var).parentLayout;
            if (!((ActionBarLayout) hx5Var2).i()) {
                hx5Var3 = ((e) gq3Var).parentLayout;
                if (!((ActionBarLayout) hx5Var3).w()) {
                    hx5Var4 = ((e) gq3Var).parentLayout;
                    if (!((ActionBarLayout) hx5Var4).n && (motionEvent == null || gq3Var.r3 || (motionEvent.getY() > T() + U() && ((ee2Var = gq3Var.D1) == null || ee2Var.getVisibility() != 0 || motionEvent.getY() < gq3Var.D1.getY())))) {
                        if (gq3Var.W0 != 3) {
                            i = ((e) gq3Var).currentAccount;
                            if (yxa.m(i) != 5) {
                                i2 = ((e) gq3Var).currentAccount;
                                if (yxa.m(i2) == 2) {
                                    fq3 fq3Var = gq3Var.i0[0];
                                    if (fq3Var != null) {
                                        int i3 = fq3Var.d.h;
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
                            gq3Var.r3 = true;
                            this.b0 = motionEvent.getPointerId(0);
                            int x = (int) motionEvent.getX();
                            this.c0 = x;
                            boolean z2 = gq3Var.n3;
                            fq3[] fq3VarArr = gq3Var.i0;
                            float f3 = x;
                            if (z2) {
                                float translationX = gq3Var.i0[0].getTranslationX() + fq3VarArr[0].getMeasuredWidth();
                                fq3[] fq3VarArr2 = gq3Var.i0;
                                if (f3 < translationX) {
                                    gq3Var.o3 = fq3VarArr2[0].getTranslationX();
                                } else {
                                    fq3 fq3Var2 = fq3VarArr2[0];
                                    fq3 fq3Var3 = fq3VarArr2[1];
                                    fq3VarArr2[0] = fq3Var3;
                                    fq3VarArr2[1] = fq3Var2;
                                    gq3Var.n3 = false;
                                    gq3Var.o3 = fq3Var3.getTranslationX();
                                    gq3Var.D0.j(1.0f, gq3Var.i0[0].h);
                                    gq3Var.D0.j(gq3Var.o3 / r10[0].getMeasuredWidth(), gq3Var.i0[1].h);
                                    gq3Var.v5(true);
                                    gq3Var.i0[0].d.getClass();
                                    gq3Var.i0[1].d.getClass();
                                }
                            } else {
                                float translationX2 = gq3Var.i0[1].getTranslationX() + fq3VarArr[1].getMeasuredWidth();
                                fq3[] fq3VarArr3 = gq3Var.i0;
                                if (f3 < translationX2) {
                                    fq3 fq3Var4 = fq3VarArr3[0];
                                    fq3 fq3Var5 = fq3VarArr3[1];
                                    fq3VarArr3[0] = fq3Var5;
                                    fq3VarArr3[1] = fq3Var4;
                                    gq3Var.n3 = true;
                                    gq3Var.o3 = fq3Var5.getTranslationX();
                                    gq3Var.D0.j(1.0f, gq3Var.i0[0].h);
                                    gq3Var.D0.j((-gq3Var.o3) / r10[0].getMeasuredWidth(), gq3Var.i0[1].h);
                                    gq3Var.v5(true);
                                    gq3Var.i0[0].d.getClass();
                                    gq3Var.i0[1].d.getClass();
                                } else {
                                    gq3Var.o3 = fq3VarArr3[0].getTranslationX();
                                }
                            }
                            gq3Var.l3.removeAllListeners();
                            gq3Var.l3.cancel();
                            gq3Var.m3 = false;
                        } else if (motionEvent != null && motionEvent.getAction() == 0) {
                            gq3Var.o3 = 0.0f;
                        }
                        if (motionEvent != null && motionEvent.getAction() == 0 && !gq3Var.r3 && !gq3Var.s3 && gq3Var.D0.getVisibility() == 0) {
                            this.b0 = motionEvent.getPointerId(0);
                            gq3Var.s3 = true;
                            this.c0 = (int) motionEvent.getX();
                            this.d0 = (int) motionEvent.getY();
                            this.e0.clear();
                        } else if (motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.b0) {
                            int x2 = (int) ((motionEvent.getX() - this.c0) + gq3Var.o3);
                            int abs = Math.abs(((int) motionEvent.getY()) - this.d0);
                            if (gq3Var.r3 && (!gq3Var.n3 ? x2 < 0 : x2 > 0)) {
                                if (!V(motionEvent, x2 < 0)) {
                                    gq3Var.s3 = true;
                                    gq3Var.r3 = false;
                                    gq3Var.i0[0].setTranslationX(0.0f);
                                    gq3Var.i0[1].setTranslationX(gq3Var.n3 ? r6[0].getMeasuredWidth() : -r6[0].getMeasuredWidth());
                                    gq3Var.D0.j(0.0f, gq3Var.i0[1].h);
                                }
                            }
                            if (gq3Var.s3 && !gq3Var.r3) {
                                float d1 = cn.d1(true, 0.3f);
                                int x3 = (int) (motionEvent.getX() - this.c0);
                                if (Math.abs(x3) >= d1 && Math.abs(x3) > abs) {
                                    V(motionEvent, x2 < 0);
                                }
                            } else if (gq3Var.r3) {
                                gq3Var.i0[0].setTranslationX(x2);
                                boolean z3 = gq3Var.n3;
                                fq3[] fq3VarArr4 = gq3Var.i0;
                                if (z3) {
                                    fq3VarArr4[1].setTranslationX(fq3VarArr4[0].getMeasuredWidth() + x2);
                                } else {
                                    fq3VarArr4[1].setTranslationX(x2 - fq3VarArr4[0].getMeasuredWidth());
                                }
                                float abs2 = Math.abs(x2) / gq3Var.i0[0].getMeasuredWidth();
                                fq3 fq3Var6 = gq3Var.i0[1];
                                if (fq3Var6.I && abs2 > 0.3f) {
                                    dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                                    gq3Var.D0.n(gq3Var.i0[1].h);
                                    cn.h3(new yp3(this, objArr == true ? 1 : 0), 200L);
                                    return false;
                                }
                                gq3Var.D0.j(abs2, fq3Var6.h);
                            }
                        } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.b0 && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
                            this.e0.computeCurrentVelocity(1000, gq3Var.q3);
                            if (motionEvent == null || motionEvent.getAction() == 3) {
                                f = 0.0f;
                                f2 = 0.0f;
                            } else {
                                f = this.e0.getXVelocity();
                                f2 = this.e0.getYVelocity();
                                if (!gq3Var.r3 && Math.abs(f) >= 3000.0f && Math.abs(f) > Math.abs(f2)) {
                                    V(motionEvent, f < 0.0f);
                                }
                            }
                            if (gq3Var.r3) {
                                float x4 = gq3Var.i0[0].getX();
                                gq3Var.l3 = new AnimatorSet();
                                if (gq3Var.i0[1].I) {
                                    gq3Var.p3 = true;
                                    z = true;
                                } else if (gq3Var.o3 != 0.0f) {
                                    float abs3 = Math.abs(f);
                                    boolean z4 = gq3Var.n3;
                                    if (abs3 > 1500.0f) {
                                        z = !z4 ? f >= 0.0f : f <= 0.0f;
                                        gq3Var.p3 = z;
                                    } else {
                                        fq3[] fq3VarArr5 = gq3Var.i0;
                                        if (z4) {
                                            z = fq3VarArr5[1].getX() > ((float) (gq3Var.i0[0].getMeasuredWidth() >> 1));
                                            gq3Var.p3 = z;
                                        } else {
                                            z = fq3VarArr5[0].getX() < ((float) (gq3Var.i0[0].getMeasuredWidth() >> 1));
                                            gq3Var.p3 = z;
                                        }
                                    }
                                } else {
                                    z = Math.abs(x4) < ((float) gq3Var.i0[0].getMeasuredWidth()) / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2));
                                    gq3Var.p3 = z;
                                }
                                Property property = View.TRANSLATION_X;
                                if (z) {
                                    measuredWidth = Math.abs(x4);
                                    boolean z5 = gq3Var.n3;
                                    AnimatorSet animatorSet = gq3Var.l3;
                                    if (z5) {
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(gq3Var.i0[0], (Property<fq3, Float>) property, 0.0f), ObjectAnimator.ofFloat(gq3Var.i0[1], (Property<fq3, Float>) property, r12.getMeasuredWidth()));
                                    } else {
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(gq3Var.i0[0], (Property<fq3, Float>) property, 0.0f), ObjectAnimator.ofFloat(gq3Var.i0[1], (Property<fq3, Float>) property, -r12.getMeasuredWidth()));
                                    }
                                } else {
                                    measuredWidth = gq3Var.i0[0].getMeasuredWidth() - Math.abs(x4);
                                    gq3Var.N5(gq3Var.i0[1].h, true);
                                    boolean z6 = gq3Var.n3;
                                    AnimatorSet animatorSet2 = gq3Var.l3;
                                    if (z6) {
                                        animatorSet2.playTogether(ObjectAnimator.ofFloat(gq3Var.i0[0], (Property<fq3, Float>) property, -r9.getMeasuredWidth()), ObjectAnimator.ofFloat(gq3Var.i0[1], (Property<fq3, Float>) property, 0.0f));
                                    } else {
                                        animatorSet2.playTogether(ObjectAnimator.ofFloat(gq3Var.i0[0], (Property<fq3, Float>) property, r9.getMeasuredWidth()), ObjectAnimator.ofFloat(gq3Var.i0[1], (Property<fq3, Float>) property, 0.0f));
                                    }
                                }
                                gq3Var.l3.setInterpolator(gq3.K4);
                                int measuredWidth2 = getMeasuredWidth();
                                float f4 = measuredWidth2 / 2;
                                float J = (cn.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth2)) * f4) + f4;
                                gq3Var.l3.setDuration(Math.max(j38.f2, Math.min(Math.abs(f) > 0.0f ? Math.round(Math.abs(J / r5) * 1000.0f) << 2 : (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f), 600)));
                                gq3Var.l3.addListener(new zi2((Object) this, (byte) 14));
                                gq3Var.l3.start();
                                gq3Var.m3 = true;
                                gq3Var.r3 = false;
                            } else {
                                gq3Var.s3 = false;
                                aVar = ((e) gq3Var).actionBar;
                                aVar.setEnabled(true);
                                gq3Var.D0.setEnabled(true);
                            }
                            VelocityTracker velocityTracker2 = this.e0;
                            if (velocityTracker2 != null) {
                                velocityTracker2.recycle();
                                this.e0 = null;
                            }
                        }
                        return gq3Var.r3;
                    }
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        gq3 gq3Var = this.i0;
        if (gq3Var.s3 && !gq3Var.r3) {
            onTouchEvent(null);
        }
        super.requestDisallowInterceptTouchEvent(z);
    }
}
