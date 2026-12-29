// default package

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacyControlActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class xd7 extends sh9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xd7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // sh9
    public final void a(RecyclerView recyclerView, int i) {
        mg9 mg9Var;
        a aVar;
        byte b = this.a;
        iw8 iw8Var = null;
        Object obj = this.b;
        switch (b) {
            case 2:
                if (i == 1) {
                    nm.x1(((hq7) obj).S1.getEditText());
                    break;
                }
                break;
            case 4:
                if (i == 1) {
                    nm.x1(((NotificationsCustomSettingsActivity) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 5:
                if (i == 1) {
                    nm.x1(((kj8) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 7:
                at8 at8Var = (at8) obj;
                ts8 ts8Var = at8Var.k1;
                if (i == 0) {
                    int M = nm.M(13.0f);
                    int i2 = at8Var.x1;
                    int i3 = at8Var.u0;
                    if (((i2 - i3) - M) + i3 < a.getCurrentActionBarHeight() && ts8Var.canScrollVertically(1) && (mg9Var = (mg9) ts8Var.N(0)) != null) {
                        View view = mg9Var.a;
                        if (view.getTop() > nm.M(7.0f)) {
                            ts8Var.C0(0, view.getTop() - nm.M(7.0f), null);
                            break;
                        }
                    }
                }
                break;
            case 8:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                if (i == 0) {
                    aVar = ((e) premiumPreviewFragment).actionBar;
                    int M2 = nm.M(16.0f) + aVar.getBottom();
                    float f = premiumPreviewFragment.j0;
                    ch9 ch9Var = premiumPreviewFragment.a;
                    if (f > 0.5f) {
                        ch9Var.C0(0, premiumPreviewFragment.g0 - M2, null);
                        break;
                    } else {
                        View m = ch9Var.getLayoutManager() != null ? premiumPreviewFragment.a.getLayoutManager().m(0) : null;
                        if (m != null && m.getTop() < 0) {
                            premiumPreviewFragment.a.C0(0, m.getTop(), null);
                            break;
                        }
                    }
                }
                break;
            case 9:
                xu8 xu8Var = (xu8) obj;
                if (i == 1) {
                    xu8Var.o3 = true;
                }
                if (i == 0) {
                    for (int i4 = 0; i4 < recyclerView.getChildCount(); i4++) {
                        iw8 iw8Var2 = (iw8) xu8Var.getChildAt(i4);
                        if (iw8Var == null || iw8Var2.a > iw8Var.a) {
                            iw8Var = iw8Var2;
                        }
                    }
                    if (iw8Var != null) {
                        xu8Var.I1(iw8Var, true);
                        xu8Var.o3 = false;
                        xu8Var.C0(0, iw8Var.getTop() - ((xu8Var.getMeasuredHeight() - iw8Var.getMeasuredHeight()) / 2), nm.H);
                    }
                    xu8Var.J1();
                    break;
                } else {
                    nm.r(xu8Var.p3);
                    break;
                }
            case 12:
                if (i == 0) {
                    ((z99) obj).w = false;
                    break;
                }
                break;
            case 14:
                ch9 ch9Var2 = (ch9) obj;
                boolean z = ch9Var2.x2;
                if (i == 0) {
                    if (z) {
                        ch9Var2.x2 = false;
                        ex7.e().k(ex7.m1, 512);
                    }
                } else if (!z && ch9Var2.z1) {
                    ch9Var2.x2 = true;
                    ex7.e().k(101, 512);
                }
                if (i != 0 && ch9Var2.P1 != null) {
                    fy4 fy4Var = ch9Var2.g1;
                    if (fy4Var != null) {
                        nm.r(fy4Var);
                        ch9Var2.g1 = null;
                    }
                    MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                    try {
                        ch9Var2.O1.w0(obtain);
                    } catch (Exception e) {
                        ug4.g(e, true);
                    }
                    ch9Var2.P1.onTouchEvent(obtain);
                    obtain.recycle();
                    View view2 = ch9Var2.P1;
                    ch9Var2.s1(view2, 0.0f, 0.0f, false);
                    ch9Var2.P1 = null;
                    ch9Var2.v1(view2, null);
                    ch9Var2.R1 = false;
                }
                sh9 sh9Var = ch9Var2.c1;
                if (sh9Var != null) {
                    sh9Var.a(recyclerView, i);
                }
                boolean z2 = i == 1 || i == 2;
                ch9Var2.M1 = z2;
                if (z2) {
                    ch9Var2.N1 = true;
                    break;
                }
                break;
            case 16:
                if (i == 0) {
                    hn9 hn9Var = (hn9) obj;
                    if (hn9Var.h != null) {
                        int h = (di0.h(hn9Var.J) - hn9Var.J) - ((a.getCurrentActionBarHeight() - nm.M(46.0f)) / 2);
                        float f2 = hn9Var.H;
                        if (f2 > 0.0f) {
                            float f3 = h;
                            if (f2 < f3) {
                                int round = f2 > f3 / 2.0f ? Math.round(f3 - f2) : -Math.round(f2);
                                if (round != 0) {
                                    hn9Var.h.D0(round, ex7.d3, i63.h);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            case 18:
                if (i == 1) {
                    nm.x1(((zn9) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 20:
                z5a z5aVar = (z5a) obj;
                if (i == 1) {
                    nm.x1(z5aVar.J.getCurrentFocus());
                }
                z5aVar.a();
                break;
            case 21:
                if (i == 0) {
                    uba ubaVar = (uba) obj;
                    if (ubaVar.c2) {
                        ubaVar.c2 = false;
                        break;
                    }
                }
                break;
            case 25:
                if (i == 1) {
                    nm.x1(((qca) obj).S1.getEditText());
                    break;
                }
                break;
            case 26:
                wda wdaVar = (wda) obj;
                if (i == 0) {
                    wdaVar.c0 = true;
                    wdaVar.invalidate();
                }
                if (i == 1) {
                    wdaVar.c0 = false;
                    wq wqVar = wdaVar.d;
                    ValueAnimator valueAnimator = (ValueAnimator) wqVar.c;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        ((ValueAnimator) wqVar.c).cancel();
                        wqVar.c = null;
                    }
                    nm.x1(wdaVar);
                    break;
                }
                break;
            case 28:
                if (i == 0) {
                    ula ulaVar = (ula) obj;
                    if (ulaVar.I != null) {
                        nva nvaVar = ulaVar.d;
                        if (nvaVar == null || !nvaVar.x()) {
                            float f4 = ulaVar.b0;
                            if (f4 > 0.0f && f4 < 1.0f) {
                                l8f l8fVar = ulaVar.c;
                                if (f4 >= 0.5f) {
                                    l8fVar.C0(0, (int) (-(ulaVar.d0 - ulaVar.c0)), i63.h);
                                    break;
                                } else {
                                    l8fVar.C0(0, (int) Math.ceil(ulaVar.c0 - ulaVar.e0), i63.h);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
        }
    }

    @Override // sh9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        bn5 bn5Var;
        ju3 ju3Var;
        jg9 jg9Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((be7) obj).N.invalidate();
                break;
            case 1:
                je7 je7Var = (je7) obj;
                int K0 = je7Var.h.K0();
                int abs = K0 != -1 ? Math.abs(je7Var.h.M0() - K0) + 1 : 0;
                int b2 = recyclerView.getAdapter().b();
                if (abs > 0 && !je7Var.Z && !je7Var.I && !je7Var.y.isEmpty() && K0 + abs >= b2 - 5 && je7Var.H) {
                    je7Var.p0();
                    break;
                }
                break;
            case 3:
                dv7 dv7Var = (dv7) obj;
                if (!dv7Var.r && !dv7Var.s && dv7Var.w && dv7Var.a.i3.M0() >= dv7Var.a.j3.H.size() - 6) {
                    dv7Var.n0(false);
                    break;
                }
                break;
            case 5:
                kj8 kj8Var = (kj8) obj;
                if (kj8Var.N == null) {
                    int K02 = kj8Var.Q.K0();
                    int abs2 = K02 == -1 ? 0 : Math.abs(kj8Var.Q.M0() - K02) + 1;
                    if (abs2 > 0 && K02 + abs2 > kj8Var.Q.A() - 2 && !kj8Var.r && !kj8Var.s) {
                        kj8Var.q0(kj8Var.w, kj8Var.x, kj8Var.a, true);
                        break;
                    }
                }
                break;
            case 6:
                as8 as8Var = (as8) obj;
                if (i2 != 0 && (bn5Var = as8Var.h) != null) {
                    bn5Var.a();
                }
                mpb mpbVar = as8Var.U;
                if (mpbVar != null && mpbVar.s) {
                    kpb delegate = mpbVar.getDelegate();
                    if (delegate instanceof ds8) {
                        ome omeVar = as8Var.c;
                        View I = omeVar.I((ds8) delegate);
                        ci9 W = I != null ? omeVar.W(I) : null;
                        if (W != null) {
                            View view = W.a;
                            int direction = as8Var.U.getDirection();
                            mpb mpbVar2 = as8Var.U;
                            if (direction == 0) {
                                mpbVar2.setTranslationY((view.getY() - nm.M(166.0f)) + view.getMeasuredHeight());
                            } else {
                                mpbVar2.setTranslationY(view.getY());
                            }
                            xb6 xb6Var = as8Var.d;
                            if (!xb6Var.c.i(view) || !xb6Var.d.i(view)) {
                                as8Var.U.f();
                                break;
                            }
                        } else {
                            as8Var.U.f();
                            break;
                        }
                    } else {
                        as8Var.U.f();
                        break;
                    }
                }
                break;
            case 7:
                at8 at8Var = (at8) obj;
                if (at8Var.k1.getChildCount() > 0) {
                    at8Var.C0();
                    break;
                }
                break;
            case 8:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                premiumPreviewFragment.h0.invalidate();
                if (Build.VERSION.SDK_INT >= 31 && (ju3Var = premiumPreviewFragment.A0) != null) {
                    ju3Var.f(i, i2);
                    premiumPreviewFragment.v0();
                    break;
                }
                break;
            case 9:
                xu8 xu8Var = (xu8) obj;
                if (recyclerView.getScrollState() == 1) {
                    xu8Var.I1(null, true);
                }
                xu8Var.invalidate();
                break;
            case 10:
                ((PrivacyControlActivity) obj).X0();
                break;
            case 11:
                xx8 xx8Var = (xx8) obj;
                if (!xx8Var.getMessagesController().E0) {
                    int abs3 = Math.abs(xx8Var.b.M0() - xx8Var.b.K0()) + 1;
                    int b3 = recyclerView.getAdapter().b();
                    if (abs3 > 0 && xx8Var.b.M0() >= b3 - 10) {
                        xx8Var.getMessagesController().H0(false);
                        break;
                    }
                }
                break;
            case 12:
                z99 z99Var = (z99) obj;
                if (!z99Var.w) {
                    z99Var.h.a(z99Var.f(z99Var.c()), true);
                    break;
                }
                break;
            case 13:
                ne9 ne9Var = (ne9) obj;
                le8 le8Var = ne9Var.b;
                int[] iArr = ne9Var.j0;
                if (recyclerView.getChildCount() > 2) {
                    recyclerView.getLocationInWindow(iArr);
                    int i3 = iArr[0];
                    View childAt = recyclerView.getChildAt(0);
                    childAt.getLocationInWindow(iArr);
                    float min = ((1.0f - Math.min(1.0f, (-Math.min(iArr[0] - i3, 0.0f)) / childAt.getWidth())) * 0.39999998f) + 0.6f;
                    if (Float.isNaN(min)) {
                        min = 1.0f;
                    }
                    if (childAt instanceof le9) {
                        ((le9) childAt).h = min;
                    } else {
                        childAt.setScaleX(min);
                        childAt.setScaleY(min);
                    }
                    View childAt2 = recyclerView.getChildAt(recyclerView.getChildCount() - 1);
                    childAt2.getLocationInWindow(iArr);
                    float min2 = ((1.0f - Math.min(1.0f, (-Math.min((recyclerView.getWidth() + i3) - (childAt2.getWidth() + iArr[0]), 0.0f)) / childAt2.getWidth())) * 0.39999998f) + 0.6f;
                    if (Float.isNaN(min2)) {
                        min2 = 1.0f;
                    }
                    if (childAt2 instanceof le9) {
                        ((le9) childAt2).h = min2;
                    } else {
                        childAt2.setScaleX(min2);
                        childAt2.setScaleY(min2);
                    }
                }
                for (int i4 = 1; i4 < le8Var.getChildCount() - 1; i4++) {
                    View childAt3 = le8Var.getChildAt(i4);
                    if (childAt3 instanceof le9) {
                        ((le9) childAt3).h = 1.0f;
                    } else {
                        childAt3.setScaleX(1.0f);
                        childAt3.setScaleY(1.0f);
                    }
                }
                ne9Var.invalidate();
                break;
            case 14:
                ch9 ch9Var = (ch9) obj;
                Rect rect = ch9Var.I1;
                sh9 sh9Var = ch9Var.c1;
                if (sh9Var != null) {
                    sh9Var.b(recyclerView, i, i2);
                }
                if (ch9Var.G1 != -1) {
                    rect.offset(-i, -i2);
                    qw9 qw9Var = ch9Var.F1;
                    if (qw9Var != null) {
                        qw9Var.setBounds(rect);
                    }
                    ch9Var.invalidate();
                } else {
                    rect.setEmpty();
                }
                ch9Var.S0(false);
                if (i2 != 0 && (jg9Var = ch9Var.h1) != null) {
                    jg9Var.c();
                }
                ng9 ng9Var = ch9Var.W1;
                if (ng9Var != null) {
                    ch9Var.l1(ng9Var, 700, false);
                    break;
                }
                break;
            case 15:
                ll9 ll9Var = (ll9) obj;
                ll9Var.e.invalidate();
                ml9 ml9Var = ll9Var.w;
                int i5 = ml9.u1;
                ml9Var.b.invalidate();
                break;
            case 16:
                hn9 hn9Var = (hn9) obj;
                if (hn9Var.o0()) {
                    hn9Var.d.r(false);
                }
                hn9Var.C0();
                break;
            case 17:
                ((gn9) obj).U0();
                break;
            case 19:
                ((e49) obj).run();
                break;
            case 21:
                uba ubaVar = (uba) obj;
                ubaVar.a1();
                if (ubaVar.m1.M1 && !ubaVar.c2) {
                    nm.x1(ubaVar.b);
                    break;
                }
                break;
            case 22:
                yba ybaVar = (yba) obj;
                if (ybaVar.m1.M1) {
                    nm.x1(ybaVar.W1);
                }
                ybaVar.W0();
                break;
            case 23:
                dca dcaVar = (dca) obj;
                if (dcaVar.V0()) {
                    dcaVar.S1.a();
                    break;
                }
                break;
            case 24:
                ((gca) obj).U0();
                break;
            case 26:
                wda wdaVar = (wda) obj;
                wdaVar.a();
                wdaVar.invalidate();
                break;
            case 27:
                ly1 ly1Var = (ly1) obj;
                View view2 = ly1Var.v;
                boolean z = ly1Var.x.H0() != 0;
                Boolean bool = ly1Var.y;
                if (bool == null || z != bool.booleanValue()) {
                    view2.animate().cancel();
                    view2.animate().alpha(z ? 1.0f : 0.0f).setDuration(150L).start();
                    ly1Var.y = Boolean.valueOf(z);
                    break;
                }
                break;
            case 28:
                ula ulaVar = (ula) obj;
                ulaVar.w0(false, true);
                ulaVar.x0();
                if (ulaVar.c.M1) {
                    nm.x1(ulaVar.fragmentView);
                    break;
                }
                break;
            case 29:
                ((kta) obj).A0();
                break;
        }
    }

    private final void c(RecyclerView recyclerView, int i) {
    }

    private final void d(RecyclerView recyclerView, int i) {
    }

    private final void e(RecyclerView recyclerView, int i, int i2) {
    }
}
