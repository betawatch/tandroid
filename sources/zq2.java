// default package

import android.os.Build;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LanguageSelectActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class zq2 extends si9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zq2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // si9
    public final void a(RecyclerView recyclerView, int i) {
        a aVar;
        View m;
        dxa dxaVar;
        dxa dxaVar2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                er2 er2Var = (er2) obj;
                if (i == 0) {
                    er2Var.e = !er2Var.d.canScrollVertically(-1);
                    er2Var.d.canScrollVertically(1);
                    break;
                }
                break;
            case 3:
                if (i == 1) {
                    bm.x1(((y03) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 8:
                qz3 qz3Var = (qz3) obj;
                if (i == 0 && qz3Var.n >= 0.0f && !qz3Var.b.canScrollVertically(-1)) {
                    qz3Var.n = -1.0f;
                    break;
                }
                break;
            case 10:
                n14 n14Var = (n14) obj;
                n14Var.d0 = i == 1;
                if (i != 0) {
                    n14Var.b0 = System.currentTimeMillis() - n14.g0;
                }
                n14Var.invalidate();
                break;
            case 15:
                if (i == 0) {
                    e35 e35Var = (e35) obj;
                    if (e35Var.i2) {
                        e35Var.i2 = false;
                        break;
                    }
                }
                break;
            case 16:
                ((x45) obj).g++;
                break;
            case 17:
                s75 s75Var = (s75) obj;
                if (i == 0) {
                    int M = bm.M(16.0f) + s75Var.q0().getBottom();
                    float f = s75Var.w;
                    bi9 bi9Var = s75Var.c;
                    if (f <= 0.5f) {
                        if ((bi9Var.getLayoutManager() != null ? s75Var.c.getLayoutManager().m(0) : null) != null) {
                            if (s75Var.r0() + r7.getTop() < 0.0f) {
                                s75Var.c.C0(0, Math.round(s75Var.r0() + r7.getTop()), null);
                                break;
                            }
                        }
                    } else {
                        bi9Var.C0(0, s75Var.r - M, null);
                        break;
                    }
                }
                break;
            case 18:
                bj5 bj5Var = (bj5) obj;
                if (i == 0) {
                    float f2 = bj5Var.B0;
                    if (f2 >= 0.5f && f2 < 1.0f) {
                        aVar = ((e) bj5Var).actionBar;
                        int bottom = aVar.getBottom();
                        ni9 layoutManager = bj5Var.N.getLayoutManager();
                        if (layoutManager != null && (m = layoutManager.m(0)) != null) {
                            bj5Var.N.C0(0, m.getBottom() - bottom, null);
                            break;
                        }
                    } else if (f2 < 0.5f) {
                        View m2 = bj5Var.N.getLayoutManager() != null ? bj5Var.N.getLayoutManager().m(0) : null;
                        if (m2 != null && m2.getTop() < 0) {
                            bj5Var.N.C0(0, m2.getTop(), null);
                            break;
                        }
                    }
                }
                break;
            case 19:
                pj5 pj5Var = (pj5) obj;
                if (i == 1) {
                    pj5Var.f.r.m();
                    bm.x1(pj5Var.f.r);
                    break;
                }
                break;
            case 20:
                if (i == 1) {
                    bm.x1(((uj5) obj).c);
                    break;
                }
                break;
            case 21:
                if (i == 1) {
                    bm.x1(((kk5) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 23:
                gz5 gz5Var = (gz5) obj;
                if (i == 1) {
                    dxaVar = ((e) gz5Var).simpleActionBar;
                    if (dxaVar.N) {
                        dxaVar2 = ((e) gz5Var).simpleActionBar;
                        bm.x1(dxaVar2.getSearchField());
                        break;
                    }
                }
                break;
            case 24:
                if (i == 1) {
                    bm.x1(((LanguageSelectActivity) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 26:
                k97 k97Var = (k97) obj;
                k97Var.f3 = i != 0;
                k97Var.g3 = i == 1;
                break;
        }
    }

    @Override // si9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        uz3 uz3Var;
        int i3;
        uz3 uz3Var2;
        fj4 fj4Var;
        nw3 nw3Var;
        a aVar;
        wt3 wt3Var;
        String str;
        TLRPC.User user;
        String str2;
        byte b = this.a;
        int i4 = -1;
        boolean z = false;
        int i5 = 0;
        z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                gr2 gr2Var = (gr2) obj;
                if (gr2Var.w1.J1) {
                    bm.x1(gr2Var.u1.r);
                    break;
                }
                break;
            case 1:
                gr2 gr2Var2 = ((er2) obj).f;
                int i6 = gr2.L1;
                gr2Var2.b.invalidate();
                break;
            case 2:
                ar2 ar2Var = (ar2) obj;
                ar2Var.n.C1.b(ar2Var.d);
                break;
            case 4:
                ((f13) obj).V0();
                break;
            case 5:
                wh3 wh3Var = (wh3) obj;
                mz0 mz0Var = wh3Var.p1;
                if (mz0Var != null) {
                    vs7 vs7Var = mz0Var.W;
                    if (vs7Var != null && vs7Var.getTop() == mz0Var.b0) {
                        z = true;
                    }
                    wh3Var.r1 = !z;
                    mz0Var.invalidate();
                    break;
                }
                break;
            case 6:
                cl3 cl3Var = (cl3) obj;
                cl3Var.invalidate();
                cl3Var.c();
                in5 in5Var = cl3Var.K;
                if (in5Var != null) {
                    in5Var.f(true);
                    break;
                }
                break;
            case 7:
                jz3 jz3Var = (jz3) obj;
                hz3 hz3Var = jz3Var.c;
                b04 b04Var = jz3Var.r;
                int i7 = b04.y1;
                b04Var.b.invalidate();
                if (b04Var.d && jz3Var.b.J1 && (uz3Var = jz3Var.d) != null && uz3Var.e != null) {
                    b04Var.C0();
                }
                if (jz3Var.e.L0() + 7 >= hz3Var.b() - 1) {
                    hz3Var.F();
                    break;
                }
                break;
            case 8:
                qz3 qz3Var = (qz3) obj;
                pz3 pz3Var = qz3Var.c;
                fz3 fz3Var = qz3Var.b;
                b04 b04Var2 = qz3Var.s;
                int i8 = b04.y1;
                b04Var2.b.invalidate();
                if (qz3Var.n < 0.0f) {
                    i3 = qz3Var.d.H0();
                } else {
                    while (true) {
                        if (i5 < fz3Var.getChildCount()) {
                            View childAt = fz3Var.getChildAt(i5);
                            if (childAt.getY() + childAt.getHeight() > qz3Var.n + fz3Var.getPaddingTop()) {
                                fz3Var.getClass();
                                i3 = RecyclerView.U(childAt);
                            } else {
                                i5++;
                            }
                        } else {
                            i3 = -1;
                        }
                    }
                    if (i3 == -1) {
                    }
                }
                int size = pz3Var.E.size() - 1;
                while (true) {
                    if (size >= 0) {
                        int keyAt = pz3Var.E.keyAt(size);
                        int valueAt = pz3Var.E.valueAt(size);
                        if (i3 >= keyAt) {
                            i4 = valueAt;
                        } else {
                            size--;
                        }
                    }
                }
                if (i4 >= 0) {
                    qz3Var.e.j(i4, true);
                }
                if (b04Var2.d && fz3Var.J1 && (uz3Var2 = qz3Var.f) != null && uz3Var2.e != null) {
                    b04Var2.C0();
                    break;
                }
                break;
            case 9:
                l14 l14Var = (l14) obj;
                d14 d14Var = l14Var.l1;
                if (d14Var != null && l14Var.m1.J1 && d14Var.s) {
                    d14Var.s = false;
                    d14Var.invalidate();
                    break;
                }
                break;
            case 10:
                n14 n14Var = (n14) obj;
                if (i2 != 0) {
                    n14Var.b0 = System.currentTimeMillis() - n14.g0;
                    n14Var.invalidate();
                    break;
                }
                break;
            case 11:
                kj4 kj4Var = (kj4) obj;
                if (kj4Var.a.J1 && (fj4Var = kj4Var.L) != null && (nw3Var = fj4Var.b) != null) {
                    if (nw3Var.e) {
                        nw3Var.m(true);
                        break;
                    } else {
                        nw3Var.l();
                        break;
                    }
                }
                break;
            case 12:
                ck4 ck4Var = (ck4) obj;
                ck4Var.G.invalidate();
                ck4Var.invalidate();
                break;
            case 13:
                ((yk4) obj).B0();
                break;
            case 14:
                ((i15) obj).H0();
                break;
            case 15:
                e35 e35Var = (e35) obj;
                e35Var.g1();
                if (e35Var.j1.J1 && !e35Var.i2) {
                    bm.x1(e35Var.b);
                    break;
                }
                break;
            case 16:
                ((x45) obj).h(i, i2);
                break;
            case 17:
                ((s75) obj).s.invalidate();
                break;
            case 18:
                bj5 bj5Var = (bj5) obj;
                yi1 yi1Var = bj5Var.A0;
                if (yi1Var == null) {
                    yi1Var = (yi1) bj5Var.D0(bj5Var.a0);
                    bj5Var.A0 = yi1Var;
                }
                int measuredHeight = yi1Var.getMeasuredHeight();
                aVar = ((e) bj5Var).actionBar;
                int measuredHeight2 = measuredHeight - aVar.getMeasuredHeight();
                float top = bj5Var.A0.getTop() * (-1);
                float f = measuredHeight2;
                float max = Math.max(Math.min(1.0f, top / f), 0.0f);
                bj5Var.B0 = max;
                float min = Math.min(max * 2.0f, 1.0f);
                float min2 = Math.min(Math.max(bj5Var.B0 - 0.45f, 0.0f) * 2.0f, 1.0f);
                bj5Var.A0.b.setAlpha(bm.V1(1.0f, 0.0f, min));
                bj5Var.A0.f.setAlpha(bm.V1(1.0f, 0.0f, min));
                bj5Var.A0.c.setAlpha(bm.V1(0.0f, 1.0f, min2));
                float f2 = bj5Var.B0;
                yi1 yi1Var2 = bj5Var.A0;
                if (f2 >= 1.0f) {
                    yi1Var2.setTranslationY(top - f);
                    break;
                } else {
                    yi1Var2.setTranslationY(0.0f);
                    break;
                }
            case 19:
                pj5 pj5Var = (pj5) obj;
                int K0 = pj5Var.r.K0();
                View childAt2 = pj5Var.n.getChildAt(0);
                ((mn0) pj5Var.e.c).a(K0 != 0 || (childAt2 != null ? childAt2.getTop() : 0) < pj5Var.n.getPaddingTop(), true);
                if (Build.VERSION.SDK_INT >= 31 && (wt3Var = pj5Var.q0) != null) {
                    wt3Var.f(i, i2);
                    pj5Var.g0();
                    break;
                }
                break;
            case 22:
                ln5 ln5Var = (ln5) obj;
                if (ln5Var.a.J1) {
                    bm.x1(ln5Var.fragmentView);
                    break;
                }
                break;
            case 25:
                cc6 cc6Var = (cc6) recyclerView.getLayoutManager();
                p87 p87Var = (p87) obj;
                g87 g87Var = p87Var.C;
                if (p87Var.x && !p87Var.w && cc6Var != null) {
                    if (p87Var.f.b() - cc6Var.M0() < 10) {
                        bm.r(g87Var);
                        bm.g3(g87Var);
                        break;
                    }
                }
                break;
            case 26:
                k97 k97Var = (k97) obj;
                ni9 layoutManager = k97Var.getLayoutManager();
                l97 l97Var = k97Var.j3;
                e97 e97Var = l97Var.d;
                int M0 = layoutManager == e97Var ? e97Var.M0() : l97Var.c.M0();
                if ((M0 != -1 ? M0 : 0) > 0) {
                    b97 b97Var = l97Var.f;
                    if (M0 > b97Var.N0 - 5 && b97Var.v0 == 0 && (str = b97Var.t0) != null && str.length() != 0 && (user = b97Var.x0) != null && (str2 = b97Var.s0) != null) {
                        b97Var.T(true, user, str2, b97Var.t0);
                    }
                }
                boolean z2 = !k97Var.canScrollVertically(-1);
                k97Var.canScrollVertically(1);
                l97Var.n(z2);
                l97Var.b();
                break;
            case 27:
                bd7 bd7Var = (bd7) obj;
                ha1 ha1Var = bd7Var.b;
                cv cvVar = bd7Var.f;
                for (int i9 = 0; i9 < cvVar.getChildCount(); i9++) {
                    View childAt3 = cvVar.getChildAt(i9);
                    if (childAt3 instanceof yd2) {
                        ((yd2) childAt3).N3(ha1Var.getMeasuredWidth(), ha1Var.getBackgroundSizeY());
                    }
                }
                vc7 vc7Var = bd7Var.e;
                if (vc7Var != null) {
                    vc7Var.v();
                    break;
                }
                break;
            case 28:
                ((fe7) obj).K.invalidate();
                break;
            case 29:
                pe7 pe7Var = (pe7) obj;
                int K02 = pe7Var.h.K0();
                int abs = K02 != -1 ? Math.abs(pe7Var.h.M0() - K02) + 1 : 0;
                int b2 = recyclerView.getAdapter().b();
                if (abs > 0 && !pe7Var.W && !pe7Var.F && !pe7Var.y.isEmpty() && K02 + abs >= b2 - 5 && pe7Var.E) {
                    pe7Var.h0();
                    break;
                }
                break;
        }
    }

    private final void c(RecyclerView recyclerView, int i) {
    }
}
