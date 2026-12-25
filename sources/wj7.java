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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class wj7 extends lo9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wj7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // lo9
    public final void a(RecyclerView recyclerView, int i) {
        en9 en9Var;
        a aVar;
        byte b = this.a;
        g29 g29Var = null;
        Object obj = this.b;
        switch (b) {
            case 1:
                if (i == 1) {
                    cn.x1(((wv7) obj).S1.getEditText());
                    break;
                }
                break;
            case 3:
                if (i == 1) {
                    cn.x1(((NotificationsCustomSettingsActivity) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 4:
                if (i == 1) {
                    cn.x1(((gp8) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 6:
                xy8 xy8Var = (xy8) obj;
                qy8 qy8Var = xy8Var.k1;
                if (i == 0) {
                    int M = cn.M(13.0f);
                    int i2 = xy8Var.x1;
                    int i3 = xy8Var.u0;
                    if (((i2 - i3) - M) + i3 < a.getCurrentActionBarHeight() && qy8Var.canScrollVertically(1) && (en9Var = (en9) qy8Var.N(0)) != null) {
                        View view = en9Var.a;
                        if (view.getTop() > cn.M(7.0f)) {
                            qy8Var.C0(0, view.getTop() - cn.M(7.0f), null);
                            break;
                        }
                    }
                }
                break;
            case 7:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                if (i == 0) {
                    aVar = ((e) premiumPreviewFragment).actionBar;
                    int M2 = cn.M(16.0f) + aVar.getBottom();
                    float f = premiumPreviewFragment.j0;
                    un9 un9Var = premiumPreviewFragment.a;
                    if (f > 0.5f) {
                        un9Var.C0(0, premiumPreviewFragment.g0 - M2, null);
                        break;
                    } else {
                        View m = un9Var.getLayoutManager() != null ? premiumPreviewFragment.a.getLayoutManager().m(0) : null;
                        if (m != null && m.getTop() < 0) {
                            premiumPreviewFragment.a.C0(0, m.getTop(), null);
                            break;
                        }
                    }
                }
                break;
            case 8:
                u09 u09Var = (u09) obj;
                if (i == 1) {
                    u09Var.o3 = true;
                }
                if (i == 0) {
                    for (int i4 = 0; i4 < recyclerView.getChildCount(); i4++) {
                        g29 g29Var2 = (g29) u09Var.getChildAt(i4);
                        if (g29Var == null || g29Var2.a > g29Var.a) {
                            g29Var = g29Var2;
                        }
                    }
                    if (g29Var != null) {
                        u09Var.I1(g29Var, true);
                        u09Var.o3 = false;
                        u09Var.C0(0, g29Var.getTop() - ((u09Var.getMeasuredHeight() - g29Var.getMeasuredHeight()) / 2), cn.H);
                    }
                    u09Var.J1();
                    break;
                } else {
                    cn.r(u09Var.p3);
                    break;
                }
            case 11:
                if (i == 0) {
                    ((lg9) obj).w = false;
                    break;
                }
                break;
            case 13:
                un9 un9Var2 = (un9) obj;
                boolean z = un9Var2.x2;
                if (i == 0) {
                    if (z) {
                        un9Var2.x2 = false;
                        v28.e().k(v28.m1, 512);
                    }
                } else if (!z && un9Var2.z1) {
                    un9Var2.x2 = true;
                    v28.e().k(101, 512);
                }
                if (i != 0 && un9Var2.P1 != null) {
                    i25 i25Var = un9Var2.g1;
                    if (i25Var != null) {
                        cn.r(i25Var);
                        un9Var2.g1 = null;
                    }
                    MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                    try {
                        un9Var2.O1.u(obtain);
                    } catch (Exception e) {
                        rk4.g(e, true);
                    }
                    un9Var2.P1.onTouchEvent(obtain);
                    obtain.recycle();
                    View view2 = un9Var2.P1;
                    un9Var2.s1(view2, 0.0f, 0.0f, false);
                    un9Var2.P1 = null;
                    un9Var2.v1(view2, null);
                    un9Var2.R1 = false;
                }
                lo9 lo9Var = un9Var2.c1;
                if (lo9Var != null) {
                    lo9Var.a(recyclerView, i);
                }
                boolean z2 = i == 1 || i == 2;
                un9Var2.M1 = z2;
                if (z2) {
                    un9Var2.N1 = true;
                    break;
                }
                break;
            case 15:
                if (i == 0) {
                    zt9 zt9Var = (zt9) obj;
                    if (zt9Var.h != null) {
                        int h = (zi0.h(zt9Var.J) - zt9Var.J) - ((a.getCurrentActionBarHeight() - cn.M(46.0f)) / 2);
                        float f2 = zt9Var.H;
                        if (f2 > 0.0f) {
                            float f3 = h;
                            if (f2 < f3) {
                                int round = f2 > f3 / 2.0f ? Math.round(f3 - f2) : -Math.round(f2);
                                if (round != 0) {
                                    zt9Var.h.D0(round, v28.d3, k93.h);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            case 17:
                if (i == 1) {
                    cn.x1(((ru9) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 19:
                gda gdaVar = (gda) obj;
                if (i == 1) {
                    cn.x1(gdaVar.J.getCurrentFocus());
                }
                gdaVar.a();
                break;
            case 20:
                if (i == 0) {
                    cja cjaVar = (cja) obj;
                    if (cjaVar.c2) {
                        cjaVar.c2 = false;
                        break;
                    }
                }
                break;
            case 23:
                if (i == 1) {
                    cn.x1(((fka) obj).S1.getEditText());
                    break;
                }
                break;
            case 24:
                mla mlaVar = (mla) obj;
                if (i == 0) {
                    mlaVar.c0 = true;
                    mlaVar.invalidate();
                }
                if (i == 1) {
                    mlaVar.c0 = false;
                    lr lrVar = mlaVar.d;
                    ValueAnimator valueAnimator = (ValueAnimator) lrVar.c;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        ((ValueAnimator) lrVar.c).cancel();
                        lrVar.c = null;
                    }
                    cn.x1(mlaVar);
                    break;
                }
                break;
            case 25:
                if (i == 0) {
                    rta rtaVar = (rta) obj;
                    if (rtaVar.I != null) {
                        c4b c4bVar = rtaVar.d;
                        if (c4bVar == null || !c4bVar.x()) {
                            float f4 = rtaVar.b0;
                            if (f4 > 0.0f && f4 < 1.0f) {
                                ptc ptcVar = rtaVar.c;
                                if (f4 >= 0.5f) {
                                    ptcVar.C0(0, (int) (-(rtaVar.d0 - rtaVar.c0)), k93.h);
                                    break;
                                } else {
                                    ptcVar.C0(0, (int) Math.ceil(rtaVar.c0 - rtaVar.e0), k93.h);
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
    /* JADX WARN: Removed duplicated region for block: B:18:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008b  */
    @Override // lo9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(RecyclerView recyclerView, int i, int i2) {
        ts5 ts5Var;
        ox3 ox3Var;
        bn9 bn9Var;
        float f;
        Object[] objArr;
        float y;
        int measuredHeight;
        byte b = this.a;
        boolean z = true;
        Object obj = this.b;
        switch (b) {
            case 0:
                bk7 bk7Var = (bk7) obj;
                int K0 = bk7Var.h.K0();
                int abs = K0 != -1 ? Math.abs(bk7Var.h.M0() - K0) + 1 : 0;
                int b2 = recyclerView.getAdapter().b();
                if (abs > 0 && !bk7Var.Z && !bk7Var.I && !bk7Var.y.isEmpty() && K0 + abs >= b2 - 5 && bk7Var.H) {
                    bk7Var.o0();
                    break;
                }
                break;
            case 2:
                u08 u08Var = (u08) obj;
                if (!u08Var.r && !u08Var.s && u08Var.w && u08Var.a.i3.M0() >= u08Var.a.j3.H.size() - 6) {
                    u08Var.m0(false);
                    break;
                }
                break;
            case 4:
                gp8 gp8Var = (gp8) obj;
                if (gp8Var.N == null) {
                    int K02 = gp8Var.Q.K0();
                    int abs2 = K02 == -1 ? 0 : Math.abs(gp8Var.Q.M0() - K02) + 1;
                    if (abs2 > 0 && K02 + abs2 > gp8Var.Q.A() - 2 && !gp8Var.r && !gp8Var.s) {
                        gp8Var.p0(gp8Var.w, gp8Var.x, gp8Var.a, true);
                        break;
                    }
                }
                break;
            case 5:
                xx8 xx8Var = (xx8) obj;
                if (i2 != 0 && (ts5Var = xx8Var.h) != null) {
                    ts5Var.a();
                }
                cyb cybVar = xx8Var.U;
                if (cybVar != null && cybVar.s) {
                    ayb delegate = cybVar.getDelegate();
                    if (delegate instanceof ay8) {
                        t7c t7cVar = xx8Var.c;
                        View I = t7cVar.I((ay8) delegate);
                        vo9 W = I != null ? t7cVar.W(I) : null;
                        if (W != null) {
                            View view = W.a;
                            int direction = xx8Var.U.getDirection();
                            cyb cybVar2 = xx8Var.U;
                            if (direction == 0) {
                                cybVar2.setTranslationY((view.getY() - cn.M(166.0f)) + view.getMeasuredHeight());
                            } else {
                                cybVar2.setTranslationY(view.getY());
                            }
                            bi6 bi6Var = xx8Var.d;
                            if (!bi6Var.c.e(view) || !bi6Var.d.e(view)) {
                                xx8Var.U.f();
                                break;
                            }
                        } else {
                            xx8Var.U.f();
                            break;
                        }
                    } else {
                        xx8Var.U.f();
                        break;
                    }
                }
                break;
            case 6:
                xy8 xy8Var = (xy8) obj;
                if (xy8Var.k1.getChildCount() > 0) {
                    xy8Var.C0();
                    break;
                }
                break;
            case 7:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                premiumPreviewFragment.h0.invalidate();
                if (Build.VERSION.SDK_INT >= 31 && (ox3Var = premiumPreviewFragment.A0) != null) {
                    ox3Var.f(i, i2);
                    premiumPreviewFragment.v0();
                    break;
                }
                break;
            case 8:
                u09 u09Var = (u09) obj;
                if (recyclerView.getScrollState() == 1) {
                    u09Var.I1(null, true);
                }
                u09Var.invalidate();
                break;
            case 9:
                ((PrivacyControlActivity) obj).X0();
                break;
            case 10:
                a49 a49Var = (a49) obj;
                if (!a49Var.getMessagesController().E0) {
                    int abs3 = Math.abs(a49Var.b.M0() - a49Var.b.K0()) + 1;
                    int b3 = recyclerView.getAdapter().b();
                    if (abs3 > 0 && a49Var.b.M0() >= b3 - 10) {
                        a49Var.getMessagesController().H0(false);
                        break;
                    }
                }
                break;
            case 11:
                lg9 lg9Var = (lg9) obj;
                if (!lg9Var.w) {
                    lg9Var.h.a(lg9Var.f(lg9Var.c()), true);
                    break;
                }
                break;
            case 12:
                bl9 bl9Var = (bl9) obj;
                ew ewVar = bl9Var.b;
                int[] iArr = bl9Var.j0;
                if (recyclerView.getChildCount() > 2) {
                    recyclerView.getLocationInWindow(iArr);
                    int i3 = iArr[0];
                    View childAt = recyclerView.getChildAt(0);
                    childAt.getLocationInWindow(iArr);
                    float min = ((1.0f - Math.min(1.0f, (-Math.min(iArr[0] - i3, 0.0f)) / childAt.getWidth())) * 0.39999998f) + 0.6f;
                    if (Float.isNaN(min)) {
                        min = 1.0f;
                    }
                    if (childAt instanceof zk9) {
                        ((zk9) childAt).h = min;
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
                    if (childAt2 instanceof zk9) {
                        ((zk9) childAt2).h = min2;
                    } else {
                        childAt2.setScaleX(min2);
                        childAt2.setScaleY(min2);
                    }
                }
                for (int i4 = 1; i4 < ewVar.getChildCount() - 1; i4++) {
                    View childAt3 = ewVar.getChildAt(i4);
                    if (childAt3 instanceof zk9) {
                        ((zk9) childAt3).h = 1.0f;
                    } else {
                        childAt3.setScaleX(1.0f);
                        childAt3.setScaleY(1.0f);
                    }
                }
                bl9Var.invalidate();
                break;
            case 13:
                un9 un9Var = (un9) obj;
                Rect rect = un9Var.I1;
                lo9 lo9Var = un9Var.c1;
                if (lo9Var != null) {
                    lo9Var.b(recyclerView, i, i2);
                }
                if (un9Var.G1 != -1) {
                    rect.offset(-i, -i2);
                    k3a k3aVar = un9Var.F1;
                    if (k3aVar != null) {
                        k3aVar.setBounds(rect);
                    }
                    un9Var.invalidate();
                } else {
                    rect.setEmpty();
                }
                un9Var.S0(false);
                if (i2 != 0 && (bn9Var = un9Var.h1) != null) {
                    bn9Var.c();
                }
                fn9 fn9Var = un9Var.W1;
                if (fn9Var != null) {
                    un9Var.l1(fn9Var, 700, false);
                    break;
                }
                break;
            case 14:
                fs9 fs9Var = (fs9) obj;
                fs9Var.e.invalidate();
                gs9 gs9Var = fs9Var.w;
                int i5 = gs9.u1;
                gs9Var.b.invalidate();
                break;
            case 15:
                zt9 zt9Var = (zt9) obj;
                if (zt9Var.p0()) {
                    zt9Var.d.q(false);
                }
                zt9Var.H0();
                break;
            case 16:
                ((yt9) obj).U0();
                break;
            case 18:
                ((ig9) obj).run();
                break;
            case 20:
                cja cjaVar = (cja) obj;
                cjaVar.a1();
                if (cjaVar.m1.M1 && !cjaVar.c2) {
                    cn.x1(cjaVar.b);
                    break;
                }
                break;
            case 21:
                sja sjaVar = (sja) obj;
                if (sjaVar.V0()) {
                    sjaVar.S1.a();
                    break;
                }
                break;
            case 22:
                ((vja) obj).U0();
                break;
            case 24:
                mla mlaVar = (mla) obj;
                mlaVar.a();
                mlaVar.invalidate();
                break;
            case 25:
                rta rtaVar = (rta) obj;
                rtaVar.w0(false, true);
                rtaVar.x0();
                if (rtaVar.c.M1) {
                    cn.x1(rtaVar.fragmentView);
                    break;
                }
                break;
            case 26:
                ((x1b) obj).A0();
                break;
            case 27:
                s2b s2bVar = (s2b) obj;
                if (recyclerView == s2bVar.K) {
                    s2bVar.V += i2;
                }
                if (s2bVar.T == null && s2bVar.U == 0) {
                    s2bVar.C();
                    break;
                }
                break;
            case 28:
                ((g9b) obj).R1.W();
                break;
            case 29:
                q9b q9bVar = (q9b) obj;
                View view2 = q9bVar.k2;
                FrameLayout frameLayout = q9bVar.f2;
                un9 un9Var2 = q9bVar.m1;
                for (int childCount = un9Var2.getChildCount() - 1; childCount >= 0; childCount--) {
                    View childAt4 = un9Var2.getChildAt(childCount);
                    int U = RecyclerView.U(childAt4);
                    if (U >= 0) {
                        if (U == 2) {
                            y = childAt4.getY();
                            measuredHeight = frameLayout.getMeasuredHeight();
                        } else if (U == 1) {
                            f = childAt4.getY();
                            objArr = true;
                            float height = frameLayout.getHeight() + f;
                            if (objArr != false && height >= 0.0f) {
                                z = false;
                            }
                            if (q9bVar.p2 != z) {
                                q9bVar.p2 = z;
                                if (z) {
                                    view2.setVisibility(0);
                                }
                                view2.animate().alpha(z ? 1.0f : 0.0f).setDuration(200L).withEndAction(new mj8((byte) 13, (Object) q9bVar, z)).start();
                            }
                            q9bVar.D1 = f <= 0.0f ? 0 : cn.M(6.0f);
                            frameLayout.setVisibility(objArr == true ? 0 : 8);
                            frameLayout.setTranslationY(f);
                            break;
                        } else if (U == 0) {
                            y = childAt4.getY();
                            measuredHeight = frameLayout.getMeasuredHeight();
                        }
                        f = y - measuredHeight;
                        objArr = true;
                        float height2 = frameLayout.getHeight() + f;
                        if (objArr != false) {
                            z = false;
                        }
                        if (q9bVar.p2 != z) {
                        }
                        q9bVar.D1 = f <= 0.0f ? 0 : cn.M(6.0f);
                        frameLayout.setVisibility(objArr == true ? 0 : 8);
                        frameLayout.setTranslationY(f);
                    }
                }
                f = 0.0f;
                objArr = false;
                float height22 = frameLayout.getHeight() + f;
                if (objArr != false) {
                }
                if (q9bVar.p2 != z) {
                }
                q9bVar.D1 = f <= 0.0f ? 0 : cn.M(6.0f);
                frameLayout.setVisibility(objArr == true ? 0 : 8);
                frameLayout.setTranslationY(f);
        }
    }

    private final void c(RecyclerView recyclerView, int i) {
    }

    private final void d(RecyclerView recyclerView, int i) {
    }

    private final void e(RecyclerView recyclerView, int i, int i2) {
    }
}
