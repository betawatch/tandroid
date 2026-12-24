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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class x extends lp9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public x(aj1 aj1Var) {
        this.a = (byte) 14;
        this.b = aj1Var;
        Typeface typeface = cn.a;
    }

    @Override // lp9
    public final void a(RecyclerView recyclerView, int i) {
        eo9 eo9Var;
        eo9 eo9Var2;
        eo9 eo9Var3;
        int top;
        eo9 eo9Var4;
        eo9 eo9Var5;
        int top2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                if (i == 1) {
                    cn.x1(((bd) obj).a);
                    break;
                }
                break;
            case 5:
                if (i == 0) {
                    ((m) obj).P.T0.U();
                    break;
                }
                break;
            case 6:
                a50 a50Var = (a50) obj;
                i40 i40Var = a50Var.q1;
                if (i != 0) {
                    if (i == 1) {
                        cn.x1(a50Var.getCurrentFocus());
                        break;
                    }
                } else {
                    int M = cn.M(13.0f);
                    int i2 = a50Var.s2;
                    int i3 = a50Var.u0;
                    if (((i2 - i3) - M) + i3 < a.getCurrentActionBarHeight() && i40Var.canScrollVertically(1) && (eo9Var = (eo9) i40Var.N(a50Var.n2 ? 1 : 0)) != null) {
                        View view = eo9Var.a;
                        if (view.getTop() > cn.M(7.0f)) {
                            i40Var.C0(0, view.getTop() - cn.M(7.0f), null);
                            break;
                        }
                    }
                }
                break;
            case 14:
                aj1 aj1Var = (aj1) obj;
                if (i != 1) {
                    if (i == 0) {
                        aj1Var.W = false;
                        aj1Var.Z = false;
                        aj1Var.Y0(true);
                        break;
                    }
                } else {
                    aj1Var.W = true;
                    aj1Var.Z = true;
                    break;
                }
                break;
            case 16:
                if (i == 1) {
                    cn.x1(((yx1) obj).q1);
                    break;
                }
                break;
            case 19:
                y52 y52Var = (y52) obj;
                ew ewVar = y52Var.M;
                a52 a52Var = y52Var.d;
                if (i == 0) {
                    int p0 = a52Var.p0();
                    int i4 = a52Var.s;
                    if (((a52Var.i3.b[0] - i4) - p0) + i4 < a52Var.N0() && (eo9Var2 = (eo9) ewVar.N(0)) != null) {
                        View view2 = eo9Var2.a;
                        if (view2.getTop() > cn.M(7.0f)) {
                            ewVar.C0(0, view2.getTop() - cn.M(7.0f), null);
                            break;
                        }
                    }
                }
                break;
            case 21:
                g72 g72Var = (g72) obj;
                u62 u62Var = g72Var.N;
                a52 a52Var2 = g72Var.d;
                if (i == 0) {
                    int p02 = a52Var2.p0();
                    int i5 = a52Var2.s;
                    if (((a52Var2.i3.b[0] - i5) - p02) + i5 < a52Var2.N0() && (eo9Var3 = (eo9) u62Var.N(0)) != null && (top = (eo9Var3.a.getTop() - a52Var2.W.c) - a52Var2.N0()) > 0) {
                        u62Var.C0(0, top, null);
                    }
                }
                if (i == 1 && g72Var.q0 && u62Var.getAdapter() == g72Var.S) {
                    a52Var2.j(a52Var2.getCurrentFocus());
                }
                g72Var.m0 = i != 0;
                break;
            case 22:
                h72 h72Var = (h72) obj;
                uo9 uo9Var = h72Var.N;
                a52 a52Var3 = h72Var.d;
                if (i == 0) {
                    int p03 = a52Var3.p0();
                    int i6 = a52Var3.s;
                    if (((a52Var3.i3.b[0] - i6) - p03) + i6 < a52Var3.N0() && (eo9Var4 = (eo9) uo9Var.N(0)) != null) {
                        View view3 = eo9Var4.a;
                        if (view3.getTop() > cn.M(7.0f)) {
                            uo9Var.C0(0, view3.getTop() - cn.M(7.0f), null);
                            break;
                        }
                    }
                }
                break;
            case 23:
                va2 va2Var = (va2) obj;
                b9c b9cVar = va2Var.O;
                a52 a52Var4 = va2Var.d;
                if (i == 0) {
                    int p04 = a52Var4.p0();
                    int i7 = a52Var4.s;
                    if (((a52Var4.i3.b[0] - i7) - p04) + i7 < a52Var4.N0() && (eo9Var5 = (eo9) b9cVar.N(1)) != null && (top2 = (eo9Var5.a.getTop() - a52Var4.W.c) - cn.M(65.0f)) > 0) {
                        b9cVar.C0(0, top2, null);
                    }
                    int i8 = va2Var.l1;
                    if (i8 >= 0) {
                        va2Var.z0(i8);
                        va2Var.l1 = -1;
                        break;
                    }
                }
                break;
            case 26:
                if (i == 1) {
                    cn.x1(((di2) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 29:
                if (i == 1) {
                    cn.x1(((qk2) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:130:0x022f, code lost:
    
        if (r0.M() != false) goto L111;
     */
    @Override // lp9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(RecyclerView recyclerView, int i, int i2) {
        v4b v4bVar;
        int i3;
        int i4;
        nq4 nq4Var;
        xs5 xs5Var;
        byte b = this.a;
        int i5 = 0;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((a1) obj).f1(true);
                break;
            case 1:
                ((jj2) obj).run();
                break;
            case 2:
                ((bd) obj).a();
                break;
            case 3:
                iu iuVar = (iu) obj;
                if (!iuVar.M && !iuVar.r && iuVar.d.M0() > iuVar.I - 2) {
                    iuVar.i0();
                    break;
                }
                break;
            case 4:
                o oVar = (o) obj;
                if (oVar.m0.x.M1) {
                    cn.x1(oVar.l0.f0);
                    break;
                }
                break;
            case 5:
                o oVar2 = ((m) obj).P;
                if (recyclerView.getChildCount() != 0) {
                    recyclerView.invalidate();
                    oVar2.T0.F();
                    sy syVar = oVar2.O;
                    if (syVar != null) {
                        syVar.c.invalidate();
                    } else {
                        ArticleViewer$WindowView articleViewer$WindowView = oVar2.j0;
                        if (articleViewer$WindowView != null) {
                            articleViewer$WindowView.invalidate();
                        }
                    }
                    oVar2.d0();
                    sy syVar2 = oVar2.O;
                    if (syVar2 == null || syVar2.J) {
                        oVar2.V(oVar2.N0 - i2);
                        break;
                    }
                }
                break;
            case 6:
                a50 a50Var = (a50) obj;
                di6 di6Var = a50Var.r1;
                a50Var.Q0();
                a50Var.P0();
                if (!a50Var.o1) {
                    int K0 = di6Var.K0();
                    if (a50Var.n2) {
                        K0 = Math.max(0, K0 - 1);
                    }
                    int abs = K0 != -1 ? Math.abs(di6Var.M0() - K0) + 1 : 0;
                    int b2 = recyclerView.getAdapter().b();
                    MediaController.x();
                    if (!yxa.K0) {
                        if (K0 + abs > b2 - 10) {
                            MediaController.x().N();
                            break;
                        }
                    } else if (K0 < 10) {
                        MediaController.x().N();
                        break;
                    }
                }
                break;
            case 7:
                dp0 dp0Var = (dp0) obj;
                if (!dp0Var.a.canScrollVertically(1)) {
                    if (TextUtils.isEmpty(dp0Var.w)) {
                        dp0Var.e.d();
                    } else {
                        gb gbVar = dp0Var.f;
                        if (gbVar != null) {
                            gbVar.d();
                        }
                    }
                }
                if (dp0Var.a.M1) {
                    cn.x1(dp0Var.fragmentView);
                    break;
                }
                break;
            case 8:
                u02 u02Var = (u02) obj;
                View m = u02Var.c.getLayoutManager().m(0);
                float y = m != null ? m.getY() : 0.0f;
                u02Var.h = y >= 0.0f ? y : 0.0f;
                u02Var.b();
                break;
            case 9:
                vv0 vv0Var = (vv0) obj;
                qu0 qu0Var = vv0Var.n;
                if (!recyclerView.canScrollVertically(1)) {
                    vv0Var.removeCallbacks(qu0Var);
                    vv0Var.post(qu0Var);
                    break;
                }
                break;
            case 10:
                ((i6b) obj).invalidate();
                break;
            case 11:
                ((g71) obj).t0();
                break;
            case 12:
                da1 da1Var = (da1) obj;
                if (!da1Var.b.canScrollVertically(-1)) {
                    v4bVar = ((e) da1Var).simpleActionBar;
                    break;
                }
                z = true;
                fp0 fp0Var = da1Var.W;
                if (fp0Var != null) {
                    fp0Var.a(z, true);
                    break;
                }
                break;
            case 13:
                ((ob1) obj).C0();
                break;
            case 14:
                aj1 aj1Var = (aj1) obj;
                aj1Var.w.invalidate();
                if (i2 != 0 && aj1Var.W && !aj1Var.U && aj1Var.Q.getTag() == null) {
                    AnimatorSet animatorSet = aj1Var.V;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                    }
                    aj1Var.Q.setTag(1);
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    aj1Var.V = animatorSet2;
                    animatorSet2.setDuration(150L);
                    aj1Var.V.playTogether(ObjectAnimator.ofFloat(aj1Var.Q, "alpha", 1.0f));
                    aj1Var.V.addListener(new q01(this, (byte) 5));
                    aj1Var.V.start();
                }
                aj1Var.T0(true);
                aj1Var.p1();
                break;
            case 15:
                rj1 rj1Var = (rj1) obj;
                long j = rj1Var.V;
                while (true) {
                    if (i5 < rj1Var.c.getChildCount()) {
                        if (!(rj1Var.c.getChildAt(i5) instanceof pt4)) {
                            i5++;
                        }
                    } else if (recyclerView.canScrollVertically(1)) {
                    }
                }
                i3 = ((e) rj1Var).currentAccount;
                gw0.g(i3).d(j).a();
                i4 = ((e) rj1Var).currentAccount;
                gw0.g(i4).e(j).a();
                break;
            case 17:
                a52 a52Var = (a52) obj;
                o42 o42Var = a52Var.K1;
                if (i2 < 0 && recyclerView.getScrollState() == 2 && a52Var.V0 && a52Var.y0(recyclerView) && a52Var.H3 == null) {
                    int currentItemTop = o42Var.getCurrentItemTop();
                    int n0 = a52Var.n0(o42Var);
                    if (currentItemTop != Integer.MAX_VALUE && currentItemTop > n0) {
                        recyclerView.I0();
                        recyclerView.scrollBy(0, currentItemTop - n0);
                        break;
                    }
                }
                break;
            case 18:
                k52 k52Var = (k52) obj;
                k52Var.d.q1(k52Var, i2);
                break;
            case 19:
                y52 y52Var = (y52) obj;
                if (y52Var.M.getChildCount() > 0) {
                    y52Var.d.q1(y52Var, i2);
                    break;
                }
                break;
            case 20:
                n62 n62Var = (n62) obj;
                n62Var.d.q1(n62Var, i2);
                n62Var.g0();
                break;
            case 21:
                g72 g72Var = (g72) obj;
                c62 c62Var = g72Var.T;
                g72Var.d.q1(g72Var, i2);
                g72Var.m0();
                zo9 adapter = g72Var.N.getAdapter();
                f72 f72Var = g72Var.S;
                if (adapter == f72Var) {
                    int K02 = c62Var.K0();
                    int M0 = c62Var.M0();
                    int abs2 = Math.abs(M0 - K02) + 1;
                    int b3 = recyclerView.getAdapter().b();
                    if (abs2 > 0 && M0 >= b3 - 10) {
                        f72 f72Var2 = f72Var.b0.S;
                        if (!f72Var2.W && !f72Var2.Z && (nq4Var = f72Var.H) != null) {
                            f72Var.Z(f72Var.y, f72Var.I, f72Var.J, nq4Var, f72Var.N, false);
                            break;
                        }
                    }
                }
                break;
            case 22:
                h72 h72Var = (h72) obj;
                h72Var.d.q1(h72Var, i2);
                h72Var.P.setTranslationY(Math.max(0, h72Var.getCurrentItemTop()));
                break;
            case 23:
                va2 va2Var = (va2) obj;
                c62 c62Var2 = va2Var.Q;
                va2Var.d.q1(va2Var, i2);
                ma2 ma2Var = va2Var.R;
                if (ma2Var != null && ma2Var.s) {
                    gzb delegate = ma2Var.getDelegate();
                    if (delegate instanceof az8) {
                        b9c b9cVar = va2Var.O;
                        View I = b9cVar.I((az8) delegate);
                        vp9 W = I == null ? null : b9cVar.W(I);
                        if (W != null) {
                            View view = W.a;
                            int b4 = W.b();
                            if (ma2Var.getDirection() == 0) {
                                ma2Var.setTranslationY((view.getY() - cn.M(166.0f)) + view.getMeasuredHeight());
                            } else {
                                ma2Var.setTranslationY(view.getY());
                            }
                            if (b4 < c62Var2.K0() || b4 > c62Var2.M0()) {
                                ma2Var.f();
                            }
                        } else {
                            ma2Var.f();
                        }
                    } else {
                        ma2Var.f();
                    }
                }
                if (i2 != 0 && (xs5Var = va2Var.S) != null) {
                    xs5Var.a();
                    break;
                }
                break;
            case 24:
                ab2 ab2Var = (ab2) obj;
                ab2Var.d.q1(ab2Var, i2);
                ab2Var.e0();
                break;
            case 25:
                rb2 rb2Var = (rb2) obj;
                rb2Var.d.q1(rb2Var, i2);
                break;
            case 27:
                ((ji2) obj).c(true);
                break;
            case 28:
                cj2 cj2Var = (cj2) obj;
                if (cj2Var.v1.L0() + 10 >= cj2Var.p1.b()) {
                    cj2Var.G0();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ x(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void c(RecyclerView recyclerView, int i, int i2) {
    }
}
