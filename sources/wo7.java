// default package

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacyControlActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class wo7 extends rg9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wo7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // rg9
    public final void a(RecyclerView recyclerView, int i) {
        kf9 kf9Var;
        a aVar;
        byte b = this.a;
        vu8 vu8Var = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (i == 1) {
                    bm.w1(((yo7) obj).P1.getEditText());
                    break;
                }
                break;
            case 2:
                if (i == 1) {
                    bm.w1(((NotificationsCustomSettingsActivity) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 3:
                if (i == 1) {
                    bm.w1(((wh8) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 5:
                mr8 mr8Var = (mr8) obj;
                gr8 gr8Var = mr8Var.h1;
                if (i == 0) {
                    int M = bm.M(13.0f);
                    int i2 = mr8Var.u1;
                    int i3 = mr8Var.r0;
                    if (((i2 - i3) - M) + i3 < a.getCurrentActionBarHeight() && gr8Var.canScrollVertically(1) && (kf9Var = (kf9) gr8Var.M(0)) != null) {
                        View view = kf9Var.a;
                        if (view.getTop() > bm.M(7.0f)) {
                            gr8Var.B0(0, view.getTop() - bm.M(7.0f), null);
                            break;
                        }
                    }
                }
                break;
            case 6:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                if (i == 0) {
                    aVar = ((e) premiumPreviewFragment).actionBar;
                    int M2 = bm.M(16.0f) + aVar.getBottom();
                    float f = premiumPreviewFragment.g0;
                    ag9 ag9Var = premiumPreviewFragment.a;
                    if (f > 0.5f) {
                        ag9Var.B0(0, premiumPreviewFragment.d0 - M2, null);
                        break;
                    } else {
                        View m = ag9Var.getLayoutManager() != null ? premiumPreviewFragment.a.getLayoutManager().m(0) : null;
                        if (m != null && m.getTop() < 0) {
                            premiumPreviewFragment.a.B0(0, m.getTop(), null);
                            break;
                        }
                    }
                }
                break;
            case 7:
                it8 it8Var = (it8) obj;
                if (i == 1) {
                    it8Var.m3 = true;
                }
                if (i == 0) {
                    for (int i4 = 0; i4 < recyclerView.getChildCount(); i4++) {
                        vu8 vu8Var2 = (vu8) it8Var.getChildAt(i4);
                        if (vu8Var == null || vu8Var2.a > vu8Var.a) {
                            vu8Var = vu8Var2;
                        }
                    }
                    if (vu8Var != null) {
                        it8Var.G1(vu8Var, true);
                        it8Var.m3 = false;
                        it8Var.B0(0, vu8Var.getTop() - ((it8Var.getMeasuredHeight() - vu8Var.getMeasuredHeight()) / 2), bm.H);
                    }
                    it8Var.H1();
                    break;
                } else {
                    bm.r(it8Var.n3);
                    break;
                }
            case 10:
                if (i == 0) {
                    ((q89) obj).w = false;
                    break;
                }
                break;
            case 12:
                ag9 ag9Var2 = (ag9) obj;
                boolean z = ag9Var2.u2;
                if (i == 0) {
                    if (z) {
                        ag9Var2.u2 = false;
                        ov7.e().k(ov7.m1, 512);
                    }
                } else if (!z && ag9Var2.w1) {
                    ag9Var2.u2 = true;
                    ov7.e().k(101, 512);
                }
                if (i != 0 && ag9Var2.M1 != null) {
                    yw4 yw4Var = ag9Var2.d1;
                    if (yw4Var != null) {
                        bm.r(yw4Var);
                        ag9Var2.d1 = null;
                    }
                    MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                    try {
                        ag9Var2.L1.y(obtain);
                    } catch (Exception e) {
                        zf4.g(e, true);
                    }
                    ag9Var2.M1.onTouchEvent(obtain);
                    obtain.recycle();
                    View view2 = ag9Var2.M1;
                    ag9Var2.r1(view2, 0.0f, 0.0f, false);
                    ag9Var2.M1 = null;
                    ag9Var2.u1(view2, null);
                    ag9Var2.O1 = false;
                }
                rg9 rg9Var = ag9Var2.Z0;
                if (rg9Var != null) {
                    rg9Var.a(recyclerView, i);
                }
                boolean z2 = i == 1 || i == 2;
                ag9Var2.J1 = z2;
                if (z2) {
                    ag9Var2.K1 = true;
                    break;
                }
                break;
            case 14:
                if (i == 0) {
                    em9 em9Var = (em9) obj;
                    if (em9Var.h != null) {
                        int h = (oh0.h(em9Var.G) - em9Var.G) - ((a.getCurrentActionBarHeight() - bm.M(46.0f)) / 2);
                        float f2 = em9Var.E;
                        if (f2 > 0.0f) {
                            float f3 = h;
                            if (f2 < f3) {
                                int round = f2 > f3 / 2.0f ? Math.round(f3 - f2) : -Math.round(f2);
                                if (round != 0) {
                                    em9Var.h.C0(round, ov7.d3, f73.h);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            case 16:
                if (i == 1) {
                    bm.w1(((vm9) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 18:
                u4a u4aVar = (u4a) obj;
                if (i == 1) {
                    bm.w1(u4aVar.G.getCurrentFocus());
                }
                u4aVar.a();
                break;
            case 19:
                if (i == 0) {
                    naa naaVar = (naa) obj;
                    if (naaVar.Z1) {
                        naaVar.Z1 = false;
                        break;
                    }
                }
                break;
            case 22:
                if (i == 1) {
                    bm.w1(((oba) obj).P1.getEditText());
                    break;
                }
                break;
            case 23:
                uca ucaVar = (uca) obj;
                if (i == 0) {
                    ucaVar.W = true;
                    ucaVar.invalidate();
                }
                if (i == 1) {
                    ucaVar.W = false;
                    kq kqVar = ucaVar.d;
                    ValueAnimator valueAnimator = (ValueAnimator) kqVar.c;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        ((ValueAnimator) kqVar.c).cancel();
                        kqVar.c = null;
                    }
                    bm.w1(ucaVar);
                    break;
                }
                break;
            case 24:
                if (i == 0) {
                    wka wkaVar = (wka) obj;
                    if (wkaVar.F != null) {
                        fva fvaVar = wkaVar.d;
                        if (fvaVar == null || !fvaVar.x()) {
                            float f4 = wkaVar.Z;
                            if (f4 > 0.0f && f4 < 1.0f) {
                                pjc pjcVar = wkaVar.c;
                                if (f4 >= 0.5f) {
                                    pjcVar.B0(0, (int) (-(wkaVar.b0 - wkaVar.a0)), f73.h);
                                    break;
                                } else {
                                    pjcVar.B0(0, (int) Math.ceil(wkaVar.a0 - wkaVar.c0), f73.h);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0093  */
    @Override // rg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(RecyclerView recyclerView, int i, int i2) {
        tm5 tm5Var;
        qt3 qt3Var;
        hf9 hf9Var;
        float f;
        Object[] objArr;
        float y;
        int measuredHeight;
        byte b = this.a;
        boolean z = true;
        Object obj = this.b;
        switch (b) {
            case 1:
                pt7 pt7Var = (pt7) obj;
                if (!pt7Var.r && !pt7Var.s && pt7Var.w && pt7Var.a.g3.M0() >= pt7Var.a.h3.E.size() - 6) {
                    pt7Var.g0(false);
                    break;
                }
                break;
            case 3:
                wh8 wh8Var = (wh8) obj;
                if (wh8Var.K == null) {
                    int K0 = wh8Var.N.K0();
                    int abs = K0 == -1 ? 0 : Math.abs(wh8Var.N.M0() - K0) + 1;
                    if (abs > 0 && K0 + abs > wh8Var.N.A() - 2 && !wh8Var.r && !wh8Var.s) {
                        wh8Var.j0(wh8Var.w, wh8Var.x, wh8Var.a, true);
                        break;
                    }
                }
                break;
            case 4:
                nq8 nq8Var = (nq8) obj;
                if (i2 != 0 && (tm5Var = nq8Var.h) != null) {
                    tm5Var.a();
                }
                uob uobVar = nq8Var.R;
                if (uobVar != null && uobVar.s) {
                    sob delegate = uobVar.getDelegate();
                    if (delegate instanceof qq8) {
                        lyb lybVar = nq8Var.c;
                        View H = lybVar.H((qq8) delegate);
                        bh9 V = H != null ? lybVar.V(H) : null;
                        if (V != null) {
                            View view = V.a;
                            int direction = nq8Var.R.getDirection();
                            uob uobVar2 = nq8Var.R;
                            if (direction == 0) {
                                uobVar2.setTranslationY((view.getY() - bm.M(166.0f)) + view.getMeasuredHeight());
                            } else {
                                uobVar2.setTranslationY(view.getY());
                            }
                            lb6 lb6Var = nq8Var.d;
                            if (!lb6Var.c.o(view) || !lb6Var.d.o(view)) {
                                nq8Var.R.f();
                                break;
                            }
                        } else {
                            nq8Var.R.f();
                            break;
                        }
                    } else {
                        nq8Var.R.f();
                        break;
                    }
                }
                break;
            case 5:
                mr8 mr8Var = (mr8) obj;
                if (mr8Var.h1.getChildCount() > 0) {
                    mr8Var.B0();
                    break;
                }
                break;
            case 6:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                premiumPreviewFragment.e0.invalidate();
                if (Build.VERSION.SDK_INT >= 31 && (qt3Var = premiumPreviewFragment.x0) != null) {
                    qt3Var.f(i, i2);
                    premiumPreviewFragment.o0();
                    break;
                }
                break;
            case 7:
                it8 it8Var = (it8) obj;
                if (recyclerView.getScrollState() == 1) {
                    it8Var.G1(null, true);
                }
                it8Var.invalidate();
                break;
            case 8:
                ((PrivacyControlActivity) obj).Q0();
                break;
            case 9:
                nw8 nw8Var = (nw8) obj;
                if (!nw8Var.getMessagesController().B0) {
                    int abs2 = Math.abs(nw8Var.b.M0() - nw8Var.b.K0()) + 1;
                    int b2 = recyclerView.getAdapter().b();
                    if (abs2 > 0 && nw8Var.b.M0() >= b2 - 10) {
                        nw8Var.getMessagesController().F0(false);
                        break;
                    }
                }
                break;
            case 10:
                q89 q89Var = (q89) obj;
                if (!q89Var.w) {
                    q89Var.h.a(q89Var.f(q89Var.c()), true);
                    break;
                }
                break;
            case 11:
                gd9 gd9Var = (gd9) obj;
                tc9 tc9Var = gd9Var.b;
                int[] iArr = gd9Var.g0;
                if (recyclerView.getChildCount() > 2) {
                    recyclerView.getLocationInWindow(iArr);
                    int i3 = iArr[0];
                    View childAt = recyclerView.getChildAt(0);
                    childAt.getLocationInWindow(iArr);
                    float min = ((1.0f - Math.min(1.0f, (-Math.min(iArr[0] - i3, 0.0f)) / childAt.getWidth())) * 0.39999998f) + 0.6f;
                    if (Float.isNaN(min)) {
                        min = 1.0f;
                    }
                    if (childAt instanceof ed9) {
                        ((ed9) childAt).h = min;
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
                    if (childAt2 instanceof ed9) {
                        ((ed9) childAt2).h = min2;
                    } else {
                        childAt2.setScaleX(min2);
                        childAt2.setScaleY(min2);
                    }
                }
                for (int i4 = 1; i4 < tc9Var.getChildCount() - 1; i4++) {
                    View childAt3 = tc9Var.getChildAt(i4);
                    if (childAt3 instanceof ed9) {
                        ((ed9) childAt3).h = 1.0f;
                    } else {
                        childAt3.setScaleX(1.0f);
                        childAt3.setScaleY(1.0f);
                    }
                }
                gd9Var.invalidate();
                break;
            case 12:
                ag9 ag9Var = (ag9) obj;
                Rect rect = ag9Var.F1;
                rg9 rg9Var = ag9Var.Z0;
                if (rg9Var != null) {
                    rg9Var.b(recyclerView, i, i2);
                }
                if (ag9Var.D1 != -1) {
                    rect.offset(-i, -i2);
                    tv9 tv9Var = ag9Var.C1;
                    if (tv9Var != null) {
                        tv9Var.setBounds(rect);
                    }
                    ag9Var.invalidate();
                } else {
                    rect.setEmpty();
                }
                ag9Var.R0(false);
                if (i2 != 0 && (hf9Var = ag9Var.e1) != null) {
                    hf9Var.c();
                }
                lf9 lf9Var = ag9Var.T1;
                if (lf9Var != null) {
                    ag9Var.k1(lf9Var, 700, false);
                    break;
                }
                break;
            case 13:
                kk9 kk9Var = (kk9) obj;
                kk9Var.e.invalidate();
                lk9 lk9Var = kk9Var.w;
                int i5 = lk9.r1;
                lk9Var.b.invalidate();
                break;
            case 14:
                em9 em9Var = (em9) obj;
                if (em9Var.j0()) {
                    em9Var.d.q(false);
                }
                em9Var.z0();
                break;
            case 15:
                ((dm9) obj).T0();
                break;
            case 17:
                ((ra8) obj).run();
                break;
            case 19:
                naa naaVar = (naa) obj;
                naaVar.Z0();
                if (naaVar.j1.J1 && !naaVar.Z1) {
                    bm.w1(naaVar.b);
                    break;
                }
                break;
            case 20:
                cba cbaVar = (cba) obj;
                if (cbaVar.U0()) {
                    cbaVar.P1.a();
                    break;
                }
                break;
            case 21:
                ((fba) obj).T0();
                break;
            case 23:
                uca ucaVar = (uca) obj;
                ucaVar.a();
                ucaVar.invalidate();
                break;
            case 24:
                wka wkaVar = (wka) obj;
                wkaVar.p0(false, true);
                wkaVar.q0();
                if (wkaVar.c.J1) {
                    bm.w1(wkaVar.fragmentView);
                    break;
                }
                break;
            case 25:
                ((kta) obj).z0();
                break;
            case 26:
                eua euaVar = (eua) obj;
                if (recyclerView == euaVar.H) {
                    euaVar.S += i2;
                }
                if (euaVar.Q == null && euaVar.R == 0) {
                    euaVar.C();
                    break;
                }
                break;
            case 27:
                ((k0b) obj).O1.W();
                break;
            case 28:
                u0b u0bVar = (u0b) obj;
                View view2 = u0bVar.h2;
                FrameLayout frameLayout = u0bVar.c2;
                ag9 ag9Var2 = u0bVar.j1;
                for (int childCount = ag9Var2.getChildCount() - 1; childCount >= 0; childCount--) {
                    View childAt4 = ag9Var2.getChildAt(childCount);
                    int T = RecyclerView.T(childAt4);
                    if (T >= 0) {
                        if (T == 2) {
                            y = childAt4.getY();
                            measuredHeight = frameLayout.getMeasuredHeight();
                        } else if (T == 1) {
                            f = childAt4.getY();
                            objArr = true;
                            float height = frameLayout.getHeight() + f;
                            if (objArr != false && height >= 0.0f) {
                                z = false;
                            }
                            if (u0bVar.m2 != z) {
                                u0bVar.m2 = z;
                                if (z) {
                                    view2.setVisibility(0);
                                }
                                view2.animate().alpha(z ? 1.0f : 0.0f).setDuration(200L).withEndAction(new ec8((byte) 14, (Object) u0bVar, z)).start();
                            }
                            u0bVar.A1 = f <= 0.0f ? 0 : bm.M(6.0f);
                            frameLayout.setVisibility(objArr == true ? 0 : 8);
                            frameLayout.setTranslationY(f);
                            break;
                        } else if (T == 0) {
                            y = childAt4.getY();
                            measuredHeight = frameLayout.getMeasuredHeight();
                        }
                        f = y - measuredHeight;
                        objArr = true;
                        float height2 = frameLayout.getHeight() + f;
                        if (objArr != false) {
                            z = false;
                        }
                        if (u0bVar.m2 != z) {
                        }
                        u0bVar.A1 = f <= 0.0f ? 0 : bm.M(6.0f);
                        frameLayout.setVisibility(objArr == true ? 0 : 8);
                        frameLayout.setTranslationY(f);
                    }
                }
                f = 0.0f;
                objArr = false;
                float height22 = frameLayout.getHeight() + f;
                if (objArr != false) {
                }
                if (u0bVar.m2 != z) {
                }
                u0bVar.A1 = f <= 0.0f ? 0 : bm.M(6.0f);
                frameLayout.setVisibility(objArr == true ? 0 : 8);
                frameLayout.setTranslationY(f);
            case 29:
                ((p4b) obj).P1.c();
                break;
        }
    }

    private final void c(RecyclerView recyclerView, int i) {
    }

    private final void d(RecyclerView recyclerView, int i, int i2) {
    }
}
