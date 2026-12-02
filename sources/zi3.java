// default package

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class zi3 extends a86 {
    public boolean I;
    public boolean J;
    public ValueAnimator K;
    public final /* synthetic */ xk3 L;
    public final /* synthetic */ yk3 M;

    public zi3(yk3 yk3Var, xk3 xk3Var) {
        this.M = yk3Var;
        this.L = xk3Var;
    }

    @Override // a86
    public final int Q0() {
        xk3 xk3Var = this.L;
        return (xk3Var.s == 0 && this.M.y3() && xk3Var.w == 2) ? 1 : 0;
    }

    @Override // a86, kc9
    public final void a0(qi2 qi2Var, wc9 wc9Var) {
        boolean z = r11.a;
        try {
            super.a0(qi2Var, wc9Var);
        } catch (IndexOutOfBoundsException e) {
            zd4.g(e, true);
            gl.d3(new yi3(this.L, (byte) 0));
        }
    }

    @Override // a86
    public final void a1(View view, View view2, int i, int i2) {
        this.I = true;
        super.a1(view, view2, i, i2);
        this.I = false;
    }

    @Override // kc9
    public final void e0() {
        ValueAnimator valueAnimator = this.K;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.K.cancel();
        }
        xk3 xk3Var = this.L;
        if (xk3Var.a.getScrollState() != 1) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.M.U, 0.0f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new kk(this, xk3Var, (byte) 14));
            this.K.addListener(new rh2(this, (byte) 9));
            this.K.setDuration(200L);
            this.K.setInterpolator(q53.f);
            this.K.start();
        }
    }

    @Override // a86
    public final void g1(int i, int i2) {
        if (this.I) {
            i2 -= this.L.a.getPaddingTop();
        }
        super.g1(i, i2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x002b, code lost:
    
        if (r4.J2(r6) != false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0045, code lost:
    
        if (r11.C() == false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:227:0x0185, code lost:
    
        if (r8.C() == false) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:253:0x01d9, code lost:
    
        if (r8.C() == false) goto L137;
     */
    /* JADX WARN: Code restructure failed: missing block: B:281:0x0259, code lost:
    
        if (r8 <= (-1)) goto L169;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0075, code lost:
    
        if (r11.C() == false) goto L37;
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
    /* JADX WARN: Type inference failed for: r5v4, types: [kc9, zi3] */
    /* JADX WARN: Type inference failed for: r8v12, types: [kc9, zi3] */
    @Override // a86, kc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int n0(int i, qi2 qi2Var, wc9 wc9Var) {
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
        cj3 cj3Var;
        float viewOffset;
        float f2;
        a aVar5;
        a aVar6;
        a aVar7;
        a aVar8;
        yk3 yk3Var = this.M;
        UndoView[] undoViewArr = yk3Var.z0;
        xk3 xk3Var = this.L;
        uk3 uk3Var = xk3Var.a;
        int i6 = 0;
        if (!uk3Var.W1) {
            boolean z6 = uk3Var.getScrollState() == 1;
            if (z6 != this.J) {
                this.J = z6;
                if (!z6) {
                }
            }
            float f3 = 0.0f;
            if (i > 0 && yk3Var.U != 0.0f) {
                aVar7 = ((e) yk3Var).actionBar;
                if (aVar7 != null) {
                    aVar8 = ((e) yk3Var).actionBar;
                }
                float f4 = yk3Var.U - i;
                if (f4 < 0.0f) {
                    i6 = (int) (-f4);
                } else {
                    f3 = f4;
                }
                yk3Var.a5(xk3Var, f3);
                return super.n0(i6, qi2Var, wc9Var);
            }
            if (yk3Var.L && yk3Var.a3 == 0) {
                aVar5 = ((e) yk3Var).actionBar;
                if (aVar5 != null) {
                    aVar6 = ((e) yk3Var).actionBar;
                }
                z = true;
                int paddingTop = xk3Var.a.getPaddingTop();
                M = (z || yk3Var.H3.c() || yk3Var.S) ? paddingTop : paddingTop - gl.M(81.0f);
                if (yk3Var.S && xk3Var.s == 0 && !yk3Var.n2 && yk3Var.Y2 == 0) {
                    if (yk3Var.a3 == 0) {
                        fg7 messagesController = yk3Var.getMessagesController();
                        messagesController.getClass();
                        if (wja.m1) {
                            ?? r202 = 1;
                            boolean z7 = z;
                            z2 = z7;
                            z3 = r202;
                            if (messagesController.R.f(2305843009213693953L) != null) {
                                z2 = z7;
                                z3 = r202;
                                if (xk3Var.w == 2) {
                                    i2 = 1;
                                    z5 = z7;
                                    z4 = r202;
                                    if ((i2 == 0 || (z5 && !yk3Var.H3.c())) && i < 0) {
                                        xk3Var.a.setOverScrollMode(0);
                                        int K0 = xk3Var.c.K0();
                                        f = 1.0f;
                                        ?? r11 = (K0 == 0 || (m = xk3Var.c.m(K0)) == null || m.getBottom() - M > gl.M(1.0f)) ? K0 : z4;
                                        if (!z6) {
                                            if (r11 != 0 || i2 == 0) {
                                                i3 = -1;
                                                if (((r11 == z4 && i2 != 0) || r11 == 0) && z5 && z6 && !yk3Var.H3.c()) {
                                                    float f5 = yk3Var.O;
                                                    uk3 uk3Var2 = xk3Var.a;
                                                    if (f5 == 0.0f) {
                                                        uk3Var2.setOverScrollMode(0);
                                                    } else {
                                                        uk3Var2.setOverScrollMode(2);
                                                    }
                                                    i4 = (int) (i * 0.3f);
                                                }
                                            } else {
                                                View m2 = xk3Var.c.m(r11);
                                                float top = ((m2.getTop() - paddingTop) / m2.getMeasuredHeight()) + 1.0f;
                                                if (top > 1.0f) {
                                                    top = 1.0f;
                                                }
                                                xk3Var.a.setOverScrollMode(2);
                                                i4 = (int) psb.B(top, 0.25f, 0.45f, i);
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
                                            if (xk3Var.s == 0) {
                                                viewOffset = ((int) xk3Var.a.getViewOffset()) - i;
                                                if (viewOffset >= 0.0f) {
                                                }
                                                xk3Var.a.setViewsOffset(f2);
                                            }
                                            if (xk3Var.s == 0) {
                                            }
                                            n0 = super.n0(i3, qi2Var, wc9Var);
                                            if (n0 == 0) {
                                                yk3Var.a5(xk3Var, yk3Var.U - (yk3Var.F0.getOverScrollCoef() * i));
                                            }
                                            return n0;
                                        }
                                        View m3 = xk3Var.c.m(r11);
                                        if (m3 != null && r11 < 10) {
                                            int i7 = 0;
                                            while (i2 < r11) {
                                                dj3 dj3Var = xk3Var.d;
                                                if (((hl3) dj3Var.N.get(i2)).a == 0) {
                                                    if (!((hl3) dj3Var.N.get(i2)).f || dj3Var.K) {
                                                        M2 = gl.M(wja.l1 ? 76.0f : 70.0f);
                                                    } else {
                                                        M2 = gl.M(wja.l1 ? 86.0f : 91.0f);
                                                    }
                                                    i5 = M2 + 1;
                                                } else {
                                                    i5 = 0;
                                                }
                                                i7 += i5;
                                                i2++;
                                            }
                                            int i8 = (-(m3.getTop() - M)) + i7;
                                            if (!yk3Var.H3.c()) {
                                                aVar3 = ((e) yk3Var).actionBar;
                                                if (aVar3 != null) {
                                                    aVar4 = ((e) yk3Var).actionBar;
                                                }
                                                i8 -= gl.M(48.0f);
                                            }
                                            if (z5 && ((((ValueAnimator) xk3Var.b.c) != null || yk3Var.F0.g()) && !yk3Var.H3.c() && !yk3Var.S)) {
                                                i8 += gl.M(81.0f);
                                            }
                                            if ((((ValueAnimator) xk3Var.b.c) != null || yk3Var.F0.g()) && !yk3Var.H3.c() && !yk3Var.S) {
                                                aVar = ((e) yk3Var).actionBar;
                                                if (aVar != null) {
                                                    aVar2 = ((e) yk3Var).actionBar;
                                                }
                                                i8 += gl.M(48.0f);
                                            }
                                            if (i8 < Math.abs(i)) {
                                                i3 = -i8;
                                                if (xk3Var.s == 0 && xk3Var.a.getViewOffset() != 0.0f && i > 0 && z6) {
                                                    viewOffset = ((int) xk3Var.a.getViewOffset()) - i;
                                                    if (viewOffset >= 0.0f) {
                                                        i3 = (int) viewOffset;
                                                        f2 = 0.0f;
                                                    } else {
                                                        f2 = viewOffset;
                                                        i3 = 0;
                                                    }
                                                    xk3Var.a.setViewsOffset(f2);
                                                }
                                                if (xk3Var.s == 0 || xk3Var.w == 0 || !yk3Var.y3() || yk3Var.S) {
                                                    n0 = super.n0(i3, qi2Var, wc9Var);
                                                    if (n0 == 0 && i < 0 && z6 && !yk3Var.H3.c() && z5 && yk3Var.w3 == 0.0f) {
                                                        yk3Var.a5(xk3Var, yk3Var.U - (yk3Var.F0.getOverScrollCoef() * i));
                                                    }
                                                    return n0;
                                                }
                                                int n02 = super.n0(i3, qi2Var, wc9Var);
                                                cj3 cj3Var2 = xk3Var.n;
                                                if (cj3Var2 != null) {
                                                    cj3Var2.a = n02;
                                                }
                                                int K02 = xk3Var.c.K0();
                                                View m4 = K02 == 0 ? xk3Var.c.m(K02) : null;
                                                if (K02 != 0 || m4 == null || m4.getBottom() - M < gl.M(4.0f)) {
                                                    yk3Var.f3 = 0L;
                                                    yk3Var.h3 = false;
                                                    boolean z9 = xk3Var.w != 2;
                                                    xk3Var.w = (byte) 2;
                                                    if (z9 && gl.B1()) {
                                                        gl.h2(ue6.M0(2131754920, null));
                                                    }
                                                    cj3 cj3Var3 = xk3Var.n;
                                                    if (cj3Var3 != null) {
                                                        ValueAnimator valueAnimator = cj3Var3.z;
                                                        if (valueAnimator != null) {
                                                            valueAnimator.cancel();
                                                        }
                                                        tg3 tg3Var = cj3Var3.H;
                                                        if (tg3Var != null) {
                                                            tg3Var.removeCallbacks(cj3Var3.d0);
                                                        }
                                                        cj3Var3.x = 0.0f;
                                                        cj3Var3.y = false;
                                                        cj3Var3.e0 = false;
                                                        xk3Var.n.f(0.0f);
                                                        xk3Var.n.I = xk3Var.a;
                                                    }
                                                } else {
                                                    if (yk3Var.f3 == 0) {
                                                        yk3Var.f3 = System.currentTimeMillis();
                                                    }
                                                    if (xk3Var.w == 2 && (cj3Var = xk3Var.n) != null) {
                                                        cj3Var.g();
                                                    }
                                                    if (z5 && !yk3Var.H3.c() && !yk3Var.S) {
                                                        M += gl.M(81.0f);
                                                    }
                                                    float top2 = ((m4.getTop() - M) / m4.getMeasuredHeight()) + f;
                                                    if (top2 > f) {
                                                        top2 = f;
                                                    }
                                                    boolean z10 = top2 > 0.85f && System.currentTimeMillis() - yk3Var.f3 > 220;
                                                    if (yk3Var.h3 != z10) {
                                                        yk3Var.h3 = z10;
                                                        if (xk3Var.w == 2) {
                                                            try {
                                                                xk3Var.a.performHapticFeedback(3, 2);
                                                            } catch (Exception unused) {
                                                            }
                                                            cj3 cj3Var4 = xk3Var.n;
                                                            if (cj3Var4 != null) {
                                                                cj3Var4.a(z10);
                                                            }
                                                        }
                                                    }
                                                    if (xk3Var.w == 2 && i3 - n02 != 0 && i < 0 && z6) {
                                                        xk3Var.a.setViewsOffset(pp1.v(i, 0.2f, f - (xk3Var.a.getViewOffset() / gl.M(72.0f)), xk3Var.a.getViewOffset()));
                                                    }
                                                    cj3 cj3Var5 = xk3Var.n;
                                                    if (cj3Var5 != null) {
                                                        cj3Var5.f(top2);
                                                        xk3Var.n.I = xk3Var.a;
                                                    }
                                                }
                                                if (m4 != null) {
                                                    m4.invalidate();
                                                }
                                                if (xk3Var.w == 1 && n02 == 0 && i < 0 && z6 && !yk3Var.H3.c() && z5 && yk3Var.w3 == 0.0f) {
                                                    yk3Var.a5(xk3Var, yk3Var.U - (gl.S1(0.2f, 0.5f, yk3Var.F0.o0) * i));
                                                }
                                                return n02;
                                            }
                                        }
                                    } else {
                                        f = 1.0f;
                                    }
                                    i3 = i;
                                    if (xk3Var.s == 0) {
                                    }
                                    if (xk3Var.s == 0) {
                                    }
                                    n0 = super.n0(i3, qi2Var, wc9Var);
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
                            xk3Var.a.setOverScrollMode(0);
                            int K03 = xk3Var.c.K0();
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
                xk3Var.a.setOverScrollMode(0);
                int K032 = xk3Var.c.K0();
                f = 1.0f;
                if (K032 == 0) {
                }
                if (!z6) {
                }
            }
            z = false;
            int paddingTop2 = xk3Var.a.getPaddingTop();
            if (z) {
            }
            if (yk3Var.S) {
            }
            r20 = 1;
            z2 = z;
            z3 = r20;
            i2 = 0;
            z5 = z2;
            z4 = z3;
            if (i2 == 0) {
            }
            xk3Var.a.setOverScrollMode(0);
            int K0322 = xk3Var.c.K0();
            f = 1.0f;
            if (K0322 == 0) {
            }
            if (!z6) {
            }
        }
        return 0;
    }

    @Override // kc9
    public final void u0(RecyclerView recyclerView, wc9 wc9Var, int i) {
        if (this.M.y3() && i == 1) {
            super.u0(recyclerView, wc9Var, i);
            return;
        }
        c86 c86Var = new c86(recyclerView.getContext(), 0);
        c86Var.a = i;
        v0(c86Var);
    }
}
