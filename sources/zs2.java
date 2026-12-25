// default package

import android.os.Build;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LanguageSelectActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class zs2 extends lo9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zs2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // lo9
    public final void a(RecyclerView recyclerView, int i) {
        a aVar;
        View m;
        v3b v3bVar;
        v3b v3bVar2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                mt2 mt2Var = (mt2) obj;
                if (i == 0) {
                    mt2Var.e = !mt2Var.d.canScrollVertically(-1);
                    mt2Var.d.canScrollVertically(1);
                    break;
                }
                break;
            case 4:
                if (i == 1) {
                    cn.x1(((g33) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 9:
                q34 q34Var = (q34) obj;
                if (i == 0 && q34Var.n >= 0.0f && !q34Var.b.canScrollVertically(-1)) {
                    q34Var.n = -1.0f;
                    break;
                }
                break;
            case 11:
                o54 o54Var = (o54) obj;
                o54Var.g0 = i == 1;
                if (i != 0) {
                    o54Var.e0 = System.currentTimeMillis() - o54.j0;
                }
                o54Var.invalidate();
                break;
            case 16:
                if (i == 0) {
                    e85 e85Var = (e85) obj;
                    if (e85Var.l2) {
                        e85Var.l2 = false;
                        break;
                    }
                }
                break;
            case 17:
                ((ia5) obj).g++;
                break;
            case 18:
                ed5 ed5Var = (ed5) obj;
                if (i == 0) {
                    int M = cn.M(16.0f) + ed5Var.x0().getBottom();
                    float f = ed5Var.w;
                    un9 un9Var = ed5Var.c;
                    if (f <= 0.5f) {
                        if ((un9Var.getLayoutManager() != null ? ed5Var.c.getLayoutManager().m(0) : null) != null) {
                            if (ed5Var.y0() + r7.getTop() < 0.0f) {
                                ed5Var.c.C0(0, Math.round(ed5Var.y0() + r7.getTop()), null);
                                break;
                            }
                        }
                    } else {
                        un9Var.C0(0, ed5Var.r - M, null);
                        break;
                    }
                }
                break;
            case 19:
                mo5 mo5Var = (mo5) obj;
                if (i == 0) {
                    float f2 = mo5Var.E0;
                    if (f2 >= 0.5f && f2 < 1.0f) {
                        aVar = ((e) mo5Var).actionBar;
                        int bottom = aVar.getBottom();
                        go9 layoutManager = mo5Var.Q.getLayoutManager();
                        if (layoutManager != null && (m = layoutManager.m(0)) != null) {
                            mo5Var.Q.C0(0, m.getBottom() - bottom, null);
                            break;
                        }
                    } else if (f2 < 0.5f) {
                        View m2 = mo5Var.Q.getLayoutManager() != null ? mo5Var.Q.getLayoutManager().m(0) : null;
                        if (m2 != null && m2.getTop() < 0) {
                            mo5Var.Q.C0(0, m2.getTop(), null);
                            break;
                        }
                    }
                }
                break;
            case 20:
                ap5 ap5Var = (ap5) obj;
                if (i == 1) {
                    ap5Var.f.r.m();
                    cn.x1(ap5Var.f.r);
                    break;
                }
                break;
            case 21:
                if (i == 1) {
                    cn.x1(((fp5) obj).c);
                    break;
                }
                break;
            case 22:
                if (i == 1) {
                    cn.x1(((up5) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 24:
                d56 d56Var = (d56) obj;
                if (i == 1) {
                    v3bVar = ((e) d56Var).simpleActionBar;
                    if (v3bVar.Q) {
                        v3bVar2 = ((e) d56Var).simpleActionBar;
                        cn.x1(v3bVar2.getSearchField());
                        break;
                    }
                }
                break;
            case 25:
                if (i == 1) {
                    cn.x1(((LanguageSelectActivity) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 27:
                we7 we7Var = (we7) obj;
                we7Var.i3 = i != 0;
                we7Var.j3 = i == 1;
                break;
        }
    }

    @Override // lo9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        u34 u34Var;
        int i3;
        u34 u34Var2;
        zn4 zn4Var;
        f04 f04Var;
        a aVar;
        ox3 ox3Var;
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
                at2 at2Var = (at2) obj;
                at2Var.w.b(at2Var.d);
                break;
            case 1:
                ot2 ot2Var = (ot2) obj;
                if (ot2Var.z1.M1) {
                    cn.x1(ot2Var.x1.r);
                    break;
                }
                break;
            case 2:
                ot2 ot2Var2 = ((mt2) obj).f;
                int i6 = ot2.O1;
                ot2Var2.b.invalidate();
                break;
            case 3:
                it2 it2Var = (it2) obj;
                it2Var.n.F1.b(it2Var.d);
                break;
            case 5:
                ((n33) obj).V0();
                break;
            case 6:
                pl3 pl3Var = (pl3) obj;
                d11 d11Var = pl3Var.s1;
                if (d11Var != null) {
                    ty7 ty7Var = d11Var.c0;
                    if (ty7Var != null && ty7Var.getTop() == d11Var.e0) {
                        z = true;
                    }
                    pl3Var.u1 = !z;
                    d11Var.invalidate();
                    break;
                }
                break;
            case 7:
                to3 to3Var = (to3) obj;
                to3Var.invalidate();
                to3Var.c();
                ss5 ss5Var = to3Var.N;
                if (ss5Var != null) {
                    ss5Var.f(true);
                    break;
                }
                break;
            case 8:
                k34 k34Var = (k34) obj;
                i34 i34Var = k34Var.c;
                b44 b44Var = k34Var.r;
                int i7 = b44.B1;
                b44Var.b.invalidate();
                if (b44Var.d && k34Var.b.M1 && (u34Var = k34Var.d) != null && u34Var.e != null) {
                    b44Var.C0();
                }
                if (k34Var.e.L0() + 7 >= i34Var.b() - 1) {
                    i34Var.F();
                    break;
                }
                break;
            case 9:
                q34 q34Var = (q34) obj;
                p34 p34Var = q34Var.c;
                f34 f34Var = q34Var.b;
                b44 b44Var2 = q34Var.s;
                int i8 = b44.B1;
                b44Var2.b.invalidate();
                if (q34Var.n < 0.0f) {
                    i3 = q34Var.d.H0();
                } else {
                    while (true) {
                        if (i5 < f34Var.getChildCount()) {
                            View childAt = f34Var.getChildAt(i5);
                            if (childAt.getY() + childAt.getHeight() > q34Var.n + f34Var.getPaddingTop()) {
                                f34Var.getClass();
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
                int size = p34Var.H.size() - 1;
                while (true) {
                    if (size >= 0) {
                        int keyAt = p34Var.H.keyAt(size);
                        int valueAt = p34Var.H.valueAt(size);
                        if (i3 >= keyAt) {
                            i4 = valueAt;
                        } else {
                            size--;
                        }
                    }
                }
                if (i4 >= 0) {
                    q34Var.e.j(i4, true);
                }
                if (b44Var2.d && f34Var.M1 && (u34Var2 = q34Var.f) != null && u34Var2.e != null) {
                    b44Var2.C0();
                    break;
                }
                break;
            case 10:
                m54 m54Var = (m54) obj;
                e54 e54Var = m54Var.o1;
                if (e54Var != null && m54Var.p1.M1 && e54Var.s) {
                    e54Var.s = false;
                    e54Var.invalidate();
                    break;
                }
                break;
            case 11:
                o54 o54Var = (o54) obj;
                if (i2 != 0) {
                    o54Var.e0 = System.currentTimeMillis() - o54.j0;
                    o54Var.invalidate();
                    break;
                }
                break;
            case 12:
                eo4 eo4Var = (eo4) obj;
                if (eo4Var.a.M1 && (zn4Var = eo4Var.O) != null && (f04Var = zn4Var.b) != null) {
                    if (f04Var.e) {
                        f04Var.m(true);
                        break;
                    } else {
                        f04Var.l();
                        break;
                    }
                }
                break;
            case 13:
                ap4 ap4Var = (ap4) obj;
                ap4Var.J.invalidate();
                ap4Var.invalidate();
                break;
            case 14:
                ((xp4) obj).B0();
                break;
            case 15:
                ((g65) obj).I0();
                break;
            case 16:
                e85 e85Var = (e85) obj;
                e85Var.g1();
                if (e85Var.m1.M1 && !e85Var.l2) {
                    cn.x1(e85Var.b);
                    break;
                }
                break;
            case 17:
                ((ia5) obj).h(i, i2);
                break;
            case 18:
                ((ed5) obj).s.invalidate();
                break;
            case 19:
                mo5 mo5Var = (mo5) obj;
                rk1 rk1Var = mo5Var.D0;
                if (rk1Var == null) {
                    rk1Var = (rk1) mo5Var.K0(mo5Var.d0);
                    mo5Var.D0 = rk1Var;
                }
                int measuredHeight = rk1Var.getMeasuredHeight();
                aVar = ((e) mo5Var).actionBar;
                int measuredHeight2 = measuredHeight - aVar.getMeasuredHeight();
                float top = mo5Var.D0.getTop() * (-1);
                float f = measuredHeight2;
                float max = Math.max(Math.min(1.0f, top / f), 0.0f);
                mo5Var.E0 = max;
                float min = Math.min(max * 2.0f, 1.0f);
                float min2 = Math.min(Math.max(mo5Var.E0 - 0.45f, 0.0f) * 2.0f, 1.0f);
                mo5Var.D0.b.setAlpha(cn.V1(1.0f, 0.0f, min));
                mo5Var.D0.f.setAlpha(cn.V1(1.0f, 0.0f, min));
                mo5Var.D0.c.setAlpha(cn.V1(0.0f, 1.0f, min2));
                float f2 = mo5Var.E0;
                rk1 rk1Var2 = mo5Var.D0;
                if (f2 >= 1.0f) {
                    rk1Var2.setTranslationY(top - f);
                    break;
                } else {
                    rk1Var2.setTranslationY(0.0f);
                    break;
                }
            case 20:
                ap5 ap5Var = (ap5) obj;
                int K0 = ap5Var.r.K0();
                View childAt2 = ap5Var.n.getChildAt(0);
                ((ep0) ap5Var.e.c).a(K0 != 0 || (childAt2 != null ? childAt2.getTop() : 0) < ap5Var.n.getPaddingTop(), true);
                if (Build.VERSION.SDK_INT >= 31 && (ox3Var = ap5Var.t0) != null) {
                    ox3Var.f(i, i2);
                    ap5Var.n0();
                    break;
                }
                break;
            case 23:
                vs5 vs5Var = (vs5) obj;
                if (vs5Var.a.M1) {
                    cn.x1(vs5Var.fragmentView);
                    break;
                }
                break;
            case 26:
                bi6 bi6Var = (bi6) recyclerView.getLayoutManager();
                be7 be7Var = (be7) obj;
                rd7 rd7Var = be7Var.C;
                if (be7Var.x && !be7Var.w && bi6Var != null) {
                    if (be7Var.f.b() - bi6Var.M0() < 10) {
                        cn.r(rd7Var);
                        cn.g3(rd7Var);
                        break;
                    }
                }
                break;
            case 27:
                we7 we7Var = (we7) obj;
                go9 layoutManager = we7Var.getLayoutManager();
                xe7 xe7Var = we7Var.m3;
                qe7 qe7Var = xe7Var.d;
                int M0 = layoutManager == qe7Var ? qe7Var.M0() : xe7Var.c.M0();
                if ((M0 != -1 ? M0 : 0) > 0) {
                    ne7 ne7Var = xe7Var.f;
                    if (M0 > ne7Var.Q0 - 5 && ne7Var.y0 == 0 && (str = ne7Var.w0) != null && str.length() != 0 && (user = ne7Var.A0) != null && (str2 = ne7Var.v0) != null) {
                        ne7Var.T(true, user, str2, ne7Var.w0);
                    }
                }
                boolean z2 = !we7Var.canScrollVertically(-1);
                we7Var.canScrollVertically(1);
                xe7Var.n(z2);
                xe7Var.b();
                break;
            case 28:
                mi7 mi7Var = (mi7) obj;
                yb1 yb1Var = mi7Var.b;
                ew ewVar = mi7Var.f;
                for (int i9 = 0; i9 < ewVar.getChildCount(); i9++) {
                    View childAt3 = ewVar.getChildAt(i9);
                    if (childAt3 instanceof dg2) {
                        ((dg2) childAt3).O3(yb1Var.getMeasuredWidth(), yb1Var.getBackgroundSizeY());
                    }
                }
                gi7 gi7Var = mi7Var.e;
                if (gi7Var != null) {
                    gi7Var.v();
                    break;
                }
                break;
            case 29:
                ((qj7) obj).N.invalidate();
                break;
        }
    }
}
