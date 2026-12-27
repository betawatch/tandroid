// default package

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class zn3 extends vh6 {
    public boolean I;
    public boolean J;
    public ValueAnimator K;
    public final /* synthetic */ xp3 L;
    public final /* synthetic */ yp3 M;

    public zn3(yp3 yp3Var, xp3 xp3Var) {
        this.M = yp3Var;
        this.L = xp3Var;
    }

    @Override // vh6
    public final int Q0() {
        xp3 xp3Var = this.L;
        return (xp3Var.s == 0 && this.M.F3() && xp3Var.w == 2) ? 1 : 0;
    }

    @Override // vh6, bo9
    public final void a0(ul2 ul2Var, no9 no9Var) {
        boolean z = z31.a;
        try {
            super.a0(ul2Var, no9Var);
        } catch (IndexOutOfBoundsException e) {
            lk4.g(e, true);
            an.h3(new yn3(this.L, (byte) 0));
        }
    }

    @Override // vh6
    public final void a1(View view, View view2, int i, int i2) {
        this.I = true;
        super.a1(view, view2, i, i2);
        this.I = false;
    }

    @Override // bo9
    public final void e0() {
        ValueAnimator valueAnimator = this.K;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.K.cancel();
        }
        xp3 xp3Var = this.L;
        if (xp3Var.a.getScrollState() != 1) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.M.X, 0.0f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new em(this, xp3Var, (byte) 14));
            this.K.addListener(new pi2((Object) this, (byte) 12));
            this.K.setDuration(200L);
            this.K.setInterpolator(c93.f);
            this.K.start();
        }
    }

    @Override // vh6
    public final void g1(int i, int i2) {
        if (this.I) {
            i2 -= this.L.a.getPaddingTop();
        }
        super.g1(i, i2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x002b, code lost:
    
        if (r4.Q2(r6) != false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0045, code lost:
    
        if (r11.D() == false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:227:0x0185, code lost:
    
        if (r8.D() == false) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:253:0x01d9, code lost:
    
        if (r8.D() == false) goto L137;
     */
    /* JADX WARN: Code restructure failed: missing block: B:281:0x0259, code lost:
    
        if (r8 <= (-1)) goto L169;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0075, code lost:
    
        if (r11.D() == false) goto L37;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:176:0x03fb A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:188:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00e1 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x028f  */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4, types: [int] */
    /* JADX WARN: Type inference failed for: r20v0 */
    /* JADX WARN: Type inference failed for: r20v1 */
    /* JADX WARN: Type inference failed for: r20v7 */
    /* JADX WARN: Type inference failed for: r20v8 */
    /* JADX WARN: Type inference failed for: r5v4, types: [bo9, zn3] */
    /* JADX WARN: Type inference failed for: r8v12, types: [bo9, zn3] */
    @Override // vh6, bo9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int n0(int i, ul2 ul2Var, no9 no9Var) {
        boolean z;
        int M;
        ?? r20;
        boolean z2;
        boolean z3;
        int i2;
        boolean z4;
        boolean z5;
        float f;
        int i3;
        int i4;
        a aVar;
        a aVar2;
        a aVar3;
        a aVar4;
        int i5;
        int M2;
        View m;
        int n0;
        co3 co3Var;
        float viewOffset;
        float f2;
        a aVar5;
        a aVar6;
        a aVar7;
        a aVar8;
        yp3 yp3Var = this.M;
        UndoView[] undoViewArr = yp3Var.C0;
        xp3 xp3Var = this.L;
        up3 up3Var = xp3Var.a;
        int i6 = 0;
        if (!up3Var.Z1) {
            boolean z6 = up3Var.getScrollState() == 1;
            if (z6 != this.J) {
                this.J = z6;
                if (!z6) {
                }
            }
            float f3 = 0.0f;
            if (i > 0 && yp3Var.X != 0.0f) {
                aVar7 = ((e) yp3Var).actionBar;
                if (aVar7 != null) {
                    aVar8 = ((e) yp3Var).actionBar;
                }
                float f4 = yp3Var.X - i;
                if (f4 < 0.0f) {
                    i6 = (int) (-f4);
                } else {
                    f3 = f4;
                }
                yp3Var.i5(xp3Var, f3);
                return super.n0(i6, ul2Var, no9Var);
            }
            if (yp3Var.O && yp3Var.d3 == 0) {
                aVar5 = ((e) yp3Var).actionBar;
                if (aVar5 != null) {
                    aVar6 = ((e) yp3Var).actionBar;
                }
                z = true;
                int paddingTop = xp3Var.a.getPaddingTop();
                M = (z || yp3Var.K3.c() || yp3Var.V) ? paddingTop : paddingTop - an.M(81.0f);
                if (yp3Var.V && xp3Var.s == 0 && !yp3Var.q2 && yp3Var.b3 == 0) {
                    if (yp3Var.d3 == 0) {
                        wp7 messagesController = yp3Var.getMessagesController();
                        messagesController.getClass();
                        if (pwa.m1) {
                            ?? r202 = 1;
                            boolean z7 = z;
                            z2 = z7;
                            z3 = r202;
                            if (messagesController.W.f(2305843009213693953L) != null) {
                                z2 = z7;
                                z3 = r202;
                                if (xp3Var.w == 2) {
                                    i2 = 1;
                                    z5 = z7;
                                    z4 = r202;
                                    if ((i2 == 0 || (z5 && !yp3Var.K3.c())) && i < 0) {
                                        xp3Var.a.setOverScrollMode(0);
                                        int K0 = xp3Var.c.K0();
                                        f = 1.0f;
                                        ?? r11 = (K0 == 0 || (m = xp3Var.c.m(K0)) == null || m.getBottom() - M > an.M(1.0f)) ? K0 : z4;
                                        if (!z6) {
                                            if (r11 != 0 || i2 == 0) {
                                                i3 = -1;
                                                if (((r11 == z4 && i2 != 0) || r11 == 0) && z5 && z6 && !yp3Var.K3.c()) {
                                                    float f5 = yp3Var.R;
                                                    up3 up3Var2 = xp3Var.a;
                                                    if (f5 == 0.0f) {
                                                        up3Var2.setOverScrollMode(0);
                                                    } else {
                                                        up3Var2.setOverScrollMode(2);
                                                    }
                                                    i4 = (int) (i * 0.3f);
                                                }
                                            } else {
                                                View m2 = xp3Var.c.m(r11);
                                                float top = ((m2.getTop() - paddingTop) / m2.getMeasuredHeight()) + 1.0f;
                                                if (top > 1.0f) {
                                                    top = 1.0f;
                                                }
                                                xp3Var.a.setOverScrollMode(2);
                                                i4 = (int) uwb.B(top, 0.25f, 0.45f, i);
                                                if (i4 > -1) {
                                                    i4 = -1;
                                                }
                                                UndoView undoView = undoViewArr[0];
                                                if (undoView != null && undoView.getVisibility() == 0) {
                                                    boolean z8 = z4;
                                                    undoViewArr[0].d(z8 ? 1 : 0, z8);
                                                }
                                            }
                                            i3 = i4;
                                            if (xp3Var.s == 0) {
                                                viewOffset = ((int) xp3Var.a.getViewOffset()) - i;
                                                if (viewOffset >= 0.0f) {
                                                }
                                                xp3Var.a.setViewsOffset(f2);
                                            }
                                            if (xp3Var.s == 0) {
                                            }
                                            n0 = super.n0(i3, ul2Var, no9Var);
                                            if (n0 == 0) {
                                                yp3Var.i5(xp3Var, yp3Var.X - (yp3Var.I0.getOverScrollCoef() * i));
                                            }
                                            return n0;
                                        }
                                        View m3 = xp3Var.c.m(r11);
                                        if (m3 != null && r11 < 10) {
                                            int i7 = 0;
                                            while (i2 < r11) {
                                                do3 do3Var = xp3Var.d;
                                                if (((hq3) do3Var.Q.get(i2)).a == 0) {
                                                    if (!((hq3) do3Var.Q.get(i2)).f || do3Var.N) {
                                                        M2 = an.M(pwa.l1 ? 76.0f : 70.0f);
                                                    } else {
                                                        M2 = an.M(pwa.l1 ? 86.0f : 91.0f);
                                                    }
                                                    i5 = M2 + 1;
                                                } else {
                                                    i5 = 0;
                                                }
                                                i7 += i5;
                                                i2++;
                                            }
                                            int i8 = (-(m3.getTop() - M)) + i7;
                                            if (!yp3Var.K3.c()) {
                                                aVar3 = ((e) yp3Var).actionBar;
                                                if (aVar3 != null) {
                                                    aVar4 = ((e) yp3Var).actionBar;
                                                }
                                                i8 -= an.M(48.0f);
                                            }
                                            if (z5 && ((((ValueAnimator) xp3Var.b.c) != null || yp3Var.I0.g()) && !yp3Var.K3.c() && !yp3Var.V)) {
                                                i8 += an.M(81.0f);
                                            }
                                            if ((((ValueAnimator) xp3Var.b.c) != null || yp3Var.I0.g()) && !yp3Var.K3.c() && !yp3Var.V) {
                                                aVar = ((e) yp3Var).actionBar;
                                                if (aVar != null) {
                                                    aVar2 = ((e) yp3Var).actionBar;
                                                }
                                                i8 += an.M(48.0f);
                                            }
                                            if (i8 < Math.abs(i)) {
                                                i3 = -i8;
                                                if (xp3Var.s == 0 && xp3Var.a.getViewOffset() != 0.0f && i > 0 && z6) {
                                                    viewOffset = ((int) xp3Var.a.getViewOffset()) - i;
                                                    if (viewOffset >= 0.0f) {
                                                        i3 = (int) viewOffset;
                                                        f2 = 0.0f;
                                                    } else {
                                                        f2 = viewOffset;
                                                        i3 = 0;
                                                    }
                                                    xp3Var.a.setViewsOffset(f2);
                                                }
                                                if (xp3Var.s == 0 || xp3Var.w == 0 || !yp3Var.F3() || yp3Var.V) {
                                                    n0 = super.n0(i3, ul2Var, no9Var);
                                                    if (n0 == 0 && i < 0 && z6 && !yp3Var.K3.c() && z5 && yp3Var.z3 == 0.0f) {
                                                        yp3Var.i5(xp3Var, yp3Var.X - (yp3Var.I0.getOverScrollCoef() * i));
                                                    }
                                                    return n0;
                                                }
                                                int n02 = super.n0(i3, ul2Var, no9Var);
                                                co3 co3Var2 = xp3Var.n;
                                                if (co3Var2 != null) {
                                                    co3Var2.a = n02;
                                                }
                                                int K02 = xp3Var.c.K0();
                                                View m4 = K02 == 0 ? xp3Var.c.m(K02) : null;
                                                if (K02 != 0 || m4 == null || m4.getBottom() - M < an.M(4.0f)) {
                                                    yp3Var.i3 = 0L;
                                                    yp3Var.k3 = false;
                                                    boolean z9 = xp3Var.w != 2;
                                                    xp3Var.w = (byte) 2;
                                                    if (z9 && an.E1()) {
                                                        an.k2(oo6.M0(2131754920, null));
                                                    }
                                                    co3 co3Var3 = xp3Var.n;
                                                    if (co3Var3 != null) {
                                                        ValueAnimator valueAnimator = co3Var3.z;
                                                        if (valueAnimator != null) {
                                                            valueAnimator.cancel();
                                                        }
                                                        ul3 ul3Var = co3Var3.H;
                                                        if (ul3Var != null) {
                                                            ul3Var.removeCallbacks(co3Var3.d0);
                                                        }
                                                        co3Var3.x = 0.0f;
                                                        co3Var3.y = false;
                                                        co3Var3.e0 = false;
                                                        xp3Var.n.f(0.0f);
                                                        xp3Var.n.I = xp3Var.a;
                                                    }
                                                } else {
                                                    if (yp3Var.i3 == 0) {
                                                        yp3Var.i3 = System.currentTimeMillis();
                                                    }
                                                    if (xp3Var.w == 2 && (co3Var = xp3Var.n) != null) {
                                                        co3Var.g();
                                                    }
                                                    if (z5 && !yp3Var.K3.c() && !yp3Var.V) {
                                                        M += an.M(81.0f);
                                                    }
                                                    float top2 = ((m4.getTop() - M) / m4.getMeasuredHeight()) + f;
                                                    if (top2 > f) {
                                                        top2 = f;
                                                    }
                                                    boolean z10 = top2 > 0.85f && System.currentTimeMillis() - yp3Var.i3 > 220;
                                                    if (yp3Var.k3 != z10) {
                                                        yp3Var.k3 = z10;
                                                        if (xp3Var.w == 2) {
                                                            try {
                                                                xp3Var.a.performHapticFeedback(3, 2);
                                                            } catch (Exception unused) {
                                                            }
                                                            co3 co3Var4 = xp3Var.n;
                                                            if (co3Var4 != null) {
                                                                co3Var4.a(z10);
                                                            }
                                                        }
                                                    }
                                                    if (xp3Var.w == 2 && i3 - n02 != 0 && i < 0 && z6) {
                                                        xp3Var.a.setViewsOffset(wr1.f(i, 0.2f, f - (xp3Var.a.getViewOffset() / an.M(72.0f)), xp3Var.a.getViewOffset()));
                                                    }
                                                    co3 co3Var5 = xp3Var.n;
                                                    if (co3Var5 != null) {
                                                        co3Var5.f(top2);
                                                        xp3Var.n.I = xp3Var.a;
                                                    }
                                                }
                                                if (m4 != null) {
                                                    m4.invalidate();
                                                }
                                                if (xp3Var.w == 1 && n02 == 0 && i < 0 && z6 && !yp3Var.K3.c() && z5 && yp3Var.z3 == 0.0f) {
                                                    yp3Var.i5(xp3Var, yp3Var.X - (an.V1(0.2f, 0.5f, yp3Var.I0.r0) * i));
                                                }
                                                return n02;
                                            }
                                        }
                                    } else {
                                        f = 1.0f;
                                    }
                                    i3 = i;
                                    if (xp3Var.s == 0) {
                                    }
                                    if (xp3Var.s == 0) {
                                    }
                                    n0 = super.n0(i3, ul2Var, no9Var);
                                    if (n0 == 0) {
                                    }
                                    return n0;
                                }
                            }
                            i2 = 0;
                            z5 = z2;
                            z4 = z3;
                            if (i2 == 0) {
                            }
                            xp3Var.a.setOverScrollMode(0);
                            int K03 = xp3Var.c.K0();
                            f = 1.0f;
                            if (K03 == 0) {
                            }
                            if (!z6) {
                            }
                        }
                    }
                    r20 = 1;
                } else {
                    r20 = 1;
                }
                z2 = z;
                z3 = r20;
                i2 = 0;
                z5 = z2;
                z4 = z3;
                if (i2 == 0) {
                }
                xp3Var.a.setOverScrollMode(0);
                int K032 = xp3Var.c.K0();
                f = 1.0f;
                if (K032 == 0) {
                }
                if (!z6) {
                }
            }
            z = false;
            int paddingTop2 = xp3Var.a.getPaddingTop();
            if (z) {
            }
            if (yp3Var.V) {
            }
            r20 = 1;
            z2 = z;
            z3 = r20;
            i2 = 0;
            z5 = z2;
            z4 = z3;
            if (i2 == 0) {
            }
            xp3Var.a.setOverScrollMode(0);
            int K0322 = xp3Var.c.K0();
            f = 1.0f;
            if (K0322 == 0) {
            }
            if (!z6) {
            }
        }
        return 0;
    }

    @Override // bo9
    public final void u0(RecyclerView recyclerView, no9 no9Var, int i) {
        if (this.M.F3() && i == 1) {
            super.u0(recyclerView, no9Var, i);
            return;
        }
        xh6 xh6Var = new xh6(recyclerView.getContext(), 0);
        xh6Var.a = i;
        v0(xh6Var);
    }
}
