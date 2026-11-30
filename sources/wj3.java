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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class wj3 extends jpa {
    public final Paint g0;
    public int h0;
    public int i0;
    public int j0;
    public VelocityTracker k0;
    public final Rect l0;
    public boolean m0;
    public final lj2 n0;
    public final /* synthetic */ dk3 o0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wj3(dk3 dk3Var, Context context) {
        super(context, null);
        this.o0 = dk3Var;
        this.g0 = new Paint(1);
        this.l0 = new Rect();
        this.n0 = new lj2(new jj3(this, (byte) 1));
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002e, code lost:
    
        if (r13.a() == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x003c, code lost:
    
        r13 = ep7.H2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0039, code lost:
    
        r13 = ep7.s3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0037, code lost:
    
        if (pqb.I.o() == false) goto L17;
     */
    @Override // jpa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void H(Canvas canvas, float f, Rect rect, Paint paint, boolean z) {
        int i;
        kqb kqbVar;
        kqb kqbVar2;
        int i2;
        kqb kqbVar3;
        if (Build.VERSION.SDK_INT >= 29 && kha.f()) {
            dk3 dk3Var = this.o0;
            if (dk3Var.r4 != null) {
                i = ((e) dk3Var).currentAccount;
                kqbVar = ((e) dk3Var).resourceProvider;
                if (awd.d(i, kqbVar)) {
                    kqbVar2 = ((e) dk3Var).resourceProvider;
                    if (kqbVar2 != null) {
                        kqbVar3 = ((e) dk3Var).resourceProvider;
                    }
                    canvas.save();
                    canvas.translate(0.0f, -f);
                    dk3Var.r4.e(rect.left, rect.top + f, rect.right, rect.bottom + f, canvas);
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

    @Override // jpa
    public final void J(Canvas canvas, ArrayList arrayList) {
        kj3 kj3Var;
        l99 n;
        dk3 dk3Var = this.o0;
        if (dk3Var.s3 && (kj3Var = dk3Var.D0) != null && kj3Var.getVisibility() == 0) {
            kj3 kj3Var2 = dk3Var.D0;
            View[] viewArr = kj3Var2.e;
            for (int i = 0; i < viewArr.length; i++) {
                View view = viewArr[i];
                if (view != null && view.getVisibility() == 0 && (n = mlc.n(viewArr[i])) != null) {
                    for (int i2 = 0; i2 < n.getChildCount(); i2++) {
                        View childAt = n.getChildAt(i2);
                        if (childAt.getY() < gl.M(100.0f) + gl.M(203.0f)) {
                            int save = canvas.save();
                            canvas.translate(viewArr[i].getX(), childAt.getY() + n.getY() + viewArr[i].getY() + kj3Var2.getY());
                            childAt.draw(canvas);
                            canvas.restoreToCount(save);
                        }
                    }
                }
            }
        }
    }

    @Override // jpa
    public final void L() {
        sz4 sz4Var;
        kha.f();
        sz4Var = ((e) this.o0).glassEngine;
        sz4Var.g();
    }

    @Override // jpa
    public final boolean N() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean X() {
        AnimatorSet animatorSet;
        dk3 dk3Var = this.o0;
        if (!dk3Var.j3) {
            return false;
        }
        boolean z = dk3Var.m3;
        ck3[] ck3VarArr = dk3Var.f0;
        if (!z) {
            if (Math.abs(ck3VarArr[1].getTranslationX()) < 1.0f) {
                dk3Var.f0[0].setTranslationX(r0.getMeasuredWidth() * (dk3Var.k3 ? -1 : 1));
                dk3Var.f0[1].setTranslationX(0.0f);
                dk3Var.i5(true);
                animatorSet = dk3Var.i3;
                if (animatorSet != null) {
                }
                dk3Var.j3 = false;
            }
            return dk3Var.j3;
        }
        if (Math.abs(ck3VarArr[0].getTranslationX()) < 1.0f) {
            dk3Var.f0[0].setTranslationX(0.0f);
            dk3Var.f0[1].setTranslationX(r0[0].getMeasuredWidth() * (dk3Var.k3 ? 1 : -1));
            dk3Var.i5(true);
            animatorSet = dk3Var.i3;
            if (animatorSet != null) {
                animatorSet.cancel();
                dk3Var.i3 = null;
            }
            dk3Var.j3 = false;
        }
        return dk3Var.j3;
    }

    public final int Y() {
        a aVar;
        dk3 dk3Var = this.o0;
        aVar = ((e) dk3Var).actionBar;
        float height = aVar.getHeight();
        ui3 ui3Var = dk3Var.H3;
        float f = (ui3Var == null || !ui3Var.c()) ? 0.0f : dk3Var.H3.e;
        if (dk3Var.L) {
            height = me4.A(1.0f, dk3Var.w3, (1.0f - f) * (1.0f - dk3Var.z1) * gl.M(81.0f), height);
        }
        return (int) me4.A(1.0f, f, (1.0f - dk3Var.z1) * (1.0f - dk3Var.w3) * gl.M(48.0f), height + dk3Var.U);
    }

    public final int Z() {
        dk3 dk3Var = this.o0;
        float f = dk3Var.O;
        ui3 ui3Var = dk3Var.H3;
        return (int) me4.A(1.0f, dk3Var.z1, me4.z(1.0f, (ui3Var == null || !ui3Var.c()) ? 0.0f : dk3Var.H3.e, 1.0f - dk3Var.w3, f), -getY());
    }

    public final boolean a0(MotionEvent motionEvent, boolean z) {
        a aVar;
        dk3 dk3Var = this.o0;
        rj3 rj3Var = dk3Var.A0;
        int i = rj3Var.l0.get(rj3Var.L + (z ? 1 : -1), -1);
        if (i < 0) {
            return false;
        }
        getParent().requestDisallowInterceptTouchEvent(true);
        dk3Var.p3 = false;
        dk3Var.o3 = true;
        this.i0 = (int) (motionEvent.getX() + dk3Var.l3);
        aVar = ((e) dk3Var).actionBar;
        aVar.setEnabled(false);
        dk3Var.A0.setEnabled(false);
        ck3 ck3Var = dk3Var.f0[1];
        ck3Var.h = i;
        ck3Var.setVisibility(0);
        dk3Var.k3 = z;
        dk3Var.i5(false);
        dk3Var.m5(true);
        ck3[] ck3VarArr = dk3Var.f0;
        if (z) {
            ck3VarArr[1].setTranslationX(ck3VarArr[0].getMeasuredWidth());
            return true;
        }
        ck3VarArr[1].setTranslationX(-ck3VarArr[0].getMeasuredWidth());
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
    @Override // jpa, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        sz4 sz4Var;
        boolean z;
        float f;
        boolean z2;
        Canvas canvas2;
        ui3 ui3Var;
        qj3 qj3Var;
        float f2;
        sb sbVar;
        float alpha;
        float f3;
        qj3 qj3Var2;
        float f4;
        a aVar;
        ui3 ui3Var2;
        dk3 dk3Var = this.o0;
        Paint paint = dk3Var.h1;
        sz4Var = ((e) dk3Var).glassEngine;
        sz4Var.g();
        if (dk3Var.R && (((ui3Var2 = dk3Var.H3) == null || !ui3Var2.c()) && dk3Var.w3 == 0.0f)) {
            dk3Var.R = false;
            int i = (dk3Var.x3() && dk3Var.f0[0].s == 0) ? 1 : 0;
            zj3 zj3Var = dk3Var.f0[0].a;
            boolean z3 = dk3Var.S;
            if (z3) {
                if (!dk3Var.d1) {
                    if (i == 0) {
                        dk3Var.S = false;
                        z3 = false;
                    }
                    if (z3) {
                        na9 M = zj3Var.M(0, false);
                        if (M == null) {
                            dk3Var.S = false;
                        } else {
                            View view = M.a;
                            if (view.getBottom() <= zj3Var.getPaddingTop() - gl.M(81.0f)) {
                                dk3Var.S = false;
                            } else if (view.getTop() >= zj3Var.getPaddingTop()) {
                                dk3Var.S = false;
                            }
                        }
                        if (dk3Var.S) {
                        }
                    }
                }
                i = 0;
            }
            na9 M2 = zj3Var.M(i, false);
            if (M2 != null) {
                float paddingTop = zj3Var.getPaddingTop() - M2.a.getTop();
                if (paddingTop >= 0.0f) {
                    float f5 = -paddingTop;
                    float f6 = -dk3Var.p3();
                    if (f5 < f6) {
                        f5 = f6;
                    } else if (f5 > 0.0f) {
                        f5 = 0.0f;
                    }
                    dk3Var.V4(f5);
                } else {
                    dk3Var.V4(0.0f);
                }
            } else {
                dk3Var.V4(-dk3Var.p3());
            }
        }
        int Y = Y();
        z = ((e) dk3Var).inPreviewMode;
        int Z = z ? gl.m : Z();
        int i2 = Z + Y;
        dk3Var.H3.setCurrentTop(i2);
        boolean z4 = dk3Var.u3;
        Rect rect = this.l0;
        Paint paint2 = this.g0;
        if (z4) {
            float f7 = dk3Var.z1;
            if (f7 == 1.0f) {
                paint2.setColor(dk3Var.getThemedColor(pqb.d6));
            } else if (f7 == 0.0f && (qj3Var2 = dk3Var.Y) != null) {
                qj3Var2.setTranslationY(dk3Var.t3() + dk3Var.O);
            }
            rect.set(0, Z, getMeasuredWidth(), i2 - gl.M(dk3Var.z1 * 2.0f));
            float f8 = dk3Var.z1;
            if (f8 < 0.0f) {
                if (f8 == 1.0f) {
                    paint = paint2;
                }
                f4 = 2.0f;
                f = 1.0f;
                H(canvas, 0.0f, this.l0, paint, true);
            } else {
                f4 = 2.0f;
                f = 1.0f;
            }
            float f9 = dk3Var.z1;
            if (f9 > 0.0f && f9 < f) {
                paint2.setColor(dk3Var.getThemedColor(pqb.d6));
                if (!dk3Var.s3 && dk3Var.t3) {
                    rect.set(0, Z, getMeasuredWidth(), i2 - gl.M(dk3Var.z1 * f4));
                    H(canvas, 0.0f, this.l0, paint2, true);
                }
                qj3 qj3Var3 = dk3Var.Y;
                if (qj3Var3 != null) {
                    aVar = ((e) dk3Var).actionBar;
                    int height = aVar.getHeight();
                    qj3Var3.setTranslationY(dk3Var.t3() + (i2 - (height + (dk3Var.A0 != null ? r3.getMeasuredHeight() : 0))));
                }
            }
        } else {
            f = 1.0f;
            z2 = ((e) dk3Var).inPreviewMode;
            if (!z2) {
                if (dk3Var.w3 > 0.0f) {
                    paint2.setColor(dk3Var.getThemedColor(pqb.d6));
                    rect.set(0, Math.max(0, Z), getMeasuredWidth(), i2 - gl.M(dk3Var.z1 * 2.0f));
                    canvas2 = canvas;
                    H(canvas2, 0.0f, this.l0, paint2, true);
                } else {
                    rect.set(0, Math.max(0, Z), getMeasuredWidth(), i2 - gl.M(dk3Var.z1 * 2.0f));
                    canvas2 = canvas;
                    H(canvas2, 0.0f, this.l0, paint, true);
                }
                dk3Var.z3 = 0.0f;
                dk3Var.y3 = 0.0f;
                float min = 0.0f - Math.min((gl.M(48.0f) + gl.M(!dk3Var.L ? 81.0f : 0.0f)) + dk3Var.O, dk3Var.w3 * (gl.M(48.0f) + gl.M(!dk3Var.L ? 81.0f : 0.0f)));
                dk3Var.z3 = min;
                dk3Var.y3 = min;
                ui3Var = dk3Var.H3;
                if (ui3Var == null && ui3Var.c()) {
                    float f10 = dk3Var.H3.e;
                    float p3 = dk3Var.z3 - ((dk3Var.p3() + dk3Var.O) * f10);
                    dk3Var.z3 = p3;
                    dk3Var.y3 = p3;
                    float i3 = dk3Var.H0 ? f - Utilities.i(f10 / 0.5f, f, 0.0f) : f;
                    rj3 rj3Var = dk3Var.A0;
                    if (rj3Var != null && rj3Var.getVisibility() == 0) {
                        dk3Var.z3 -= (f - dk3Var.r.e) * dk3Var.A0.getMeasuredHeight();
                    }
                    qj3 qj3Var4 = dk3Var.Y;
                    if (qj3Var4 != null) {
                        qj3Var4.setTranslationY(dk3Var.t3() + gl.S1(dk3Var.O + dk3Var.z3, -gl.M(dk3Var.L ? 81.0f : 0.0f), f10));
                    }
                    if (dk3Var.E) {
                        float f11 = dk3Var.F ? 0.0f : dk3Var.O;
                        f3 = -gl.S1(-f11, f11, dk3Var.H3.e);
                    } else {
                        f3 = 0.0f;
                    }
                    dk3Var.f0[0].setTranslationY(f3 - (((dk3Var.L ? gl.M(81.0f) + 0.0f : 0.0f) + gl.M(48.0f)) * dk3Var.H3.e));
                    f2 = i3;
                } else {
                    qj3Var = dk3Var.Y;
                    if (qj3Var != null) {
                        qj3Var.setTranslationY(gl.S1(((dk3Var.O + dk3Var.z3) + dk3Var.U) - gl.M(4.0f), -gl.M((dk3Var.L ? 81 : 0) + 48), dk3Var.z1));
                    }
                    f2 = f;
                }
                dk3Var.n5();
                dk3Var.C5(f2);
                super.dispatchDraw(canvas);
                dk3Var.k3(canvas2, i2);
                sbVar = dk3Var.L0;
                if (sbVar != null && sbVar.getVisibility() == 0) {
                    alpha = dk3Var.L0.getAlpha();
                    sb sbVar2 = dk3Var.L0;
                    if (alpha != f) {
                        sbVar2.draw(canvas2);
                    } else if (sbVar2.getAlpha() != 0.0f) {
                        Canvas canvas3 = canvas2;
                        canvas3.saveLayerAlpha(dk3Var.L0.getLeft(), dk3Var.L0.getTop(), dk3Var.L0.getRight(), dk3Var.L0.getBottom(), (int) (dk3Var.L0.getAlpha() * 255.0f), 31);
                        canvas2 = canvas3;
                        canvas2.translate(dk3Var.L0.getLeft(), dk3Var.L0.getTop());
                        dk3Var.L0.draw(canvas2);
                        canvas2.restore();
                    }
                }
                if (!dk3Var.X && dk3Var.a3 == 0) {
                    gl.P(canvas2, this, dk3Var.getThemedColor(pqb.d6), dk3Var.m4, f);
                }
                dk3Var.W = true;
            }
        }
        canvas2 = canvas;
        dk3Var.z3 = 0.0f;
        dk3Var.y3 = 0.0f;
        float min2 = 0.0f - Math.min((gl.M(48.0f) + gl.M(!dk3Var.L ? 81.0f : 0.0f)) + dk3Var.O, dk3Var.w3 * (gl.M(48.0f) + gl.M(!dk3Var.L ? 81.0f : 0.0f)));
        dk3Var.z3 = min2;
        dk3Var.y3 = min2;
        ui3Var = dk3Var.H3;
        if (ui3Var == null) {
        }
        qj3Var = dk3Var.Y;
        if (qj3Var != null) {
        }
        f2 = f;
        dk3Var.n5();
        dk3Var.C5(f2);
        super.dispatchDraw(canvas);
        dk3Var.k3(canvas2, i2);
        sbVar = dk3Var.L0;
        if (sbVar != null) {
            alpha = dk3Var.L0.getAlpha();
            sb sbVar22 = dk3Var.L0;
            if (alpha != f) {
            }
        }
        if (!dk3Var.X) {
            gl.P(canvas2, this, dk3Var.getThemedColor(pqb.d6), dk3Var.m4, f);
        }
        dk3Var.W = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return this.n0.a(this, motionEvent) || super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a aVar;
        a aVar2;
        dk3 dk3Var = this.o0;
        if (view == dk3Var.L0) {
            return true;
        }
        if (jpa.f0) {
            return super.drawChild(canvas, view, j);
        }
        ck3[] ck3VarArr = dk3Var.f0;
        if (view == ck3VarArr[0] || ((ck3VarArr.length > 1 && view == ck3VarArr[1]) || view == dk3Var.L1 || view == dk3Var.A0)) {
            canvas.save();
            if (view != dk3Var.L1 && view != dk3Var.A0) {
                canvas.clipRect(0.0f, (-getY()) + Z() + Y(), getMeasuredWidth(), getMeasuredHeight());
            }
            float f = dk3Var.d4;
            if (f != 1.0f) {
                if (dk3Var.e4) {
                    canvas.translate((1.0f - dk3Var.d4) * gl.M(40.0f) * (-1), 0.0f);
                } else {
                    float B = uv6.B(1.0f, f, 0.05f, 1.0f);
                    canvas.translate((1.0f - dk3Var.d4) * (-gl.M(4.0f)), 0.0f);
                    canvas.scale(B, B, 0.0f, (-getY()) + dk3Var.O + Y());
                }
            }
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        aVar = ((e) dk3Var).actionBar;
        if (view != aVar || dk3Var.d4 == 1.0f) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        if (dk3Var.e4) {
            canvas.translate((1.0f - dk3Var.d4) * gl.M(40.0f) * (-1), 0.0f);
        } else {
            float B2 = uv6.B(1.0f, dk3Var.d4, 0.05f, 1.0f);
            canvas.translate((1.0f - dk3Var.d4) * (-gl.M(4.0f)), 0.0f);
            aVar2 = ((e) dk3Var).actionBar;
            canvas.scale(B2, B2, 0.0f, (a.getCurrentActionBarHeight() / 2.0f) + (aVar2.getOccupyStatusBar() ? gl.m : 0));
        }
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild2;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // jpa, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        tl tlVar = this.o0.F3;
        if (tlVar != null) {
            tlVar.a();
        }
    }

    @Override // jpa, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        tl tlVar = this.o0.F3;
        if (tlVar != null) {
            tlVar.b();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        a aVar;
        rj3 rj3Var;
        int actionMasked = motionEvent.getActionMasked();
        dk3 dk3Var = this.o0;
        if (actionMasked == 1 || actionMasked == 3) {
            aVar = ((e) dk3Var).actionBar;
            if (aVar.z()) {
                dk3Var.a1 = true;
            }
        }
        return X() || ((rj3Var = dk3Var.A0) != null && rj3Var.Q) || onTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0079  */
    @Override // jpa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        dk3 dk3Var;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        a aVar;
        ri3 ri3Var;
        ri3 ri3Var2;
        a aVar2;
        a aVar3;
        wj3 wj3Var = this;
        int childCount = wj3Var.getChildCount();
        int Q = wj3Var.Q();
        int i11 = 0;
        wj3Var.setBottomClip(0);
        int measuredWidth = wj3Var.getMeasuredWidth();
        int measuredHeight = wj3Var.getMeasuredHeight();
        int i12 = 0;
        while (true) {
            dk3Var = wj3Var.o0;
            if (i12 >= childCount) {
                break;
            }
            View childAt = wj3Var.getChildAt(i12);
            if (childAt != null && childAt.getVisibility() != 8) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                int measuredWidth2 = childAt.getMeasuredWidth();
                int measuredHeight2 = childAt.getMeasuredHeight();
                int i13 = layoutParams.gravity;
                if (i13 == -1) {
                    i13 = 51;
                }
                int i14 = i13 & ep7.w1;
                int i15 = i13 & 7;
                if (i15 == 1) {
                    i5 = ((measuredWidth - measuredWidth2) / 2) + layoutParams.leftMargin;
                    i6 = layoutParams.rightMargin;
                } else if (i15 != 5) {
                    i7 = layoutParams.leftMargin;
                    if (i14 == 16) {
                        if (i14 == 48) {
                            i10 = layoutParams.topMargin + wj3Var.getPaddingTop();
                        } else if (i14 != 80) {
                            i10 = layoutParams.topMargin;
                        } else {
                            i8 = measuredHeight - measuredHeight2;
                            i9 = layoutParams.bottomMargin;
                        }
                        if (childAt != dk3Var.Y || childAt == dk3Var.a0 || childAt == (ri3Var2 = dk3Var.F0)) {
                            aVar = ((e) dk3Var).actionBar;
                            i10 = aVar.getMeasuredHeight();
                            if (childAt != dk3Var.Y && childAt != dk3Var.F0 && childAt != dk3Var.a0) {
                                i10 += gl.M(48.0f);
                            }
                            if (dk3Var.L && childAt == dk3Var.Y) {
                                i10 = gl.M(81.0f) + i10;
                            }
                            ri3Var = dk3Var.F0;
                            if (childAt == ri3Var && ri3Var.getPremiumHint() != null) {
                                dk3Var.F0.getPremiumHint().layout(i7, b00.A(54.0f, i10, measuredHeight2), i7 + measuredWidth2, dk3Var.F0.getPremiumHint().getMeasuredHeight() + b00.A(54.0f, i10, measuredHeight2));
                            }
                            if (childAt == dk3Var.Y) {
                                i10 += gl.M(2.0f);
                            }
                        } else if (childAt == dk3Var.D0) {
                            i10 = -gl.M(dk3Var.a);
                        } else if (childAt instanceof m93) {
                            aVar3 = ((e) dk3Var).actionBar;
                            i10 = aVar3.getMeasuredHeight();
                        } else if (childAt instanceof ck3) {
                            i10 = i11;
                        } else if (childAt == dk3Var.L1 || childAt == dk3Var.M1 || childAt == dk3Var.A0) {
                            aVar2 = ((e) dk3Var).actionBar;
                            i10 = gl.M(48.0f) + aVar2.getMeasuredHeight() + i10;
                        } else if (ri3Var2 != null && ri3Var2.getPremiumHint() == childAt) {
                        }
                        childAt.layout(i7, i10, measuredWidth2 + i7, measuredHeight2 + i10);
                    } else {
                        i8 = ((measuredHeight - measuredHeight2) / 2) + layoutParams.topMargin;
                        i9 = layoutParams.bottomMargin;
                    }
                    i10 = i8 - i9;
                    if (childAt != dk3Var.Y) {
                    }
                    aVar = ((e) dk3Var).actionBar;
                    i10 = aVar.getMeasuredHeight();
                    if (childAt != dk3Var.Y) {
                        i10 += gl.M(48.0f);
                    }
                    if (dk3Var.L) {
                        i10 = gl.M(81.0f) + i10;
                    }
                    ri3Var = dk3Var.F0;
                    if (childAt == ri3Var) {
                        dk3Var.F0.getPremiumHint().layout(i7, b00.A(54.0f, i10, measuredHeight2), i7 + measuredWidth2, dk3Var.F0.getPremiumHint().getMeasuredHeight() + b00.A(54.0f, i10, measuredHeight2));
                    }
                    if (childAt == dk3Var.Y) {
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
                if (childAt != dk3Var.Y) {
                }
                aVar = ((e) dk3Var).actionBar;
                i10 = aVar.getMeasuredHeight();
                if (childAt != dk3Var.Y) {
                }
                if (dk3Var.L) {
                }
                ri3Var = dk3Var.F0;
                if (childAt == ri3Var) {
                }
                if (childAt == dk3Var.Y) {
                }
                childAt.layout(i7, i10, measuredWidth2 + i7, measuredHeight2 + i10);
            }
            i12++;
            i11 = 0;
            wj3Var = this;
        }
        kj3 kj3Var = dk3Var.D0;
        if (kj3Var != null) {
            kj3Var.setKeyboardHeight(Q);
        }
        R();
        dk3Var.t5();
        dk3Var.n5();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        a aVar;
        a aVar2;
        a aVar3;
        a aVar4;
        a aVar5;
        dk3 dk3Var = this.o0;
        byte b = dk3Var.a;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        boolean z = size2 > size;
        setMeasuredDimension(size, size2);
        r7 r7Var = dk3Var.n0;
        if (r7Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) r7Var.getLayoutParams();
            aVar5 = ((e) dk3Var).actionBar;
            layoutParams.topMargin = aVar5.getOccupyStatusBar() ? gl.m : 0;
            layoutParams.height = a.getCurrentActionBarHeight();
        }
        aVar = ((e) dk3Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        int Q = Q();
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt != null && childAt.getVisibility() != 8) {
                aVar2 = ((e) dk3Var).actionBar;
                if (childAt != aVar2) {
                    if (childAt instanceof m93) {
                        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
                        int size3 = View.MeasureSpec.getSize(i2);
                        int M = gl.M(10.0f);
                        int M2 = gl.M(2.0f) + size3;
                        aVar4 = ((e) dk3Var).actionBar;
                        childAt.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.max(M, M2 - aVar4.getMeasuredHeight()), TLObject.FLAG_30));
                    } else if (childAt instanceof ck3) {
                        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
                        int M3 = gl.M(2.0f) + size2;
                        if (dk3Var.H3.c()) {
                            if (dk3Var.x) {
                                M3 = gl.M(50.0f) + M3;
                            }
                            if (dk3Var.L) {
                                M3 = gl.M(81.0f) + M3;
                            }
                            M3 = gl.M(48.0f) + M3;
                        }
                        int i4 = M3 + dk3Var.Q;
                        if (dk3Var.x3 == null) {
                            childAt.setTranslationY(0.0f);
                        }
                        int i5 = dk3Var.f4 ? (int) (i4 * 0.05f) : 0;
                        childAt.setPadding(childAt.getPaddingLeft(), childAt.getPaddingTop(), childAt.getPaddingRight(), i5);
                        childAt.measure(makeMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.max(gl.M(10.0f), i4 + i5), TLObject.FLAG_30));
                        childAt.setPivotX(childAt.getMeasuredWidth() / 2.0f);
                    } else {
                        kj3 kj3Var = dk3Var.D0;
                        if (childAt == kj3Var) {
                            kj3Var.setTranslationY(dk3Var.J0);
                            dk3Var.D0.s0.setKeyboardHeight(Q);
                            int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
                            int makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(gl.M(b) + View.MeasureSpec.getSize(i2), TLObject.FLAG_30);
                            dk3Var.b3(true);
                            childAt.measure(makeMeasureSpec3, makeMeasureSpec4);
                            childAt.setPivotX(childAt.getMeasuredWidth() / 2.0f);
                            Rect rect = gl.Q;
                            aVar3 = ((e) dk3Var).actionBar;
                            rect.set(0, (gl.M(b) + aVar3.getMeasuredHeight()) - gl.M(2.0f), childAt.getMeasuredWidth(), childAt.getMeasuredHeight());
                        } else {
                            ki3 ki3Var = dk3Var.D1;
                            if (ki3Var == null || !ki3Var.V0(childAt)) {
                                if (childAt == dk3Var.H3) {
                                    int size4 = View.MeasureSpec.getSize(i2);
                                    int i6 = dk3Var.f4 ? (int) (size4 * 0.05f) : 0;
                                    dk3Var.H3.setTransitionPaddingBottom(i6);
                                    childAt.measure(i, View.MeasureSpec.makeMeasureSpec(Math.max(gl.M(10.0f), size4 + i6), TLObject.FLAG_30));
                                } else {
                                    measureChildWithMargins(childAt, i, 0, i2, 0);
                                }
                            } else if (!gl.E) {
                                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                            } else if (gl.P1()) {
                                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(gl.M(320.0f), getPaddingTop() + (size2 - gl.m)), TLObject.FLAG_30));
                            } else {
                                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (size2 - gl.m), TLObject.FLAG_30));
                            }
                        }
                    }
                }
            }
        }
        if (z != this.m0) {
            post(new vj3(this, (byte) 1));
            this.m0 = z;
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
        vl5 vl5Var;
        rj3 rj3Var;
        vl5 vl5Var2;
        vl5 vl5Var3;
        vl5 vl5Var4;
        float f;
        float f2;
        a aVar;
        boolean z;
        float measuredWidth;
        int i;
        int i2;
        ga2 ga2Var;
        dk3 dk3Var = this.o0;
        vl5Var = ((e) dk3Var).parentLayout;
        Object[] objArr = 0;
        if (vl5Var != null && (rj3Var = dk3Var.A0) != null && !rj3Var.n && !dk3Var.l2 && !dk3Var.H3.c()) {
            vl5Var2 = ((e) dk3Var).parentLayout;
            if (!((ActionBarLayout) vl5Var2).h()) {
                vl5Var3 = ((e) dk3Var).parentLayout;
                if (!((ActionBarLayout) vl5Var3).w()) {
                    vl5Var4 = ((e) dk3Var).parentLayout;
                    if (!((ActionBarLayout) vl5Var4).n && (motionEvent == null || dk3Var.o3 || (motionEvent.getY() > Y() + Z() && ((ga2Var = dk3Var.A1) == null || ga2Var.getVisibility() != 0 || motionEvent.getY() < dk3Var.A1.getY())))) {
                        if (dk3Var.T0 != 3) {
                            i = ((e) dk3Var).currentAccount;
                            if (kha.m(i) != 5) {
                                i2 = ((e) dk3Var).currentAccount;
                                if (kha.m(i2) == 2) {
                                    ck3 ck3Var = dk3Var.f0[0];
                                    if (ck3Var != null) {
                                        int i3 = ck3Var.d.h;
                                        if (i3 != 7) {
                                        }
                                    }
                                }
                            }
                        }
                        if (motionEvent != null) {
                            VelocityTracker velocityTracker = this.k0;
                            if (velocityTracker == null) {
                                velocityTracker = VelocityTracker.obtain();
                                this.k0 = velocityTracker;
                            }
                            velocityTracker.addMovement(motionEvent);
                        }
                        if (motionEvent != null && motionEvent.getAction() == 0 && X()) {
                            dk3Var.o3 = true;
                            this.h0 = motionEvent.getPointerId(0);
                            int x = (int) motionEvent.getX();
                            this.i0 = x;
                            boolean z2 = dk3Var.k3;
                            ck3[] ck3VarArr = dk3Var.f0;
                            float f3 = x;
                            if (z2) {
                                float translationX = dk3Var.f0[0].getTranslationX() + ck3VarArr[0].getMeasuredWidth();
                                ck3[] ck3VarArr2 = dk3Var.f0;
                                if (f3 < translationX) {
                                    dk3Var.l3 = ck3VarArr2[0].getTranslationX();
                                } else {
                                    ck3 ck3Var2 = ck3VarArr2[0];
                                    ck3 ck3Var3 = ck3VarArr2[1];
                                    ck3VarArr2[0] = ck3Var3;
                                    ck3VarArr2[1] = ck3Var2;
                                    dk3Var.k3 = false;
                                    dk3Var.l3 = ck3Var3.getTranslationX();
                                    dk3Var.A0.j(1.0f, dk3Var.f0[0].h);
                                    dk3Var.A0.j(dk3Var.l3 / r10[0].getMeasuredWidth(), dk3Var.f0[1].h);
                                    dk3Var.m5(true);
                                    dk3Var.f0[0].d.getClass();
                                    dk3Var.f0[1].d.getClass();
                                }
                            } else {
                                float translationX2 = dk3Var.f0[1].getTranslationX() + ck3VarArr[1].getMeasuredWidth();
                                ck3[] ck3VarArr3 = dk3Var.f0;
                                if (f3 < translationX2) {
                                    ck3 ck3Var4 = ck3VarArr3[0];
                                    ck3 ck3Var5 = ck3VarArr3[1];
                                    ck3VarArr3[0] = ck3Var5;
                                    ck3VarArr3[1] = ck3Var4;
                                    dk3Var.k3 = true;
                                    dk3Var.l3 = ck3Var5.getTranslationX();
                                    dk3Var.A0.j(1.0f, dk3Var.f0[0].h);
                                    dk3Var.A0.j((-dk3Var.l3) / r10[0].getMeasuredWidth(), dk3Var.f0[1].h);
                                    dk3Var.m5(true);
                                    dk3Var.f0[0].d.getClass();
                                    dk3Var.f0[1].d.getClass();
                                } else {
                                    dk3Var.l3 = ck3VarArr3[0].getTranslationX();
                                }
                            }
                            dk3Var.i3.removeAllListeners();
                            dk3Var.i3.cancel();
                            dk3Var.j3 = false;
                        } else if (motionEvent != null && motionEvent.getAction() == 0) {
                            dk3Var.l3 = 0.0f;
                        }
                        if (motionEvent != null && motionEvent.getAction() == 0 && !dk3Var.o3 && !dk3Var.p3 && dk3Var.A0.getVisibility() == 0 && (!dk3Var.X || !dk3Var.getMessagesController().E3())) {
                            this.h0 = motionEvent.getPointerId(0);
                            dk3Var.p3 = true;
                            this.i0 = (int) motionEvent.getX();
                            this.j0 = (int) motionEvent.getY();
                            this.k0.clear();
                        } else if (motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.h0) {
                            int x2 = (int) ((motionEvent.getX() - this.i0) + dk3Var.l3);
                            int abs = Math.abs(((int) motionEvent.getY()) - this.j0);
                            if (dk3Var.o3 && (!dk3Var.k3 ? x2 < 0 : x2 > 0)) {
                                if (!a0(motionEvent, x2 < 0)) {
                                    dk3Var.p3 = true;
                                    dk3Var.o3 = false;
                                    dk3Var.f0[0].setTranslationX(0.0f);
                                    dk3Var.f0[1].setTranslationX(dk3Var.k3 ? r6[0].getMeasuredWidth() : -r6[0].getMeasuredWidth());
                                    dk3Var.A0.j(0.0f, dk3Var.f0[1].h);
                                }
                            }
                            if (dk3Var.p3 && !dk3Var.o3) {
                                float a1 = gl.a1(true, 0.3f);
                                int x3 = (int) (motionEvent.getX() - this.i0);
                                if (Math.abs(x3) >= a1 && Math.abs(x3) > abs) {
                                    a0(motionEvent, x2 < 0);
                                }
                            } else if (dk3Var.o3) {
                                dk3Var.f0[0].setTranslationX(x2);
                                boolean z3 = dk3Var.k3;
                                ck3[] ck3VarArr4 = dk3Var.f0;
                                if (z3) {
                                    ck3VarArr4[1].setTranslationX(ck3VarArr4[0].getMeasuredWidth() + x2);
                                } else {
                                    ck3VarArr4[1].setTranslationX(x2 - ck3VarArr4[0].getMeasuredWidth());
                                }
                                float abs2 = Math.abs(x2) / dk3Var.f0[0].getMeasuredWidth();
                                ck3 ck3Var6 = dk3Var.f0[1];
                                if (ck3Var6.F && abs2 > 0.3f) {
                                    dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                                    dk3Var.A0.n(dk3Var.f0[1].h);
                                    gl.e3(new vj3(this, objArr == true ? 1 : 0), 200L);
                                    return false;
                                }
                                dk3Var.A0.j(abs2, ck3Var6.h);
                            }
                        } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.h0 && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
                            this.k0.computeCurrentVelocity(1000, dk3Var.n3);
                            if (motionEvent == null || motionEvent.getAction() == 3) {
                                f = 0.0f;
                                f2 = 0.0f;
                            } else {
                                f = this.k0.getXVelocity();
                                f2 = this.k0.getYVelocity();
                                if (!dk3Var.o3 && Math.abs(f) >= 3000.0f && Math.abs(f) > Math.abs(f2)) {
                                    a0(motionEvent, f < 0.0f);
                                }
                            }
                            if (dk3Var.o3) {
                                float x4 = dk3Var.f0[0].getX();
                                dk3Var.i3 = new AnimatorSet();
                                if (dk3Var.f0[1].F) {
                                    dk3Var.m3 = true;
                                    z = true;
                                } else if (dk3Var.l3 != 0.0f) {
                                    float abs3 = Math.abs(f);
                                    boolean z4 = dk3Var.k3;
                                    if (abs3 > 1500.0f) {
                                        z = !z4 ? f >= 0.0f : f <= 0.0f;
                                        dk3Var.m3 = z;
                                    } else {
                                        ck3[] ck3VarArr5 = dk3Var.f0;
                                        if (z4) {
                                            z = ck3VarArr5[1].getX() > ((float) (dk3Var.f0[0].getMeasuredWidth() >> 1));
                                            dk3Var.m3 = z;
                                        } else {
                                            z = ck3VarArr5[0].getX() < ((float) (dk3Var.f0[0].getMeasuredWidth() >> 1));
                                            dk3Var.m3 = z;
                                        }
                                    }
                                } else {
                                    z = Math.abs(x4) < ((float) dk3Var.f0[0].getMeasuredWidth()) / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2));
                                    dk3Var.m3 = z;
                                }
                                Property property = View.TRANSLATION_X;
                                if (z) {
                                    measuredWidth = Math.abs(x4);
                                    boolean z5 = dk3Var.k3;
                                    AnimatorSet animatorSet = dk3Var.i3;
                                    if (z5) {
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(dk3Var.f0[0], (Property<ck3, Float>) property, 0.0f), ObjectAnimator.ofFloat(dk3Var.f0[1], (Property<ck3, Float>) property, r12.getMeasuredWidth()));
                                    } else {
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(dk3Var.f0[0], (Property<ck3, Float>) property, 0.0f), ObjectAnimator.ofFloat(dk3Var.f0[1], (Property<ck3, Float>) property, -r12.getMeasuredWidth()));
                                    }
                                } else {
                                    measuredWidth = dk3Var.f0[0].getMeasuredWidth() - Math.abs(x4);
                                    dk3Var.E5(dk3Var.f0[1].h, true);
                                    boolean z6 = dk3Var.k3;
                                    AnimatorSet animatorSet2 = dk3Var.i3;
                                    if (z6) {
                                        animatorSet2.playTogether(ObjectAnimator.ofFloat(dk3Var.f0[0], (Property<ck3, Float>) property, -r9.getMeasuredWidth()), ObjectAnimator.ofFloat(dk3Var.f0[1], (Property<ck3, Float>) property, 0.0f));
                                    } else {
                                        animatorSet2.playTogether(ObjectAnimator.ofFloat(dk3Var.f0[0], (Property<ck3, Float>) property, r9.getMeasuredWidth()), ObjectAnimator.ofFloat(dk3Var.f0[1], (Property<ck3, Float>) property, 0.0f));
                                    }
                                }
                                dk3Var.i3.setInterpolator(dk3.G4);
                                int measuredWidth2 = getMeasuredWidth();
                                float f4 = measuredWidth2 / 2;
                                float J = (gl.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth2)) * f4) + f4;
                                dk3Var.i3.setDuration(Math.max(ep7.f2, Math.min(Math.abs(f) > 0.0f ? Math.round(Math.abs(J / r5) * 1000.0f) << 2 : (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f), 600)));
                                dk3Var.i3.addListener(new ln2(this, (byte) 9));
                                dk3Var.i3.start();
                                dk3Var.j3 = true;
                                dk3Var.o3 = false;
                            } else {
                                dk3Var.p3 = false;
                                aVar = ((e) dk3Var).actionBar;
                                aVar.setEnabled(true);
                                dk3Var.A0.setEnabled(true);
                            }
                            VelocityTracker velocityTracker2 = this.k0;
                            if (velocityTracker2 != null) {
                                velocityTracker2.recycle();
                                this.k0 = null;
                            }
                        }
                        return dk3Var.o3;
                    }
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        dk3 dk3Var = this.o0;
        if (dk3Var.p3 && !dk3Var.o3) {
            onTouchEvent(null);
        }
        super.requestDisallowInterceptTouchEvent(z);
    }
}
