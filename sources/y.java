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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class y extends fd9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public y(yg1 yg1Var) {
        this.a = (byte) 13;
        this.b = yg1Var;
        Typeface typeface = pl.a;
    }

    @Override // fd9
    public final void a(RecyclerView recyclerView, int i) {
        wb9 wb9Var;
        wb9 wb9Var2;
        wb9 wb9Var3;
        int top;
        wb9 wb9Var4;
        wb9 wb9Var5;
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
                g30 g30Var = (g30) obj;
                o20 o20Var = g30Var.n1;
                if (i != 0) {
                    if (i == 1) {
                        pl.v1(g30Var.getCurrentFocus());
                        break;
                    }
                } else {
                    int M = pl.M(13.0f);
                    int i2 = g30Var.p2;
                    int i3 = g30Var.r0;
                    if (((i2 - i3) - M) + i3 < a.getCurrentActionBarHeight() && o20Var.canScrollVertically(1) && (wb9Var = (wb9) o20Var.L(g30Var.k2 ? 1 : 0)) != null) {
                        View view = wb9Var.a;
                        if (view.getTop() > pl.M(7.0f)) {
                            o20Var.A0(0, view.getTop() - pl.M(7.0f), null);
                            break;
                        }
                    }
                }
                break;
            case 13:
                yg1 yg1Var = (yg1) obj;
                if (i != 1) {
                    if (i == 0) {
                        yg1Var.T = false;
                        yg1Var.W = false;
                        yg1Var.Q0(true);
                        break;
                    }
                } else {
                    yg1Var.T = true;
                    yg1Var.W = true;
                    break;
                }
                break;
            case 15:
                if (i == 1) {
                    pl.v1(((cw1) obj).m1);
                    break;
                }
                break;
            case 18:
                v32 v32Var = (v32) obj;
                su suVar = v32Var.J;
                x22 x22Var = v32Var.d;
                if (i == 0) {
                    int q0 = x22Var.q0();
                    int i4 = x22Var.s;
                    if (((x22Var.f3.b[0] - i4) - q0) + i4 < x22Var.N0() && (wb9Var2 = (wb9) suVar.L(0)) != null) {
                        View view2 = wb9Var2.a;
                        if (view2.getTop() > pl.M(7.0f)) {
                            suVar.A0(0, view2.getTop() - pl.M(7.0f), null);
                            break;
                        }
                    }
                }
                break;
            case 20:
                d52 d52Var = (d52) obj;
                r42 r42Var = d52Var.K;
                x22 x22Var2 = d52Var.d;
                if (i == 0) {
                    int q02 = x22Var2.q0();
                    int i5 = x22Var2.s;
                    if (((x22Var2.f3.b[0] - i5) - q02) + i5 < x22Var2.N0() && (wb9Var3 = (wb9) r42Var.L(0)) != null && (top = (wb9Var3.a.getTop() - x22Var2.T.c) - x22Var2.N0()) > 0) {
                        r42Var.A0(0, top, null);
                    }
                }
                if (i == 1 && d52Var.n0 && r42Var.getAdapter() == d52Var.P) {
                    x22Var2.j(x22Var2.getCurrentFocus());
                }
                d52Var.j0 = i != 0;
                break;
            case 21:
                e52 e52Var = (e52) obj;
                mc9 mc9Var = e52Var.K;
                x22 x22Var3 = e52Var.d;
                if (i == 0) {
                    int q03 = x22Var3.q0();
                    int i6 = x22Var3.s;
                    if (((x22Var3.f3.b[0] - i6) - q03) + i6 < x22Var3.N0() && (wb9Var4 = (wb9) mc9Var.L(0)) != null) {
                        View view3 = wb9Var4.a;
                        if (view3.getTop() > pl.M(7.0f)) {
                            mc9Var.A0(0, view3.getTop() - pl.M(7.0f), null);
                            break;
                        }
                    }
                }
                break;
            case 22:
                p82 p82Var = (p82) obj;
                mub mubVar = p82Var.L;
                x22 x22Var4 = p82Var.d;
                if (i == 0) {
                    int q04 = x22Var4.q0();
                    int i7 = x22Var4.s;
                    if (((x22Var4.f3.b[0] - i7) - q04) + i7 < x22Var4.N0() && (wb9Var5 = (wb9) mubVar.L(1)) != null && (top2 = (wb9Var5.a.getTop() - x22Var4.T.c) - pl.M(65.0f)) > 0) {
                        mubVar.A0(0, top2, null);
                    }
                    int i8 = p82Var.i1;
                    if (i8 >= 0) {
                        p82Var.y0(i8);
                        p82Var.i1 = -1;
                        break;
                    }
                }
                break;
            case 25:
                if (i == 1) {
                    pl.v1(((hf2) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 28:
                if (i == 1) {
                    pl.v1(((sh2) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:132:0x0239, code lost:
    
        if (r0.M() != false) goto L113;
     */
    @Override // fd9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(RecyclerView recyclerView, int i, int i2) {
        bra braVar;
        int i3;
        int i4;
        kk4 kk4Var;
        hk5 hk5Var;
        byte b = this.a;
        int i5 = 0;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((b1) obj).e1(true);
                break;
            case 1:
                ((mg2) obj).run();
                break;
            case 2:
                us usVar = (us) obj;
                if (!usVar.J && !usVar.r && usVar.d.M0() > usVar.F - 2) {
                    usVar.b0();
                    break;
                }
                break;
            case 3:
                o oVar = (o) obj;
                if (oVar.j0.x.J1) {
                    pl.v1(oVar.i0.c0);
                    break;
                }
                break;
            case 4:
                o oVar2 = ((m) obj).M;
                if (recyclerView.getChildCount() != 0) {
                    recyclerView.invalidate();
                    oVar2.Q0.F();
                    fx fxVar = oVar2.L;
                    if (fxVar != null) {
                        fxVar.c.invalidate();
                    } else {
                        ArticleViewer$WindowView articleViewer$WindowView = oVar2.g0;
                        if (articleViewer$WindowView != null) {
                            articleViewer$WindowView.invalidate();
                        }
                    }
                    oVar2.d0();
                    fx fxVar2 = oVar2.L;
                    if (fxVar2 == null || fxVar2.G) {
                        oVar2.V(oVar2.K0 - i2);
                        break;
                    }
                }
                break;
            case 5:
                g30 g30Var = (g30) obj;
                w86 w86Var = g30Var.o1;
                g30Var.P0();
                g30Var.O0();
                if (!g30Var.l1) {
                    int K0 = w86Var.K0();
                    if (g30Var.k2) {
                        K0 = Math.max(0, K0 - 1);
                    }
                    int abs = K0 != -1 ? Math.abs(w86Var.M0() - K0) + 1 : 0;
                    int b2 = recyclerView.getAdapter().b();
                    MediaController.z();
                    if (!mka.J0) {
                        if (K0 + abs > b2 - 10) {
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
                bn0 bn0Var = (bn0) obj;
                if (!bn0Var.a.canScrollVertically(1)) {
                    if (TextUtils.isEmpty(bn0Var.w)) {
                        bn0Var.e.d();
                    } else {
                        db dbVar = bn0Var.f;
                        if (dbVar != null) {
                            dbVar.d();
                        }
                    }
                }
                if (bn0Var.a.J1) {
                    pl.v1(bn0Var.fragmentView);
                    break;
                }
                break;
            case 7:
                ty1 ty1Var = (ty1) obj;
                View m = ty1Var.c.getLayoutManager().m(0);
                float y = m != null ? m.getY() : 0.0f;
                ty1Var.h = y >= 0.0f ? y : 0.0f;
                ty1Var.b();
                break;
            case 8:
                yt0 yt0Var = (yt0) obj;
                ts0 ts0Var = yt0Var.n;
                if (!recyclerView.canScrollVertically(1)) {
                    yt0Var.removeCallbacks(ts0Var);
                    yt0Var.post(ts0Var);
                    break;
                }
                break;
            case 9:
                ((psa) obj).invalidate();
                break;
            case 10:
                ((f51) obj).m0();
                break;
            case 11:
                y71 y71Var = (y71) obj;
                if (!y71Var.b.canScrollVertically(-1)) {
                    braVar = ((e) y71Var).simpleActionBar;
                    break;
                }
                z = true;
                dn0 dn0Var = y71Var.T;
                if (dn0Var != null) {
                    dn0Var.a(z, true);
                    break;
                }
                break;
            case 12:
                ((k91) obj).u0();
                break;
            case 13:
                yg1 yg1Var = (yg1) obj;
                yg1Var.w.invalidate();
                if (i2 != 0 && yg1Var.T && !yg1Var.R && yg1Var.N.getTag() == null) {
                    AnimatorSet animatorSet = yg1Var.S;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                    }
                    yg1Var.N.setTag(1);
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    yg1Var.S = animatorSet2;
                    animatorSet2.setDuration(150L);
                    yg1Var.S.playTogether(ObjectAnimator.ofFloat(yg1Var.N, "alpha", 1.0f));
                    yg1Var.S.addListener(new a91((Object) this, (byte) 3));
                    yg1Var.S.start();
                }
                yg1Var.L0(true);
                yg1Var.h1();
                break;
            case 14:
                ph1 ph1Var = (ph1) obj;
                long j = ph1Var.S;
                while (true) {
                    if (i5 < ph1Var.c.getChildCount()) {
                        if (!(ph1Var.c.getChildAt(i5) instanceof mn4)) {
                            i5++;
                        }
                    } else if (recyclerView.canScrollVertically(1)) {
                    }
                }
                i3 = ((e) ph1Var).currentAccount;
                ju0.g(i3).d(j).a();
                i4 = ((e) ph1Var).currentAccount;
                ju0.g(i4).e(j).a();
                break;
            case 16:
                x22 x22Var = (x22) obj;
                l22 l22Var = x22Var.H1;
                if (i2 < 0 && recyclerView.getScrollState() == 2 && x22Var.S0 && x22Var.y0(recyclerView) && x22Var.E3 == null) {
                    int currentItemTop = l22Var.getCurrentItemTop();
                    int o0 = x22Var.o0(l22Var);
                    if (currentItemTop != Integer.MAX_VALUE && currentItemTop > o0) {
                        recyclerView.G0();
                        recyclerView.scrollBy(0, currentItemTop - o0);
                        break;
                    }
                }
                break;
            case 17:
                h32 h32Var = (h32) obj;
                h32Var.d.q1(h32Var, i2);
                break;
            case 18:
                v32 v32Var = (v32) obj;
                if (v32Var.J.getChildCount() > 0) {
                    v32Var.d.q1(v32Var, i2);
                    break;
                }
                break;
            case 19:
                k42 k42Var = (k42) obj;
                k42Var.d.q1(k42Var, i2);
                k42Var.g0();
                break;
            case 20:
                d52 d52Var = (d52) obj;
                z32 z32Var = d52Var.Q;
                d52Var.d.q1(d52Var, i2);
                d52Var.m0();
                sc9 adapter = d52Var.K.getAdapter();
                c52 c52Var = d52Var.P;
                if (adapter == c52Var) {
                    int K02 = z32Var.K0();
                    int M0 = z32Var.M0();
                    int abs2 = Math.abs(M0 - K02) + 1;
                    int b3 = recyclerView.getAdapter().b();
                    if (abs2 > 0 && M0 >= b3 - 10) {
                        c52 c52Var2 = c52Var.Y.P;
                        if (!c52Var2.T && !c52Var2.W && (kk4Var = c52Var.E) != null) {
                            c52Var.Z(c52Var.y, c52Var.F, c52Var.G, kk4Var, c52Var.K, false);
                            break;
                        }
                    }
                }
                break;
            case 21:
                e52 e52Var = (e52) obj;
                e52Var.d.q1(e52Var, i2);
                e52Var.M.setTranslationY(Math.max(0, e52Var.getCurrentItemTop()));
                break;
            case 22:
                p82 p82Var = (p82) obj;
                z32 z32Var2 = p82Var.N;
                p82Var.d.q1(p82Var, i2);
                h82 h82Var = p82Var.O;
                if (h82Var != null && h82Var.s) {
                    ukb delegate = h82Var.getDelegate();
                    if (delegate instanceof fn8) {
                        mub mubVar = p82Var.L;
                        View G = mubVar.G((fn8) delegate);
                        pd9 U = G == null ? null : mubVar.U(G);
                        if (U != null) {
                            View view = U.a;
                            int b4 = U.b();
                            if (h82Var.getDirection() == 0) {
                                h82Var.setTranslationY((view.getY() - pl.M(166.0f)) + view.getMeasuredHeight());
                            } else {
                                h82Var.setTranslationY(view.getY());
                            }
                            if (b4 < z32Var2.K0() || b4 > z32Var2.M0()) {
                                h82Var.f();
                            }
                        } else {
                            h82Var.f();
                        }
                    } else {
                        h82Var.f();
                    }
                }
                if (i2 != 0 && (hk5Var = p82Var.P) != null) {
                    hk5Var.a();
                    break;
                }
                break;
            case 23:
                u82 u82Var = (u82) obj;
                u82Var.d.q1(u82Var, i2);
                u82Var.e0();
                break;
            case 24:
                l92 l92Var = (l92) obj;
                l92Var.d.q1(l92Var, i2);
                break;
            case 26:
                ((nf2) obj).c(true);
                break;
            case 27:
                fg2 fg2Var = (fg2) obj;
                if (fg2Var.s1.L0() + 10 >= fg2Var.m1.b()) {
                    fg2Var.F0();
                    break;
                }
                break;
            case 29:
                zp2 zp2Var = (zp2) obj;
                zp2Var.w.b(zp2Var.d);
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
