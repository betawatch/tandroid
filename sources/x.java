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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class x extends go9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public x(ti1 ti1Var) {
        this.a = (byte) 14;
        this.b = ti1Var;
        Typeface typeface = an.a;
    }

    @Override // go9
    public final void a(RecyclerView recyclerView, int i) {
        zm9 zm9Var;
        zm9 zm9Var2;
        zm9 zm9Var3;
        int top;
        zm9 zm9Var4;
        zm9 zm9Var5;
        int top2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                if (i == 1) {
                    an.x1(((bd) obj).a);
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
                y40 y40Var = (y40) obj;
                g40 g40Var = y40Var.q1;
                if (i != 0) {
                    if (i == 1) {
                        an.x1(y40Var.getCurrentFocus());
                        break;
                    }
                } else {
                    int M = an.M(13.0f);
                    int i2 = y40Var.s2;
                    int i3 = y40Var.u0;
                    if (((i2 - i3) - M) + i3 < a.getCurrentActionBarHeight() && g40Var.canScrollVertically(1) && (zm9Var = (zm9) g40Var.N(y40Var.n2 ? 1 : 0)) != null) {
                        View view = zm9Var.a;
                        if (view.getTop() > an.M(7.0f)) {
                            g40Var.C0(0, view.getTop() - an.M(7.0f), null);
                            break;
                        }
                    }
                }
                break;
            case 14:
                ti1 ti1Var = (ti1) obj;
                if (i != 1) {
                    if (i == 0) {
                        ti1Var.W = false;
                        ti1Var.Z = false;
                        ti1Var.Y0(true);
                        break;
                    }
                } else {
                    ti1Var.W = true;
                    ti1Var.Z = true;
                    break;
                }
                break;
            case 16:
                if (i == 1) {
                    an.x1(((qx1) obj).q1);
                    break;
                }
                break;
            case 19:
                q52 q52Var = (q52) obj;
                cw cwVar = q52Var.M;
                s42 s42Var = q52Var.d;
                if (i == 0) {
                    int q0 = s42Var.q0();
                    int i4 = s42Var.s;
                    if (((s42Var.i3.b[0] - i4) - q0) + i4 < s42Var.N0() && (zm9Var2 = (zm9) cwVar.N(0)) != null) {
                        View view2 = zm9Var2.a;
                        if (view2.getTop() > an.M(7.0f)) {
                            cwVar.C0(0, view2.getTop() - an.M(7.0f), null);
                            break;
                        }
                    }
                }
                break;
            case 21:
                y62 y62Var = (y62) obj;
                m62 m62Var = y62Var.N;
                s42 s42Var2 = y62Var.d;
                if (i == 0) {
                    int q02 = s42Var2.q0();
                    int i5 = s42Var2.s;
                    if (((s42Var2.i3.b[0] - i5) - q02) + i5 < s42Var2.N0() && (zm9Var3 = (zm9) m62Var.N(0)) != null && (top = (zm9Var3.a.getTop() - s42Var2.W.c) - s42Var2.N0()) > 0) {
                        m62Var.C0(0, top, null);
                    }
                }
                if (i == 1 && y62Var.q0 && m62Var.getAdapter() == y62Var.S) {
                    s42Var2.j(s42Var2.getCurrentFocus());
                }
                y62Var.m0 = i != 0;
                break;
            case 22:
                z62 z62Var = (z62) obj;
                pn9 pn9Var = z62Var.N;
                s42 s42Var3 = z62Var.d;
                if (i == 0) {
                    int q03 = s42Var3.q0();
                    int i6 = s42Var3.s;
                    if (((s42Var3.i3.b[0] - i6) - q03) + i6 < s42Var3.N0() && (zm9Var4 = (zm9) pn9Var.N(0)) != null) {
                        View view3 = zm9Var4.a;
                        if (view3.getTop() > an.M(7.0f)) {
                            pn9Var.C0(0, view3.getTop() - an.M(7.0f), null);
                            break;
                        }
                    }
                }
                break;
            case 23:
                na2 na2Var = (na2) obj;
                vqd vqdVar = na2Var.O;
                s42 s42Var4 = na2Var.d;
                if (i == 0) {
                    int q04 = s42Var4.q0();
                    int i7 = s42Var4.s;
                    if (((s42Var4.i3.b[0] - i7) - q04) + i7 < s42Var4.N0() && (zm9Var5 = (zm9) vqdVar.N(1)) != null && (top2 = (zm9Var5.a.getTop() - s42Var4.W.c) - an.M(65.0f)) > 0) {
                        vqdVar.C0(0, top2, null);
                    }
                    int i8 = na2Var.l1;
                    if (i8 >= 0) {
                        na2Var.z0(i8);
                        na2Var.l1 = -1;
                        break;
                    }
                }
                break;
            case 26:
                if (i == 1) {
                    an.x1(((th2) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 29:
                if (i == 1) {
                    an.x1(((gk2) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:130:0x022f, code lost:
    
        if (r0.M() != false) goto L111;
     */
    @Override // go9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(RecyclerView recyclerView, int i, int i2) {
        o3b o3bVar;
        int i3;
        int i4;
        dq4 dq4Var;
        ms5 ms5Var;
        byte b = this.a;
        int i5 = 0;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((a1) obj).f1(true);
                break;
            case 1:
                ((zi2) obj).run();
                break;
            case 2:
                ((bd) obj).a();
                break;
            case 3:
                gu guVar = (gu) obj;
                if (!guVar.M && !guVar.r && guVar.d.M0() > guVar.I - 2) {
                    guVar.j0();
                    break;
                }
                break;
            case 4:
                o oVar = (o) obj;
                if (oVar.m0.x.M1) {
                    an.x1(oVar.l0.f0);
                    break;
                }
                break;
            case 5:
                o oVar2 = ((m) obj).P;
                if (recyclerView.getChildCount() != 0) {
                    recyclerView.invalidate();
                    oVar2.T0.F();
                    qy qyVar = oVar2.O;
                    if (qyVar != null) {
                        qyVar.c.invalidate();
                    } else {
                        ArticleViewer$WindowView articleViewer$WindowView = oVar2.j0;
                        if (articleViewer$WindowView != null) {
                            articleViewer$WindowView.invalidate();
                        }
                    }
                    oVar2.d0();
                    qy qyVar2 = oVar2.O;
                    if (qyVar2 == null || qyVar2.J) {
                        oVar2.V(oVar2.N0 - i2);
                        break;
                    }
                }
                break;
            case 6:
                y40 y40Var = (y40) obj;
                vh6 vh6Var = y40Var.r1;
                y40Var.Q0();
                y40Var.P0();
                if (!y40Var.o1) {
                    int K0 = vh6Var.K0();
                    if (y40Var.n2) {
                        K0 = Math.max(0, K0 - 1);
                    }
                    int abs = K0 != -1 ? Math.abs(vh6Var.M0() - K0) + 1 : 0;
                    int b2 = recyclerView.getAdapter().b();
                    MediaController.x();
                    if (!pwa.K0) {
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
                zo0 zo0Var = (zo0) obj;
                if (!zo0Var.a.canScrollVertically(1)) {
                    if (TextUtils.isEmpty(zo0Var.w)) {
                        zo0Var.e.d();
                    } else {
                        gb gbVar = zo0Var.f;
                        if (gbVar != null) {
                            gbVar.d();
                        }
                    }
                }
                if (zo0Var.a.M1) {
                    an.x1(zo0Var.fragmentView);
                    break;
                }
                break;
            case 8:
                m02 m02Var = (m02) obj;
                View m = m02Var.c.getLayoutManager().m(0);
                float y = m != null ? m.getY() : 0.0f;
                m02Var.h = y >= 0.0f ? y : 0.0f;
                m02Var.b();
                break;
            case 9:
                qv0 qv0Var = (qv0) obj;
                lu0 lu0Var = qv0Var.n;
                if (!recyclerView.canScrollVertically(1)) {
                    qv0Var.removeCallbacks(lu0Var);
                    qv0Var.post(lu0Var);
                    break;
                }
                break;
            case 10:
                ((c5b) obj).invalidate();
                break;
            case 11:
                ((z61) obj).u0();
                break;
            case 12:
                w91 w91Var = (w91) obj;
                if (!w91Var.b.canScrollVertically(-1)) {
                    o3bVar = ((e) w91Var).simpleActionBar;
                    break;
                }
                z = true;
                bp0 bp0Var = w91Var.W;
                if (bp0Var != null) {
                    bp0Var.a(z, true);
                    break;
                }
                break;
            case 13:
                ((hb1) obj).C0();
                break;
            case 14:
                ti1 ti1Var = (ti1) obj;
                ti1Var.w.invalidate();
                if (i2 != 0 && ti1Var.W && !ti1Var.U && ti1Var.Q.getTag() == null) {
                    AnimatorSet animatorSet = ti1Var.V;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                    }
                    ti1Var.Q.setTag(1);
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    ti1Var.V = animatorSet2;
                    animatorSet2.setDuration(150L);
                    ti1Var.V.playTogether(ObjectAnimator.ofFloat(ti1Var.Q, "alpha", 1.0f));
                    ti1Var.V.addListener(new k01(this, (byte) 5));
                    ti1Var.V.start();
                }
                ti1Var.T0(true);
                ti1Var.p1();
                break;
            case 15:
                kj1 kj1Var = (kj1) obj;
                long j = kj1Var.V;
                while (true) {
                    if (i5 < kj1Var.c.getChildCount()) {
                        if (!(kj1Var.c.getChildAt(i5) instanceof ht4)) {
                            i5++;
                        }
                    } else if (recyclerView.canScrollVertically(1)) {
                    }
                }
                i3 = ((e) kj1Var).currentAccount;
                bw0.g(i3).d(j).a();
                i4 = ((e) kj1Var).currentAccount;
                bw0.g(i4).e(j).a();
                break;
            case 17:
                s42 s42Var = (s42) obj;
                g42 g42Var = s42Var.K1;
                if (i2 < 0 && recyclerView.getScrollState() == 2 && s42Var.V0 && s42Var.y0(recyclerView) && s42Var.H3 == null) {
                    int currentItemTop = g42Var.getCurrentItemTop();
                    int o0 = s42Var.o0(g42Var);
                    if (currentItemTop != Integer.MAX_VALUE && currentItemTop > o0) {
                        recyclerView.I0();
                        recyclerView.scrollBy(0, currentItemTop - o0);
                        break;
                    }
                }
                break;
            case 18:
                c52 c52Var = (c52) obj;
                c52Var.d.q1(c52Var, i2);
                break;
            case 19:
                q52 q52Var = (q52) obj;
                if (q52Var.M.getChildCount() > 0) {
                    q52Var.d.q1(q52Var, i2);
                    break;
                }
                break;
            case 20:
                f62 f62Var = (f62) obj;
                f62Var.d.q1(f62Var, i2);
                f62Var.h0();
                break;
            case 21:
                y62 y62Var = (y62) obj;
                u52 u52Var = y62Var.T;
                y62Var.d.q1(y62Var, i2);
                y62Var.n0();
                un9 adapter = y62Var.N.getAdapter();
                x62 x62Var = y62Var.S;
                if (adapter == x62Var) {
                    int K02 = u52Var.K0();
                    int M0 = u52Var.M0();
                    int abs2 = Math.abs(M0 - K02) + 1;
                    int b3 = recyclerView.getAdapter().b();
                    if (abs2 > 0 && M0 >= b3 - 10) {
                        x62 x62Var2 = x62Var.b0.S;
                        if (!x62Var2.W && !x62Var2.Z && (dq4Var = x62Var.H) != null) {
                            x62Var.Z(x62Var.y, x62Var.I, x62Var.J, dq4Var, x62Var.N, false);
                            break;
                        }
                    }
                }
                break;
            case 22:
                z62 z62Var = (z62) obj;
                z62Var.d.q1(z62Var, i2);
                z62Var.P.setTranslationY(Math.max(0, z62Var.getCurrentItemTop()));
                break;
            case 23:
                na2 na2Var = (na2) obj;
                u52 u52Var2 = na2Var.Q;
                na2Var.d.q1(na2Var, i2);
                ea2 ea2Var = na2Var.R;
                if (ea2Var != null && ea2Var.s) {
                    txb delegate = ea2Var.getDelegate();
                    if (delegate instanceof vx8) {
                        vqd vqdVar = na2Var.O;
                        View I = vqdVar.I((vx8) delegate);
                        qo9 W = I == null ? null : vqdVar.W(I);
                        if (W != null) {
                            View view = W.a;
                            int b4 = W.b();
                            if (ea2Var.getDirection() == 0) {
                                ea2Var.setTranslationY((view.getY() - an.M(166.0f)) + view.getMeasuredHeight());
                            } else {
                                ea2Var.setTranslationY(view.getY());
                            }
                            if (b4 < u52Var2.K0() || b4 > u52Var2.M0()) {
                                ea2Var.f();
                            }
                        } else {
                            ea2Var.f();
                        }
                    } else {
                        ea2Var.f();
                    }
                }
                if (i2 != 0 && (ms5Var = na2Var.S) != null) {
                    ms5Var.a();
                    break;
                }
                break;
            case 24:
                sa2 sa2Var = (sa2) obj;
                sa2Var.d.q1(sa2Var, i2);
                sa2Var.f0();
                break;
            case 25:
                ib2 ib2Var = (ib2) obj;
                ib2Var.d.q1(ib2Var, i2);
                break;
            case 27:
                ((zh2) obj).c(true);
                break;
            case 28:
                si2 si2Var = (si2) obj;
                if (si2Var.v1.L0() + 10 >= si2Var.p1.b()) {
                    si2Var.G0();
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
