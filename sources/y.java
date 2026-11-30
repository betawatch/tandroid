// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.MediaController;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ArticleViewer$WindowView;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class y extends kb9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public y(yf1 yf1Var) {
        this.a = (byte) 13;
        this.b = yf1Var;
        Typeface typeface = hl.a;
    }

    @Override // kb9
    public final void a(RecyclerView recyclerView, int i) {
        ba9 ba9Var;
        ba9 ba9Var2;
        ba9 ba9Var3;
        int top;
        ba9 ba9Var4;
        ba9 ba9Var5;
        int top2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                if (i == 0) {
                    ((m) obj).M.Q0.U();
                    break;
                }
                break;
            case 5:
                i20 i20Var = (i20) obj;
                p10 p10Var = i20Var.r1;
                if (i != 0) {
                    if (i == 1) {
                        hl.u1(i20Var.getCurrentFocus());
                        break;
                    }
                } else {
                    int M = hl.M(13.0f);
                    int i2 = i20Var.t2;
                    int i3 = i20Var.t0;
                    if (((i2 - i3) - M) + i3 < a.getCurrentActionBarHeight() && p10Var.canScrollVertically(1) && (ba9Var = (ba9) p10Var.L(i20Var.o2 ? 1 : 0)) != null) {
                        View view = ba9Var.a;
                        if (view.getTop() > hl.M(7.0f)) {
                            p10Var.z0(0, view.getTop() - hl.M(7.0f), null);
                            break;
                        }
                    }
                }
                break;
            case 13:
                yf1 yf1Var = (yf1) obj;
                if (i != 1) {
                    if (i == 0) {
                        yf1Var.T = false;
                        yf1Var.W = false;
                        yf1Var.P0(true);
                        break;
                    }
                } else {
                    yf1Var.T = true;
                    yf1Var.W = true;
                    break;
                }
                break;
            case 15:
                if (i == 1) {
                    hl.u1(((cv1) obj).m1);
                    break;
                }
                break;
            case 17:
                r22 r22Var = (r22) obj;
                fu fuVar = r22Var.n;
                s12 s12Var = r22Var.b;
                if (i == 0) {
                    int M2 = hl.M(13.0f);
                    r7 r7Var = s12Var.X2;
                    int M3 = M2 + (r7Var != null ? hl.M(r7Var.getAlpha() * 26.0f) : 0);
                    int i4 = s12Var.t0;
                    if (((s12Var.Y3[0] - i4) - M3) + i4 < a.getCurrentActionBarHeight() && (ba9Var2 = (ba9) fuVar.L(0)) != null) {
                        View view2 = ba9Var2.a;
                        if (view2.getTop() > hl.M(7.0f)) {
                            fuVar.z0(0, view2.getTop() - hl.M(7.0f), null);
                            break;
                        }
                    }
                }
                break;
            case 19:
                z32 z32Var = (z32) obj;
                s12 s12Var2 = z32Var.b;
                n32 n32Var = z32Var.r;
                if (i == 0) {
                    int M4 = hl.M(13.0f);
                    int i5 = s12Var2.t0;
                    if (((s12Var2.Y3[0] - i5) - M4) + i5 < a.getCurrentActionBarHeight() && (ba9Var3 = (ba9) n32Var.L(0)) != null && (top = (ba9Var3.a.getTop() - hl.m) - hl.M(56.0f)) > 0) {
                        n32Var.z0(0, top, null);
                    }
                }
                if (i == 1 && z32Var.c0 && n32Var.getAdapter() == z32Var.E) {
                    hl.u1(s12Var2.getCurrentFocus());
                }
                z32Var.V = i != 0;
                break;
            case 20:
                a42 a42Var = (a42) obj;
                ra9 ra9Var = a42Var.r;
                s12 s12Var3 = a42Var.b;
                if (i == 0) {
                    int M5 = hl.M(13.0f);
                    r7 r7Var2 = s12Var3.X2;
                    int M6 = M5 + (r7Var2 != null ? hl.M(r7Var2.getAlpha() * 26.0f) : 0);
                    int i6 = s12Var3.t0;
                    if (((s12Var3.Y3[0] - i6) - M6) + i6 < a.getCurrentActionBarHeight() && (ba9Var4 = (ba9) ra9Var.L(0)) != null) {
                        View view3 = ba9Var4.a;
                        if (view3.getTop() > hl.M(7.0f)) {
                            ra9Var.z0(0, view3.getTop() - hl.M(7.0f), null);
                            break;
                        }
                    }
                }
                break;
            case 21:
                h72 h72Var = (h72) obj;
                nsb nsbVar = h72Var.s;
                if (i == 0) {
                    int M7 = hl.M(13.0f);
                    s12 s12Var4 = h72Var.b;
                    int i7 = s12Var4.t0;
                    if (((s12Var4.Y3[0] - i7) - M7) + i7 < a.getCurrentActionBarHeight() && (ba9Var5 = (ba9) nsbVar.L(1)) != null && (top2 = (ba9Var5.a.getTop() - hl.m) - hl.M(65.0f)) > 0) {
                        nsbVar.z0(0, top2, null);
                    }
                    int i8 = h72Var.X0;
                    if (i8 >= 0) {
                        h72Var.k0(i8);
                        h72Var.X0 = -1;
                        break;
                    }
                }
                break;
            case 24:
                if (i == 1) {
                    hl.u1(((zd2) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 27:
                if (i == 1) {
                    hl.u1(((lg2) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:115:0x0215, code lost:
    
        if (r0.y() != false) goto L102;
     */
    @Override // kb9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(RecyclerView recyclerView, int i, int i2) {
        cpa cpaVar;
        int i3;
        int i4;
        ti4 ti4Var;
        oi5 oi5Var;
        byte b = this.a;
        int i5 = 0;
        boolean z = false;
        byte b2 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((b1) obj).k1(true);
                break;
            case 1:
                ((ff2) obj).run();
                break;
            case 2:
                hs hsVar = (hs) obj;
                if (!hsVar.J && !hsVar.r && hsVar.d.M0() > hsVar.F - 2) {
                    hsVar.a0();
                    break;
                }
                break;
            case 3:
                o oVar = (o) obj;
                if (oVar.j0.x.J1) {
                    hl.u1(oVar.i0.c0);
                    break;
                }
                break;
            case 4:
                o oVar2 = ((m) obj).M;
                if (recyclerView.getChildCount() != 0) {
                    recyclerView.invalidate();
                    oVar2.Q0.F();
                    sw swVar = oVar2.L;
                    if (swVar != null) {
                        swVar.c.invalidate();
                    } else {
                        ArticleViewer$WindowView articleViewer$WindowView = oVar2.g0;
                        if (articleViewer$WindowView != null) {
                            articleViewer$WindowView.invalidate();
                        }
                    }
                    oVar2.d0();
                    sw swVar2 = oVar2.L;
                    if (swVar2 == null || swVar2.G) {
                        oVar2.V(oVar2.K0 - i2);
                        break;
                    }
                }
                break;
            case 5:
                i20 i20Var = (i20) obj;
                e76 e76Var = i20Var.s1;
                i20Var.V0();
                i20Var.U0();
                if (!i20Var.p1) {
                    int K0 = e76Var.K0();
                    if (i20Var.o2) {
                        K0 = Math.max(0, K0 - 1);
                    }
                    int abs = K0 != -1 ? Math.abs(e76Var.M0() - K0) + 1 : 0;
                    int b3 = recyclerView.getAdapter().b();
                    MediaController.z();
                    if (!qia.K0) {
                        if (K0 + abs > b3 - 10) {
                            MediaController.z().S();
                            break;
                        }
                    } else if (K0 < 10) {
                        MediaController.z().S();
                        break;
                    }
                }
                break;
            case 6:
                dm0 dm0Var = (dm0) obj;
                if (!dm0Var.a.canScrollVertically(1)) {
                    if (TextUtils.isEmpty(dm0Var.w)) {
                        dm0Var.e.d();
                    } else {
                        db dbVar = dm0Var.f;
                        if (dbVar != null) {
                            dbVar.d();
                        }
                    }
                }
                if (dm0Var.a.J1) {
                    hl.u1(dm0Var.fragmentView);
                    break;
                }
                break;
            case 7:
                tx1 tx1Var = (tx1) obj;
                View m = tx1Var.c.getLayoutManager().m(0);
                float y = m != null ? m.getY() : 0.0f;
                tx1Var.h = y >= 0.0f ? y : 0.0f;
                tx1Var.b();
                break;
            case 8:
                zs0 zs0Var = (zs0) obj;
                oz ozVar = zs0Var.n;
                if (!recyclerView.canScrollVertically(1)) {
                    zs0Var.removeCallbacks(ozVar);
                    zs0Var.post(ozVar);
                    break;
                }
                break;
            case 9:
                ((rqa) obj).invalidate();
                break;
            case 10:
                ((h41) obj).l0();
                break;
            case 11:
                a71 a71Var = (a71) obj;
                if (!a71Var.b.canScrollVertically(-1)) {
                    cpaVar = ((e) a71Var).simpleActionBar;
                    break;
                }
                z = true;
                fm0 fm0Var = a71Var.T;
                if (fm0Var != null) {
                    fm0Var.a(z, true);
                    break;
                }
                break;
            case 12:
                ((l81) obj).t0();
                break;
            case 13:
                yf1 yf1Var = (yf1) obj;
                yf1Var.w.invalidate();
                if (i2 != 0 && yf1Var.T && !yf1Var.R && yf1Var.N.getTag() == null) {
                    AnimatorSet animatorSet = yf1Var.S;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                    }
                    yf1Var.N.setTag(1);
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    yf1Var.S = animatorSet2;
                    animatorSet2.setDuration(150L);
                    yf1Var.S.playTogether(ObjectAnimator.ofFloat(yf1Var.N, "alpha", 1.0f));
                    yf1Var.S.addListener(new lb1(this, b2));
                    yf1Var.S.start();
                }
                yf1Var.K0(true);
                yf1Var.g1();
                break;
            case 14:
                pg1 pg1Var = (pg1) obj;
                long j = pg1Var.S;
                while (true) {
                    if (i5 < pg1Var.c.getChildCount()) {
                        if (!(pg1Var.c.getChildAt(i5) instanceof ul4)) {
                            i5++;
                        }
                    } else if (recyclerView.canScrollVertically(1)) {
                    }
                }
                i3 = ((e) pg1Var).currentAccount;
                kt0.g(i3).d(j).a();
                i4 = ((e) pg1Var).currentAccount;
                kt0.g(i4).e(j).a();
                break;
            case 16:
                c22 c22Var = (c22) obj;
                c22Var.b.I1(c22Var, i2);
                break;
            case 17:
                r22 r22Var = (r22) obj;
                if (r22Var.n.getChildCount() > 0) {
                    r22Var.b.I1(r22Var, i2);
                    break;
                }
                break;
            case 18:
                g32 g32Var = (g32) obj;
                g32Var.b.I1(g32Var, i2);
                g32Var.S();
                break;
            case 19:
                z32 z32Var = (z32) obj;
                v22 v22Var = z32Var.F;
                z32Var.b.I1(z32Var, i2);
                z32Var.Z();
                xa9 adapter = z32Var.r.getAdapter();
                y32 y32Var = z32Var.E;
                if (adapter == y32Var) {
                    int K02 = v22Var.K0();
                    int M0 = v22Var.M0();
                    int abs2 = Math.abs(M0 - K02) + 1;
                    int b4 = recyclerView.getAdapter().b();
                    if (abs2 > 0 && M0 >= b4 - 10) {
                        y32 y32Var2 = y32Var.Y.E;
                        if (!y32Var2.T && !y32Var2.W && (ti4Var = y32Var.E) != null) {
                            y32Var.Z(y32Var.y, y32Var.F, y32Var.G, ti4Var, y32Var.K, false);
                            break;
                        }
                    }
                }
                break;
            case 20:
                a42 a42Var = (a42) obj;
                a42Var.b.I1(a42Var, i2);
                a42Var.w.setTranslationY(Math.max(0, a42Var.getCurrentItemTop()));
                break;
            case 21:
                h72 h72Var = (h72) obj;
                v22 v22Var2 = h72Var.x;
                h72Var.b.I1(h72Var, i2);
                z62 z62Var = h72Var.y;
                if (z62Var != null && z62Var.s) {
                    vib delegate = z62Var.getDelegate();
                    if (delegate instanceof kl8) {
                        nsb nsbVar = h72Var.s;
                        View G = nsbVar.G((kl8) delegate);
                        ub9 U = G == null ? null : nsbVar.U(G);
                        if (U != null) {
                            View view = U.a;
                            int b5 = U.b();
                            if (z62Var.getDirection() == 0) {
                                z62Var.setTranslationY((view.getY() - hl.M(166.0f)) + view.getMeasuredHeight());
                            } else {
                                z62Var.setTranslationY(view.getY());
                            }
                            if (b5 < v22Var2.K0() || b5 > v22Var2.M0()) {
                                z62Var.f();
                            }
                        } else {
                            z62Var.f();
                        }
                    } else {
                        z62Var.f();
                    }
                }
                if (i2 != 0 && (oi5Var = h72Var.E) != null) {
                    oi5Var.a();
                    break;
                }
                break;
            case 22:
                m72 m72Var = (m72) obj;
                m72Var.b.I1(m72Var, i2);
                m72Var.Q();
                break;
            case 23:
                d82 d82Var = (d82) obj;
                d82Var.b.I1(d82Var, i2);
                break;
            case 25:
                ((ge2) obj).c(true);
                break;
            case 26:
                ye2 ye2Var = (ye2) obj;
                if (ye2Var.w1.L0() + 10 >= ye2Var.q1.b()) {
                    ye2Var.L0();
                    break;
                }
                break;
            case 28:
                so2 so2Var = (so2) obj;
                so2Var.w.b(so2Var.d);
                break;
            case 29:
                hp2 hp2Var = (hp2) obj;
                if (hp2Var.A1.J1) {
                    hl.u1(hp2Var.y1.r);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ y(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void c(RecyclerView recyclerView, int i, int i2) {
    }
}
