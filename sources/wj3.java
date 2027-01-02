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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class wj3 extends gla {
    public final Paint a0;
    public int b0;
    public int c0;
    public int d0;
    public VelocityTracker e0;
    public final Rect f0;
    public boolean g0;
    public final oi2 h0;
    public final /* synthetic */ dk3 i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wj3(dk3 dk3Var, Context context) {
        super(context, null);
        this.i0 = dk3Var;
        this.a0 = new Paint(1);
        this.f0 = new Rect();
        this.h0 = new oi2(new yhg(this, (byte) 28));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean Q() {
        AnimatorSet animatorSet;
        dk3 dk3Var = this.i0;
        if (!dk3Var.m3) {
            return false;
        }
        boolean z = dk3Var.p3;
        ck3[] ck3VarArr = dk3Var.i0;
        if (!z) {
            if (Math.abs(ck3VarArr[1].getTranslationX()) < 1.0f) {
                dk3Var.i0[0].setTranslationX(r0.getMeasuredWidth() * (dk3Var.n3 ? -1 : 1));
                dk3Var.i0[1].setTranslationX(0.0f);
                dk3Var.s5(true);
                animatorSet = dk3Var.l3;
                if (animatorSet != null) {
                }
                dk3Var.m3 = false;
            }
            return dk3Var.m3;
        }
        if (Math.abs(ck3VarArr[0].getTranslationX()) < 1.0f) {
            dk3Var.i0[0].setTranslationX(0.0f);
            dk3Var.i0[1].setTranslationX(r0[0].getMeasuredWidth() * (dk3Var.n3 ? 1 : -1));
            dk3Var.s5(true);
            animatorSet = dk3Var.l3;
            if (animatorSet != null) {
                animatorSet.cancel();
                dk3Var.l3 = null;
            }
            dk3Var.m3 = false;
        }
        return dk3Var.m3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0028, code lost:
    
        if (r0.a() == false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0036, code lost:
    
        r0 = jq7.H2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0033, code lost:
    
        r0 = jq7.s3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0031, code lost:
    
        if (eve.I.o() == false) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void S(Canvas canvas, float f, Rect rect, Paint paint) {
        int i;
        ave aveVar;
        ave aveVar2;
        int i2;
        ave aveVar3;
        if (yda.f()) {
            dk3 dk3Var = this.i0;
            if (dk3Var.v4 != null) {
                i = ((e) dk3Var).currentAccount;
                aveVar = ((e) dk3Var).resourceProvider;
                if (n3h.d(i, aveVar)) {
                    aveVar2 = ((e) dk3Var).resourceProvider;
                    if (aveVar2 != null) {
                        aveVar3 = ((e) dk3Var).resourceProvider;
                    }
                    canvas.save();
                    canvas.translate(0.0f, -f);
                    dk3Var.v4.f(rect.left, rect.top + f, rect.right, rect.bottom + f, canvas);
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
        dk3 dk3Var = this.i0;
        aVar = ((e) dk3Var).actionBar;
        float height = aVar.getHeight();
        aj3 aj3Var = dk3Var.K3;
        float f = (aj3Var == null || !aj3Var.c()) ? 0.0f : dk3Var.K3.e;
        if (dk3Var.O) {
            height = vd4.A(1.0f, dk3Var.z3, (1.0f - f) * (1.0f - dk3Var.C1) * pm.M(81.0f), height);
        }
        return (int) vd4.A(1.0f, f, (1.0f - dk3Var.C1) * (1.0f - dk3Var.z3) * pm.M(48.0f), height + dk3Var.X);
    }

    public final int U() {
        dk3 dk3Var = this.i0;
        float f = dk3Var.R;
        aj3 aj3Var = dk3Var.K3;
        return (int) vd4.A(1.0f, dk3Var.C1, vd4.g(1.0f, (aj3Var == null || !aj3Var.c()) ? 0.0f : dk3Var.K3.e, 1.0f - dk3Var.z3, f), -getY());
    }

    public final boolean V(MotionEvent motionEvent, boolean z) {
        a aVar;
        dk3 dk3Var = this.i0;
        sj3 sj3Var = dk3Var.D0;
        int i = sj3Var.o0.get(sj3Var.O + (z ? 1 : -1), -1);
        if (i < 0) {
            return false;
        }
        getParent().requestDisallowInterceptTouchEvent(true);
        dk3Var.s3 = false;
        dk3Var.r3 = true;
        this.c0 = (int) (motionEvent.getX() + dk3Var.o3);
        aVar = ((e) dk3Var).actionBar;
        aVar.setEnabled(false);
        dk3Var.D0.setEnabled(false);
        ck3 ck3Var = dk3Var.i0[1];
        ck3Var.h = i;
        ck3Var.setVisibility(0);
        dk3Var.n3 = z;
        dk3Var.s5(false);
        dk3Var.x5(true);
        ck3[] ck3VarArr = dk3Var.i0;
        if (z) {
            ck3VarArr[1].setTranslationX(ck3VarArr[0].getMeasuredWidth());
            return true;
        }
        ck3VarArr[1].setTranslationX(-ck3VarArr[0].getMeasuredWidth());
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
        n15 n15Var;
        boolean z;
        boolean z2;
        float f;
        float f2;
        rj3 rj3Var;
        a aVar;
        aj3 aj3Var;
        dk3 dk3Var = this.i0;
        Paint paint = dk3Var.k1;
        n15Var = ((e) dk3Var).glassEngine;
        n15Var.g();
        if (dk3Var.U && (((aj3Var = dk3Var.K3) == null || !aj3Var.c()) && dk3Var.z3 == 0.0f)) {
            dk3Var.U = false;
            int i = (dk3Var.F3() && dk3Var.i0[0].s == 0) ? 1 : 0;
            zj3 zj3Var = dk3Var.i0[0].a;
            boolean z3 = dk3Var.V;
            if (z3) {
                if (!dk3Var.g1) {
                    if (i == 0) {
                        dk3Var.V = false;
                        z3 = false;
                    }
                    if (z3) {
                        z89 O = zj3Var.O(0, false);
                        if (O == null) {
                            dk3Var.V = false;
                        } else {
                            View view = O.a;
                            if (view.getBottom() <= zj3Var.getPaddingTop() - pm.M(81.0f)) {
                                dk3Var.V = false;
                            } else if (view.getTop() >= zj3Var.getPaddingTop()) {
                                dk3Var.V = false;
                            }
                        }
                        if (dk3Var.V) {
                        }
                    }
                }
                i = 0;
            }
            z89 O2 = zj3Var.O(i, false);
            if (O2 != null) {
                float paddingTop = zj3Var.getPaddingTop() - O2.a.getTop();
                if (paddingTop >= 0.0f) {
                    float f3 = -paddingTop;
                    float f4 = -dk3Var.x3();
                    if (f3 < f4) {
                        f3 = f4;
                    } else if (f3 > 0.0f) {
                        f3 = 0.0f;
                    }
                    dk3Var.f5(f3);
                } else {
                    dk3Var.f5(0.0f);
                }
            } else {
                dk3Var.f5(-dk3Var.x3());
            }
        }
        int T = T();
        z = ((e) dk3Var).inPreviewMode;
        int U = z ? pm.m : U();
        int i2 = T + U;
        dk3Var.K3.setCurrentTop(i2);
        boolean z4 = dk3Var.x3;
        Paint paint2 = this.a0;
        Rect rect = this.f0;
        if (z4) {
            float f5 = dk3Var.C1;
            if (f5 == 1.0f) {
                paint2.setColor(dk3Var.getThemedColor(eve.X5));
            } else if (f5 == 0.0f && (rj3Var = dk3Var.b0) != null) {
                rj3Var.setTranslationY(dk3Var.B3() + dk3Var.R);
            }
            rect.set(0, U, getMeasuredWidth(), i2 - pm.M(dk3Var.C1 * 2.0f));
            float f6 = dk3Var.C1;
            if (f6 < 0.0f) {
                if (f6 == 1.0f) {
                    paint = paint2;
                }
                S(canvas, 0.0f, rect, paint);
            }
            float f7 = dk3Var.C1;
            if (f7 > 0.0f && f7 < 1.0f) {
                paint2.setColor(dk3Var.getThemedColor(eve.X5));
                if (!dk3Var.v3 && dk3Var.w3) {
                    rect.set(0, U, getMeasuredWidth(), i2 - pm.M(dk3Var.C1 * 2.0f));
                    S(canvas, 0.0f, rect, paint2);
                }
                rj3 rj3Var2 = dk3Var.b0;
                if (rj3Var2 != null) {
                    aVar = ((e) dk3Var).actionBar;
                    int height = aVar.getHeight();
                    rj3Var2.setTranslationY(dk3Var.B3() + (i2 - (height + (dk3Var.D0 != null ? r10.getMeasuredHeight() : 0))));
                }
            }
        } else {
            z2 = ((e) dk3Var).inPreviewMode;
            if (!z2) {
                if (dk3Var.z3 > 0.0f) {
                    paint2.setColor(dk3Var.getThemedColor(eve.X5));
                    rect.set(0, Math.max(0, U), getMeasuredWidth(), i2 - pm.M(dk3Var.C1 * 2.0f));
                    S(canvas, 0.0f, rect, paint2);
                } else {
                    rect.set(0, Math.max(0, U), getMeasuredWidth(), i2 - pm.M(dk3Var.C1 * 2.0f));
                    S(canvas, 0.0f, rect, paint);
                }
            }
        }
        dk3Var.C3 = 0.0f;
        dk3Var.B3 = 0.0f;
        float min = 0.0f - Math.min((pm.M(48.0f) + pm.M(dk3Var.O ? 81.0f : 0.0f)) + dk3Var.R, dk3Var.z3 * (pm.M(48.0f) + pm.M(dk3Var.O ? 81.0f : 0.0f)));
        dk3Var.C3 = min;
        dk3Var.B3 = min;
        aj3 aj3Var2 = dk3Var.K3;
        if (aj3Var2 == null || !aj3Var2.c()) {
            rj3 rj3Var3 = dk3Var.b0;
            if (rj3Var3 != null) {
                rj3Var3.setTranslationY(pm.V1(((dk3Var.R + dk3Var.C3) + dk3Var.X) - pm.M(4.0f), -pm.M((dk3Var.O ? 81 : 0) + 48), dk3Var.C1));
            }
            f = 1.0f;
        } else {
            float f8 = dk3Var.K3.e;
            float x3 = dk3Var.C3 - ((dk3Var.x3() + dk3Var.R) * f8);
            dk3Var.C3 = x3;
            dk3Var.B3 = x3;
            f = dk3Var.K0 ? 1.0f - Utilities.i(f8 / 0.5f, 1.0f, 0.0f) : 1.0f;
            sj3 sj3Var = dk3Var.D0;
            if (sj3Var != null && sj3Var.getVisibility() == 0) {
                dk3Var.C3 -= (1.0f - dk3Var.r.e) * dk3Var.D0.getMeasuredHeight();
            }
            rj3 rj3Var4 = dk3Var.b0;
            if (rj3Var4 != null) {
                rj3Var4.setTranslationY(dk3Var.B3() + pm.V1(dk3Var.R + dk3Var.C3, -pm.M(dk3Var.O ? 81.0f : 0.0f), f8));
            }
            if (dk3Var.H) {
                float f9 = dk3Var.I ? 0.0f : dk3Var.R;
                f2 = -pm.V1(-f9, f9, dk3Var.K3.e);
            } else {
                f2 = 0.0f;
            }
            dk3Var.i0[0].setTranslationY(f2 - (((dk3Var.O ? pm.M(81.0f) + 0.0f : 0.0f) + pm.M(48.0f)) * dk3Var.K3.e));
        }
        dk3Var.y5();
        dk3Var.N5(f);
        super.dispatchDraw(canvas);
        dk3Var.s3(canvas, i2);
        wb wbVar = dk3Var.O0;
        if (wbVar != null && wbVar.getVisibility() == 0) {
            float alpha = dk3Var.O0.getAlpha();
            wb wbVar2 = dk3Var.O0;
            if (alpha == 1.0f) {
                wbVar2.draw(canvas);
            } else if (wbVar2.getAlpha() != 0.0f) {
                canvas.saveLayerAlpha(dk3Var.O0.getLeft(), dk3Var.O0.getTop(), dk3Var.O0.getRight(), dk3Var.O0.getBottom(), (int) (dk3Var.O0.getAlpha() * 255.0f), 31);
                canvas.translate(dk3Var.O0.getLeft(), dk3Var.O0.getTop());
                dk3Var.O0.draw(canvas);
                canvas.restore();
            }
        }
        if (!dk3Var.a0 && dk3Var.d3 == 0) {
            pm.P(canvas, this, dk3Var.getThemedColor(eve.X5), dk3Var.p4, 1.0f);
        }
        dk3Var.Z = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return this.h0.a(this, motionEvent) || super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a aVar;
        a aVar2;
        dk3 dk3Var = this.i0;
        if (view == dk3Var.O0) {
            return true;
        }
        ck3[] ck3VarArr = dk3Var.i0;
        if (view == ck3VarArr[0] || ((ck3VarArr.length > 1 && view == ck3VarArr[1]) || view == dk3Var.O1 || view == dk3Var.D0)) {
            canvas.save();
            if (view != dk3Var.O1 && view != dk3Var.D0) {
                canvas.clipRect(0.0f, (-getY()) + U() + T(), getMeasuredWidth(), getMeasuredHeight());
            }
            float f = dk3Var.g4;
            if (f != 1.0f) {
                if (dk3Var.h4) {
                    canvas.translate((1.0f - dk3Var.g4) * pm.M(40.0f) * (-1), 0.0f);
                } else {
                    float t = s98.t(1.0f, f, 0.05f, 1.0f);
                    canvas.translate((1.0f - dk3Var.g4) * (-pm.M(4.0f)), 0.0f);
                    canvas.scale(t, t, 0.0f, (-getY()) + dk3Var.R + T());
                }
            }
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        aVar = ((e) dk3Var).actionBar;
        if (view != aVar || dk3Var.g4 == 1.0f) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        if (dk3Var.h4) {
            canvas.translate((1.0f - dk3Var.g4) * pm.M(40.0f) * (-1), 0.0f);
        } else {
            float t2 = s98.t(1.0f, dk3Var.g4, 0.05f, 1.0f);
            canvas.translate((1.0f - dk3Var.g4) * (-pm.M(4.0f)), 0.0f);
            aVar2 = ((e) dk3Var).actionBar;
            canvas.scale(t2, t2, 0.0f, (a.getCurrentActionBarHeight() / 2.0f) + (aVar2.getOccupyStatusBar() ? pm.m : 0));
        }
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild2;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // gla, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        cn cnVar = this.i0.I3;
        if (cnVar != null) {
            cnVar.a();
        }
    }

    @Override // gla, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        cn cnVar = this.i0.I3;
        if (cnVar != null) {
            cnVar.b();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        a aVar;
        sj3 sj3Var;
        int actionMasked = motionEvent.getActionMasked();
        dk3 dk3Var = this.i0;
        if (actionMasked == 1 || actionMasked == 3) {
            aVar = ((e) dk3Var).actionBar;
            if (aVar.D()) {
                dk3Var.d1 = true;
            }
        }
        return Q() || ((sj3Var = dk3Var.D0) != null && sj3Var.T) || onTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0079  */
    @Override // gla, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
        xi3 xi3Var;
        xi3 xi3Var2;
        a aVar2;
        a aVar3;
        wj3 wj3Var = this;
        int childCount = wj3Var.getChildCount();
        int J = wj3Var.J();
        int i11 = 0;
        wj3Var.setBottomClip(0);
        int measuredWidth = wj3Var.getMeasuredWidth();
        int measuredHeight = wj3Var.getMeasuredHeight();
        int i12 = 0;
        while (true) {
            dk3Var = wj3Var.i0;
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
                int i14 = i13 & jq7.w1;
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
                        if (childAt != dk3Var.b0 || childAt == dk3Var.d0 || childAt == (xi3Var2 = dk3Var.I0)) {
                            aVar = ((e) dk3Var).actionBar;
                            i10 = aVar.getMeasuredHeight();
                            if (childAt != dk3Var.b0 && childAt != dk3Var.I0 && childAt != dk3Var.d0) {
                                i10 += pm.M(48.0f);
                            }
                            if (dk3Var.O && childAt == dk3Var.b0) {
                                i10 = pm.M(81.0f) + i10;
                            }
                            xi3Var = dk3Var.I0;
                            if (childAt == xi3Var && xi3Var.getPremiumHint() != null) {
                                dk3Var.I0.getPremiumHint().layout(i7, op1.h(54.0f, i10, measuredHeight2), i7 + measuredWidth2, dk3Var.I0.getPremiumHint().getMeasuredHeight() + op1.h(54.0f, i10, measuredHeight2));
                            }
                            if (childAt == dk3Var.b0) {
                                i10 += pm.M(2.0f);
                            }
                        } else if (childAt == dk3Var.G0) {
                            i10 = -pm.M(dk3Var.a);
                        } else if (childAt instanceof l83) {
                            aVar3 = ((e) dk3Var).actionBar;
                            i10 = aVar3.getMeasuredHeight();
                        } else if (childAt instanceof ck3) {
                            i10 = i11;
                        } else if (childAt == dk3Var.O1 || childAt == dk3Var.P1 || childAt == dk3Var.D0) {
                            aVar2 = ((e) dk3Var).actionBar;
                            i10 = pm.M(48.0f) + aVar2.getMeasuredHeight() + i10;
                        } else if (xi3Var2 != null && xi3Var2.getPremiumHint() == childAt) {
                        }
                        childAt.layout(i7, i10, measuredWidth2 + i7, measuredHeight2 + i10);
                    } else {
                        i8 = ((measuredHeight - measuredHeight2) / 2) + layoutParams.topMargin;
                        i9 = layoutParams.bottomMargin;
                    }
                    i10 = i8 - i9;
                    if (childAt != dk3Var.b0) {
                    }
                    aVar = ((e) dk3Var).actionBar;
                    i10 = aVar.getMeasuredHeight();
                    if (childAt != dk3Var.b0) {
                        i10 += pm.M(48.0f);
                    }
                    if (dk3Var.O) {
                        i10 = pm.M(81.0f) + i10;
                    }
                    xi3Var = dk3Var.I0;
                    if (childAt == xi3Var) {
                        dk3Var.I0.getPremiumHint().layout(i7, op1.h(54.0f, i10, measuredHeight2), i7 + measuredWidth2, dk3Var.I0.getPremiumHint().getMeasuredHeight() + op1.h(54.0f, i10, measuredHeight2));
                    }
                    if (childAt == dk3Var.b0) {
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
                if (childAt != dk3Var.b0) {
                }
                aVar = ((e) dk3Var).actionBar;
                i10 = aVar.getMeasuredHeight();
                if (childAt != dk3Var.b0) {
                }
                if (dk3Var.O) {
                }
                xi3Var = dk3Var.I0;
                if (childAt == xi3Var) {
                }
                if (childAt == dk3Var.b0) {
                }
                childAt.layout(i7, i10, measuredWidth2 + i7, measuredHeight2 + i10);
            }
            i12++;
            i11 = 0;
            wj3Var = this;
        }
        mj3 mj3Var = dk3Var.G0;
        if (mj3Var != null) {
            mj3Var.setKeyboardHeight(J);
        }
        K();
        dk3Var.E5();
        dk3Var.y5();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        a aVar;
        a aVar2;
        a aVar3;
        a aVar4;
        a aVar5;
        dk3 dk3Var = this.i0;
        byte b = dk3Var.a;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        boolean z = size2 > size;
        setMeasuredDimension(size, size2);
        t7 t7Var = dk3Var.q0;
        if (t7Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) t7Var.getLayoutParams();
            aVar5 = ((e) dk3Var).actionBar;
            layoutParams.topMargin = aVar5.getOccupyStatusBar() ? pm.m : 0;
            layoutParams.height = a.getCurrentActionBarHeight();
        }
        aVar = ((e) dk3Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        int J = J();
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt != null && childAt.getVisibility() != 8) {
                aVar2 = ((e) dk3Var).actionBar;
                if (childAt != aVar2) {
                    if (childAt instanceof l83) {
                        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
                        int size3 = View.MeasureSpec.getSize(i2);
                        int M = pm.M(10.0f);
                        int M2 = pm.M(2.0f) + size3;
                        aVar4 = ((e) dk3Var).actionBar;
                        childAt.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.max(M, M2 - aVar4.getMeasuredHeight()), TLObject.FLAG_30));
                    } else if (childAt instanceof ck3) {
                        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
                        int M3 = pm.M(2.0f) + size2;
                        if (dk3Var.K3.c()) {
                            if (dk3Var.x) {
                                M3 = pm.M(50.0f) + M3;
                            }
                            if (dk3Var.O) {
                                M3 = pm.M(81.0f) + M3;
                            }
                            M3 = pm.M(48.0f) + M3;
                        }
                        int i4 = M3 + dk3Var.T;
                        if (dk3Var.A3 == null) {
                            childAt.setTranslationY(0.0f);
                        }
                        int i5 = dk3Var.i4 ? (int) (i4 * 0.05f) : 0;
                        childAt.setPadding(childAt.getPaddingLeft(), childAt.getPaddingTop(), childAt.getPaddingRight(), i5);
                        childAt.measure(makeMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.max(pm.M(10.0f), i4 + i5), TLObject.FLAG_30));
                        childAt.setPivotX(childAt.getMeasuredWidth() / 2.0f);
                    } else {
                        mj3 mj3Var = dk3Var.G0;
                        if (childAt == mj3Var) {
                            mj3Var.setTranslationY(dk3Var.M0);
                            dk3Var.G0.v0.setKeyboardHeight(J);
                            int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
                            int makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(pm.M(b) + View.MeasureSpec.getSize(i2), TLObject.FLAG_30);
                            dk3Var.j3(true);
                            childAt.measure(makeMeasureSpec3, makeMeasureSpec4);
                            childAt.setPivotX(childAt.getMeasuredWidth() / 2.0f);
                            Rect rect = pm.Q;
                            aVar3 = ((e) dk3Var).actionBar;
                            rect.set(0, (pm.M(b) + aVar3.getMeasuredHeight()) - pm.M(2.0f), childAt.getMeasuredWidth(), childAt.getMeasuredHeight());
                        } else {
                            qi3 qi3Var = dk3Var.G1;
                            if (qi3Var == null || !qi3Var.b1(childAt)) {
                                if (childAt == dk3Var.K3) {
                                    int size4 = View.MeasureSpec.getSize(i2);
                                    int i6 = dk3Var.i4 ? (int) (size4 * 0.05f) : 0;
                                    dk3Var.K3.setTransitionPaddingBottom(i6);
                                    childAt.measure(i, View.MeasureSpec.makeMeasureSpec(Math.max(pm.M(10.0f), size4 + i6), TLObject.FLAG_30));
                                } else {
                                    measureChildWithMargins(childAt, i, 0, i2, 0);
                                }
                            } else if (!pm.E) {
                                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                            } else if (pm.S1()) {
                                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(pm.M(320.0f), getPaddingTop() + (size2 - pm.m)), TLObject.FLAG_30));
                            } else {
                                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (size2 - pm.m), TLObject.FLAG_30));
                            }
                        }
                    }
                }
            }
        }
        if (z != this.g0) {
            post(new vj3(this, (byte) 1));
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
        hm5 hm5Var;
        sj3 sj3Var;
        hm5 hm5Var2;
        hm5 hm5Var3;
        hm5 hm5Var4;
        float f;
        float f2;
        a aVar;
        boolean z;
        float measuredWidth;
        int i;
        int i2;
        r92 r92Var;
        dk3 dk3Var = this.i0;
        hm5Var = ((e) dk3Var).parentLayout;
        Object[] objArr = 0;
        if (hm5Var != null && (sj3Var = dk3Var.D0) != null && !sj3Var.n && !dk3Var.o2 && !dk3Var.K3.c()) {
            hm5Var2 = ((e) dk3Var).parentLayout;
            if (!((ActionBarLayout) hm5Var2).i()) {
                hm5Var3 = ((e) dk3Var).parentLayout;
                if (!((ActionBarLayout) hm5Var3).w()) {
                    hm5Var4 = ((e) dk3Var).parentLayout;
                    if (!((ActionBarLayout) hm5Var4).n && (motionEvent == null || dk3Var.r3 || (motionEvent.getY() > T() + U() && ((r92Var = dk3Var.D1) == null || r92Var.getVisibility() != 0 || motionEvent.getY() < dk3Var.D1.getY())))) {
                        if (dk3Var.W0 != 3) {
                            i = ((e) dk3Var).currentAccount;
                            if (yda.m(i) != 5) {
                                i2 = ((e) dk3Var).currentAccount;
                                if (yda.m(i2) == 2) {
                                    ck3 ck3Var = dk3Var.i0[0];
                                    if (ck3Var != null) {
                                        int i3 = ck3Var.d.h;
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
                        if (motionEvent != null && motionEvent.getAction() == 0 && Q()) {
                            dk3Var.r3 = true;
                            this.b0 = motionEvent.getPointerId(0);
                            int x = (int) motionEvent.getX();
                            this.c0 = x;
                            boolean z2 = dk3Var.n3;
                            ck3[] ck3VarArr = dk3Var.i0;
                            float f3 = x;
                            if (z2) {
                                float translationX = dk3Var.i0[0].getTranslationX() + ck3VarArr[0].getMeasuredWidth();
                                ck3[] ck3VarArr2 = dk3Var.i0;
                                if (f3 < translationX) {
                                    dk3Var.o3 = ck3VarArr2[0].getTranslationX();
                                } else {
                                    ck3 ck3Var2 = ck3VarArr2[0];
                                    ck3 ck3Var3 = ck3VarArr2[1];
                                    ck3VarArr2[0] = ck3Var3;
                                    ck3VarArr2[1] = ck3Var2;
                                    dk3Var.n3 = false;
                                    dk3Var.o3 = ck3Var3.getTranslationX();
                                    dk3Var.D0.j(1.0f, dk3Var.i0[0].h);
                                    dk3Var.D0.j(dk3Var.o3 / r10[0].getMeasuredWidth(), dk3Var.i0[1].h);
                                    dk3Var.x5(true);
                                    dk3Var.i0[0].d.getClass();
                                    dk3Var.i0[1].d.getClass();
                                }
                            } else {
                                float translationX2 = dk3Var.i0[1].getTranslationX() + ck3VarArr[1].getMeasuredWidth();
                                ck3[] ck3VarArr3 = dk3Var.i0;
                                if (f3 < translationX2) {
                                    ck3 ck3Var4 = ck3VarArr3[0];
                                    ck3 ck3Var5 = ck3VarArr3[1];
                                    ck3VarArr3[0] = ck3Var5;
                                    ck3VarArr3[1] = ck3Var4;
                                    dk3Var.n3 = true;
                                    dk3Var.o3 = ck3Var5.getTranslationX();
                                    dk3Var.D0.j(1.0f, dk3Var.i0[0].h);
                                    dk3Var.D0.j((-dk3Var.o3) / r10[0].getMeasuredWidth(), dk3Var.i0[1].h);
                                    dk3Var.x5(true);
                                    dk3Var.i0[0].d.getClass();
                                    dk3Var.i0[1].d.getClass();
                                } else {
                                    dk3Var.o3 = ck3VarArr3[0].getTranslationX();
                                }
                            }
                            dk3Var.l3.removeAllListeners();
                            dk3Var.l3.cancel();
                            dk3Var.m3 = false;
                        } else if (motionEvent != null && motionEvent.getAction() == 0) {
                            dk3Var.o3 = 0.0f;
                        }
                        if (motionEvent != null && motionEvent.getAction() == 0 && !dk3Var.r3 && !dk3Var.s3 && dk3Var.D0.getVisibility() == 0) {
                            this.b0 = motionEvent.getPointerId(0);
                            dk3Var.s3 = true;
                            this.c0 = (int) motionEvent.getX();
                            this.d0 = (int) motionEvent.getY();
                            this.e0.clear();
                        } else if (motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.b0) {
                            int x2 = (int) ((motionEvent.getX() - this.c0) + dk3Var.o3);
                            int abs = Math.abs(((int) motionEvent.getY()) - this.d0);
                            if (dk3Var.r3 && (!dk3Var.n3 ? x2 < 0 : x2 > 0)) {
                                if (!V(motionEvent, x2 < 0)) {
                                    dk3Var.s3 = true;
                                    dk3Var.r3 = false;
                                    dk3Var.i0[0].setTranslationX(0.0f);
                                    dk3Var.i0[1].setTranslationX(dk3Var.n3 ? r6[0].getMeasuredWidth() : -r6[0].getMeasuredWidth());
                                    dk3Var.D0.j(0.0f, dk3Var.i0[1].h);
                                }
                            }
                            if (dk3Var.s3 && !dk3Var.r3) {
                                float d1 = pm.d1(true, 0.3f);
                                int x3 = (int) (motionEvent.getX() - this.c0);
                                if (Math.abs(x3) >= d1 && Math.abs(x3) > abs) {
                                    V(motionEvent, x2 < 0);
                                }
                            } else if (dk3Var.r3) {
                                dk3Var.i0[0].setTranslationX(x2);
                                boolean z3 = dk3Var.n3;
                                ck3[] ck3VarArr4 = dk3Var.i0;
                                if (z3) {
                                    ck3VarArr4[1].setTranslationX(ck3VarArr4[0].getMeasuredWidth() + x2);
                                } else {
                                    ck3VarArr4[1].setTranslationX(x2 - ck3VarArr4[0].getMeasuredWidth());
                                }
                                float abs2 = Math.abs(x2) / dk3Var.i0[0].getMeasuredWidth();
                                ck3 ck3Var6 = dk3Var.i0[1];
                                if (ck3Var6.I && abs2 > 0.3f) {
                                    dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                                    dk3Var.D0.n(dk3Var.i0[1].h);
                                    pm.i3(new vj3(this, objArr == true ? 1 : 0), 200L);
                                    return false;
                                }
                                dk3Var.D0.j(abs2, ck3Var6.h);
                            }
                        } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.b0 && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
                            this.e0.computeCurrentVelocity(1000, dk3Var.q3);
                            if (motionEvent == null || motionEvent.getAction() == 3) {
                                f = 0.0f;
                                f2 = 0.0f;
                            } else {
                                f = this.e0.getXVelocity();
                                f2 = this.e0.getYVelocity();
                                if (!dk3Var.r3 && Math.abs(f) >= 3000.0f && Math.abs(f) > Math.abs(f2)) {
                                    V(motionEvent, f < 0.0f);
                                }
                            }
                            if (dk3Var.r3) {
                                float x4 = dk3Var.i0[0].getX();
                                dk3Var.l3 = new AnimatorSet();
                                if (dk3Var.i0[1].I) {
                                    dk3Var.p3 = true;
                                    z = true;
                                } else if (dk3Var.o3 != 0.0f) {
                                    float abs3 = Math.abs(f);
                                    boolean z4 = dk3Var.n3;
                                    if (abs3 > 1500.0f) {
                                        z = !z4 ? f >= 0.0f : f <= 0.0f;
                                        dk3Var.p3 = z;
                                    } else {
                                        ck3[] ck3VarArr5 = dk3Var.i0;
                                        if (z4) {
                                            z = ck3VarArr5[1].getX() > ((float) (dk3Var.i0[0].getMeasuredWidth() >> 1));
                                            dk3Var.p3 = z;
                                        } else {
                                            z = ck3VarArr5[0].getX() < ((float) (dk3Var.i0[0].getMeasuredWidth() >> 1));
                                            dk3Var.p3 = z;
                                        }
                                    }
                                } else {
                                    z = Math.abs(x4) < ((float) dk3Var.i0[0].getMeasuredWidth()) / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2));
                                    dk3Var.p3 = z;
                                }
                                Property property = View.TRANSLATION_X;
                                if (z) {
                                    measuredWidth = Math.abs(x4);
                                    boolean z5 = dk3Var.n3;
                                    AnimatorSet animatorSet = dk3Var.l3;
                                    if (z5) {
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(dk3Var.i0[0], (Property<ck3, Float>) property, 0.0f), ObjectAnimator.ofFloat(dk3Var.i0[1], (Property<ck3, Float>) property, r12.getMeasuredWidth()));
                                    } else {
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(dk3Var.i0[0], (Property<ck3, Float>) property, 0.0f), ObjectAnimator.ofFloat(dk3Var.i0[1], (Property<ck3, Float>) property, -r12.getMeasuredWidth()));
                                    }
                                } else {
                                    measuredWidth = dk3Var.i0[0].getMeasuredWidth() - Math.abs(x4);
                                    dk3Var.P5(dk3Var.i0[1].h, true);
                                    boolean z6 = dk3Var.n3;
                                    AnimatorSet animatorSet2 = dk3Var.l3;
                                    if (z6) {
                                        animatorSet2.playTogether(ObjectAnimator.ofFloat(dk3Var.i0[0], (Property<ck3, Float>) property, -r9.getMeasuredWidth()), ObjectAnimator.ofFloat(dk3Var.i0[1], (Property<ck3, Float>) property, 0.0f));
                                    } else {
                                        animatorSet2.playTogether(ObjectAnimator.ofFloat(dk3Var.i0[0], (Property<ck3, Float>) property, r9.getMeasuredWidth()), ObjectAnimator.ofFloat(dk3Var.i0[1], (Property<ck3, Float>) property, 0.0f));
                                    }
                                }
                                dk3Var.l3.setInterpolator(dk3.K4);
                                int measuredWidth2 = getMeasuredWidth();
                                float f4 = measuredWidth2 / 2;
                                float J = (pm.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth2)) * f4) + f4;
                                dk3Var.l3.setDuration(Math.max(jq7.f2, Math.min(Math.abs(f) > 0.0f ? Math.round(Math.abs(J / r5) * 1000.0f) << 2 : (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f), 600)));
                                dk3Var.l3.addListener(new ve2((Object) this, (byte) 13));
                                dk3Var.l3.start();
                                dk3Var.m3 = true;
                                dk3Var.r3 = false;
                            } else {
                                dk3Var.s3 = false;
                                aVar = ((e) dk3Var).actionBar;
                                aVar.setEnabled(true);
                                dk3Var.D0.setEnabled(true);
                            }
                            VelocityTracker velocityTracker2 = this.e0;
                            if (velocityTracker2 != null) {
                                velocityTracker2.recycle();
                                this.e0 = null;
                            }
                        }
                        return dk3Var.r3;
                    }
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        dk3 dk3Var = this.i0;
        if (dk3Var.s3 && !dk3Var.r3) {
            onTouchEvent(null);
        }
        super.requestDisallowInterceptTouchEvent(z);
    }
}
