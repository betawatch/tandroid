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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class vt7 extends oc9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ vt7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // oc9
    public final void a(RecyclerView recyclerView, int i) {
        db9 db9Var;
        a aVar;
        byte b = this.a;
        tq8 tq8Var = null;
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
                    gl.u1(((td8) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 3:
                ln8 ln8Var = (ln8) obj;
                fn8 fn8Var = ln8Var.h1;
                if (i == 0) {
                    int M = gl.M(13.0f);
                    int i2 = ln8Var.u1;
                    int i3 = ln8Var.r0;
                    if (((i2 - i3) - M) + i3 < a.getCurrentActionBarHeight() && fn8Var.canScrollVertically(1) && (db9Var = (db9) fn8Var.L(0)) != null) {
                        View view = db9Var.a;
                        if (view.getTop() > gl.M(7.0f)) {
                            fn8Var.A0(0, view.getTop() - gl.M(7.0f), null);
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
                    tb9 tb9Var = premiumPreviewFragment.a;
                    if (f > 0.5f) {
                        tb9Var.A0(0, premiumPreviewFragment.d0 - M2, null);
                        break;
                    } else {
                        View m = tb9Var.getLayoutManager() != null ? premiumPreviewFragment.a.getLayoutManager().m(0) : null;
                        if (m != null && m.getTop() < 0) {
                            premiumPreviewFragment.a.A0(0, m.getTop(), null);
                            break;
                        }
                    }
                }
                break;
            case 5:
                hp8 hp8Var = (hp8) obj;
                if (i == 1) {
                    hp8Var.l3 = true;
                }
                if (i == 0) {
                    for (int i4 = 0; i4 < recyclerView.getChildCount(); i4++) {
                        tq8 tq8Var2 = (tq8) hp8Var.getChildAt(i4);
                        if (tq8Var == null || tq8Var2.a > tq8Var.a) {
                            tq8Var = tq8Var2;
                        }
                    }
                    if (tq8Var != null) {
                        hp8Var.F1(tq8Var, true);
                        hp8Var.l3 = false;
                        hp8Var.A0(0, tq8Var.getTop() - ((hp8Var.getMeasuredHeight() - tq8Var.getMeasuredHeight()) / 2), gl.H);
                    }
                    hp8Var.G1();
                    break;
                } else {
                    gl.r(hp8Var.m3);
                    break;
                }
                break;
            case 8:
                if (i == 0) {
                    ((h49) obj).w = false;
                    break;
                }
                break;
            case 10:
                tb9 tb9Var2 = (tb9) obj;
                boolean z = tb9Var2.u2;
                if (i == 0) {
                    if (z) {
                        tb9Var2.u2 = false;
                        nr7.e().k(100, 512);
                    }
                } else if (!z && tb9Var2.w1) {
                    tb9Var2.u2 = true;
                    nr7.e().k(99, 512);
                }
                if (i != 0 && tb9Var2.M1 != null) {
                    bv4 bv4Var = tb9Var2.d1;
                    if (bv4Var != null) {
                        gl.r(bv4Var);
                        tb9Var2.d1 = null;
                    }
                    MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                    try {
                        tb9Var2.L1.W(obtain);
                    } catch (Exception e) {
                        ae4.g(e, true);
                    }
                    tb9Var2.M1.onTouchEvent(obtain);
                    obtain.recycle();
                    View view2 = tb9Var2.M1;
                    tb9Var2.q1(view2, 0.0f, 0.0f, false);
                    tb9Var2.M1 = null;
                    tb9Var2.t1(view2, null);
                    tb9Var2.O1 = false;
                }
                oc9 oc9Var = tb9Var2.Z0;
                if (oc9Var != null) {
                    oc9Var.a(recyclerView, i);
                }
                boolean z2 = i == 1 || i == 2;
                tb9Var2.J1 = z2;
                if (z2) {
                    tb9Var2.K1 = true;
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
                t0a t0aVar = (t0a) obj;
                if (i == 1) {
                    gl.u1(t0aVar.G.getCurrentFocus());
                }
                t0aVar.a();
                break;
            case 17:
                if (i == 0) {
                    l6a l6aVar = (l6a) obj;
                    if (l6aVar.Z1) {
                        l6aVar.Z1 = false;
                        break;
                    }
                }
                break;
            case 20:
                if (i == 1) {
                    gl.u1(((o7a) obj).P1.getEditText());
                    break;
                }
                break;
            case 21:
                u8a u8aVar = (u8a) obj;
                if (i == 0) {
                    u8aVar.W = true;
                    u8aVar.invalidate();
                }
                if (i == 1) {
                    u8aVar.W = false;
                    jp jpVar = u8aVar.d;
                    ValueAnimator valueAnimator = (ValueAnimator) jpVar.c;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        ((ValueAnimator) jpVar.c).cancel();
                        jpVar.c = null;
                    }
                    gl.u1(u8aVar);
                    break;
                }
                break;
            case 22:
                if (i == 0) {
                    qga qgaVar = (qga) obj;
                    if (qgaVar.F != null) {
                        rqa rqaVar = qgaVar.d;
                        if (rqaVar == null || !rqaVar.x()) {
                            float f2 = qgaVar.Y;
                            if (f2 > 0.0f && f2 < 1.0f) {
                                tec tecVar = qgaVar.c;
                                if (f2 >= 0.5f) {
                                    tecVar.A0(0, (int) (-(qgaVar.a0 - qgaVar.Z)), q53.h);
                                    break;
                                } else {
                                    tecVar.A0(0, (int) Math.ceil(qgaVar.Z - qgaVar.b0), q53.h);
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
    @Override // oc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(RecyclerView recyclerView, int i, int i2) {
        mj5 mj5Var;
        bs3 bs3Var;
        ab9 ab9Var;
        float f;
        Object[] objArr;
        float y;
        int measuredHeight;
        kqa kqaVar;
        byte b = this.a;
        boolean z = false;
        boolean z2 = true;
        Object obj = this.b;
        switch (b) {
            case 1:
                td8 td8Var = (td8) obj;
                if (td8Var.K == null) {
                    int K0 = td8Var.N.K0();
                    int abs = K0 == -1 ? 0 : Math.abs(td8Var.N.M0() - K0) + 1;
                    if (abs > 0 && K0 + abs > td8Var.N.A() - 2 && !td8Var.r && !td8Var.s) {
                        td8Var.h0(td8Var.w, td8Var.x, td8Var.a, true);
                        break;
                    }
                }
                break;
            case 2:
                lm8 lm8Var = (lm8) obj;
                if (i2 != 0 && (mj5Var = lm8Var.h) != null) {
                    mj5Var.a();
                }
                ckb ckbVar = lm8Var.R;
                if (ckbVar != null && ckbVar.s) {
                    akb delegate = ckbVar.getDelegate();
                    if (delegate instanceof om8) {
                        stb stbVar = lm8Var.c;
                        View G = stbVar.G((om8) delegate);
                        yc9 U = G != null ? stbVar.U(G) : null;
                        if (U != null) {
                            View view = U.a;
                            int direction = lm8Var.R.getDirection();
                            ckb ckbVar2 = lm8Var.R;
                            if (direction == 0) {
                                ckbVar2.setTranslationY((view.getY() - gl.M(166.0f)) + view.getMeasuredHeight());
                            } else {
                                ckbVar2.setTranslationY(view.getY());
                            }
                            b86 b86Var = lm8Var.d;
                            if (!b86Var.c.i(view) || !b86Var.d.i(view)) {
                                lm8Var.R.f();
                                break;
                            }
                        } else {
                            lm8Var.R.f();
                            break;
                        }
                    } else {
                        lm8Var.R.f();
                        break;
                    }
                }
                break;
            case 3:
                ln8 ln8Var = (ln8) obj;
                if (ln8Var.h1.getChildCount() > 0) {
                    ln8Var.B0();
                    break;
                }
                break;
            case 4:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                premiumPreviewFragment.e0.invalidate();
                if (Build.VERSION.SDK_INT >= 31 && (bs3Var = premiumPreviewFragment.x0) != null) {
                    bs3Var.f(i, i2);
                    premiumPreviewFragment.m0();
                    break;
                }
                break;
            case 5:
                hp8 hp8Var = (hp8) obj;
                if (recyclerView.getScrollState() == 1) {
                    hp8Var.F1(null, true);
                }
                hp8Var.invalidate();
                break;
            case 6:
                ((PrivacyControlActivity) obj).O0();
                break;
            case 7:
                ns8 ns8Var = (ns8) obj;
                if (!ns8Var.getMessagesController().z0) {
                    int abs2 = Math.abs(ns8Var.b.M0() - ns8Var.b.K0()) + 1;
                    int b2 = recyclerView.getAdapter().b();
                    if (abs2 > 0 && ns8Var.b.M0() >= b2 - 10) {
                        ns8Var.getMessagesController().F0(false);
                        break;
                    }
                }
                break;
            case 8:
                h49 h49Var = (h49) obj;
                if (!h49Var.w) {
                    h49Var.h.a(h49Var.f(h49Var.c()), true);
                    break;
                }
                break;
            case 9:
                y89 y89Var = (y89) obj;
                eu euVar = y89Var.b;
                int[] iArr = y89Var.g0;
                if (recyclerView.getChildCount() > 2) {
                    recyclerView.getLocationInWindow(iArr);
                    int i3 = iArr[0];
                    View childAt = recyclerView.getChildAt(0);
                    childAt.getLocationInWindow(iArr);
                    float min = ((1.0f - Math.min(1.0f, (-Math.min(iArr[0] - i3, 0.0f)) / childAt.getWidth())) * 0.39999998f) + 0.6f;
                    if (Float.isNaN(min)) {
                        min = 1.0f;
                    }
                    if (childAt instanceof w89) {
                        ((w89) childAt).h = min;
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
                    if (childAt2 instanceof w89) {
                        ((w89) childAt2).h = min2;
                    } else {
                        childAt2.setScaleX(min2);
                        childAt2.setScaleY(min2);
                    }
                }
                for (int i4 = 1; i4 < euVar.getChildCount() - 1; i4++) {
                    View childAt3 = euVar.getChildAt(i4);
                    if (childAt3 instanceof w89) {
                        ((w89) childAt3).h = 1.0f;
                    } else {
                        childAt3.setScaleX(1.0f);
                        childAt3.setScaleY(1.0f);
                    }
                }
                y89Var.invalidate();
                break;
            case 10:
                tb9 tb9Var = (tb9) obj;
                Rect rect = tb9Var.F1;
                oc9 oc9Var = tb9Var.Z0;
                if (oc9Var != null) {
                    oc9Var.b(recyclerView, i, i2);
                }
                if (tb9Var.D1 != -1) {
                    rect.offset(-i, -i2);
                    rf0 rf0Var = tb9Var.C1;
                    if (rf0Var != null) {
                        rf0Var.setBounds(rect);
                    }
                    tb9Var.invalidate();
                } else {
                    rect.setEmpty();
                }
                tb9Var.P0(false);
                if (i2 != 0 && (ab9Var = tb9Var.e1) != null) {
                    ab9Var.c();
                }
                eb9 eb9Var = tb9Var.T1;
                if (eb9Var != null) {
                    tb9Var.j1(eb9Var, 700, false);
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
                if (ii9Var.a0()) {
                    ii9Var.e.o(false);
                    break;
                }
                break;
            case 13:
                ((hi9) obj).T0();
                break;
            case 15:
                ((pa8) obj).run();
                break;
            case 17:
                l6a l6aVar = (l6a) obj;
                l6aVar.Z0();
                if (l6aVar.j1.J1 && !l6aVar.Z1) {
                    gl.u1(l6aVar.b);
                    break;
                }
                break;
            case 18:
                c7a c7aVar = (c7a) obj;
                if (c7aVar.U0()) {
                    c7aVar.P1.a();
                    break;
                }
                break;
            case 19:
                ((f7a) obj).T0();
                break;
            case 21:
                u8a u8aVar = (u8a) obj;
                u8aVar.a();
                u8aVar.invalidate();
                break;
            case 22:
                qga qgaVar = (qga) obj;
                qgaVar.n0(false, true);
                qgaVar.o0();
                if (qgaVar.c.J1) {
                    gl.u1(qgaVar.fragmentView);
                    break;
                }
                break;
            case 23:
                ((dpa) obj).z0();
                break;
            case 24:
                wpa wpaVar = (wpa) obj;
                if (recyclerView == wpaVar.H) {
                    wpaVar.S += i2;
                }
                if (wpaVar.Q == null && wpaVar.R == 0) {
                    wpaVar.C();
                    break;
                }
                break;
            case 25:
                ((uva) obj).O1.W();
                break;
            case 26:
                ewa ewaVar = (ewa) obj;
                View view2 = ewaVar.h2;
                FrameLayout frameLayout = ewaVar.c2;
                tb9 tb9Var2 = ewaVar.j1;
                for (int childCount = tb9Var2.getChildCount() - 1; childCount >= 0; childCount--) {
                    View childAt4 = tb9Var2.getChildAt(childCount);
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
                            if (ewaVar.m2 != z2) {
                                ewaVar.m2 = z2;
                                if (z2) {
                                    view2.setVisibility(0);
                                }
                                view2.animate().alpha(z2 ? 1.0f : 0.0f).setDuration(200L).withEndAction(new a88((byte) 17, (Object) ewaVar, z2)).start();
                            }
                            ewaVar.A1 = f <= 0.0f ? 0 : gl.M(6.0f);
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
                        if (ewaVar.m2 != z2) {
                        }
                        ewaVar.A1 = f <= 0.0f ? 0 : gl.M(6.0f);
                        frameLayout.setVisibility(objArr == true ? 0 : 8);
                        frameLayout.setTranslationY(f);
                    }
                }
                f = 0.0f;
                objArr = false;
                float height22 = frameLayout.getHeight() + f;
                if (objArr != false) {
                }
                if (ewaVar.m2 != z2) {
                }
                ewaVar.A1 = f <= 0.0f ? 0 : gl.M(6.0f);
                frameLayout.setVisibility(objArr == true ? 0 : 8);
                frameLayout.setTranslationY(f);
            case 27:
                ((wza) obj).P1.c();
                break;
            case 28:
                l4b l4bVar = (l4b) obj;
                qm0 qm0Var = l4bVar.Y;
                if (!l4bVar.c.canScrollVertically(-1)) {
                    kqaVar = ((e) l4bVar).simpleActionBar;
                    break;
                }
                z = true;
                qm0Var.a(z, true);
                break;
            case 29:
                i4b i4bVar = (i4b) obj;
                tec tecVar = i4bVar.a;
                if (tecVar.canScrollVertically(1)) {
                    for (int i6 = 0; i6 < tecVar.getChildCount(); i6++) {
                        if (!(tecVar.getChildAt(i6) instanceof sm4)) {
                        }
                    }
                    break;
                }
                i4bVar.h.run();
                break;
        }
    }

    private final void c(RecyclerView recyclerView, int i) {
    }

    private final void d(RecyclerView recyclerView, int i, int i2) {
    }
}
