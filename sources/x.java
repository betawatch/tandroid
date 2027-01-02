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
import org.telegram.ui.k;
import org.telegram.ui.l;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class x extends p89 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public x(pg1 pg1Var) {
        this.a = (byte) 14;
        this.b = pg1Var;
        Typeface typeface = pm.a;
    }

    @Override // p89
    public final void a(RecyclerView recyclerView, int i) {
        k79 k79Var;
        k79 k79Var2;
        k79 k79Var3;
        int top;
        k79 k79Var4;
        k79 k79Var5;
        int top2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                if (i == 1) {
                    pm.x1(((zc) obj).a);
                    break;
                }
                break;
            case 5:
                if (i == 0) {
                    ((k) obj).P.T0.U();
                    break;
                }
                break;
            case 6:
                d40 d40Var = (d40) obj;
                l30 l30Var = d40Var.q1;
                if (i != 0) {
                    if (i == 1) {
                        pm.x1(d40Var.getCurrentFocus());
                        break;
                    }
                } else {
                    int M = pm.M(13.0f);
                    int i2 = d40Var.s2;
                    int i3 = d40Var.u0;
                    if (((i2 - i3) - M) + i3 < a.getCurrentActionBarHeight() && l30Var.canScrollVertically(1) && (k79Var = (k79) l30Var.N(d40Var.n2 ? 1 : 0)) != null) {
                        View view = k79Var.a;
                        if (view.getTop() > pm.M(7.0f)) {
                            l30Var.C0(0, view.getTop() - pm.M(7.0f), null);
                            break;
                        }
                    }
                }
                break;
            case 14:
                pg1 pg1Var = (pg1) obj;
                if (i != 1) {
                    if (i == 0) {
                        pg1Var.W = false;
                        pg1Var.Z = false;
                        pg1Var.Y0(true);
                        break;
                    }
                } else {
                    pg1Var.W = true;
                    pg1Var.Z = true;
                    break;
                }
                break;
            case 16:
                if (i == 1) {
                    pm.x1(((ku1) obj).q1);
                    break;
                }
                break;
            case 19:
                d22 d22Var = (d22) obj;
                pv pvVar = d22Var.M;
                f12 f12Var = d22Var.d;
                if (i == 0) {
                    int q0 = f12Var.q0();
                    int i4 = f12Var.s;
                    if (((f12Var.i3.b[0] - i4) - q0) + i4 < f12Var.N0() && (k79Var2 = (k79) pvVar.N(0)) != null) {
                        View view2 = k79Var2.a;
                        if (view2.getTop() > pm.M(7.0f)) {
                            pvVar.C0(0, view2.getTop() - pm.M(7.0f), null);
                            break;
                        }
                    }
                }
                break;
            case 21:
                l32 l32Var = (l32) obj;
                z22 z22Var = l32Var.N;
                f12 f12Var2 = l32Var.d;
                if (i == 0) {
                    int q02 = f12Var2.q0();
                    int i5 = f12Var2.s;
                    if (((f12Var2.i3.b[0] - i5) - q02) + i5 < f12Var2.N0() && (k79Var3 = (k79) z22Var.N(0)) != null && (top = (k79Var3.a.getTop() - f12Var2.W.c) - f12Var2.N0()) > 0) {
                        z22Var.C0(0, top, null);
                    }
                }
                if (i == 1 && l32Var.q0 && z22Var.getAdapter() == l32Var.S) {
                    f12Var2.j(f12Var2.getCurrentFocus());
                }
                l32Var.m0 = i != 0;
                break;
            case 22:
                m32 m32Var = (m32) obj;
                a89 a89Var = m32Var.N;
                f12 f12Var3 = m32Var.d;
                if (i == 0) {
                    int q03 = f12Var3.q0();
                    int i6 = f12Var3.s;
                    if (((f12Var3.i3.b[0] - i6) - q03) + i6 < f12Var3.N0() && (k79Var4 = (k79) a89Var.N(0)) != null) {
                        View view3 = k79Var4.a;
                        if (view3.getTop() > pm.M(7.0f)) {
                            a89Var.C0(0, view3.getTop() - pm.M(7.0f), null);
                            break;
                        }
                    }
                }
                break;
            case 23:
                s62 s62Var = (s62) obj;
                tve tveVar = s62Var.O;
                f12 f12Var4 = s62Var.d;
                if (i == 0) {
                    int q04 = f12Var4.q0();
                    int i7 = f12Var4.s;
                    if (((f12Var4.i3.b[0] - i7) - q04) + i7 < f12Var4.N0() && (k79Var5 = (k79) tveVar.N(1)) != null && (top2 = (k79Var5.a.getTop() - f12Var4.W.c) - pm.M(65.0f)) > 0) {
                        tveVar.C0(0, top2, null);
                    }
                    int i8 = s62Var.l1;
                    if (i8 >= 0) {
                        s62Var.z0(i8);
                        s62Var.l1 = -1;
                        break;
                    }
                }
                break;
            case 26:
                if (i == 1) {
                    pm.x1(((hd2) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 29:
                if (i == 1) {
                    pm.x1(((nf2) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:130:0x022f, code lost:
    
        if (r0.N() != false) goto L111;
     */
    @Override // p89
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(RecyclerView recyclerView, int i, int i2) {
        sja sjaVar;
        int i3;
        int i4;
        ei4 ei4Var;
        zh5 zh5Var;
        byte b = this.a;
        int i5 = 0;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((a1) obj).f1(true);
                break;
            case 1:
                ((he2) obj).run();
                break;
            case 2:
                ((zc) obj).a();
                break;
            case 3:
                tt ttVar = (tt) obj;
                if (!ttVar.M && !ttVar.r && ttVar.d.M0() > ttVar.I - 2) {
                    ttVar.h0();
                    break;
                }
                break;
            case 4:
                l lVar = (l) obj;
                if (lVar.m0.x.M1) {
                    pm.x1(lVar.l0.f0);
                    break;
                }
                break;
            case 5:
                l lVar2 = ((k) obj).P;
                if (recyclerView.getChildCount() != 0) {
                    recyclerView.invalidate();
                    lVar2.T0.F();
                    wx wxVar = lVar2.O;
                    if (wxVar != null) {
                        wxVar.c.invalidate();
                    } else {
                        ArticleViewer$WindowView articleViewer$WindowView = lVar2.j0;
                        if (articleViewer$WindowView != null) {
                            articleViewer$WindowView.invalidate();
                        }
                    }
                    lVar2.d0();
                    wx wxVar2 = lVar2.O;
                    if (wxVar2 == null || wxVar2.J) {
                        lVar2.V(lVar2.N0 - i2);
                        break;
                    }
                }
                break;
            case 6:
                d40 d40Var = (d40) obj;
                h66 h66Var = d40Var.r1;
                d40Var.Q0();
                d40Var.P0();
                if (!d40Var.o1) {
                    int K0 = h66Var.K0();
                    if (d40Var.n2) {
                        K0 = Math.max(0, K0 - 1);
                    }
                    int abs = K0 != -1 ? Math.abs(h66Var.M0() - K0) + 1 : 0;
                    int b2 = recyclerView.getAdapter().b();
                    MediaController.x();
                    if (!yda.K0) {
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
                un0 un0Var = (un0) obj;
                if (!un0Var.a.canScrollVertically(1)) {
                    if (TextUtils.isEmpty(un0Var.w)) {
                        un0Var.e.d();
                    } else {
                        gb gbVar = un0Var.f;
                        if (gbVar != null) {
                            gbVar.d();
                        }
                    }
                }
                if (un0Var.a.M1) {
                    pm.x1(un0Var.fragmentView);
                    break;
                }
                break;
            case 8:
                gx1 gx1Var = (gx1) obj;
                View m = gx1Var.c.getLayoutManager().m(0);
                float y = m != null ? m.getY() : 0.0f;
                gx1Var.h = y >= 0.0f ? y : 0.0f;
                gx1Var.b();
                break;
            case 9:
                cu0 cu0Var = (cu0) obj;
                zs0 zs0Var = cu0Var.n;
                if (!recyclerView.canScrollVertically(1)) {
                    cu0Var.removeCallbacks(zs0Var);
                    cu0Var.post(zs0Var);
                    break;
                }
                break;
            case 10:
                ((gla) obj).invalidate();
                break;
            case 11:
                ((g51) obj).u0();
                break;
            case 12:
                b81 b81Var = (b81) obj;
                if (!b81Var.b.canScrollVertically(-1)) {
                    sjaVar = ((e) b81Var).simpleActionBar;
                    break;
                }
                z = true;
                wn0 wn0Var = b81Var.W;
                if (wn0Var != null) {
                    wn0Var.a(z, true);
                    break;
                }
                break;
            case 13:
                ((k91) obj).C0();
                break;
            case 14:
                pg1 pg1Var = (pg1) obj;
                pg1Var.w.invalidate();
                if (i2 != 0 && pg1Var.W && !pg1Var.U && pg1Var.Q.getTag() == null) {
                    AnimatorSet animatorSet = pg1Var.V;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                    }
                    pg1Var.Q.setTag(1);
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    pg1Var.V = animatorSet2;
                    animatorSet2.setDuration(150L);
                    pg1Var.V.playTogether(ObjectAnimator.ofFloat(pg1Var.Q, "alpha", 1.0f));
                    pg1Var.V.addListener(new cz0(this, (byte) 4));
                    pg1Var.V.start();
                }
                pg1Var.T0(true);
                pg1Var.p1();
                break;
            case 15:
                gh1 gh1Var = (gh1) obj;
                long j = gh1Var.V;
                while (true) {
                    if (i5 < gh1Var.c.getChildCount()) {
                        if (!(gh1Var.c.getChildAt(i5) instanceof fl4)) {
                            i5++;
                        }
                    } else if (recyclerView.canScrollVertically(1)) {
                    }
                }
                i3 = ((e) gh1Var).currentAccount;
                nu0.g(i3).d(j).a();
                i4 = ((e) gh1Var).currentAccount;
                nu0.g(i4).e(j).a();
                break;
            case 17:
                f12 f12Var = (f12) obj;
                t02 t02Var = f12Var.K1;
                if (i2 < 0 && recyclerView.getScrollState() == 2 && f12Var.V0 && f12Var.y0(recyclerView) && f12Var.H3 == null) {
                    int currentItemTop = t02Var.getCurrentItemTop();
                    int o0 = f12Var.o0(t02Var);
                    if (currentItemTop != Integer.MAX_VALUE && currentItemTop > o0) {
                        recyclerView.I0();
                        recyclerView.scrollBy(0, currentItemTop - o0);
                        break;
                    }
                }
                break;
            case 18:
                p12 p12Var = (p12) obj;
                p12Var.d.q1(p12Var, i2);
                break;
            case 19:
                d22 d22Var = (d22) obj;
                if (d22Var.M.getChildCount() > 0) {
                    d22Var.d.q1(d22Var, i2);
                    break;
                }
                break;
            case 20:
                s22 s22Var = (s22) obj;
                s22Var.d.q1(s22Var, i2);
                s22Var.h0();
                break;
            case 21:
                l32 l32Var = (l32) obj;
                h22 h22Var = l32Var.T;
                l32Var.d.q1(l32Var, i2);
                l32Var.n0();
                d89 adapter = l32Var.N.getAdapter();
                k32 k32Var = l32Var.S;
                if (adapter == k32Var) {
                    int K02 = h22Var.K0();
                    int M0 = h22Var.M0();
                    int abs2 = Math.abs(M0 - K02) + 1;
                    int b3 = recyclerView.getAdapter().b();
                    if (abs2 > 0 && M0 >= b3 - 10) {
                        k32 k32Var2 = k32Var.b0.S;
                        if (!k32Var2.W && !k32Var2.Z && (ei4Var = k32Var.H) != null) {
                            k32Var.Z(k32Var.y, k32Var.I, k32Var.J, ei4Var, k32Var.N, false);
                            break;
                        }
                    }
                }
                break;
            case 22:
                m32 m32Var = (m32) obj;
                m32Var.d.q1(m32Var, i2);
                m32Var.P.setTranslationY(Math.max(0, m32Var.getCurrentItemTop()));
                break;
            case 23:
                s62 s62Var = (s62) obj;
                h22 h22Var2 = s62Var.Q;
                s62Var.d.q1(s62Var, i2);
                l62 l62Var = s62Var.R;
                if (l62Var != null && l62Var.s) {
                    rcb delegate = l62Var.getDelegate();
                    if (delegate instanceof jk8) {
                        tve tveVar = s62Var.O;
                        View I = tveVar.I((jk8) delegate);
                        z89 W = I == null ? null : tveVar.W(I);
                        if (W != null) {
                            View view = W.a;
                            int b4 = W.b();
                            if (l62Var.getDirection() == 0) {
                                l62Var.setTranslationY((view.getY() - pm.M(166.0f)) + view.getMeasuredHeight());
                            } else {
                                l62Var.setTranslationY(view.getY());
                            }
                            if (b4 < h22Var2.K0() || b4 > h22Var2.M0()) {
                                l62Var.f();
                            }
                        } else {
                            l62Var.f();
                        }
                    } else {
                        l62Var.f();
                    }
                }
                if (i2 != 0 && (zh5Var = s62Var.S) != null) {
                    zh5Var.a();
                    break;
                }
                break;
            case 24:
                x62 x62Var = (x62) obj;
                x62Var.d.q1(x62Var, i2);
                x62Var.e0();
                break;
            case 25:
                l72 l72Var = (l72) obj;
                l72Var.d.q1(l72Var, i2);
                break;
            case 27:
                ((nd2) obj).c(true);
                break;
            case 28:
                be2 be2Var = (be2) obj;
                if (be2Var.v1.L0() + 10 >= be2Var.p1.b()) {
                    be2Var.G0();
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
