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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class x extends ag9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public x(jh1 jh1Var) {
        this.a = (byte) 14;
        this.b = jh1Var;
        Typeface typeface = nm.a;
    }

    @Override // ag9
    public final void a(RecyclerView recyclerView, int i) {
        ue9 ue9Var;
        ue9 ue9Var2;
        ue9 ue9Var3;
        int top;
        ue9 ue9Var4;
        ue9 ue9Var5;
        int top2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                if (i == 1) {
                    nm.x1(((xc) obj).a);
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
                j40 j40Var = (j40) obj;
                r30 r30Var = j40Var.q1;
                if (i != 0) {
                    if (i == 1) {
                        nm.x1(j40Var.getCurrentFocus());
                        break;
                    }
                } else {
                    int M = nm.M(13.0f);
                    int i2 = j40Var.s2;
                    int i3 = j40Var.u0;
                    if (((i2 - i3) - M) + i3 < a.getCurrentActionBarHeight() && r30Var.canScrollVertically(1) && (ue9Var = (ue9) r30Var.N(j40Var.n2 ? 1 : 0)) != null) {
                        View view = ue9Var.a;
                        if (view.getTop() > nm.M(7.0f)) {
                            r30Var.C0(0, view.getTop() - nm.M(7.0f), null);
                            break;
                        }
                    }
                }
                break;
            case 14:
                jh1 jh1Var = (jh1) obj;
                if (i != 1) {
                    if (i == 0) {
                        jh1Var.W = false;
                        jh1Var.Z = false;
                        jh1Var.Y0(true);
                        break;
                    }
                } else {
                    jh1Var.W = true;
                    jh1Var.Z = true;
                    break;
                }
                break;
            case 16:
                if (i == 1) {
                    nm.x1(((yv1) obj).q1);
                    break;
                }
                break;
            case 19:
                t32 t32Var = (t32) obj;
                ov ovVar = t32Var.M;
                v22 v22Var = t32Var.d;
                if (i == 0) {
                    int q0 = v22Var.q0();
                    int i4 = v22Var.s;
                    if (((v22Var.i3.b[0] - i4) - q0) + i4 < v22Var.N0() && (ue9Var2 = (ue9) ovVar.N(0)) != null) {
                        View view2 = ue9Var2.a;
                        if (view2.getTop() > nm.M(7.0f)) {
                            ovVar.C0(0, view2.getTop() - nm.M(7.0f), null);
                            break;
                        }
                    }
                }
                break;
            case 21:
                b52 b52Var = (b52) obj;
                p42 p42Var = b52Var.N;
                v22 v22Var2 = b52Var.d;
                if (i == 0) {
                    int q02 = v22Var2.q0();
                    int i5 = v22Var2.s;
                    if (((v22Var2.i3.b[0] - i5) - q02) + i5 < v22Var2.N0() && (ue9Var3 = (ue9) p42Var.N(0)) != null && (top = (ue9Var3.a.getTop() - v22Var2.W.c) - v22Var2.N0()) > 0) {
                        p42Var.C0(0, top, null);
                    }
                }
                if (i == 1 && b52Var.q0 && p42Var.getAdapter() == b52Var.S) {
                    v22Var2.j(v22Var2.getCurrentFocus());
                }
                b52Var.m0 = i != 0;
                break;
            case 22:
                c52 c52Var = (c52) obj;
                kf9 kf9Var = c52Var.N;
                v22 v22Var3 = c52Var.d;
                if (i == 0) {
                    int q03 = v22Var3.q0();
                    int i6 = v22Var3.s;
                    if (((v22Var3.i3.b[0] - i6) - q03) + i6 < v22Var3.N0() && (ue9Var4 = (ue9) kf9Var.N(0)) != null) {
                        View view3 = ue9Var4.a;
                        if (view3.getTop() > nm.M(7.0f)) {
                            kf9Var.C0(0, view3.getTop() - nm.M(7.0f), null);
                            break;
                        }
                    }
                }
                break;
            case 23:
                o82 o82Var = (o82) obj;
                qje qjeVar = o82Var.O;
                v22 v22Var4 = o82Var.d;
                if (i == 0) {
                    int q04 = v22Var4.q0();
                    int i7 = v22Var4.s;
                    if (((v22Var4.i3.b[0] - i7) - q04) + i7 < v22Var4.N0() && (ue9Var5 = (ue9) qjeVar.N(1)) != null && (top2 = (ue9Var5.a.getTop() - v22Var4.W.c) - nm.M(65.0f)) > 0) {
                        qjeVar.C0(0, top2, null);
                    }
                    int i8 = o82Var.l1;
                    if (i8 >= 0) {
                        o82Var.z0(i8);
                        o82Var.l1 = -1;
                        break;
                    }
                }
                break;
            case 26:
                if (i == 1) {
                    nm.x1(((lf2) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 29:
                if (i == 1) {
                    nm.x1(((uh2) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:130:0x022f, code lost:
    
        if (r0.N() != false) goto L111;
     */
    @Override // ag9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(RecyclerView recyclerView, int i, int i2) {
        mta mtaVar;
        int i3;
        int i4;
        km4 km4Var;
        zm5 zm5Var;
        byte b = this.a;
        int i5 = 0;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((a1) obj).f1(true);
                break;
            case 1:
                ((og2) obj).run();
                break;
            case 2:
                ((xc) obj).a();
                break;
            case 3:
                st stVar = (st) obj;
                if (!stVar.M && !stVar.r && stVar.d.M0() > stVar.I - 2) {
                    stVar.j0();
                    break;
                }
                break;
            case 4:
                l lVar = (l) obj;
                if (lVar.m0.x.M1) {
                    nm.x1(lVar.l0.f0);
                    break;
                }
                break;
            case 5:
                l lVar2 = ((k) obj).P;
                if (recyclerView.getChildCount() != 0) {
                    recyclerView.invalidate();
                    lVar2.T0.F();
                    ay ayVar = lVar2.O;
                    if (ayVar != null) {
                        ayVar.c.invalidate();
                    } else {
                        ArticleViewer$WindowView articleViewer$WindowView = lVar2.j0;
                        if (articleViewer$WindowView != null) {
                            articleViewer$WindowView.invalidate();
                        }
                    }
                    lVar2.d0();
                    ay ayVar2 = lVar2.O;
                    if (ayVar2 == null || ayVar2.J) {
                        lVar2.V(lVar2.N0 - i2);
                        break;
                    }
                }
                break;
            case 6:
                j40 j40Var = (j40) obj;
                tb6 tb6Var = j40Var.r1;
                j40Var.Q0();
                j40Var.P0();
                if (!j40Var.o1) {
                    int K0 = tb6Var.K0();
                    if (j40Var.n2) {
                        K0 = Math.max(0, K0 - 1);
                    }
                    int abs = K0 != -1 ? Math.abs(tb6Var.M0() - K0) + 1 : 0;
                    int b2 = recyclerView.getAdapter().b();
                    MediaController.x();
                    if (!fna.K0) {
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
                do0 do0Var = (do0) obj;
                if (!do0Var.a.canScrollVertically(1)) {
                    if (TextUtils.isEmpty(do0Var.w)) {
                        do0Var.e.d();
                    } else {
                        eb ebVar = do0Var.f;
                        if (ebVar != null) {
                            ebVar.d();
                        }
                    }
                }
                if (do0Var.a.M1) {
                    nm.x1(do0Var.fragmentView);
                    break;
                }
                break;
            case 8:
                sy1 sy1Var = (sy1) obj;
                View m = sy1Var.c.getLayoutManager().m(0);
                float y = m != null ? m.getY() : 0.0f;
                sy1Var.h = y >= 0.0f ? y : 0.0f;
                sy1Var.b();
                break;
            case 9:
                qu0 qu0Var = (qu0) obj;
                nt0 nt0Var = qu0Var.n;
                if (!recyclerView.canScrollVertically(1)) {
                    qu0Var.removeCallbacks(nt0Var);
                    qu0Var.post(nt0Var);
                    break;
                }
                break;
            case 10:
                ((zua) obj).invalidate();
                break;
            case 11:
                ((x51) obj).u0();
                break;
            case 12:
                s81 s81Var = (s81) obj;
                if (!s81Var.b.canScrollVertically(-1)) {
                    mtaVar = ((e) s81Var).simpleActionBar;
                    break;
                }
                z = true;
                fo0 fo0Var = s81Var.W;
                if (fo0Var != null) {
                    fo0Var.a(z, true);
                    break;
                }
                break;
            case 13:
                ((da1) obj).C0();
                break;
            case 14:
                jh1 jh1Var = (jh1) obj;
                jh1Var.w.invalidate();
                if (i2 != 0 && jh1Var.W && !jh1Var.U && jh1Var.Q.getTag() == null) {
                    AnimatorSet animatorSet = jh1Var.V;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                    }
                    jh1Var.Q.setTag(1);
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    jh1Var.V = animatorSet2;
                    animatorSet2.setDuration(150L);
                    jh1Var.V.playTogether(ObjectAnimator.ofFloat(jh1Var.Q, "alpha", 1.0f));
                    jh1Var.V.addListener(new sz0(this, (byte) 4));
                    jh1Var.V.start();
                }
                jh1Var.T0(true);
                jh1Var.p1();
                break;
            case 15:
                ai1 ai1Var = (ai1) obj;
                long j = ai1Var.V;
                while (true) {
                    if (i5 < ai1Var.c.getChildCount()) {
                        if (!(ai1Var.c.getChildAt(i5) instanceof kp4)) {
                            i5++;
                        }
                    } else if (recyclerView.canScrollVertically(1)) {
                    }
                }
                i3 = ((e) ai1Var).currentAccount;
                bv0.g(i3).d(j).a();
                i4 = ((e) ai1Var).currentAccount;
                bv0.g(i4).e(j).a();
                break;
            case 17:
                v22 v22Var = (v22) obj;
                j22 j22Var = v22Var.K1;
                if (i2 < 0 && recyclerView.getScrollState() == 2 && v22Var.V0 && v22Var.y0(recyclerView) && v22Var.H3 == null) {
                    int currentItemTop = j22Var.getCurrentItemTop();
                    int o0 = v22Var.o0(j22Var);
                    if (currentItemTop != Integer.MAX_VALUE && currentItemTop > o0) {
                        recyclerView.I0();
                        recyclerView.scrollBy(0, currentItemTop - o0);
                        break;
                    }
                }
                break;
            case 18:
                f32 f32Var = (f32) obj;
                f32Var.d.q1(f32Var, i2);
                break;
            case 19:
                t32 t32Var = (t32) obj;
                if (t32Var.M.getChildCount() > 0) {
                    t32Var.d.q1(t32Var, i2);
                    break;
                }
                break;
            case 20:
                i42 i42Var = (i42) obj;
                i42Var.d.q1(i42Var, i2);
                i42Var.h0();
                break;
            case 21:
                b52 b52Var = (b52) obj;
                x32 x32Var = b52Var.T;
                b52Var.d.q1(b52Var, i2);
                b52Var.n0();
                of9 adapter = b52Var.N.getAdapter();
                a52 a52Var = b52Var.S;
                if (adapter == a52Var) {
                    int K02 = x32Var.K0();
                    int M0 = x32Var.M0();
                    int abs2 = Math.abs(M0 - K02) + 1;
                    int b3 = recyclerView.getAdapter().b();
                    if (abs2 > 0 && M0 >= b3 - 10) {
                        a52 a52Var2 = a52Var.b0.S;
                        if (!a52Var2.W && !a52Var2.Z && (km4Var = a52Var.H) != null) {
                            a52Var.Z(a52Var.y, a52Var.I, a52Var.J, km4Var, a52Var.N, false);
                            break;
                        }
                    }
                }
                break;
            case 22:
                c52 c52Var = (c52) obj;
                c52Var.d.q1(c52Var, i2);
                c52Var.P.setTranslationY(Math.max(0, c52Var.getCurrentItemTop()));
                break;
            case 23:
                o82 o82Var = (o82) obj;
                x32 x32Var2 = o82Var.Q;
                o82Var.d.q1(o82Var, i2);
                f82 f82Var = o82Var.R;
                if (f82Var != null && f82Var.s) {
                    cnb delegate = f82Var.getDelegate();
                    if (delegate instanceof lq8) {
                        qje qjeVar = o82Var.O;
                        View I = qjeVar.I((lq8) delegate);
                        kg9 W = I == null ? null : qjeVar.W(I);
                        if (W != null) {
                            View view = W.a;
                            int b4 = W.b();
                            if (f82Var.getDirection() == 0) {
                                f82Var.setTranslationY((view.getY() - nm.M(166.0f)) + view.getMeasuredHeight());
                            } else {
                                f82Var.setTranslationY(view.getY());
                            }
                            if (b4 < x32Var2.K0() || b4 > x32Var2.M0()) {
                                f82Var.f();
                            }
                        } else {
                            f82Var.f();
                        }
                    } else {
                        f82Var.f();
                    }
                }
                if (i2 != 0 && (zm5Var = o82Var.S) != null) {
                    zm5Var.a();
                    break;
                }
                break;
            case 24:
                t82 t82Var = (t82) obj;
                t82Var.d.q1(t82Var, i2);
                t82Var.f0();
                break;
            case 25:
                i92 i92Var = (i92) obj;
                i92Var.d.q1(i92Var, i2);
                break;
            case 27:
                ((rf2) obj).c(true);
                break;
            case 28:
                hg2 hg2Var = (hg2) obj;
                if (hg2Var.v1.L0() + 10 >= hg2Var.p1.b()) {
                    hg2Var.G0();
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
