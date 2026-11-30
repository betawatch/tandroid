// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
import android.util.Property;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class zj3 extends rqa {
    public final Paint m0;
    public int n0;
    public int o0;
    public int p0;
    public VelocityTracker q0;
    public final Rect r0;
    public boolean s0;
    public final mj2 t0;
    public final /* synthetic */ gk3 u0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zj3(gk3 gk3Var, Context context) {
        super(context, null);
        this.u0 = gk3Var;
        this.m0 = new Paint(1);
        this.r0 = new Rect();
        this.t0 = new mj2(new yj3(this, (byte) 0));
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002e, code lost:
    
        if (r13.a() == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x003c, code lost:
    
        r13 = lq7.H2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0039, code lost:
    
        r13 = lq7.s3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0037, code lost:
    
        if (xrb.I.o() == false) goto L17;
     */
    @Override // rqa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void H(Canvas canvas, float f, Rect rect, Paint paint, boolean z) {
        int i;
        trb trbVar;
        trb trbVar2;
        int i2;
        trb trbVar3;
        if (Build.VERSION.SDK_INT >= 29 && qia.f()) {
            gk3 gk3Var = this.u0;
            if (gk3Var.r4 != null) {
                i = ((e) gk3Var).currentAccount;
                trbVar = ((e) gk3Var).resourceProvider;
                if (cyd.d(i, trbVar)) {
                    trbVar2 = ((e) gk3Var).resourceProvider;
                    if (trbVar2 != null) {
                        trbVar3 = ((e) gk3Var).resourceProvider;
                    }
                    canvas.save();
                    canvas.translate(0.0f, -f);
                    gk3Var.r4.e(rect.left, rect.top + f, rect.right, rect.bottom + f, canvas);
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

    @Override // rqa
    public final void J(Canvas canvas, ArrayList arrayList) {
        mj3 mj3Var;
        ra9 n;
        gk3 gk3Var = this.u0;
        if (gk3Var.s3 && (mj3Var = gk3Var.D0) != null && mj3Var.getVisibility() == 0) {
            mj3 mj3Var2 = gk3Var.D0;
            View[] viewArr = mj3Var2.e;
            for (int i = 0; i < viewArr.length; i++) {
                View view = viewArr[i];
                if (view != null && view.getVisibility() == 0 && (n = umc.n(viewArr[i])) != null) {
                    for (int i2 = 0; i2 < n.getChildCount(); i2++) {
                        View childAt = n.getChildAt(i2);
                        if (childAt.getY() < hl.M(100.0f) + hl.M(203.0f)) {
                            int save = canvas.save();
                            canvas.translate(viewArr[i].getX(), childAt.getY() + n.getY() + viewArr[i].getY() + mj3Var2.getY());
                            childAt.draw(canvas);
                            canvas.restoreToCount(save);
                        }
                    }
                }
            }
        }
    }

    @Override // rqa
    public final void L() {
        n05 n05Var;
        super.L();
        n05Var = ((e) this.u0).glassEngine;
        n05Var.g();
    }

    @Override // rqa
    public final boolean N() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean X() {
        AnimatorSet animatorSet;
        gk3 gk3Var = this.u0;
        if (!gk3Var.j3) {
            return false;
        }
        boolean z = gk3Var.m3;
        fk3[] fk3VarArr = gk3Var.f0;
        if (!z) {
            if (Math.abs(fk3VarArr[1].getTranslationX()) < 1.0f) {
                gk3Var.f0[0].setTranslationX(r0.getMeasuredWidth() * (gk3Var.k3 ? -1 : 1));
                gk3Var.f0[1].setTranslationX(0.0f);
                gk3Var.i5(true);
                animatorSet = gk3Var.i3;
                if (animatorSet != null) {
                }
                gk3Var.j3 = false;
            }
            return gk3Var.j3;
        }
        if (Math.abs(fk3VarArr[0].getTranslationX()) < 1.0f) {
            gk3Var.f0[0].setTranslationX(0.0f);
            gk3Var.f0[1].setTranslationX(r0[0].getMeasuredWidth() * (gk3Var.k3 ? 1 : -1));
            gk3Var.i5(true);
            animatorSet = gk3Var.i3;
            if (animatorSet != null) {
                animatorSet.cancel();
                gk3Var.i3 = null;
            }
            gk3Var.j3 = false;
        }
        return gk3Var.j3;
    }

    public final int Y() {
        a aVar;
        gk3 gk3Var = this.u0;
        aVar = ((e) gk3Var).actionBar;
        float height = aVar.getHeight();
        xi3 xi3Var = gk3Var.H3;
        float f = (xi3Var == null || !xi3Var.c()) ? 0.0f : gk3Var.H3.e;
        if (gk3Var.L) {
            height = se4.A(1.0f, gk3Var.w3, (1.0f - f) * (1.0f - gk3Var.z1) * hl.M(81.0f), height);
        }
        return (int) se4.A(1.0f, f, (1.0f - gk3Var.z1) * (1.0f - gk3Var.w3) * hl.M(48.0f), height + gk3Var.U);
    }

    public final int Z() {
        gk3 gk3Var = this.u0;
        float f = gk3Var.O;
        xi3 xi3Var = gk3Var.H3;
        return (int) se4.A(1.0f, gk3Var.z1, se4.z(1.0f, (xi3Var == null || !xi3Var.c()) ? 0.0f : gk3Var.H3.e, 1.0f - gk3Var.w3, f), -getY());
    }

    public final boolean a0(MotionEvent motionEvent, boolean z) {
        a aVar;
        gk3 gk3Var = this.u0;
        tj3 tj3Var = gk3Var.A0;
        int i = tj3Var.l0.get(tj3Var.L + (z ? 1 : -1), -1);
        if (i < 0) {
            return false;
        }
        getParent().requestDisallowInterceptTouchEvent(true);
        gk3Var.p3 = false;
        gk3Var.o3 = true;
        this.o0 = (int) (motionEvent.getX() + gk3Var.l3);
        aVar = ((e) gk3Var).actionBar;
        aVar.setEnabled(false);
        gk3Var.A0.setEnabled(false);
        fk3 fk3Var = gk3Var.f0[1];
        fk3Var.h = i;
        fk3Var.setVisibility(0);
        gk3Var.k3 = z;
        gk3Var.i5(false);
        gk3Var.m5(true);
        fk3[] fk3VarArr = gk3Var.f0;
        if (z) {
            fk3VarArr[1].setTranslationX(fk3VarArr[0].getMeasuredWidth());
            return true;
        }
        fk3VarArr[1].setTranslationX(-fk3VarArr[0].getMeasuredWidth());
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x007b, code lost:
    
        if (r1 == 1) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:122:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0360  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0200  */
    @Override // rqa, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        n05 n05Var;
        boolean z;
        float f;
        boolean z2;
        Canvas canvas2;
        xi3 xi3Var;
        sj3 sj3Var;
        float f2;
        tb tbVar;
        float alpha;
        float f3;
        sj3 sj3Var2;
        float f4;
        a aVar;
        xi3 xi3Var2;
        gk3 gk3Var = this.u0;
        Paint paint = gk3Var.h1;
        n05Var = ((e) gk3Var).glassEngine;
        n05Var.g();
        if (gk3Var.R && (((xi3Var2 = gk3Var.H3) == null || !xi3Var2.c()) && gk3Var.w3 == 0.0f)) {
            gk3Var.R = false;
            int i = (gk3Var.x3() && gk3Var.f0[0].s == 0) ? 1 : 0;
            ck3 ck3Var = gk3Var.f0[0].a;
            boolean z3 = gk3Var.S;
            if (z3) {
                if (!gk3Var.d1) {
                    if (i == 0) {
                        gk3Var.S = false;
                        z3 = false;
                    }
                    if (z3) {
                        ub9 M = ck3Var.M(0, false);
                        if (M == null) {
                            gk3Var.S = false;
                        } else {
                            View view = M.a;
                            if (view.getBottom() <= ck3Var.getPaddingTop() - hl.M(81.0f)) {
                                gk3Var.S = false;
                            } else if (view.getTop() >= ck3Var.getPaddingTop()) {
                                gk3Var.S = false;
                            }
                        }
                        if (gk3Var.S) {
                        }
                    }
                }
                i = 0;
            }
            ub9 M2 = ck3Var.M(i, false);
            if (M2 != null) {
                float paddingTop = ck3Var.getPaddingTop() - M2.a.getTop();
                if (paddingTop >= 0.0f) {
                    float f5 = -paddingTop;
                    float f6 = -gk3Var.p3();
                    if (f5 < f6) {
                        f5 = f6;
                    } else if (f5 > 0.0f) {
                        f5 = 0.0f;
                    }
                    gk3Var.V4(f5);
                } else {
                    gk3Var.V4(0.0f);
                }
            } else {
                gk3Var.V4(-gk3Var.p3());
            }
        }
        int Y = Y();
        z = ((e) gk3Var).inPreviewMode;
        int Z = z ? hl.m : Z();
        int i2 = Z + Y;
        gk3Var.H3.setCurrentTop(i2);
        boolean z4 = gk3Var.u3;
        Rect rect = this.r0;
        Paint paint2 = this.m0;
        if (z4) {
            float f7 = gk3Var.z1;
            if (f7 == 1.0f) {
                paint2.setColor(gk3Var.getThemedColor(xrb.d6));
            } else if (f7 == 0.0f && (sj3Var2 = gk3Var.Y) != null) {
                sj3Var2.setTranslationY(gk3Var.t3() + gk3Var.O);
            }
            rect.set(0, Z, getMeasuredWidth(), i2 - hl.M(gk3Var.z1 * 2.0f));
            float f8 = gk3Var.z1;
            if (f8 < 0.0f) {
                if (f8 == 1.0f) {
                    paint = paint2;
                }
                f4 = 2.0f;
                f = 1.0f;
                H(canvas, 0.0f, this.r0, paint, true);
            } else {
                f4 = 2.0f;
                f = 1.0f;
            }
            float f9 = gk3Var.z1;
            if (f9 > 0.0f && f9 < f) {
                paint2.setColor(gk3Var.getThemedColor(xrb.d6));
                if (!gk3Var.s3 && gk3Var.t3) {
                    rect.set(0, Z, getMeasuredWidth(), i2 - hl.M(gk3Var.z1 * f4));
                    H(canvas, 0.0f, this.r0, paint2, true);
                }
                sj3 sj3Var3 = gk3Var.Y;
                if (sj3Var3 != null) {
                    aVar = ((e) gk3Var).actionBar;
                    int height = aVar.getHeight();
                    sj3Var3.setTranslationY(gk3Var.t3() + (i2 - (height + (gk3Var.A0 != null ? r3.getMeasuredHeight() : 0))));
                }
            }
        } else {
            f = 1.0f;
            z2 = ((e) gk3Var).inPreviewMode;
            if (!z2) {
                if (gk3Var.w3 > 0.0f) {
                    paint2.setColor(gk3Var.getThemedColor(xrb.d6));
                    rect.set(0, Math.max(0, Z), getMeasuredWidth(), i2 - hl.M(gk3Var.z1 * 2.0f));
                    canvas2 = canvas;
                    H(canvas2, 0.0f, this.r0, paint2, true);
                } else {
                    rect.set(0, Math.max(0, Z), getMeasuredWidth(), i2 - hl.M(gk3Var.z1 * 2.0f));
                    canvas2 = canvas;
                    H(canvas2, 0.0f, this.r0, paint, true);
                }
                gk3Var.z3 = 0.0f;
                gk3Var.y3 = 0.0f;
                float min = 0.0f - Math.min((hl.M(48.0f) + hl.M(!gk3Var.L ? 81.0f : 0.0f)) + gk3Var.O, gk3Var.w3 * (hl.M(48.0f) + hl.M(!gk3Var.L ? 81.0f : 0.0f)));
                gk3Var.z3 = min;
                gk3Var.y3 = min;
                xi3Var = gk3Var.H3;
                if (xi3Var == null && xi3Var.c()) {
                    float f10 = gk3Var.H3.e;
                    float p3 = gk3Var.z3 - ((gk3Var.p3() + gk3Var.O) * f10);
                    gk3Var.z3 = p3;
                    gk3Var.y3 = p3;
                    float i3 = gk3Var.H0 ? f - Utilities.i(f10 / 0.5f, f, 0.0f) : f;
                    tj3 tj3Var = gk3Var.A0;
                    if (tj3Var != null && tj3Var.getVisibility() == 0) {
                        gk3Var.z3 -= (f - gk3Var.r.e) * gk3Var.A0.getMeasuredHeight();
                    }
                    sj3 sj3Var4 = gk3Var.Y;
                    if (sj3Var4 != null) {
                        sj3Var4.setTranslationY(gk3Var.t3() + hl.S1(gk3Var.O + gk3Var.z3, -hl.M(gk3Var.L ? 81.0f : 0.0f), f10));
                    }
                    if (gk3Var.E) {
                        float f11 = gk3Var.F ? 0.0f : gk3Var.O;
                        f3 = -hl.S1(-f11, f11, gk3Var.H3.e);
                    } else {
                        f3 = 0.0f;
                    }
                    gk3Var.f0[0].setTranslationY(f3 - (((gk3Var.L ? hl.M(81.0f) + 0.0f : 0.0f) + hl.M(48.0f)) * gk3Var.H3.e));
                    f2 = i3;
                } else {
                    sj3Var = gk3Var.Y;
                    if (sj3Var != null) {
                        sj3Var.setTranslationY(hl.S1(((gk3Var.O + gk3Var.z3) + gk3Var.U) - hl.M(4.0f), -hl.M((gk3Var.L ? 81 : 0) + 48), gk3Var.z1));
                    }
                    f2 = f;
                }
                gk3Var.n5();
                gk3Var.C5(f2);
                super.dispatchDraw(canvas);
                gk3Var.k3(canvas2, i2);
                tbVar = gk3Var.L0;
                if (tbVar != null && tbVar.getVisibility() == 0) {
                    alpha = gk3Var.L0.getAlpha();
                    tb tbVar2 = gk3Var.L0;
                    if (alpha != f) {
                        tbVar2.draw(canvas2);
                    } else if (tbVar2.getAlpha() != 0.0f) {
                        Canvas canvas3 = canvas2;
                        canvas3.saveLayerAlpha(gk3Var.L0.getLeft(), gk3Var.L0.getTop(), gk3Var.L0.getRight(), gk3Var.L0.getBottom(), (int) (gk3Var.L0.getAlpha() * 255.0f), 31);
                        canvas2 = canvas3;
                        canvas2.translate(gk3Var.L0.getLeft(), gk3Var.L0.getTop());
                        gk3Var.L0.draw(canvas2);
                        canvas2.restore();
                    }
                }
                if (!gk3Var.X && gk3Var.a3 == 0) {
                    hl.P(canvas2, this, gk3Var.getThemedColor(xrb.d6), gk3Var.m4, f);
                }
                gk3Var.W = true;
            }
        }
        canvas2 = canvas;
        gk3Var.z3 = 0.0f;
        gk3Var.y3 = 0.0f;
        float min2 = 0.0f - Math.min((hl.M(48.0f) + hl.M(!gk3Var.L ? 81.0f : 0.0f)) + gk3Var.O, gk3Var.w3 * (hl.M(48.0f) + hl.M(!gk3Var.L ? 81.0f : 0.0f)));
        gk3Var.z3 = min2;
        gk3Var.y3 = min2;
        xi3Var = gk3Var.H3;
        if (xi3Var == null) {
        }
        sj3Var = gk3Var.Y;
        if (sj3Var != null) {
        }
        f2 = f;
        gk3Var.n5();
        gk3Var.C5(f2);
        super.dispatchDraw(canvas);
        gk3Var.k3(canvas2, i2);
        tbVar = gk3Var.L0;
        if (tbVar != null) {
            alpha = gk3Var.L0.getAlpha();
            tb tbVar22 = gk3Var.L0;
            if (alpha != f) {
            }
        }
        if (!gk3Var.X) {
            hl.P(canvas2, this, gk3Var.getThemedColor(xrb.d6), gk3Var.m4, f);
        }
        gk3Var.W = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return this.t0.a(this, motionEvent) || super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a aVar;
        a aVar2;
        gk3 gk3Var = this.u0;
        if (view == gk3Var.L0) {
            return true;
        }
        if (rqa.l0) {
            return super.drawChild(canvas, view, j);
        }
        fk3[] fk3VarArr = gk3Var.f0;
        if (view == fk3VarArr[0] || ((fk3VarArr.length > 1 && view == fk3VarArr[1]) || view == gk3Var.L1 || view == gk3Var.A0)) {
            canvas.save();
            if (view != gk3Var.L1 && view != gk3Var.A0) {
                canvas.clipRect(0.0f, (-getY()) + Z() + Y(), getMeasuredWidth(), getMeasuredHeight());
            }
            float f = gk3Var.d4;
            if (f != 1.0f) {
                if (gk3Var.e4) {
                    canvas.translate((1.0f - gk3Var.d4) * hl.M(40.0f) * (-1), 0.0f);
                } else {
                    float B = uv6.B(1.0f, f, 0.05f, 1.0f);
                    canvas.translate((1.0f - gk3Var.d4) * (-hl.M(4.0f)), 0.0f);
                    canvas.scale(B, B, 0.0f, (-getY()) + gk3Var.O + Y());
                }
            }
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        aVar = ((e) gk3Var).actionBar;
        if (view != aVar || gk3Var.d4 == 1.0f) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        if (gk3Var.e4) {
            canvas.translate((1.0f - gk3Var.d4) * hl.M(40.0f) * (-1), 0.0f);
        } else {
            float B2 = uv6.B(1.0f, gk3Var.d4, 0.05f, 1.0f);
            canvas.translate((1.0f - gk3Var.d4) * (-hl.M(4.0f)), 0.0f);
            aVar2 = ((e) gk3Var).actionBar;
            canvas.scale(B2, B2, 0.0f, (a.getCurrentActionBarHeight() / 2.0f) + (aVar2.getOccupyStatusBar() ? hl.m : 0));
        }
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild2;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // rqa, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ul ulVar = this.u0.F3;
        if (ulVar != null) {
            ulVar.a();
        }
    }

    @Override // rqa, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ul ulVar = this.u0.F3;
        if (ulVar != null) {
            ulVar.b();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        a aVar;
        tj3 tj3Var;
        int actionMasked = motionEvent.getActionMasked();
        gk3 gk3Var = this.u0;
        if (actionMasked == 1 || actionMasked == 3) {
            aVar = ((e) gk3Var).actionBar;
            if (aVar.y()) {
                gk3Var.a1 = true;
            }
        }
        return X() || ((tj3Var = gk3Var.A0) != null && tj3Var.Q) || onTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0079  */
    @Override // rqa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        gk3 gk3Var;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        a aVar;
        ui3 ui3Var;
        ui3 ui3Var2;
        a aVar2;
        a aVar3;
        zj3 zj3Var = this;
        int childCount = zj3Var.getChildCount();
        int Q = zj3Var.Q();
        int i11 = 0;
        zj3Var.setBottomClip(0);
        int measuredWidth = zj3Var.getMeasuredWidth();
        int measuredHeight = zj3Var.getMeasuredHeight();
        int i12 = 0;
        while (true) {
            gk3Var = zj3Var.u0;
            if (i12 >= childCount) {
                break;
            }
            View childAt = zj3Var.getChildAt(i12);
            if (childAt != null && childAt.getVisibility() != 8) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                int measuredWidth2 = childAt.getMeasuredWidth();
                int measuredHeight2 = childAt.getMeasuredHeight();
                int i13 = layoutParams.gravity;
                if (i13 == -1) {
                    i13 = 51;
                }
                int i14 = i13 & lq7.w1;
                int i15 = i13 & 7;
                if (i15 == 1) {
                    i5 = ((measuredWidth - measuredWidth2) / 2) + layoutParams.leftMargin;
                    i6 = layoutParams.rightMargin;
                } else if (i15 != 5) {
                    i7 = layoutParams.leftMargin;
                    if (i14 == 16) {
                        if (i14 == 48) {
                            i10 = layoutParams.topMargin + zj3Var.getPaddingTop();
                        } else if (i14 != 80) {
                            i10 = layoutParams.topMargin;
                        } else {
                            i8 = measuredHeight - measuredHeight2;
                            i9 = layoutParams.bottomMargin;
                        }
                        if (childAt != gk3Var.Y || childAt == gk3Var.a0 || childAt == (ui3Var2 = gk3Var.F0)) {
                            aVar = ((e) gk3Var).actionBar;
                            i10 = aVar.getMeasuredHeight();
                            if (childAt != gk3Var.Y && childAt != gk3Var.F0 && childAt != gk3Var.a0) {
                                i10 += hl.M(48.0f);
                            }
                            if (gk3Var.L && childAt == gk3Var.Y) {
                                i10 = hl.M(81.0f) + i10;
                            }
                            ui3Var = gk3Var.F0;
                            if (childAt == ui3Var && ui3Var.getPremiumHint() != null) {
                                gk3Var.F0.getPremiumHint().layout(i7, b00.A(54.0f, i10, measuredHeight2), i7 + measuredWidth2, gk3Var.F0.getPremiumHint().getMeasuredHeight() + b00.A(54.0f, i10, measuredHeight2));
                            }
                            if (childAt == gk3Var.Y) {
                                i10 += hl.M(2.0f);
                            }
                        } else if (childAt == gk3Var.D0) {
                            i10 = -hl.M(gk3Var.a);
                        } else if (childAt instanceof p93) {
                            aVar3 = ((e) gk3Var).actionBar;
                            i10 = aVar3.getMeasuredHeight();
                        } else if (childAt instanceof fk3) {
                            i10 = i11;
                        } else if (childAt == gk3Var.L1 || childAt == gk3Var.M1 || childAt == gk3Var.A0) {
                            aVar2 = ((e) gk3Var).actionBar;
                            i10 = hl.M(48.0f) + aVar2.getMeasuredHeight() + i10;
                        } else if (ui3Var2 != null && ui3Var2.getPremiumHint() == childAt) {
                        }
                        childAt.layout(i7, i10, measuredWidth2 + i7, measuredHeight2 + i10);
                    } else {
                        i8 = ((measuredHeight - measuredHeight2) / 2) + layoutParams.topMargin;
                        i9 = layoutParams.bottomMargin;
                    }
                    i10 = i8 - i9;
                    if (childAt != gk3Var.Y) {
                    }
                    aVar = ((e) gk3Var).actionBar;
                    i10 = aVar.getMeasuredHeight();
                    if (childAt != gk3Var.Y) {
                        i10 += hl.M(48.0f);
                    }
                    if (gk3Var.L) {
                        i10 = hl.M(81.0f) + i10;
                    }
                    ui3Var = gk3Var.F0;
                    if (childAt == ui3Var) {
                        gk3Var.F0.getPremiumHint().layout(i7, b00.A(54.0f, i10, measuredHeight2), i7 + measuredWidth2, gk3Var.F0.getPremiumHint().getMeasuredHeight() + b00.A(54.0f, i10, measuredHeight2));
                    }
                    if (childAt == gk3Var.Y) {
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
                if (childAt != gk3Var.Y) {
                }
                aVar = ((e) gk3Var).actionBar;
                i10 = aVar.getMeasuredHeight();
                if (childAt != gk3Var.Y) {
                }
                if (gk3Var.L) {
                }
                ui3Var = gk3Var.F0;
                if (childAt == ui3Var) {
                }
                if (childAt == gk3Var.Y) {
                }
                childAt.layout(i7, i10, measuredWidth2 + i7, measuredHeight2 + i10);
            }
            i12++;
            i11 = 0;
            zj3Var = this;
        }
        mj3 mj3Var = gk3Var.D0;
        if (mj3Var != null) {
            mj3Var.setKeyboardHeight(Q);
        }
        R();
        gk3Var.t5();
        gk3Var.n5();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        a aVar;
        a aVar2;
        a aVar3;
        a aVar4;
        a aVar5;
        gk3 gk3Var = this.u0;
        byte b = gk3Var.a;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        boolean z = size2 > size;
        setMeasuredDimension(size, size2);
        r7 r7Var = gk3Var.n0;
        if (r7Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) r7Var.getLayoutParams();
            aVar5 = ((e) gk3Var).actionBar;
            layoutParams.topMargin = aVar5.getOccupyStatusBar() ? hl.m : 0;
            layoutParams.height = a.getCurrentActionBarHeight();
        }
        aVar = ((e) gk3Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        int Q = Q();
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt != null && childAt.getVisibility() != 8) {
                aVar2 = ((e) gk3Var).actionBar;
                if (childAt != aVar2) {
                    if (childAt instanceof p93) {
                        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
                        int size3 = View.MeasureSpec.getSize(i2);
                        int M = hl.M(10.0f);
                        int M2 = hl.M(2.0f) + size3;
                        aVar4 = ((e) gk3Var).actionBar;
                        childAt.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.max(M, M2 - aVar4.getMeasuredHeight()), TLObject.FLAG_30));
                    } else if (childAt instanceof fk3) {
                        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
                        int M3 = hl.M(2.0f) + size2;
                        if (gk3Var.H3.c()) {
                            if (gk3Var.x) {
                                M3 = hl.M(50.0f) + M3;
                            }
                            if (gk3Var.L) {
                                M3 = hl.M(81.0f) + M3;
                            }
                            M3 = hl.M(48.0f) + M3;
                        }
                        int i4 = M3 + gk3Var.Q;
                        if (gk3Var.x3 == null) {
                            childAt.setTranslationY(0.0f);
                        }
                        int i5 = gk3Var.f4 ? (int) (i4 * 0.05f) : 0;
                        childAt.setPadding(childAt.getPaddingLeft(), childAt.getPaddingTop(), childAt.getPaddingRight(), i5);
                        childAt.measure(makeMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.max(hl.M(10.0f), i4 + i5), TLObject.FLAG_30));
                        childAt.setPivotX(childAt.getMeasuredWidth() / 2.0f);
                    } else {
                        mj3 mj3Var = gk3Var.D0;
                        if (childAt == mj3Var) {
                            mj3Var.setTranslationY(gk3Var.J0);
                            gk3Var.D0.s0.setKeyboardHeight(Q);
                            int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
                            int makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(hl.M(b) + View.MeasureSpec.getSize(i2), TLObject.FLAG_30);
                            gk3Var.b3(true);
                            childAt.measure(makeMeasureSpec3, makeMeasureSpec4);
                            childAt.setPivotX(childAt.getMeasuredWidth() / 2.0f);
                            Rect rect = hl.Q;
                            aVar3 = ((e) gk3Var).actionBar;
                            rect.set(0, (hl.M(b) + aVar3.getMeasuredHeight()) - hl.M(2.0f), childAt.getMeasuredWidth(), childAt.getMeasuredHeight());
                        } else {
                            ni3 ni3Var = gk3Var.D1;
                            if (ni3Var == null || !ni3Var.V0(childAt)) {
                                if (childAt == gk3Var.H3) {
                                    int size4 = View.MeasureSpec.getSize(i2);
                                    int i6 = gk3Var.f4 ? (int) (size4 * 0.05f) : 0;
                                    gk3Var.H3.setTransitionPaddingBottom(i6);
                                    childAt.measure(i, View.MeasureSpec.makeMeasureSpec(Math.max(hl.M(10.0f), size4 + i6), TLObject.FLAG_30));
                                } else {
                                    measureChildWithMargins(childAt, i, 0, i2, 0);
                                }
                            } else if (!hl.E) {
                                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                            } else if (hl.P1()) {
                                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(hl.M(320.0f), getPaddingTop() + (size2 - hl.m)), TLObject.FLAG_30));
                            } else {
                                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (size2 - hl.m), TLObject.FLAG_30));
                            }
                        }
                    }
                }
            }
        }
        if (z != this.s0) {
            post(new xj3(this, (byte) 1));
            this.s0 = z;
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
        zm5 zm5Var;
        tj3 tj3Var;
        zm5 zm5Var2;
        zm5 zm5Var3;
        zm5 zm5Var4;
        float f;
        float f2;
        a aVar;
        boolean z;
        float measuredWidth;
        int i;
        int i2;
        ha2 ha2Var;
        gk3 gk3Var = this.u0;
        zm5Var = ((e) gk3Var).parentLayout;
        Object[] objArr = 0;
        if (zm5Var != null && (tj3Var = gk3Var.A0) != null && !tj3Var.n && !gk3Var.l2 && !gk3Var.H3.c()) {
            zm5Var2 = ((e) gk3Var).parentLayout;
            if (!((ActionBarLayout) zm5Var2).h()) {
                zm5Var3 = ((e) gk3Var).parentLayout;
                if (!((ActionBarLayout) zm5Var3).w()) {
                    zm5Var4 = ((e) gk3Var).parentLayout;
                    if (!((ActionBarLayout) zm5Var4).n && (motionEvent == null || gk3Var.o3 || (motionEvent.getY() > Y() + Z() && ((ha2Var = gk3Var.A1) == null || ha2Var.getVisibility() != 0 || motionEvent.getY() < gk3Var.A1.getY())))) {
                        if (gk3Var.T0 != 3) {
                            i = ((e) gk3Var).currentAccount;
                            if (qia.m(i) != 5) {
                                i2 = ((e) gk3Var).currentAccount;
                                if (qia.m(i2) == 2) {
                                    fk3 fk3Var = gk3Var.f0[0];
                                    if (fk3Var != null) {
                                        int i3 = fk3Var.d.h;
                                        if (i3 != 7) {
                                        }
                                    }
                                }
                            }
                        }
                        if (motionEvent != null) {
                            VelocityTracker velocityTracker = this.q0;
                            if (velocityTracker == null) {
                                velocityTracker = VelocityTracker.obtain();
                                this.q0 = velocityTracker;
                            }
                            velocityTracker.addMovement(motionEvent);
                        }
                        if (motionEvent != null && motionEvent.getAction() == 0 && X()) {
                            gk3Var.o3 = true;
                            this.n0 = motionEvent.getPointerId(0);
                            int x = (int) motionEvent.getX();
                            this.o0 = x;
                            boolean z2 = gk3Var.k3;
                            fk3[] fk3VarArr = gk3Var.f0;
                            float f3 = x;
                            if (z2) {
                                float translationX = gk3Var.f0[0].getTranslationX() + fk3VarArr[0].getMeasuredWidth();
                                fk3[] fk3VarArr2 = gk3Var.f0;
                                if (f3 < translationX) {
                                    gk3Var.l3 = fk3VarArr2[0].getTranslationX();
                                } else {
                                    fk3 fk3Var2 = fk3VarArr2[0];
                                    fk3 fk3Var3 = fk3VarArr2[1];
                                    fk3VarArr2[0] = fk3Var3;
                                    fk3VarArr2[1] = fk3Var2;
                                    gk3Var.k3 = false;
                                    gk3Var.l3 = fk3Var3.getTranslationX();
                                    gk3Var.A0.j(1.0f, gk3Var.f0[0].h);
                                    gk3Var.A0.j(gk3Var.l3 / r10[0].getMeasuredWidth(), gk3Var.f0[1].h);
                                    gk3Var.m5(true);
                                    gk3Var.f0[0].d.getClass();
                                    gk3Var.f0[1].d.getClass();
                                }
                            } else {
                                float translationX2 = gk3Var.f0[1].getTranslationX() + fk3VarArr[1].getMeasuredWidth();
                                fk3[] fk3VarArr3 = gk3Var.f0;
                                if (f3 < translationX2) {
                                    fk3 fk3Var4 = fk3VarArr3[0];
                                    fk3 fk3Var5 = fk3VarArr3[1];
                                    fk3VarArr3[0] = fk3Var5;
                                    fk3VarArr3[1] = fk3Var4;
                                    gk3Var.k3 = true;
                                    gk3Var.l3 = fk3Var5.getTranslationX();
                                    gk3Var.A0.j(1.0f, gk3Var.f0[0].h);
                                    gk3Var.A0.j((-gk3Var.l3) / r10[0].getMeasuredWidth(), gk3Var.f0[1].h);
                                    gk3Var.m5(true);
                                    gk3Var.f0[0].d.getClass();
                                    gk3Var.f0[1].d.getClass();
                                } else {
                                    gk3Var.l3 = fk3VarArr3[0].getTranslationX();
                                }
                            }
                            gk3Var.i3.removeAllListeners();
                            gk3Var.i3.cancel();
                            gk3Var.j3 = false;
                        } else if (motionEvent != null && motionEvent.getAction() == 0) {
                            gk3Var.l3 = 0.0f;
                        }
                        if (motionEvent != null && motionEvent.getAction() == 0 && !gk3Var.o3 && !gk3Var.p3 && gk3Var.A0.getVisibility() == 0 && (!gk3Var.X || !gk3Var.getMessagesController().E3())) {
                            this.n0 = motionEvent.getPointerId(0);
                            gk3Var.p3 = true;
                            this.o0 = (int) motionEvent.getX();
                            this.p0 = (int) motionEvent.getY();
                            this.q0.clear();
                        } else if (motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.n0) {
                            int x2 = (int) ((motionEvent.getX() - this.o0) + gk3Var.l3);
                            int abs = Math.abs(((int) motionEvent.getY()) - this.p0);
                            if (gk3Var.o3 && (!gk3Var.k3 ? x2 < 0 : x2 > 0)) {
                                if (!a0(motionEvent, x2 < 0)) {
                                    gk3Var.p3 = true;
                                    gk3Var.o3 = false;
                                    gk3Var.f0[0].setTranslationX(0.0f);
                                    gk3Var.f0[1].setTranslationX(gk3Var.k3 ? r6[0].getMeasuredWidth() : -r6[0].getMeasuredWidth());
                                    gk3Var.A0.j(0.0f, gk3Var.f0[1].h);
                                }
                            }
                            if (gk3Var.p3 && !gk3Var.o3) {
                                float a1 = hl.a1(true, 0.3f);
                                int x3 = (int) (motionEvent.getX() - this.o0);
                                if (Math.abs(x3) >= a1 && Math.abs(x3) > abs) {
                                    a0(motionEvent, x2 < 0);
                                }
                            } else if (gk3Var.o3) {
                                gk3Var.f0[0].setTranslationX(x2);
                                boolean z3 = gk3Var.k3;
                                fk3[] fk3VarArr4 = gk3Var.f0;
                                if (z3) {
                                    fk3VarArr4[1].setTranslationX(fk3VarArr4[0].getMeasuredWidth() + x2);
                                } else {
                                    fk3VarArr4[1].setTranslationX(x2 - fk3VarArr4[0].getMeasuredWidth());
                                }
                                float abs2 = Math.abs(x2) / gk3Var.f0[0].getMeasuredWidth();
                                fk3 fk3Var6 = gk3Var.f0[1];
                                if (fk3Var6.F && abs2 > 0.3f) {
                                    dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                                    gk3Var.A0.n(gk3Var.f0[1].h);
                                    hl.e3(new xj3(this, objArr == true ? 1 : 0), 200L);
                                    return false;
                                }
                                gk3Var.A0.j(abs2, fk3Var6.h);
                            }
                        } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.n0 && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
                            this.q0.computeCurrentVelocity(1000, gk3Var.n3);
                            if (motionEvent == null || motionEvent.getAction() == 3) {
                                f = 0.0f;
                                f2 = 0.0f;
                            } else {
                                f = this.q0.getXVelocity();
                                f2 = this.q0.getYVelocity();
                                if (!gk3Var.o3 && Math.abs(f) >= 3000.0f && Math.abs(f) > Math.abs(f2)) {
                                    a0(motionEvent, f < 0.0f);
                                }
                            }
                            if (gk3Var.o3) {
                                float x4 = gk3Var.f0[0].getX();
                                gk3Var.i3 = new AnimatorSet();
                                if (gk3Var.f0[1].F) {
                                    gk3Var.m3 = true;
                                    z = true;
                                } else if (gk3Var.l3 != 0.0f) {
                                    float abs3 = Math.abs(f);
                                    boolean z4 = gk3Var.k3;
                                    if (abs3 > 1500.0f) {
                                        z = !z4 ? f >= 0.0f : f <= 0.0f;
                                        gk3Var.m3 = z;
                                    } else {
                                        fk3[] fk3VarArr5 = gk3Var.f0;
                                        if (z4) {
                                            z = fk3VarArr5[1].getX() > ((float) (gk3Var.f0[0].getMeasuredWidth() >> 1));
                                            gk3Var.m3 = z;
                                        } else {
                                            z = fk3VarArr5[0].getX() < ((float) (gk3Var.f0[0].getMeasuredWidth() >> 1));
                                            gk3Var.m3 = z;
                                        }
                                    }
                                } else {
                                    z = Math.abs(x4) < ((float) gk3Var.f0[0].getMeasuredWidth()) / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2));
                                    gk3Var.m3 = z;
                                }
                                Property property = View.TRANSLATION_X;
                                if (z) {
                                    measuredWidth = Math.abs(x4);
                                    boolean z5 = gk3Var.k3;
                                    AnimatorSet animatorSet = gk3Var.i3;
                                    if (z5) {
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(gk3Var.f0[0], (Property<fk3, Float>) property, 0.0f), ObjectAnimator.ofFloat(gk3Var.f0[1], (Property<fk3, Float>) property, r12.getMeasuredWidth()));
                                    } else {
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(gk3Var.f0[0], (Property<fk3, Float>) property, 0.0f), ObjectAnimator.ofFloat(gk3Var.f0[1], (Property<fk3, Float>) property, -r12.getMeasuredWidth()));
                                    }
                                } else {
                                    measuredWidth = gk3Var.f0[0].getMeasuredWidth() - Math.abs(x4);
                                    gk3Var.E5(gk3Var.f0[1].h, true);
                                    boolean z6 = gk3Var.k3;
                                    AnimatorSet animatorSet2 = gk3Var.i3;
                                    if (z6) {
                                        animatorSet2.playTogether(ObjectAnimator.ofFloat(gk3Var.f0[0], (Property<fk3, Float>) property, -r9.getMeasuredWidth()), ObjectAnimator.ofFloat(gk3Var.f0[1], (Property<fk3, Float>) property, 0.0f));
                                    } else {
                                        animatorSet2.playTogether(ObjectAnimator.ofFloat(gk3Var.f0[0], (Property<fk3, Float>) property, r9.getMeasuredWidth()), ObjectAnimator.ofFloat(gk3Var.f0[1], (Property<fk3, Float>) property, 0.0f));
                                    }
                                }
                                gk3Var.i3.setInterpolator(gk3.G4);
                                int measuredWidth2 = getMeasuredWidth();
                                float f4 = measuredWidth2 / 2;
                                float J = (hl.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth2)) * f4) + f4;
                                gk3Var.i3.setDuration(Math.max(lq7.f2, Math.min(Math.abs(f) > 0.0f ? Math.round(Math.abs(J / r5) * 1000.0f) << 2 : (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f), 600)));
                                gk3Var.i3.addListener(new mn2(this, (byte) 9));
                                gk3Var.i3.start();
                                gk3Var.j3 = true;
                                gk3Var.o3 = false;
                            } else {
                                gk3Var.p3 = false;
                                aVar = ((e) gk3Var).actionBar;
                                aVar.setEnabled(true);
                                gk3Var.A0.setEnabled(true);
                            }
                            VelocityTracker velocityTracker2 = this.q0;
                            if (velocityTracker2 != null) {
                                velocityTracker2.recycle();
                                this.q0 = null;
                            }
                        }
                        return gk3Var.o3;
                    }
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        gk3 gk3Var = this.u0;
        if (gk3Var.p3 && !gk3Var.o3) {
            onTouchEvent(null);
        }
        super.requestDisallowInterceptTouchEvent(z);
    }
}
