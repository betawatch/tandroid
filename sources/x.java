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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class x extends lo9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public x(yi1 yi1Var) {
        this.a = (byte) 14;
        this.b = yi1Var;
        Typeface typeface = cn.a;
    }

    @Override // lo9
    public final void a(RecyclerView recyclerView, int i) {
        en9 en9Var;
        en9 en9Var2;
        en9 en9Var3;
        int top;
        en9 en9Var4;
        en9 en9Var5;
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
                    if (((i2 - i3) - M) + i3 < a.getCurrentActionBarHeight() && i40Var.canScrollVertically(1) && (en9Var = (en9) i40Var.N(a50Var.n2 ? 1 : 0)) != null) {
                        View view = en9Var.a;
                        if (view.getTop() > cn.M(7.0f)) {
                            i40Var.C0(0, view.getTop() - cn.M(7.0f), null);
                            break;
                        }
                    }
                }
                break;
            case 14:
                yi1 yi1Var = (yi1) obj;
                if (i != 1) {
                    if (i == 0) {
                        yi1Var.W = false;
                        yi1Var.Z = false;
                        yi1Var.Y0(true);
                        break;
                    }
                } else {
                    yi1Var.W = true;
                    yi1Var.Z = true;
                    break;
                }
                break;
            case 16:
                if (i == 1) {
                    cn.x1(((wx1) obj).q1);
                    break;
                }
                break;
            case 19:
                w52 w52Var = (w52) obj;
                ew ewVar = w52Var.M;
                y42 y42Var = w52Var.d;
                if (i == 0) {
                    int p0 = y42Var.p0();
                    int i4 = y42Var.s;
                    if (((y42Var.i3.b[0] - i4) - p0) + i4 < y42Var.N0() && (en9Var2 = (en9) ewVar.N(0)) != null) {
                        View view2 = en9Var2.a;
                        if (view2.getTop() > cn.M(7.0f)) {
                            ewVar.C0(0, view2.getTop() - cn.M(7.0f), null);
                            break;
                        }
                    }
                }
                break;
            case 21:
                e72 e72Var = (e72) obj;
                s62 s62Var = e72Var.N;
                y42 y42Var2 = e72Var.d;
                if (i == 0) {
                    int p02 = y42Var2.p0();
                    int i5 = y42Var2.s;
                    if (((y42Var2.i3.b[0] - i5) - p02) + i5 < y42Var2.N0() && (en9Var3 = (en9) s62Var.N(0)) != null && (top = (en9Var3.a.getTop() - y42Var2.W.c) - y42Var2.N0()) > 0) {
                        s62Var.C0(0, top, null);
                    }
                }
                if (i == 1 && e72Var.q0 && s62Var.getAdapter() == e72Var.S) {
                    y42Var2.j(y42Var2.getCurrentFocus());
                }
                e72Var.m0 = i != 0;
                break;
            case 22:
                f72 f72Var = (f72) obj;
                un9 un9Var = f72Var.N;
                y42 y42Var3 = f72Var.d;
                if (i == 0) {
                    int p03 = y42Var3.p0();
                    int i6 = y42Var3.s;
                    if (((y42Var3.i3.b[0] - i6) - p03) + i6 < y42Var3.N0() && (en9Var4 = (en9) un9Var.N(0)) != null) {
                        View view3 = en9Var4.a;
                        if (view3.getTop() > cn.M(7.0f)) {
                            un9Var.C0(0, view3.getTop() - cn.M(7.0f), null);
                            break;
                        }
                    }
                }
                break;
            case 23:
                ta2 ta2Var = (ta2) obj;
                t7c t7cVar = ta2Var.O;
                y42 y42Var4 = ta2Var.d;
                if (i == 0) {
                    int p04 = y42Var4.p0();
                    int i7 = y42Var4.s;
                    if (((y42Var4.i3.b[0] - i7) - p04) + i7 < y42Var4.N0() && (en9Var5 = (en9) t7cVar.N(1)) != null && (top2 = (en9Var5.a.getTop() - y42Var4.W.c) - cn.M(65.0f)) > 0) {
                        t7cVar.C0(0, top2, null);
                    }
                    int i8 = ta2Var.l1;
                    if (i8 >= 0) {
                        ta2Var.z0(i8);
                        ta2Var.l1 = -1;
                        break;
                    }
                }
                break;
            case 26:
                if (i == 1) {
                    cn.x1(((bi2) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 29:
                if (i == 1) {
                    cn.x1(((ok2) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:130:0x022f, code lost:
    
        if (r0.N() != false) goto L111;
     */
    @Override // lo9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(RecyclerView recyclerView, int i, int i2) {
        v3b v3bVar;
        int i3;
        int i4;
        lq4 lq4Var;
        ts5 ts5Var;
        byte b = this.a;
        int i5 = 0;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((a1) obj).f1(true);
                break;
            case 1:
                ((hj2) obj).run();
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
                bi6 bi6Var = a50Var.r1;
                a50Var.Q0();
                a50Var.P0();
                if (!a50Var.o1) {
                    int K0 = bi6Var.K0();
                    if (a50Var.n2) {
                        K0 = Math.max(0, K0 - 1);
                    }
                    int abs = K0 != -1 ? Math.abs(bi6Var.M0() - K0) + 1 : 0;
                    int b2 = recyclerView.getAdapter().b();
                    MediaController.x();
                    if (!xwa.K0) {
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
                cp0 cp0Var = (cp0) obj;
                if (!cp0Var.a.canScrollVertically(1)) {
                    if (TextUtils.isEmpty(cp0Var.w)) {
                        cp0Var.e.d();
                    } else {
                        gb gbVar = cp0Var.f;
                        if (gbVar != null) {
                            gbVar.d();
                        }
                    }
                }
                if (cp0Var.a.M1) {
                    cn.x1(cp0Var.fragmentView);
                    break;
                }
                break;
            case 8:
                s02 s02Var = (s02) obj;
                View m = s02Var.c.getLayoutManager().m(0);
                float y = m != null ? m.getY() : 0.0f;
                s02Var.h = y >= 0.0f ? y : 0.0f;
                s02Var.b();
                break;
            case 9:
                uv0 uv0Var = (uv0) obj;
                pu0 pu0Var = uv0Var.n;
                if (!recyclerView.canScrollVertically(1)) {
                    uv0Var.removeCallbacks(pu0Var);
                    uv0Var.post(pu0Var);
                    break;
                }
                break;
            case 10:
                ((j5b) obj).invalidate();
                break;
            case 11:
                ((e71) obj).t0();
                break;
            case 12:
                ba1 ba1Var = (ba1) obj;
                if (!ba1Var.b.canScrollVertically(-1)) {
                    v3bVar = ((e) ba1Var).simpleActionBar;
                    break;
                }
                z = true;
                ep0 ep0Var = ba1Var.W;
                if (ep0Var != null) {
                    ep0Var.a(z, true);
                    break;
                }
                break;
            case 13:
                ((mb1) obj).C0();
                break;
            case 14:
                yi1 yi1Var = (yi1) obj;
                yi1Var.w.invalidate();
                if (i2 != 0 && yi1Var.W && !yi1Var.U && yi1Var.Q.getTag() == null) {
                    AnimatorSet animatorSet = yi1Var.V;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                    }
                    yi1Var.Q.setTag(1);
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    yi1Var.V = animatorSet2;
                    animatorSet2.setDuration(150L);
                    yi1Var.V.playTogether(ObjectAnimator.ofFloat(yi1Var.Q, "alpha", 1.0f));
                    yi1Var.V.addListener(new p01(this, (byte) 5));
                    yi1Var.V.start();
                }
                yi1Var.T0(true);
                yi1Var.p1();
                break;
            case 15:
                pj1 pj1Var = (pj1) obj;
                long j = pj1Var.V;
                while (true) {
                    if (i5 < pj1Var.c.getChildCount()) {
                        if (!(pj1Var.c.getChildAt(i5) instanceof nt4)) {
                            i5++;
                        }
                    } else if (recyclerView.canScrollVertically(1)) {
                    }
                }
                i3 = ((e) pj1Var).currentAccount;
                fw0.g(i3).d(j).a();
                i4 = ((e) pj1Var).currentAccount;
                fw0.g(i4).e(j).a();
                break;
            case 17:
                y42 y42Var = (y42) obj;
                m42 m42Var = y42Var.K1;
                if (i2 < 0 && recyclerView.getScrollState() == 2 && y42Var.V0 && y42Var.y0(recyclerView) && y42Var.H3 == null) {
                    int currentItemTop = m42Var.getCurrentItemTop();
                    int n0 = y42Var.n0(m42Var);
                    if (currentItemTop != Integer.MAX_VALUE && currentItemTop > n0) {
                        recyclerView.I0();
                        recyclerView.scrollBy(0, currentItemTop - n0);
                        break;
                    }
                }
                break;
            case 18:
                i52 i52Var = (i52) obj;
                i52Var.d.q1(i52Var, i2);
                break;
            case 19:
                w52 w52Var = (w52) obj;
                if (w52Var.M.getChildCount() > 0) {
                    w52Var.d.q1(w52Var, i2);
                    break;
                }
                break;
            case 20:
                l62 l62Var = (l62) obj;
                l62Var.d.q1(l62Var, i2);
                l62Var.g0();
                break;
            case 21:
                e72 e72Var = (e72) obj;
                a62 a62Var = e72Var.T;
                e72Var.d.q1(e72Var, i2);
                e72Var.m0();
                zn9 adapter = e72Var.N.getAdapter();
                d72 d72Var = e72Var.S;
                if (adapter == d72Var) {
                    int K02 = a62Var.K0();
                    int M0 = a62Var.M0();
                    int abs2 = Math.abs(M0 - K02) + 1;
                    int b3 = recyclerView.getAdapter().b();
                    if (abs2 > 0 && M0 >= b3 - 10) {
                        d72 d72Var2 = d72Var.b0.S;
                        if (!d72Var2.W && !d72Var2.Z && (lq4Var = d72Var.H) != null) {
                            d72Var.Z(d72Var.y, d72Var.I, d72Var.J, lq4Var, d72Var.N, false);
                            break;
                        }
                    }
                }
                break;
            case 22:
                f72 f72Var = (f72) obj;
                f72Var.d.q1(f72Var, i2);
                f72Var.P.setTranslationY(Math.max(0, f72Var.getCurrentItemTop()));
                break;
            case 23:
                ta2 ta2Var = (ta2) obj;
                a62 a62Var2 = ta2Var.Q;
                ta2Var.d.q1(ta2Var, i2);
                ka2 ka2Var = ta2Var.R;
                if (ka2Var != null && ka2Var.s) {
                    ayb delegate = ka2Var.getDelegate();
                    if (delegate instanceof ay8) {
                        t7c t7cVar = ta2Var.O;
                        View I = t7cVar.I((ay8) delegate);
                        vo9 W = I == null ? null : t7cVar.W(I);
                        if (W != null) {
                            View view = W.a;
                            int b4 = W.b();
                            if (ka2Var.getDirection() == 0) {
                                ka2Var.setTranslationY((view.getY() - cn.M(166.0f)) + view.getMeasuredHeight());
                            } else {
                                ka2Var.setTranslationY(view.getY());
                            }
                            if (b4 < a62Var2.K0() || b4 > a62Var2.M0()) {
                                ka2Var.f();
                            }
                        } else {
                            ka2Var.f();
                        }
                    } else {
                        ka2Var.f();
                    }
                }
                if (i2 != 0 && (ts5Var = ta2Var.S) != null) {
                    ts5Var.a();
                    break;
                }
                break;
            case 24:
                ya2 ya2Var = (ya2) obj;
                ya2Var.d.q1(ya2Var, i2);
                ya2Var.e0();
                break;
            case 25:
                pb2 pb2Var = (pb2) obj;
                pb2Var.d.q1(pb2Var, i2);
                break;
            case 27:
                ((hi2) obj).c(true);
                break;
            case 28:
                aj2 aj2Var = (aj2) obj;
                if (aj2Var.v1.L0() + 10 >= aj2Var.p1.b()) {
                    aj2Var.G0();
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
