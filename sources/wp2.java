// default package

import android.os.Build;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LanguageSelectActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class wp2 extends na9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wp2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // na9
    public final void a(RecyclerView recyclerView, int i) {
        a aVar;
        View m;
        eoa eoaVar;
        eoa eoaVar2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                bq2 bq2Var = (bq2) obj;
                if (i == 0) {
                    bq2Var.e = !bq2Var.d.canScrollVertically(-1);
                    bq2Var.d.canScrollVertically(1);
                    break;
                }
                break;
            case 3:
                if (i == 1) {
                    hm.t1(((qz2) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 8:
                ux3 ux3Var = (ux3) obj;
                if (i == 0 && ux3Var.n >= 0.0f && !ux3Var.b.canScrollVertically(-1)) {
                    ux3Var.n = -1.0f;
                    break;
                }
                break;
            case 10:
                sz3 sz3Var = (sz3) obj;
                sz3Var.d0 = i == 1;
                if (i != 0) {
                    sz3Var.b0 = System.currentTimeMillis() - sz3.g0;
                }
                sz3Var.invalidate();
                break;
            case 14:
                if (i == 0) {
                    uy4 uy4Var = (uy4) obj;
                    if (uy4Var.m2) {
                        uy4Var.m2 = false;
                        break;
                    }
                }
                break;
            case 15:
                ((o05) obj).g++;
                break;
            case 16:
                e35 e35Var = (e35) obj;
                if (i == 0) {
                    int L = hm.L(16.0f) + e35Var.p0().getBottom();
                    float f = e35Var.w;
                    u99 u99Var = e35Var.c;
                    if (f <= 0.5f) {
                        if ((u99Var.getLayoutManager() != null ? e35Var.c.getLayoutManager().m(0) : null) != null) {
                            if (e35Var.q0() + r7.getTop() < 0.0f) {
                                e35Var.c.y0(0, Math.round(e35Var.q0() + r7.getTop()), null);
                                break;
                            }
                        }
                    } else {
                        u99Var.y0(0, e35Var.r - L, null);
                        break;
                    }
                }
                break;
            case 17:
                xd5 xd5Var = (xd5) obj;
                if (i == 0) {
                    float f2 = xd5Var.B0;
                    if (f2 >= 0.5f && f2 < 1.0f) {
                        aVar = ((e) xd5Var).actionBar;
                        int bottom = aVar.getBottom();
                        ia9 layoutManager = xd5Var.N.getLayoutManager();
                        if (layoutManager != null && (m = layoutManager.m(0)) != null) {
                            xd5Var.N.y0(0, m.getBottom() - bottom, null);
                            break;
                        }
                    } else if (f2 < 0.5f) {
                        View m2 = xd5Var.N.getLayoutManager() != null ? xd5Var.N.getLayoutManager().m(0) : null;
                        if (m2 != null && m2.getTop() < 0) {
                            xd5Var.N.y0(0, m2.getTop(), null);
                            break;
                        }
                    }
                }
                break;
            case 18:
                le5 le5Var = (le5) obj;
                if (i == 1) {
                    le5Var.f.r.m();
                    hm.t1(le5Var.f.r);
                    break;
                }
                break;
            case 19:
                if (i == 1) {
                    hm.t1(((re5) obj).c);
                    break;
                }
                break;
            case 20:
                if (i == 1) {
                    hm.t1(((gf5) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 22:
                cu5 cu5Var = (cu5) obj;
                if (i == 1) {
                    eoaVar = ((e) cu5Var).simpleActionBar;
                    if (eoaVar.L) {
                        eoaVar2 = ((e) cu5Var).simpleActionBar;
                        hm.t1(eoaVar2.getSearchField());
                        break;
                    }
                }
                break;
            case 23:
                if (i == 1) {
                    hm.t1(((LanguageSelectActivity) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 25:
                y37 y37Var = (y37) obj;
                y37Var.f3 = i != 0;
                y37Var.g3 = i == 1;
                break;
            case 29:
                if (i == 1) {
                    hm.t1(((uk7) obj).T1.getEditText());
                    break;
                }
                break;
        }
    }

    @Override // na9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        yx3 yx3Var;
        int i3;
        yx3 yx3Var2;
        mg4 mg4Var;
        uu3 uu3Var;
        a aVar;
        as3 as3Var;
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
                dq2 dq2Var = (dq2) obj;
                if (dq2Var.A1.J1) {
                    hm.t1(dq2Var.y1.r);
                    break;
                }
                break;
            case 1:
                dq2 dq2Var2 = ((bq2) obj).f;
                int i6 = dq2.P1;
                dq2Var2.b.invalidate();
                break;
            case 2:
                xp2 xp2Var = (xp2) obj;
                xp2Var.n.G1.b(xp2Var.d);
                break;
            case 4:
                ((xz2) obj).a1();
                break;
            case 5:
                mg3 mg3Var = (mg3) obj;
                hz0 hz0Var = mg3Var.t1;
                if (hz0Var != null) {
                    in7 in7Var = hz0Var.o0;
                    if (in7Var != null && in7Var.getTop() == hz0Var.q0) {
                        z = true;
                    }
                    mg3Var.v1 = !z;
                    hz0Var.invalidate();
                    break;
                }
                break;
            case 6:
                pj3 pj3Var = (pj3) obj;
                pj3Var.invalidate();
                pj3Var.c();
                ei5 ei5Var = pj3Var.K;
                if (ei5Var != null) {
                    ei5Var.f(true);
                    break;
                }
                break;
            case 7:
                ox3 ox3Var = (ox3) obj;
                mx3 mx3Var = ox3Var.c;
                fy3 fy3Var = ox3Var.r;
                int i7 = fy3.C1;
                fy3Var.b.invalidate();
                if (fy3Var.d && ox3Var.b.J1 && (yx3Var = ox3Var.d) != null && yx3Var.e != null) {
                    fy3Var.H0();
                }
                if (ox3Var.e.L0() + 7 >= mx3Var.b() - 1) {
                    mx3Var.F();
                    break;
                }
                break;
            case 8:
                ux3 ux3Var = (ux3) obj;
                tx3 tx3Var = ux3Var.c;
                jx3 jx3Var = ux3Var.b;
                fy3 fy3Var2 = ux3Var.s;
                int i8 = fy3.C1;
                fy3Var2.b.invalidate();
                if (ux3Var.n < 0.0f) {
                    i3 = ux3Var.d.H0();
                } else {
                    while (true) {
                        if (i5 < jx3Var.getChildCount()) {
                            View childAt = jx3Var.getChildAt(i5);
                            if (childAt.getY() + childAt.getHeight() > ux3Var.n + jx3Var.getPaddingTop()) {
                                jx3Var.getClass();
                                i3 = RecyclerView.S(childAt);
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
                int size = tx3Var.E.size() - 1;
                while (true) {
                    if (size >= 0) {
                        int keyAt = tx3Var.E.keyAt(size);
                        int valueAt = tx3Var.E.valueAt(size);
                        if (i3 >= keyAt) {
                            i4 = valueAt;
                        } else {
                            size--;
                        }
                    }
                }
                if (i4 >= 0) {
                    ux3Var.e.j(i4, true);
                }
                if (fy3Var2.d && jx3Var.J1 && (yx3Var2 = ux3Var.f) != null && yx3Var2.e != null) {
                    fy3Var2.H0();
                    break;
                }
                break;
            case 9:
                qz3 qz3Var = (qz3) obj;
                iz3 iz3Var = qz3Var.p1;
                if (iz3Var != null && qz3Var.q1.J1 && iz3Var.x) {
                    iz3Var.x = false;
                    iz3Var.invalidate();
                    break;
                }
                break;
            case 10:
                sz3 sz3Var = (sz3) obj;
                if (i2 != 0) {
                    sz3Var.b0 = System.currentTimeMillis() - sz3.g0;
                    sz3Var.invalidate();
                    break;
                }
                break;
            case 11:
                rg4 rg4Var = (rg4) obj;
                if (rg4Var.a.J1 && (mg4Var = rg4Var.L) != null && (uu3Var = mg4Var.b) != null) {
                    if (uu3Var.e) {
                        uu3Var.k(true);
                        break;
                    } else {
                        uu3Var.d();
                        break;
                    }
                }
                break;
            case 12:
                kh4 kh4Var = (kh4) obj;
                kh4Var.G.invalidate();
                kh4Var.invalidate();
                break;
            case 13:
                ((gi4) obj).G0();
                break;
            case 14:
                uy4 uy4Var = (uy4) obj;
                uy4Var.k1();
                if (uy4Var.n1.J1 && !uy4Var.m2) {
                    hm.t1(uy4Var.b);
                    break;
                }
                break;
            case 15:
                ((o05) obj).h(i, i2);
                break;
            case 16:
                ((e35) obj).s.invalidate();
                break;
            case 17:
                xd5 xd5Var = (xd5) obj;
                pi1 pi1Var = xd5Var.A0;
                if (pi1Var == null) {
                    pi1Var = (pi1) xd5Var.C0(xd5Var.a0);
                    xd5Var.A0 = pi1Var;
                }
                int measuredHeight = pi1Var.getMeasuredHeight();
                aVar = ((e) xd5Var).actionBar;
                int measuredHeight2 = measuredHeight - aVar.getMeasuredHeight();
                float top = xd5Var.A0.getTop() * (-1);
                float f = measuredHeight2;
                float max = Math.max(Math.min(1.0f, top / f), 0.0f);
                xd5Var.B0 = max;
                float min = Math.min(max * 2.0f, 1.0f);
                float min2 = Math.min(Math.max(xd5Var.B0 - 0.45f, 0.0f) * 2.0f, 1.0f);
                xd5Var.A0.b.setAlpha(hm.R1(1.0f, 0.0f, min));
                xd5Var.A0.f.setAlpha(hm.R1(1.0f, 0.0f, min));
                xd5Var.A0.c.setAlpha(hm.R1(0.0f, 1.0f, min2));
                float f2 = xd5Var.B0;
                pi1 pi1Var2 = xd5Var.A0;
                if (f2 >= 1.0f) {
                    pi1Var2.setTranslationY(top - f);
                    break;
                } else {
                    pi1Var2.setTranslationY(0.0f);
                    break;
                }
            case 18:
                le5 le5Var = (le5) obj;
                int K0 = le5Var.r.K0();
                View childAt2 = le5Var.n.getChildAt(0);
                ((fn0) le5Var.e.c).a(K0 != 0 || (childAt2 != null ? childAt2.getTop() : 0) < le5Var.n.getPaddingTop(), true);
                if (Build.VERSION.SDK_INT >= 31 && (as3Var = le5Var.q0) != null) {
                    as3Var.f(i, i2);
                    le5Var.g0();
                    break;
                }
                break;
            case 21:
                ii5 ii5Var = (ii5) obj;
                if (ii5Var.a.J1) {
                    hm.t1(ii5Var.fragmentView);
                    break;
                }
                break;
            case 24:
                v66 v66Var = (v66) recyclerView.getLayoutManager();
                c37 c37Var = (c37) obj;
                t27 t27Var = c37Var.C;
                if (c37Var.x && !c37Var.w && v66Var != null) {
                    if (c37Var.f.b() - v66Var.M0() < 10) {
                        hm.r(t27Var);
                        hm.c3(t27Var);
                        break;
                    }
                }
                break;
            case 25:
                y37 y37Var = (y37) obj;
                ia9 layoutManager = y37Var.getLayoutManager();
                z37 z37Var = y37Var.j3;
                s37 s37Var = z37Var.d;
                int M0 = layoutManager == s37Var ? s37Var.M0() : z37Var.c.M0();
                if ((M0 != -1 ? M0 : 0) > 0) {
                    p37 p37Var = z37Var.f;
                    if (M0 > p37Var.N0 - 5 && p37Var.v0 == 0 && (str = p37Var.t0) != null && str.length() != 0 && (user = p37Var.x0) != null && (str2 = p37Var.s0) != null) {
                        p37Var.T(true, user, str2, p37Var.t0);
                    }
                }
                boolean z2 = !y37Var.canScrollVertically(-1);
                y37Var.canScrollVertically(1);
                z37Var.n(z2);
                z37Var.b();
                break;
            case 26:
                n77 n77Var = (n77) obj;
                y91 y91Var = n77Var.b;
                fv fvVar = n77Var.f;
                for (int i9 = 0; i9 < fvVar.getChildCount(); i9++) {
                    View childAt3 = fvVar.getChildAt(i9);
                    if (childAt3 instanceof bd2) {
                        ((bd2) childAt3).B3(y91Var.getMeasuredWidth(), y91Var.getBackgroundSizeY());
                    }
                }
                h77 h77Var = n77Var.e;
                if (h77Var != null) {
                    h77Var.v();
                    break;
                }
                break;
            case 27:
                ((r87) obj).K.invalidate();
                break;
            case 28:
                a97 a97Var = (a97) obj;
                int K02 = a97Var.h.K0();
                int abs = K02 != -1 ? Math.abs(a97Var.h.M0() - K02) + 1 : 0;
                int b2 = recyclerView.getAdapter().b();
                if (abs > 0 && !a97Var.W && !a97Var.F && !a97Var.y.isEmpty() && K02 + abs >= b2 - 5 && a97Var.E) {
                    a97Var.h0();
                    break;
                }
                break;
        }
    }

    private final void c(RecyclerView recyclerView, int i) {
    }
}
