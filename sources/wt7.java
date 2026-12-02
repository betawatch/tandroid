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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class wt7 extends pc9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wt7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // pc9
    public final void a(RecyclerView recyclerView, int i) {
        eb9 eb9Var;
        a aVar;
        byte b = this.a;
        uq8 uq8Var = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (i == 1) {
                    gl.u1(((NotificationsCustomSettingsActivity) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 1:
                if (i == 1) {
                    gl.u1(((ud8) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 3:
                mn8 mn8Var = (mn8) obj;
                gn8 gn8Var = mn8Var.h1;
                if (i == 0) {
                    int M = gl.M(13.0f);
                    int i2 = mn8Var.u1;
                    int i3 = mn8Var.r0;
                    if (((i2 - i3) - M) + i3 < a.getCurrentActionBarHeight() && gn8Var.canScrollVertically(1) && (eb9Var = (eb9) gn8Var.L(0)) != null) {
                        View view = eb9Var.a;
                        if (view.getTop() > gl.M(7.0f)) {
                            gn8Var.A0(0, view.getTop() - gl.M(7.0f), null);
                            break;
                        }
                    }
                }
                break;
            case 4:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                if (i == 0) {
                    aVar = ((e) premiumPreviewFragment).actionBar;
                    int M2 = gl.M(16.0f) + aVar.getBottom();
                    float f = premiumPreviewFragment.g0;
                    ub9 ub9Var = premiumPreviewFragment.a;
                    if (f > 0.5f) {
                        ub9Var.A0(0, premiumPreviewFragment.d0 - M2, null);
                        break;
                    } else {
                        View m = ub9Var.getLayoutManager() != null ? premiumPreviewFragment.a.getLayoutManager().m(0) : null;
                        if (m != null && m.getTop() < 0) {
                            premiumPreviewFragment.a.A0(0, m.getTop(), null);
                            break;
                        }
                    }
                }
                break;
            case 5:
                ip8 ip8Var = (ip8) obj;
                if (i == 1) {
                    ip8Var.l3 = true;
                }
                if (i == 0) {
                    for (int i4 = 0; i4 < recyclerView.getChildCount(); i4++) {
                        uq8 uq8Var2 = (uq8) ip8Var.getChildAt(i4);
                        if (uq8Var == null || uq8Var2.a > uq8Var.a) {
                            uq8Var = uq8Var2;
                        }
                    }
                    if (uq8Var != null) {
                        ip8Var.F1(uq8Var, true);
                        ip8Var.l3 = false;
                        ip8Var.A0(0, uq8Var.getTop() - ((ip8Var.getMeasuredHeight() - uq8Var.getMeasuredHeight()) / 2), gl.H);
                    }
                    ip8Var.G1();
                    break;
                } else {
                    gl.r(ip8Var.m3);
                    break;
                }
                break;
            case 8:
                if (i == 0) {
                    ((j49) obj).w = false;
                    break;
                }
                break;
            case 10:
                ub9 ub9Var2 = (ub9) obj;
                boolean z = ub9Var2.u2;
                if (i == 0) {
                    if (z) {
                        ub9Var2.u2 = false;
                        or7.e().k(100, 512);
                    }
                } else if (!z && ub9Var2.w1) {
                    ub9Var2.u2 = true;
                    or7.e().k(99, 512);
                }
                if (i != 0 && ub9Var2.M1 != null) {
                    av4 av4Var = ub9Var2.d1;
                    if (av4Var != null) {
                        gl.r(av4Var);
                        ub9Var2.d1 = null;
                    }
                    MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                    try {
                        ub9Var2.L1.W(obtain);
                    } catch (Exception e) {
                        zd4.g(e, true);
                    }
                    ub9Var2.M1.onTouchEvent(obtain);
                    obtain.recycle();
                    View view2 = ub9Var2.M1;
                    ub9Var2.q1(view2, 0.0f, 0.0f, false);
                    ub9Var2.M1 = null;
                    ub9Var2.t1(view2, null);
                    ub9Var2.O1 = false;
                }
                pc9 pc9Var = ub9Var2.Z0;
                if (pc9Var != null) {
                    pc9Var.a(recyclerView, i);
                }
                boolean z2 = i == 1 || i == 2;
                ub9Var2.J1 = z2;
                if (z2) {
                    ub9Var2.K1 = true;
                    break;
                }
                break;
            case 14:
                if (i == 1) {
                    gl.u1(((zi9) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 16:
                v0a v0aVar = (v0a) obj;
                if (i == 1) {
                    gl.u1(v0aVar.G.getCurrentFocus());
                }
                v0aVar.a();
                break;
            case 17:
                if (i == 0) {
                    m6a m6aVar = (m6a) obj;
                    if (m6aVar.Z1) {
                        m6aVar.Z1 = false;
                        break;
                    }
                }
                break;
            case 20:
                if (i == 1) {
                    gl.u1(((p7a) obj).P1.getEditText());
                    break;
                }
                break;
            case 21:
                v8a v8aVar = (v8a) obj;
                if (i == 0) {
                    v8aVar.W = true;
                    v8aVar.invalidate();
                }
                if (i == 1) {
                    v8aVar.W = false;
                    jp jpVar = v8aVar.d;
                    ValueAnimator valueAnimator = (ValueAnimator) jpVar.c;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        ((ValueAnimator) jpVar.c).cancel();
                        jpVar.c = null;
                    }
                    gl.u1(v8aVar);
                    break;
                }
                break;
            case 22:
                if (i == 0) {
                    rga rgaVar = (rga) obj;
                    if (rgaVar.F != null) {
                        sqa sqaVar = rgaVar.d;
                        if (sqaVar == null || !sqaVar.x()) {
                            float f2 = rgaVar.Y;
                            if (f2 > 0.0f && f2 < 1.0f) {
                                vec vecVar = rgaVar.c;
                                if (f2 >= 0.5f) {
                                    vecVar.A0(0, (int) (-(rgaVar.a0 - rgaVar.Z)), q53.h);
                                    break;
                                } else {
                                    vecVar.A0(0, (int) Math.ceil(rgaVar.Z - rgaVar.b0), q53.h);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0045, code lost:
    
        if (r10.N() != false) goto L18;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00cf  */
    @Override // pc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(RecyclerView recyclerView, int i, int i2) {
        lj5 lj5Var;
        as3 as3Var;
        bb9 bb9Var;
        float f;
        Object[] objArr;
        float y;
        int measuredHeight;
        lqa lqaVar;
        byte b = this.a;
        boolean z = false;
        boolean z2 = true;
        Object obj = this.b;
        switch (b) {
            case 1:
                ud8 ud8Var = (ud8) obj;
                if (ud8Var.K == null) {
                    int K0 = ud8Var.N.K0();
                    int abs = K0 == -1 ? 0 : Math.abs(ud8Var.N.M0() - K0) + 1;
                    if (abs > 0 && K0 + abs > ud8Var.N.A() - 2 && !ud8Var.r && !ud8Var.s) {
                        ud8Var.i0(ud8Var.w, ud8Var.x, ud8Var.a, true);
                        break;
                    }
                }
                break;
            case 2:
                mm8 mm8Var = (mm8) obj;
                if (i2 != 0 && (lj5Var = mm8Var.h) != null) {
                    lj5Var.a();
                }
                dkb dkbVar = mm8Var.R;
                if (dkbVar != null && dkbVar.s) {
                    bkb delegate = dkbVar.getDelegate();
                    if (delegate instanceof pm8) {
                        utb utbVar = mm8Var.c;
                        View G = utbVar.G((pm8) delegate);
                        zc9 U = G != null ? utbVar.U(G) : null;
                        if (U != null) {
                            View view = U.a;
                            int direction = mm8Var.R.getDirection();
                            dkb dkbVar2 = mm8Var.R;
                            if (direction == 0) {
                                dkbVar2.setTranslationY((view.getY() - gl.M(166.0f)) + view.getMeasuredHeight());
                            } else {
                                dkbVar2.setTranslationY(view.getY());
                            }
                            a86 a86Var = mm8Var.d;
                            if (!a86Var.c.i(view) || !a86Var.d.i(view)) {
                                mm8Var.R.f();
                                break;
                            }
                        } else {
                            mm8Var.R.f();
                            break;
                        }
                    } else {
                        mm8Var.R.f();
                        break;
                    }
                }
                break;
            case 3:
                mn8 mn8Var = (mn8) obj;
                if (mn8Var.h1.getChildCount() > 0) {
                    mn8Var.B0();
                    break;
                }
                break;
            case 4:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                premiumPreviewFragment.e0.invalidate();
                if (Build.VERSION.SDK_INT >= 31 && (as3Var = premiumPreviewFragment.x0) != null) {
                    as3Var.f(i, i2);
                    premiumPreviewFragment.n0();
                    break;
                }
                break;
            case 5:
                ip8 ip8Var = (ip8) obj;
                if (recyclerView.getScrollState() == 1) {
                    ip8Var.F1(null, true);
                }
                ip8Var.invalidate();
                break;
            case 6:
                ((PrivacyControlActivity) obj).P0();
                break;
            case 7:
                os8 os8Var = (os8) obj;
                if (!os8Var.getMessagesController().z0) {
                    int abs2 = Math.abs(os8Var.b.M0() - os8Var.b.K0()) + 1;
                    int b2 = recyclerView.getAdapter().b();
                    if (abs2 > 0 && os8Var.b.M0() >= b2 - 10) {
                        os8Var.getMessagesController().F0(false);
                        break;
                    }
                }
                break;
            case 8:
                j49 j49Var = (j49) obj;
                if (!j49Var.w) {
                    j49Var.h.a(j49Var.f(j49Var.c()), true);
                    break;
                }
                break;
            case 9:
                a99 a99Var = (a99) obj;
                eu euVar = a99Var.b;
                int[] iArr = a99Var.g0;
                if (recyclerView.getChildCount() > 2) {
                    recyclerView.getLocationInWindow(iArr);
                    int i3 = iArr[0];
                    View childAt = recyclerView.getChildAt(0);
                    childAt.getLocationInWindow(iArr);
                    float min = ((1.0f - Math.min(1.0f, (-Math.min(iArr[0] - i3, 0.0f)) / childAt.getWidth())) * 0.39999998f) + 0.6f;
                    if (Float.isNaN(min)) {
                        min = 1.0f;
                    }
                    if (childAt instanceof y89) {
                        ((y89) childAt).h = min;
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
                    if (childAt2 instanceof y89) {
                        ((y89) childAt2).h = min2;
                    } else {
                        childAt2.setScaleX(min2);
                        childAt2.setScaleY(min2);
                    }
                }
                for (int i4 = 1; i4 < euVar.getChildCount() - 1; i4++) {
                    View childAt3 = euVar.getChildAt(i4);
                    if (childAt3 instanceof y89) {
                        ((y89) childAt3).h = 1.0f;
                    } else {
                        childAt3.setScaleX(1.0f);
                        childAt3.setScaleY(1.0f);
                    }
                }
                a99Var.invalidate();
                break;
            case 10:
                ub9 ub9Var = (ub9) obj;
                Rect rect = ub9Var.F1;
                pc9 pc9Var = ub9Var.Z0;
                if (pc9Var != null) {
                    pc9Var.b(recyclerView, i, i2);
                }
                if (ub9Var.D1 != -1) {
                    rect.offset(-i, -i2);
                    rf0 rf0Var = ub9Var.C1;
                    if (rf0Var != null) {
                        rf0Var.setBounds(rect);
                    }
                    ub9Var.invalidate();
                } else {
                    rect.setEmpty();
                }
                ub9Var.P0(false);
                if (i2 != 0 && (bb9Var = ub9Var.e1) != null) {
                    bb9Var.c();
                }
                fb9 fb9Var = ub9Var.T1;
                if (fb9Var != null) {
                    ub9Var.j1(fb9Var, 700, false);
                    break;
                }
                break;
            case 11:
                hg9 hg9Var = (hg9) obj;
                hg9Var.e.invalidate();
                ig9 ig9Var = hg9Var.w;
                int i5 = ig9.r1;
                ig9Var.b.invalidate();
                break;
            case 12:
                ii9 ii9Var = (ii9) obj;
                if (ii9Var.b0()) {
                    ii9Var.e.o(false);
                    break;
                }
                break;
            case 13:
                ((hi9) obj).T0();
                break;
            case 15:
                ((la8) obj).run();
                break;
            case 17:
                m6a m6aVar = (m6a) obj;
                m6aVar.Z0();
                if (m6aVar.j1.J1 && !m6aVar.Z1) {
                    gl.u1(m6aVar.b);
                    break;
                }
                break;
            case 18:
                d7a d7aVar = (d7a) obj;
                if (d7aVar.U0()) {
                    d7aVar.P1.a();
                    break;
                }
                break;
            case 19:
                ((g7a) obj).T0();
                break;
            case 21:
                v8a v8aVar = (v8a) obj;
                v8aVar.a();
                v8aVar.invalidate();
                break;
            case 22:
                rga rgaVar = (rga) obj;
                rgaVar.o0(false, true);
                rgaVar.p0();
                if (rgaVar.c.J1) {
                    gl.u1(rgaVar.fragmentView);
                    break;
                }
                break;
            case 23:
                ((epa) obj).z0();
                break;
            case 24:
                xpa xpaVar = (xpa) obj;
                if (recyclerView == xpaVar.H) {
                    xpaVar.S += i2;
                }
                if (xpaVar.Q == null && xpaVar.R == 0) {
                    xpaVar.C();
                    break;
                }
                break;
            case 25:
                ((vva) obj).O1.W();
                break;
            case 26:
                fwa fwaVar = (fwa) obj;
                View view2 = fwaVar.h2;
                FrameLayout frameLayout = fwaVar.c2;
                ub9 ub9Var2 = fwaVar.j1;
                for (int childCount = ub9Var2.getChildCount() - 1; childCount >= 0; childCount--) {
                    View childAt4 = ub9Var2.getChildAt(childCount);
                    int S = RecyclerView.S(childAt4);
                    if (S >= 0) {
                        if (S == 2) {
                            y = childAt4.getY();
                            measuredHeight = frameLayout.getMeasuredHeight();
                        } else if (S == 1) {
                            f = childAt4.getY();
                            objArr = true;
                            float height = frameLayout.getHeight() + f;
                            if (objArr != false && height >= 0.0f) {
                                z2 = false;
                            }
                            if (fwaVar.m2 != z2) {
                                fwaVar.m2 = z2;
                                if (z2) {
                                    view2.setVisibility(0);
                                }
                                view2.animate().alpha(z2 ? 1.0f : 0.0f).setDuration(200L).withEndAction(new b88((byte) 17, (Object) fwaVar, z2)).start();
                            }
                            fwaVar.A1 = f <= 0.0f ? 0 : gl.M(6.0f);
                            frameLayout.setVisibility(objArr == true ? 0 : 8);
                            frameLayout.setTranslationY(f);
                            break;
                        } else if (S == 0) {
                            y = childAt4.getY();
                            measuredHeight = frameLayout.getMeasuredHeight();
                        }
                        f = y - measuredHeight;
                        objArr = true;
                        float height2 = frameLayout.getHeight() + f;
                        if (objArr != false) {
                            z2 = false;
                        }
                        if (fwaVar.m2 != z2) {
                        }
                        fwaVar.A1 = f <= 0.0f ? 0 : gl.M(6.0f);
                        frameLayout.setVisibility(objArr == true ? 0 : 8);
                        frameLayout.setTranslationY(f);
                    }
                }
                f = 0.0f;
                objArr = false;
                float height22 = frameLayout.getHeight() + f;
                if (objArr != false) {
                }
                if (fwaVar.m2 != z2) {
                }
                fwaVar.A1 = f <= 0.0f ? 0 : gl.M(6.0f);
                frameLayout.setVisibility(objArr == true ? 0 : 8);
                frameLayout.setTranslationY(f);
            case 27:
                ((xza) obj).P1.c();
                break;
            case 28:
                m4b m4bVar = (m4b) obj;
                qm0 qm0Var = m4bVar.Y;
                if (!m4bVar.c.canScrollVertically(-1)) {
                    lqaVar = ((e) m4bVar).simpleActionBar;
                    break;
                }
                z = true;
                qm0Var.a(z, true);
                break;
            case 29:
                j4b j4bVar = (j4b) obj;
                vec vecVar = j4bVar.a;
                if (vecVar.canScrollVertically(1)) {
                    for (int i6 = 0; i6 < vecVar.getChildCount(); i6++) {
                        if (!(vecVar.getChildAt(i6) instanceof rm4)) {
                        }
                    }
                    break;
                }
                j4bVar.h.run();
                break;
        }
    }

    private final void c(RecyclerView recyclerView, int i) {
    }

    private final void d(RecyclerView recyclerView, int i, int i2) {
    }
}
