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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class wr7 extends ue9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wr7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ue9
    public final void a(RecyclerView recyclerView, int i) {
        md9 md9Var;
        a aVar;
        byte b = this.a;
        zs8 zs8Var = null;
        Object obj = this.b;
        switch (b) {
            case 1:
                if (i == 1) {
                    ul.v1(((NotificationsCustomSettingsActivity) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 2:
                if (i == 1) {
                    ul.v1(((zf8) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 4:
                rp8 rp8Var = (rp8) obj;
                lp8 lp8Var = rp8Var.h1;
                if (i == 0) {
                    int M = ul.M(13.0f);
                    int i2 = rp8Var.u1;
                    int i3 = rp8Var.r0;
                    if (((i2 - i3) - M) + i3 < a.getCurrentActionBarHeight() && lp8Var.canScrollVertically(1) && (md9Var = (md9) lp8Var.L(0)) != null) {
                        View view = md9Var.a;
                        if (view.getTop() > ul.M(7.0f)) {
                            lp8Var.A0(0, view.getTop() - ul.M(7.0f), null);
                            break;
                        }
                    }
                }
                break;
            case 5:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                if (i == 0) {
                    aVar = ((e) premiumPreviewFragment).actionBar;
                    int M2 = ul.M(16.0f) + aVar.getBottom();
                    float f = premiumPreviewFragment.g0;
                    ce9 ce9Var = premiumPreviewFragment.a;
                    if (f > 0.5f) {
                        ce9Var.A0(0, premiumPreviewFragment.d0 - M2, null);
                        break;
                    } else {
                        View m = ce9Var.getLayoutManager() != null ? premiumPreviewFragment.a.getLayoutManager().m(0) : null;
                        if (m != null && m.getTop() < 0) {
                            premiumPreviewFragment.a.A0(0, m.getTop(), null);
                            break;
                        }
                    }
                }
                break;
            case 6:
                nr8 nr8Var = (nr8) obj;
                if (i == 1) {
                    nr8Var.m3 = true;
                }
                if (i == 0) {
                    for (int i4 = 0; i4 < recyclerView.getChildCount(); i4++) {
                        zs8 zs8Var2 = (zs8) nr8Var.getChildAt(i4);
                        if (zs8Var == null || zs8Var2.a > zs8Var.a) {
                            zs8Var = zs8Var2;
                        }
                    }
                    if (zs8Var != null) {
                        nr8Var.G1(zs8Var, true);
                        nr8Var.m3 = false;
                        nr8Var.A0(0, zs8Var.getTop() - ((nr8Var.getMeasuredHeight() - zs8Var.getMeasuredHeight()) / 2), ul.H);
                    }
                    nr8Var.H1();
                    break;
                } else {
                    ul.r(nr8Var.n3);
                    break;
                }
                break;
            case 9:
                if (i == 0) {
                    ((s69) obj).w = false;
                    break;
                }
                break;
            case 11:
                ce9 ce9Var2 = (ce9) obj;
                boolean z = ce9Var2.u2;
                if (i == 0) {
                    if (z) {
                        ce9Var2.u2 = false;
                        yt7.e().k(yt7.m1, 512);
                    }
                } else if (!z && ce9Var2.w1) {
                    ce9Var2.u2 = true;
                    yt7.e().k(101, 512);
                }
                if (i != 0 && ce9Var2.M1 != null) {
                    iw4 iw4Var = ce9Var2.d1;
                    if (iw4Var != null) {
                        ul.r(iw4Var);
                        ce9Var2.d1 = null;
                    }
                    MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                    try {
                        ce9Var2.L1.G(obtain);
                    } catch (Exception e) {
                        if4.g(e, true);
                    }
                    ce9Var2.M1.onTouchEvent(obtain);
                    obtain.recycle();
                    View view2 = ce9Var2.M1;
                    ce9Var2.r1(view2, 0.0f, 0.0f, false);
                    ce9Var2.M1 = null;
                    ce9Var2.u1(view2, null);
                    ce9Var2.O1 = false;
                }
                ue9 ue9Var = ce9Var2.Z0;
                if (ue9Var != null) {
                    ue9Var.a(recyclerView, i);
                }
                boolean z2 = i == 1 || i == 2;
                ce9Var2.J1 = z2;
                if (z2) {
                    ce9Var2.K1 = true;
                    break;
                }
                break;
            case 15:
                if (i == 1) {
                    ul.v1(((gl9) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 17:
                c3a c3aVar = (c3a) obj;
                if (i == 1) {
                    ul.v1(c3aVar.G.getCurrentFocus());
                }
                c3aVar.a();
                break;
            case 18:
                if (i == 0) {
                    v8a v8aVar = (v8a) obj;
                    if (v8aVar.Z1) {
                        v8aVar.Z1 = false;
                        break;
                    }
                }
                break;
            case 21:
                if (i == 1) {
                    ul.v1(((w9a) obj).P1.getEditText());
                    break;
                }
                break;
            case 22:
                cba cbaVar = (cba) obj;
                if (i == 0) {
                    cbaVar.W = true;
                    cbaVar.invalidate();
                }
                if (i == 1) {
                    cbaVar.W = false;
                    cq cqVar = cbaVar.d;
                    ValueAnimator valueAnimator = (ValueAnimator) cqVar.c;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        ((ValueAnimator) cqVar.c).cancel();
                        cqVar.c = null;
                    }
                    ul.v1(cbaVar);
                    break;
                }
                break;
            case 23:
                if (i == 0) {
                    yia yiaVar = (yia) obj;
                    if (yiaVar.F != null) {
                        hta htaVar = yiaVar.d;
                        if (htaVar == null || !htaVar.x()) {
                            float f2 = yiaVar.Y;
                            if (f2 > 0.0f && f2 < 1.0f) {
                                mhc mhcVar = yiaVar.c;
                                if (f2 >= 0.5f) {
                                    mhcVar.A0(0, (int) (-(yiaVar.a0 - yiaVar.Z)), n63.h);
                                    break;
                                } else {
                                    mhcVar.A0(0, (int) Math.ceil(yiaVar.Z - yiaVar.b0), n63.h);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0024, code lost:
    
        if (r10.M() != false) goto L9;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ae  */
    @Override // ue9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(RecyclerView recyclerView, int i, int i2) {
        vk5 vk5Var;
        at3 at3Var;
        jd9 jd9Var;
        float f;
        Object[] objArr;
        float y;
        int measuredHeight;
        ata ataVar;
        byte b = this.a;
        boolean z = true;
        boolean z2 = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                yr7 yr7Var = (yr7) obj;
                if (!yr7Var.r && !yr7Var.s && yr7Var.w && yr7Var.a.g3.M0() >= yr7Var.a.h3.E.size() - 6) {
                    yr7Var.f0(false);
                    break;
                }
                break;
            case 2:
                zf8 zf8Var = (zf8) obj;
                if (zf8Var.K == null) {
                    int K0 = zf8Var.N.K0();
                    int abs = K0 == -1 ? 0 : Math.abs(zf8Var.N.M0() - K0) + 1;
                    if (abs > 0 && K0 + abs > zf8Var.N.A() - 2 && !zf8Var.r && !zf8Var.s) {
                        zf8Var.i0(zf8Var.w, zf8Var.x, zf8Var.a, true);
                        break;
                    }
                }
                break;
            case 3:
                qo8 qo8Var = (qo8) obj;
                if (i2 != 0 && (vk5Var = qo8Var.h) != null) {
                    vk5Var.a();
                }
                rmb rmbVar = qo8Var.R;
                if (rmbVar != null && rmbVar.s) {
                    pmb delegate = rmbVar.getDelegate();
                    if (delegate instanceof to8) {
                        iwb iwbVar = qo8Var.c;
                        View G = iwbVar.G((to8) delegate);
                        ef9 U = G != null ? iwbVar.U(G) : null;
                        if (U != null) {
                            View view = U.a;
                            int direction = qo8Var.R.getDirection();
                            rmb rmbVar2 = qo8Var.R;
                            if (direction == 0) {
                                rmbVar2.setTranslationY((view.getY() - ul.M(166.0f)) + view.getMeasuredHeight());
                            } else {
                                rmbVar2.setTranslationY(view.getY());
                            }
                            l96 l96Var = qo8Var.d;
                            if (!l96Var.c.d(view) || !l96Var.d.d(view)) {
                                qo8Var.R.f();
                                break;
                            }
                        } else {
                            qo8Var.R.f();
                            break;
                        }
                    } else {
                        qo8Var.R.f();
                        break;
                    }
                }
                break;
            case 4:
                rp8 rp8Var = (rp8) obj;
                if (rp8Var.h1.getChildCount() > 0) {
                    rp8Var.B0();
                    break;
                }
                break;
            case 5:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                premiumPreviewFragment.e0.invalidate();
                if (Build.VERSION.SDK_INT >= 31 && (at3Var = premiumPreviewFragment.x0) != null) {
                    at3Var.f(i, i2);
                    premiumPreviewFragment.n0();
                    break;
                }
                break;
            case 6:
                nr8 nr8Var = (nr8) obj;
                if (recyclerView.getScrollState() == 1) {
                    nr8Var.G1(null, true);
                }
                nr8Var.invalidate();
                break;
            case 7:
                ((PrivacyControlActivity) obj).P0();
                break;
            case 8:
                su8 su8Var = (su8) obj;
                if (!su8Var.getMessagesController().B0) {
                    int abs2 = Math.abs(su8Var.b.M0() - su8Var.b.K0()) + 1;
                    int b2 = recyclerView.getAdapter().b();
                    if (abs2 > 0 && su8Var.b.M0() >= b2 - 10) {
                        su8Var.getMessagesController().F0(false);
                        break;
                    }
                }
                break;
            case 9:
                s69 s69Var = (s69) obj;
                if (!s69Var.w) {
                    s69Var.h.a(s69Var.f(s69Var.c()), true);
                    break;
                }
                break;
            case 10:
                ib9 ib9Var = (ib9) obj;
                xu xuVar = ib9Var.b;
                int[] iArr = ib9Var.g0;
                if (recyclerView.getChildCount() > 2) {
                    recyclerView.getLocationInWindow(iArr);
                    int i3 = iArr[0];
                    View childAt = recyclerView.getChildAt(0);
                    childAt.getLocationInWindow(iArr);
                    float min = ((1.0f - Math.min(1.0f, (-Math.min(iArr[0] - i3, 0.0f)) / childAt.getWidth())) * 0.39999998f) + 0.6f;
                    if (Float.isNaN(min)) {
                        min = 1.0f;
                    }
                    if (childAt instanceof gb9) {
                        ((gb9) childAt).h = min;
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
                    if (childAt2 instanceof gb9) {
                        ((gb9) childAt2).h = min2;
                    } else {
                        childAt2.setScaleX(min2);
                        childAt2.setScaleY(min2);
                    }
                }
                for (int i4 = 1; i4 < xuVar.getChildCount() - 1; i4++) {
                    View childAt3 = xuVar.getChildAt(i4);
                    if (childAt3 instanceof gb9) {
                        ((gb9) childAt3).h = 1.0f;
                    } else {
                        childAt3.setScaleX(1.0f);
                        childAt3.setScaleY(1.0f);
                    }
                }
                ib9Var.invalidate();
                break;
            case 11:
                ce9 ce9Var = (ce9) obj;
                Rect rect = ce9Var.F1;
                ue9 ue9Var = ce9Var.Z0;
                if (ue9Var != null) {
                    ue9Var.b(recyclerView, i, i2);
                }
                if (ce9Var.D1 != -1) {
                    rect.offset(-i, -i2);
                    kg0 kg0Var = ce9Var.C1;
                    if (kg0Var != null) {
                        kg0Var.setBounds(rect);
                    }
                    ce9Var.invalidate();
                } else {
                    rect.setEmpty();
                }
                ce9Var.Q0(false);
                if (i2 != 0 && (jd9Var = ce9Var.e1) != null) {
                    jd9Var.c();
                }
                nd9 nd9Var = ce9Var.T1;
                if (nd9Var != null) {
                    ce9Var.k1(nd9Var, 700, false);
                    break;
                }
                break;
            case 12:
                ni9 ni9Var = (ni9) obj;
                ni9Var.e.invalidate();
                oi9 oi9Var = ni9Var.w;
                int i5 = oi9.r1;
                oi9Var.b.invalidate();
                break;
            case 13:
                pk9 pk9Var = (pk9) obj;
                if (pk9Var.b0()) {
                    pk9Var.e.o(false);
                    break;
                }
                break;
            case 14:
                ((ok9) obj).T0();
                break;
            case 16:
                ((ic8) obj).run();
                break;
            case 18:
                v8a v8aVar = (v8a) obj;
                v8aVar.Z0();
                if (v8aVar.j1.J1 && !v8aVar.Z1) {
                    ul.v1(v8aVar.b);
                    break;
                }
                break;
            case 19:
                k9a k9aVar = (k9a) obj;
                if (k9aVar.U0()) {
                    k9aVar.P1.a();
                    break;
                }
                break;
            case 20:
                ((n9a) obj).T0();
                break;
            case 22:
                cba cbaVar = (cba) obj;
                cbaVar.a();
                cbaVar.invalidate();
                break;
            case 23:
                yia yiaVar = (yia) obj;
                yiaVar.o0(false, true);
                yiaVar.p0();
                if (yiaVar.c.J1) {
                    ul.v1(yiaVar.fragmentView);
                    break;
                }
                break;
            case 24:
                ((nra) obj).z0();
                break;
            case 25:
                gsa gsaVar = (gsa) obj;
                if (recyclerView == gsaVar.H) {
                    gsaVar.S += i2;
                }
                if (gsaVar.Q == null && gsaVar.R == 0) {
                    gsaVar.C();
                    break;
                }
                break;
            case 26:
                ((kya) obj).O1.W();
                break;
            case 27:
                vya vyaVar = (vya) obj;
                View view2 = vyaVar.h2;
                FrameLayout frameLayout = vyaVar.c2;
                ce9 ce9Var2 = vyaVar.j1;
                for (int childCount = ce9Var2.getChildCount() - 1; childCount >= 0; childCount--) {
                    View childAt4 = ce9Var2.getChildAt(childCount);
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
                                z = false;
                            }
                            if (vyaVar.m2 != z) {
                                vyaVar.m2 = z;
                                if (z) {
                                    view2.setVisibility(0);
                                }
                                view2.animate().alpha(z ? 1.0f : 0.0f).setDuration(200L).withEndAction(new ga8((byte) 14, (Object) vyaVar, z)).start();
                            }
                            vyaVar.A1 = f <= 0.0f ? 0 : ul.M(6.0f);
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
                            z = false;
                        }
                        if (vyaVar.m2 != z) {
                        }
                        vyaVar.A1 = f <= 0.0f ? 0 : ul.M(6.0f);
                        frameLayout.setVisibility(objArr == true ? 0 : 8);
                        frameLayout.setTranslationY(f);
                    }
                }
                f = 0.0f;
                objArr = false;
                float height22 = frameLayout.getHeight() + f;
                if (objArr != false) {
                }
                if (vyaVar.m2 != z) {
                }
                vyaVar.A1 = f <= 0.0f ? 0 : ul.M(6.0f);
                frameLayout.setVisibility(objArr == true ? 0 : 8);
                frameLayout.setTranslationY(f);
            case 28:
                ((m2b) obj).P1.c();
                break;
            case 29:
                c7b c7bVar = (c7b) obj;
                in0 in0Var = c7bVar.Y;
                if (!c7bVar.c.canScrollVertically(-1)) {
                    ataVar = ((e) c7bVar).simpleActionBar;
                    break;
                }
                z2 = true;
                in0Var.a(z2, true);
                break;
        }
    }

    private final void c(RecyclerView recyclerView, int i) {
    }

    private final void d(RecyclerView recyclerView, int i, int i2) {
    }
}
