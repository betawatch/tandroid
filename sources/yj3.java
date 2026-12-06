// default package

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class yj3 extends l96 {
    public boolean I;
    public boolean J;
    public ValueAnimator K;
    public final /* synthetic */ wl3 L;
    public final /* synthetic */ xl3 M;

    public yj3(xl3 xl3Var, wl3 wl3Var) {
        this.M = xl3Var;
        this.L = wl3Var;
    }

    @Override // l96
    public final int Q0() {
        wl3 wl3Var = this.L;
        return (wl3Var.s == 0 && this.M.x3() && wl3Var.w == 2) ? 1 : 0;
    }

    @Override // l96, pe9
    public final void a0(ij2 ij2Var, bf9 bf9Var) {
        boolean z = j21.a;
        try {
            super.a0(ij2Var, bf9Var);
        } catch (IndexOutOfBoundsException e) {
            if4.g(e, true);
            ul.e3(new xj3(this.L, (byte) 0));
        }
    }

    @Override // l96
    public final void a1(View view, View view2, int i, int i2) {
        this.I = true;
        super.a1(view, view2, i, i2);
        this.I = false;
    }

    @Override // pe9
    public final void e0() {
        ValueAnimator valueAnimator = this.K;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.K.cancel();
        }
        wl3 wl3Var = this.L;
        if (wl3Var.a.getScrollState() != 1) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.M.U, 0.0f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new zk(this, wl3Var, (byte) 14));
            this.K.addListener(new ji2(this, (byte) 9));
            this.K.setDuration(200L);
            this.K.setInterpolator(n63.f);
            this.K.start();
        }
    }

    @Override // l96
    public final void g1(int i, int i2) {
        if (this.I) {
            i2 -= this.L.a.getPaddingTop();
        }
        super.g1(i, i2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x002b, code lost:
    
        if (r4.I2(r6) != false) goto L14;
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
    /* JADX WARN: Type inference failed for: r5v4, types: [pe9, yj3] */
    /* JADX WARN: Type inference failed for: r8v12, types: [pe9, yj3] */
    @Override // l96, pe9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int n0(int i, ij2 ij2Var, bf9 bf9Var) {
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
        bk3 bk3Var;
        float viewOffset;
        float f2;
        a aVar5;
        a aVar6;
        a aVar7;
        a aVar8;
        xl3 xl3Var = this.M;
        UndoView[] undoViewArr = xl3Var.z0;
        wl3 wl3Var = this.L;
        tl3 tl3Var = wl3Var.a;
        int i6 = 0;
        if (!tl3Var.W1) {
            boolean z6 = tl3Var.getScrollState() == 1;
            if (z6 != this.J) {
                this.J = z6;
                if (!z6) {
                }
            }
            float f3 = 0.0f;
            if (i > 0 && xl3Var.U != 0.0f) {
                aVar7 = ((e) xl3Var).actionBar;
                if (aVar7 != null) {
                    aVar8 = ((e) xl3Var).actionBar;
                }
                float f4 = xl3Var.U - i;
                if (f4 < 0.0f) {
                    i6 = (int) (-f4);
                } else {
                    f3 = f4;
                }
                xl3Var.a5(wl3Var, f3);
                return super.n0(i6, ij2Var, bf9Var);
            }
            if (xl3Var.L && xl3Var.a3 == 0) {
                aVar5 = ((e) xl3Var).actionBar;
                if (aVar5 != null) {
                    aVar6 = ((e) xl3Var).actionBar;
                }
                z = true;
                int paddingTop = wl3Var.a.getPaddingTop();
                M = (z || xl3Var.H3.c() || xl3Var.S) ? paddingTop : paddingTop - ul.M(81.0f);
                if (xl3Var.S && wl3Var.s == 0 && !xl3Var.n2 && xl3Var.Y2 == 0) {
                    if (xl3Var.a3 == 0) {
                        qh7 messagesController = xl3Var.getMessagesController();
                        messagesController.getClass();
                        if (fma.l1) {
                            ?? r202 = 1;
                            boolean z7 = z;
                            z2 = z7;
                            z3 = r202;
                            if (messagesController.T.f(2305843009213693953L) != null) {
                                z2 = z7;
                                z3 = r202;
                                if (wl3Var.w == 2) {
                                    i2 = 1;
                                    z5 = z7;
                                    z4 = r202;
                                    if ((i2 == 0 || (z5 && !xl3Var.H3.c())) && i < 0) {
                                        wl3Var.a.setOverScrollMode(0);
                                        int K0 = wl3Var.c.K0();
                                        f = 1.0f;
                                        ?? r11 = (K0 == 0 || (m = wl3Var.c.m(K0)) == null || m.getBottom() - M > ul.M(1.0f)) ? K0 : z4;
                                        if (!z6) {
                                            if (r11 != 0 || i2 == 0) {
                                                i3 = -1;
                                                if (((r11 == z4 && i2 != 0) || r11 == 0) && z5 && z6 && !xl3Var.H3.c()) {
                                                    float f5 = xl3Var.O;
                                                    tl3 tl3Var2 = wl3Var.a;
                                                    if (f5 == 0.0f) {
                                                        tl3Var2.setOverScrollMode(0);
                                                    } else {
                                                        tl3Var2.setOverScrollMode(2);
                                                    }
                                                    i4 = (int) (i * 0.3f);
                                                }
                                            } else {
                                                View m2 = wl3Var.c.m(r11);
                                                float top = ((m2.getTop() - paddingTop) / m2.getMeasuredHeight()) + 1.0f;
                                                if (top > 1.0f) {
                                                    top = 1.0f;
                                                }
                                                wl3Var.a.setOverScrollMode(2);
                                                i4 = (int) pvb.B(top, 0.25f, 0.45f, i);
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
                                            if (wl3Var.s == 0) {
                                                viewOffset = ((int) wl3Var.a.getViewOffset()) - i;
                                                if (viewOffset >= 0.0f) {
                                                }
                                                wl3Var.a.setViewsOffset(f2);
                                            }
                                            if (wl3Var.s == 0) {
                                            }
                                            n0 = super.n0(i3, ij2Var, bf9Var);
                                            if (n0 == 0) {
                                                xl3Var.a5(wl3Var, xl3Var.U - (xl3Var.F0.getOverScrollCoef() * i));
                                            }
                                            return n0;
                                        }
                                        View m3 = wl3Var.c.m(r11);
                                        if (m3 != null && r11 < 10) {
                                            int i7 = 0;
                                            while (i2 < r11) {
                                                ck3 ck3Var = wl3Var.d;
                                                if (((gm3) ck3Var.N.get(i2)).a == 0) {
                                                    if (!((gm3) ck3Var.N.get(i2)).f || ck3Var.K) {
                                                        M2 = ul.M(fma.k1 ? 76.0f : 70.0f);
                                                    } else {
                                                        M2 = ul.M(fma.k1 ? 86.0f : 91.0f);
                                                    }
                                                    i5 = M2 + 1;
                                                } else {
                                                    i5 = 0;
                                                }
                                                i7 += i5;
                                                i2++;
                                            }
                                            int i8 = (-(m3.getTop() - M)) + i7;
                                            if (!xl3Var.H3.c()) {
                                                aVar3 = ((e) xl3Var).actionBar;
                                                if (aVar3 != null) {
                                                    aVar4 = ((e) xl3Var).actionBar;
                                                }
                                                i8 -= ul.M(48.0f);
                                            }
                                            if (z5 && ((((ValueAnimator) wl3Var.b.c) != null || xl3Var.F0.g()) && !xl3Var.H3.c() && !xl3Var.S)) {
                                                i8 += ul.M(81.0f);
                                            }
                                            if ((((ValueAnimator) wl3Var.b.c) != null || xl3Var.F0.g()) && !xl3Var.H3.c() && !xl3Var.S) {
                                                aVar = ((e) xl3Var).actionBar;
                                                if (aVar != null) {
                                                    aVar2 = ((e) xl3Var).actionBar;
                                                }
                                                i8 += ul.M(48.0f);
                                            }
                                            if (i8 < Math.abs(i)) {
                                                i3 = -i8;
                                                if (wl3Var.s == 0 && wl3Var.a.getViewOffset() != 0.0f && i > 0 && z6) {
                                                    viewOffset = ((int) wl3Var.a.getViewOffset()) - i;
                                                    if (viewOffset >= 0.0f) {
                                                        i3 = (int) viewOffset;
                                                        f2 = 0.0f;
                                                    } else {
                                                        f2 = viewOffset;
                                                        i3 = 0;
                                                    }
                                                    wl3Var.a.setViewsOffset(f2);
                                                }
                                                if (wl3Var.s == 0 || wl3Var.w == 0 || !xl3Var.x3() || xl3Var.S) {
                                                    n0 = super.n0(i3, ij2Var, bf9Var);
                                                    if (n0 == 0 && i < 0 && z6 && !xl3Var.H3.c() && z5 && xl3Var.w3 == 0.0f) {
                                                        xl3Var.a5(wl3Var, xl3Var.U - (xl3Var.F0.getOverScrollCoef() * i));
                                                    }
                                                    return n0;
                                                }
                                                int n02 = super.n0(i3, ij2Var, bf9Var);
                                                bk3 bk3Var2 = wl3Var.n;
                                                if (bk3Var2 != null) {
                                                    bk3Var2.a = n02;
                                                }
                                                int K02 = wl3Var.c.K0();
                                                View m4 = K02 == 0 ? wl3Var.c.m(K02) : null;
                                                if (K02 != 0 || m4 == null || m4.getBottom() - M < ul.M(4.0f)) {
                                                    xl3Var.f3 = 0L;
                                                    xl3Var.h3 = false;
                                                    boolean z9 = wl3Var.w != 2;
                                                    wl3Var.w = (byte) 2;
                                                    if (z9 && ul.C1()) {
                                                        ul.i2(fg6.M0(2131754920, null));
                                                    }
                                                    bk3 bk3Var3 = wl3Var.n;
                                                    if (bk3Var3 != null) {
                                                        ValueAnimator valueAnimator = bk3Var3.z;
                                                        if (valueAnimator != null) {
                                                            valueAnimator.cancel();
                                                        }
                                                        sh3 sh3Var = bk3Var3.H;
                                                        if (sh3Var != null) {
                                                            sh3Var.removeCallbacks(bk3Var3.d0);
                                                        }
                                                        bk3Var3.x = 0.0f;
                                                        bk3Var3.y = false;
                                                        bk3Var3.e0 = false;
                                                        wl3Var.n.f(0.0f);
                                                        wl3Var.n.I = wl3Var.a;
                                                    }
                                                } else {
                                                    if (xl3Var.f3 == 0) {
                                                        xl3Var.f3 = System.currentTimeMillis();
                                                    }
                                                    if (wl3Var.w == 2 && (bk3Var = wl3Var.n) != null) {
                                                        bk3Var.g();
                                                    }
                                                    if (z5 && !xl3Var.H3.c() && !xl3Var.S) {
                                                        M += ul.M(81.0f);
                                                    }
                                                    float top2 = ((m4.getTop() - M) / m4.getMeasuredHeight()) + f;
                                                    if (top2 > f) {
                                                        top2 = f;
                                                    }
                                                    boolean z10 = top2 > 0.85f && System.currentTimeMillis() - xl3Var.f3 > 220;
                                                    if (xl3Var.h3 != z10) {
                                                        xl3Var.h3 = z10;
                                                        if (wl3Var.w == 2) {
                                                            try {
                                                                wl3Var.a.performHapticFeedback(3, 2);
                                                            } catch (Exception unused) {
                                                            }
                                                            bk3 bk3Var4 = wl3Var.n;
                                                            if (bk3Var4 != null) {
                                                                bk3Var4.a(z10);
                                                            }
                                                        }
                                                    }
                                                    if (wl3Var.w == 2 && i3 - n02 != 0 && i < 0 && z6) {
                                                        wl3Var.a.setViewsOffset(iq1.h(i, 0.2f, f - (wl3Var.a.getViewOffset() / ul.M(72.0f)), wl3Var.a.getViewOffset()));
                                                    }
                                                    bk3 bk3Var5 = wl3Var.n;
                                                    if (bk3Var5 != null) {
                                                        bk3Var5.f(top2);
                                                        wl3Var.n.I = wl3Var.a;
                                                    }
                                                }
                                                if (m4 != null) {
                                                    m4.invalidate();
                                                }
                                                if (wl3Var.w == 1 && n02 == 0 && i < 0 && z6 && !xl3Var.H3.c() && z5 && xl3Var.w3 == 0.0f) {
                                                    xl3Var.a5(wl3Var, xl3Var.U - (ul.T1(0.2f, 0.5f, xl3Var.F0.o0) * i));
                                                }
                                                return n02;
                                            }
                                        }
                                    } else {
                                        f = 1.0f;
                                    }
                                    i3 = i;
                                    if (wl3Var.s == 0) {
                                    }
                                    if (wl3Var.s == 0) {
                                    }
                                    n0 = super.n0(i3, ij2Var, bf9Var);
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
                            wl3Var.a.setOverScrollMode(0);
                            int K03 = wl3Var.c.K0();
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
                wl3Var.a.setOverScrollMode(0);
                int K032 = wl3Var.c.K0();
                f = 1.0f;
                if (K032 == 0) {
                }
                if (!z6) {
                }
            }
            z = false;
            int paddingTop2 = wl3Var.a.getPaddingTop();
            if (z) {
            }
            if (xl3Var.S) {
            }
            r20 = 1;
            z2 = z;
            z3 = r20;
            i2 = 0;
            z5 = z2;
            z4 = z3;
            if (i2 == 0) {
            }
            wl3Var.a.setOverScrollMode(0);
            int K0322 = wl3Var.c.K0();
            f = 1.0f;
            if (K0322 == 0) {
            }
            if (!z6) {
            }
        }
        return 0;
    }

    @Override // pe9
    public final void u0(RecyclerView recyclerView, bf9 bf9Var, int i) {
        if (this.M.x3() && i == 1) {
            super.u0(recyclerView, bf9Var, i);
            return;
        }
        n96 n96Var = new n96(recyclerView.getContext(), 0);
        n96Var.a = i;
        v0(n96Var);
    }
}
