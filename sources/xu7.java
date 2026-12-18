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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class xu7 extends sn9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xu7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // sn9
    public final void a(RecyclerView recyclerView, int i) {
        lm9 lm9Var;
        a aVar;
        byte b = this.a;
        t19 t19Var = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (i == 1) {
                    cm.w1(((zu7) obj).S1.getEditText());
                    break;
                }
                break;
            case 2:
                if (i == 1) {
                    cm.w1(((NotificationsCustomSettingsActivity) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 3:
                if (i == 1) {
                    cm.w1(((so8) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 5:
                jy8 jy8Var = (jy8) obj;
                dy8 dy8Var = jy8Var.k1;
                if (i == 0) {
                    int M = cm.M(13.0f);
                    int i2 = jy8Var.x1;
                    int i3 = jy8Var.u0;
                    if (((i2 - i3) - M) + i3 < a.getCurrentActionBarHeight() && dy8Var.canScrollVertically(1) && (lm9Var = (lm9) dy8Var.N(0)) != null) {
                        View view = lm9Var.a;
                        if (view.getTop() > cm.M(7.0f)) {
                            dy8Var.C0(0, view.getTop() - cm.M(7.0f), null);
                            break;
                        }
                    }
                }
                break;
            case 6:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                if (i == 0) {
                    aVar = ((e) premiumPreviewFragment).actionBar;
                    int M2 = cm.M(16.0f) + aVar.getBottom();
                    float f = premiumPreviewFragment.j0;
                    bn9 bn9Var = premiumPreviewFragment.a;
                    if (f > 0.5f) {
                        bn9Var.C0(0, premiumPreviewFragment.g0 - M2, null);
                        break;
                    } else {
                        View m = bn9Var.getLayoutManager() != null ? premiumPreviewFragment.a.getLayoutManager().m(0) : null;
                        if (m != null && m.getTop() < 0) {
                            premiumPreviewFragment.a.C0(0, m.getTop(), null);
                            break;
                        }
                    }
                }
                break;
            case 7:
                g09 g09Var = (g09) obj;
                if (i == 1) {
                    g09Var.p3 = true;
                }
                if (i == 0) {
                    for (int i4 = 0; i4 < recyclerView.getChildCount(); i4++) {
                        t19 t19Var2 = (t19) g09Var.getChildAt(i4);
                        if (t19Var == null || t19Var2.a > t19Var.a) {
                            t19Var = t19Var2;
                        }
                    }
                    if (t19Var != null) {
                        g09Var.G1(t19Var, true);
                        g09Var.p3 = false;
                        g09Var.C0(0, t19Var.getTop() - ((g09Var.getMeasuredHeight() - t19Var.getMeasuredHeight()) / 2), cm.H);
                    }
                    g09Var.H1();
                    break;
                } else {
                    cm.r(g09Var.q3);
                    break;
                }
            case 10:
                if (i == 0) {
                    ((rf9) obj).w = false;
                    break;
                }
                break;
            case 12:
                bn9 bn9Var2 = (bn9) obj;
                boolean z = bn9Var2.x2;
                if (i == 0) {
                    if (z) {
                        bn9Var2.x2 = false;
                        v18.e().k(v18.m1, 512);
                    }
                } else if (!z && bn9Var2.z1) {
                    bn9Var2.x2 = true;
                    v18.e().k(101, 512);
                }
                if (i != 0 && bn9Var2.P1 != null) {
                    f15 f15Var = bn9Var2.g1;
                    if (f15Var != null) {
                        cm.r(f15Var);
                        bn9Var2.g1 = null;
                    }
                    MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                    try {
                        bn9Var2.O1.u(obtain);
                    } catch (Exception e) {
                        pj4.g(e, true);
                    }
                    bn9Var2.P1.onTouchEvent(obtain);
                    obtain.recycle();
                    View view2 = bn9Var2.P1;
                    bn9Var2.r1(view2, 0.0f, 0.0f, false);
                    bn9Var2.P1 = null;
                    bn9Var2.u1(view2, null);
                    bn9Var2.R1 = false;
                }
                sn9 sn9Var = bn9Var2.c1;
                if (sn9Var != null) {
                    sn9Var.a(recyclerView, i);
                }
                boolean z2 = i == 1 || i == 2;
                bn9Var2.M1 = z2;
                if (z2) {
                    bn9Var2.N1 = true;
                    break;
                }
                break;
            case 14:
                if (i == 0) {
                    it9 it9Var = (it9) obj;
                    if (it9Var.h != null) {
                        int h = (zh0.h(it9Var.J) - it9Var.J) - ((a.getCurrentActionBarHeight() - cm.M(46.0f)) / 2);
                        float f2 = it9Var.H;
                        if (f2 > 0.0f) {
                            float f3 = h;
                            if (f2 < f3) {
                                int round = f2 > f3 / 2.0f ? Math.round(f3 - f2) : -Math.round(f2);
                                if (round != 0) {
                                    it9Var.h.D0(round, v18.d3, i83.h);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            case 16:
                if (i == 1) {
                    cm.w1(((au9) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 18:
                rca rcaVar = (rca) obj;
                if (i == 1) {
                    cm.w1(rcaVar.J.getCurrentFocus());
                }
                rcaVar.a();
                break;
            case 19:
                if (i == 0) {
                    mia miaVar = (mia) obj;
                    if (miaVar.c2) {
                        miaVar.c2 = false;
                        break;
                    }
                }
                break;
            case 22:
                if (i == 1) {
                    cm.w1(((nja) obj).S1.getEditText());
                    break;
                }
                break;
            case 23:
                uka ukaVar = (uka) obj;
                if (i == 0) {
                    ukaVar.c0 = true;
                    ukaVar.invalidate();
                }
                if (i == 1) {
                    ukaVar.c0 = false;
                    lq lqVar = ukaVar.d;
                    ValueAnimator valueAnimator = (ValueAnimator) lqVar.c;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        ((ValueAnimator) lqVar.c).cancel();
                        lqVar.c = null;
                    }
                    cm.w1(ukaVar);
                    break;
                }
                break;
            case 24:
                if (i == 0) {
                    ata ataVar = (ata) obj;
                    if (ataVar.I != null) {
                        g3b g3bVar = ataVar.d;
                        if (g3bVar == null || !g3bVar.x()) {
                            float f4 = ataVar.c0;
                            if (f4 > 0.0f && f4 < 1.0f) {
                                qsc qscVar = ataVar.c;
                                if (f4 >= 0.5f) {
                                    qscVar.C0(0, (int) (-(ataVar.e0 - ataVar.d0)), i83.h);
                                    break;
                                } else {
                                    qscVar.C0(0, (int) Math.ceil(ataVar.d0 - ataVar.f0), i83.h);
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
    @Override // sn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(RecyclerView recyclerView, int i, int i2) {
        qr5 qr5Var;
        jw3 jw3Var;
        im9 im9Var;
        float f;
        Object[] objArr;
        float y;
        int measuredHeight;
        byte b = this.a;
        boolean z = true;
        Object obj = this.b;
        switch (b) {
            case 1:
                vz7 vz7Var = (vz7) obj;
                if (!vz7Var.r && !vz7Var.s && vz7Var.w && vz7Var.a.j3.M0() >= vz7Var.a.k3.H.size() - 6) {
                    vz7Var.m0(false);
                    break;
                }
                break;
            case 3:
                so8 so8Var = (so8) obj;
                if (so8Var.N == null) {
                    int K0 = so8Var.Q.K0();
                    int abs = K0 == -1 ? 0 : Math.abs(so8Var.Q.M0() - K0) + 1;
                    if (abs > 0 && K0 + abs > so8Var.Q.A() - 2 && !so8Var.r && !so8Var.s) {
                        so8Var.p0(so8Var.w, so8Var.x, so8Var.a, true);
                        break;
                    }
                }
                break;
            case 4:
                kx8 kx8Var = (kx8) obj;
                if (i2 != 0 && (qr5Var = kx8Var.h) != null) {
                    qr5Var.a();
                }
                gxb gxbVar = kx8Var.U;
                if (gxbVar != null && gxbVar.s) {
                    exb delegate = gxbVar.getDelegate();
                    if (delegate instanceof nx8) {
                        a7c a7cVar = kx8Var.c;
                        View I = a7cVar.I((nx8) delegate);
                        co9 W = I != null ? a7cVar.W(I) : null;
                        if (W != null) {
                            View view = W.a;
                            int direction = kx8Var.U.getDirection();
                            gxb gxbVar2 = kx8Var.U;
                            if (direction == 0) {
                                gxbVar2.setTranslationY((view.getY() - cm.M(166.0f)) + view.getMeasuredHeight());
                            } else {
                                gxbVar2.setTranslationY(view.getY());
                            }
                            ug6 ug6Var = kx8Var.d;
                            if (!ug6Var.c.e(view) || !ug6Var.d.e(view)) {
                                kx8Var.U.f();
                                break;
                            }
                        } else {
                            kx8Var.U.f();
                            break;
                        }
                    } else {
                        kx8Var.U.f();
                        break;
                    }
                }
                break;
            case 5:
                jy8 jy8Var = (jy8) obj;
                if (jy8Var.k1.getChildCount() > 0) {
                    jy8Var.B0();
                    break;
                }
                break;
            case 6:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                premiumPreviewFragment.h0.invalidate();
                if (Build.VERSION.SDK_INT >= 31 && (jw3Var = premiumPreviewFragment.A0) != null) {
                    jw3Var.f(i, i2);
                    premiumPreviewFragment.u0();
                    break;
                }
                break;
            case 7:
                g09 g09Var = (g09) obj;
                if (recyclerView.getScrollState() == 1) {
                    g09Var.G1(null, true);
                }
                g09Var.invalidate();
                break;
            case 8:
                ((PrivacyControlActivity) obj).X0();
                break;
            case 9:
                m39 m39Var = (m39) obj;
                if (!m39Var.getMessagesController().E0) {
                    int abs2 = Math.abs(m39Var.b.M0() - m39Var.b.K0()) + 1;
                    int b2 = recyclerView.getAdapter().b();
                    if (abs2 > 0 && m39Var.b.M0() >= b2 - 10) {
                        m39Var.getMessagesController().F0(false);
                        break;
                    }
                }
                break;
            case 10:
                rf9 rf9Var = (rf9) obj;
                if (!rf9Var.w) {
                    rf9Var.h.a(rf9Var.f(rf9Var.c()), true);
                    break;
                }
                break;
            case 11:
                hk9 hk9Var = (hk9) obj;
                ev evVar = hk9Var.b;
                int[] iArr = hk9Var.j0;
                if (recyclerView.getChildCount() > 2) {
                    recyclerView.getLocationInWindow(iArr);
                    int i3 = iArr[0];
                    View childAt = recyclerView.getChildAt(0);
                    childAt.getLocationInWindow(iArr);
                    float min = ((1.0f - Math.min(1.0f, (-Math.min(iArr[0] - i3, 0.0f)) / childAt.getWidth())) * 0.39999998f) + 0.6f;
                    if (Float.isNaN(min)) {
                        min = 1.0f;
                    }
                    if (childAt instanceof fk9) {
                        ((fk9) childAt).h = min;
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
                    if (childAt2 instanceof fk9) {
                        ((fk9) childAt2).h = min2;
                    } else {
                        childAt2.setScaleX(min2);
                        childAt2.setScaleY(min2);
                    }
                }
                for (int i4 = 1; i4 < evVar.getChildCount() - 1; i4++) {
                    View childAt3 = evVar.getChildAt(i4);
                    if (childAt3 instanceof fk9) {
                        ((fk9) childAt3).h = 1.0f;
                    } else {
                        childAt3.setScaleX(1.0f);
                        childAt3.setScaleY(1.0f);
                    }
                }
                hk9Var.invalidate();
                break;
            case 12:
                bn9 bn9Var = (bn9) obj;
                Rect rect = bn9Var.I1;
                sn9 sn9Var = bn9Var.c1;
                if (sn9Var != null) {
                    sn9Var.b(recyclerView, i, i2);
                }
                if (bn9Var.G1 != -1) {
                    rect.offset(-i, -i2);
                    w2a w2aVar = bn9Var.F1;
                    if (w2aVar != null) {
                        w2aVar.setBounds(rect);
                    }
                    bn9Var.invalidate();
                } else {
                    rect.setEmpty();
                }
                bn9Var.R0(false);
                if (i2 != 0 && (im9Var = bn9Var.h1) != null) {
                    im9Var.c();
                }
                mm9 mm9Var = bn9Var.W1;
                if (mm9Var != null) {
                    bn9Var.k1(mm9Var, 700, false);
                    break;
                }
                break;
            case 13:
                nr9 nr9Var = (nr9) obj;
                nr9Var.e.invalidate();
                or9 or9Var = nr9Var.w;
                int i5 = or9.u1;
                or9Var.b.invalidate();
                break;
            case 14:
                it9 it9Var = (it9) obj;
                if (it9Var.q0()) {
                    it9Var.d.q(false);
                }
                it9Var.J0();
                break;
            case 15:
                ((ht9) obj).T0();
                break;
            case 17:
                ((es9) obj).run();
                break;
            case 19:
                mia miaVar = (mia) obj;
                miaVar.Z0();
                if (miaVar.m1.M1 && !miaVar.c2) {
                    cm.w1(miaVar.b);
                    break;
                }
                break;
            case 20:
                bja bjaVar = (bja) obj;
                if (bjaVar.U0()) {
                    bjaVar.S1.a();
                    break;
                }
                break;
            case 21:
                ((eja) obj).T0();
                break;
            case 23:
                uka ukaVar = (uka) obj;
                ukaVar.a();
                ukaVar.invalidate();
                break;
            case 24:
                ata ataVar = (ata) obj;
                ataVar.v0(false, true);
                ataVar.w0();
                if (ataVar.c.M1) {
                    cm.w1(ataVar.fragmentView);
                    break;
                }
                break;
            case 25:
                ((j1b) obj).y0();
                break;
            case 26:
                e2b e2bVar = (e2b) obj;
                if (recyclerView == e2bVar.K) {
                    e2bVar.V += i2;
                }
                if (e2bVar.T == null && e2bVar.U == 0) {
                    e2bVar.C();
                    break;
                }
                break;
            case 27:
                ((j8b) obj).R1.W();
                break;
            case 28:
                t8b t8bVar = (t8b) obj;
                View view2 = t8bVar.k2;
                FrameLayout frameLayout = t8bVar.f2;
                bn9 bn9Var2 = t8bVar.m1;
                for (int childCount = bn9Var2.getChildCount() - 1; childCount >= 0; childCount--) {
                    View childAt4 = bn9Var2.getChildAt(childCount);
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
                            if (t8bVar.p2 != z) {
                                t8bVar.p2 = z;
                                if (z) {
                                    view2.setVisibility(0);
                                }
                                view2.animate().alpha(z ? 1.0f : 0.0f).setDuration(200L).withEndAction(new lb8((byte) 14, (Object) t8bVar, z)).start();
                            }
                            t8bVar.D1 = f <= 0.0f ? 0 : cm.M(6.0f);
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
                        if (t8bVar.p2 != z) {
                        }
                        t8bVar.D1 = f <= 0.0f ? 0 : cm.M(6.0f);
                        frameLayout.setVisibility(objArr == true ? 0 : 8);
                        frameLayout.setTranslationY(f);
                    }
                }
                f = 0.0f;
                objArr = false;
                float height22 = frameLayout.getHeight() + f;
                if (objArr != false) {
                }
                if (t8bVar.p2 != z) {
                }
                t8bVar.D1 = f <= 0.0f ? 0 : cm.M(6.0f);
                frameLayout.setVisibility(objArr == true ? 0 : 8);
                frameLayout.setTranslationY(f);
            case 29:
                ((pcb) obj).S1.c();
                break;
        }
    }

    private final void c(RecyclerView recyclerView, int i) {
    }

    private final void d(RecyclerView recyclerView, int i, int i2) {
    }
}
