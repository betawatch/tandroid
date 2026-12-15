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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class zo7 extends ug9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zo7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ug9
    public final void a(RecyclerView recyclerView, int i) {
        nf9 nf9Var;
        a aVar;
        byte b = this.a;
        yu8 yu8Var = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (i == 1) {
                    bm.w1(((bp7) obj).P1.getEditText());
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
                    bm.w1(((zh8) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 5:
                pr8 pr8Var = (pr8) obj;
                jr8 jr8Var = pr8Var.h1;
                if (i == 0) {
                    int M = bm.M(13.0f);
                    int i2 = pr8Var.u1;
                    int i3 = pr8Var.r0;
                    if (((i2 - i3) - M) + i3 < a.getCurrentActionBarHeight() && jr8Var.canScrollVertically(1) && (nf9Var = (nf9) jr8Var.M(0)) != null) {
                        View view = nf9Var.a;
                        if (view.getTop() > bm.M(7.0f)) {
                            jr8Var.B0(0, view.getTop() - bm.M(7.0f), null);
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
                    dg9 dg9Var = premiumPreviewFragment.a;
                    if (f > 0.5f) {
                        dg9Var.B0(0, premiumPreviewFragment.d0 - M2, null);
                        break;
                    } else {
                        View m = dg9Var.getLayoutManager() != null ? premiumPreviewFragment.a.getLayoutManager().m(0) : null;
                        if (m != null && m.getTop() < 0) {
                            premiumPreviewFragment.a.B0(0, m.getTop(), null);
                            break;
                        }
                    }
                }
                break;
            case 7:
                lt8 lt8Var = (lt8) obj;
                if (i == 1) {
                    lt8Var.m3 = true;
                }
                if (i == 0) {
                    for (int i4 = 0; i4 < recyclerView.getChildCount(); i4++) {
                        yu8 yu8Var2 = (yu8) lt8Var.getChildAt(i4);
                        if (yu8Var == null || yu8Var2.a > yu8Var.a) {
                            yu8Var = yu8Var2;
                        }
                    }
                    if (yu8Var != null) {
                        lt8Var.G1(yu8Var, true);
                        lt8Var.m3 = false;
                        lt8Var.B0(0, yu8Var.getTop() - ((lt8Var.getMeasuredHeight() - yu8Var.getMeasuredHeight()) / 2), bm.H);
                    }
                    lt8Var.H1();
                    break;
                } else {
                    bm.r(lt8Var.n3);
                    break;
                }
            case 10:
                if (i == 0) {
                    ((t89) obj).w = false;
                    break;
                }
                break;
            case 12:
                dg9 dg9Var2 = (dg9) obj;
                boolean z = dg9Var2.u2;
                if (i == 0) {
                    if (z) {
                        dg9Var2.u2 = false;
                        rv7.e().k(rv7.m1, 512);
                    }
                } else if (!z && dg9Var2.w1) {
                    dg9Var2.u2 = true;
                    rv7.e().k(101, 512);
                }
                if (i != 0 && dg9Var2.M1 != null) {
                    ax4 ax4Var = dg9Var2.d1;
                    if (ax4Var != null) {
                        bm.r(ax4Var);
                        dg9Var2.d1 = null;
                    }
                    MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                    try {
                        dg9Var2.L1.y(obtain);
                    } catch (Exception e) {
                        bg4.g(e, true);
                    }
                    dg9Var2.M1.onTouchEvent(obtain);
                    obtain.recycle();
                    View view2 = dg9Var2.M1;
                    dg9Var2.r1(view2, 0.0f, 0.0f, false);
                    dg9Var2.M1 = null;
                    dg9Var2.u1(view2, null);
                    dg9Var2.O1 = false;
                }
                ug9 ug9Var = dg9Var2.Z0;
                if (ug9Var != null) {
                    ug9Var.a(recyclerView, i);
                }
                boolean z2 = i == 1 || i == 2;
                dg9Var2.J1 = z2;
                if (z2) {
                    dg9Var2.K1 = true;
                    break;
                }
                break;
            case 14:
                if (i == 0) {
                    hm9 hm9Var = (hm9) obj;
                    if (hm9Var.h != null) {
                        int h = (oh0.h(hm9Var.G) - hm9Var.G) - ((a.getCurrentActionBarHeight() - bm.M(46.0f)) / 2);
                        float f2 = hm9Var.E;
                        if (f2 > 0.0f) {
                            float f3 = h;
                            if (f2 < f3) {
                                int round = f2 > f3 / 2.0f ? Math.round(f3 - f2) : -Math.round(f2);
                                if (round != 0) {
                                    hm9Var.h.C0(round, rv7.d3, f73.h);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            case 16:
                if (i == 1) {
                    bm.w1(((ym9) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 18:
                x4a x4aVar = (x4a) obj;
                if (i == 1) {
                    bm.w1(x4aVar.G.getCurrentFocus());
                }
                x4aVar.a();
                break;
            case 19:
                if (i == 0) {
                    qaa qaaVar = (qaa) obj;
                    if (qaaVar.Z1) {
                        qaaVar.Z1 = false;
                        break;
                    }
                }
                break;
            case 22:
                if (i == 1) {
                    bm.w1(((rba) obj).P1.getEditText());
                    break;
                }
                break;
            case 23:
                xca xcaVar = (xca) obj;
                if (i == 0) {
                    xcaVar.W = true;
                    xcaVar.invalidate();
                }
                if (i == 1) {
                    xcaVar.W = false;
                    kq kqVar = xcaVar.d;
                    ValueAnimator valueAnimator = (ValueAnimator) kqVar.c;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        ((ValueAnimator) kqVar.c).cancel();
                        kqVar.c = null;
                    }
                    bm.w1(xcaVar);
                    break;
                }
                break;
            case 24:
                if (i == 0) {
                    zka zkaVar = (zka) obj;
                    if (zkaVar.F != null) {
                        iva ivaVar = zkaVar.d;
                        if (ivaVar == null || !ivaVar.x()) {
                            float f4 = zkaVar.Z;
                            if (f4 > 0.0f && f4 < 1.0f) {
                                wjc wjcVar = zkaVar.c;
                                if (f4 >= 0.5f) {
                                    wjcVar.B0(0, (int) (-(zkaVar.b0 - zkaVar.a0)), f73.h);
                                    break;
                                } else {
                                    wjcVar.B0(0, (int) Math.ceil(zkaVar.a0 - zkaVar.c0), f73.h);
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
    @Override // ug9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(RecyclerView recyclerView, int i, int i2) {
        vm5 vm5Var;
        st3 st3Var;
        kf9 kf9Var;
        float f;
        Object[] objArr;
        float y;
        int measuredHeight;
        byte b = this.a;
        boolean z = true;
        Object obj = this.b;
        switch (b) {
            case 1:
                st7 st7Var = (st7) obj;
                if (!st7Var.r && !st7Var.s && st7Var.w && st7Var.a.g3.M0() >= st7Var.a.h3.E.size() - 6) {
                    st7Var.g0(false);
                    break;
                }
                break;
            case 3:
                zh8 zh8Var = (zh8) obj;
                if (zh8Var.K == null) {
                    int K0 = zh8Var.N.K0();
                    int abs = K0 == -1 ? 0 : Math.abs(zh8Var.N.M0() - K0) + 1;
                    if (abs > 0 && K0 + abs > zh8Var.N.A() - 2 && !zh8Var.r && !zh8Var.s) {
                        zh8Var.j0(zh8Var.w, zh8Var.x, zh8Var.a, true);
                        break;
                    }
                }
                break;
            case 4:
                qq8 qq8Var = (qq8) obj;
                if (i2 != 0 && (vm5Var = qq8Var.h) != null) {
                    vm5Var.a();
                }
                bpb bpbVar = qq8Var.R;
                if (bpbVar != null && bpbVar.s) {
                    zob delegate = bpbVar.getDelegate();
                    if (delegate instanceof tq8) {
                        syb sybVar = qq8Var.c;
                        View H = sybVar.H((tq8) delegate);
                        eh9 V = H != null ? sybVar.V(H) : null;
                        if (V != null) {
                            View view = V.a;
                            int direction = qq8Var.R.getDirection();
                            bpb bpbVar2 = qq8Var.R;
                            if (direction == 0) {
                                bpbVar2.setTranslationY((view.getY() - bm.M(166.0f)) + view.getMeasuredHeight());
                            } else {
                                bpbVar2.setTranslationY(view.getY());
                            }
                            nb6 nb6Var = qq8Var.d;
                            if (!nb6Var.c.e(view) || !nb6Var.d.e(view)) {
                                qq8Var.R.f();
                                break;
                            }
                        } else {
                            qq8Var.R.f();
                            break;
                        }
                    } else {
                        qq8Var.R.f();
                        break;
                    }
                }
                break;
            case 5:
                pr8 pr8Var = (pr8) obj;
                if (pr8Var.h1.getChildCount() > 0) {
                    pr8Var.B0();
                    break;
                }
                break;
            case 6:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                premiumPreviewFragment.e0.invalidate();
                if (Build.VERSION.SDK_INT >= 31 && (st3Var = premiumPreviewFragment.x0) != null) {
                    st3Var.f(i, i2);
                    premiumPreviewFragment.o0();
                    break;
                }
                break;
            case 7:
                lt8 lt8Var = (lt8) obj;
                if (recyclerView.getScrollState() == 1) {
                    lt8Var.G1(null, true);
                }
                lt8Var.invalidate();
                break;
            case 8:
                ((PrivacyControlActivity) obj).Q0();
                break;
            case 9:
                qw8 qw8Var = (qw8) obj;
                if (!qw8Var.getMessagesController().B0) {
                    int abs2 = Math.abs(qw8Var.b.M0() - qw8Var.b.K0()) + 1;
                    int b2 = recyclerView.getAdapter().b();
                    if (abs2 > 0 && qw8Var.b.M0() >= b2 - 10) {
                        qw8Var.getMessagesController().F0(false);
                        break;
                    }
                }
                break;
            case 10:
                t89 t89Var = (t89) obj;
                if (!t89Var.w) {
                    t89Var.h.a(t89Var.f(t89Var.c()), true);
                    break;
                }
                break;
            case 11:
                jd9 jd9Var = (jd9) obj;
                wc9 wc9Var = jd9Var.b;
                int[] iArr = jd9Var.g0;
                if (recyclerView.getChildCount() > 2) {
                    recyclerView.getLocationInWindow(iArr);
                    int i3 = iArr[0];
                    View childAt = recyclerView.getChildAt(0);
                    childAt.getLocationInWindow(iArr);
                    float min = ((1.0f - Math.min(1.0f, (-Math.min(iArr[0] - i3, 0.0f)) / childAt.getWidth())) * 0.39999998f) + 0.6f;
                    if (Float.isNaN(min)) {
                        min = 1.0f;
                    }
                    if (childAt instanceof hd9) {
                        ((hd9) childAt).h = min;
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
                    if (childAt2 instanceof hd9) {
                        ((hd9) childAt2).h = min2;
                    } else {
                        childAt2.setScaleX(min2);
                        childAt2.setScaleY(min2);
                    }
                }
                for (int i4 = 1; i4 < wc9Var.getChildCount() - 1; i4++) {
                    View childAt3 = wc9Var.getChildAt(i4);
                    if (childAt3 instanceof hd9) {
                        ((hd9) childAt3).h = 1.0f;
                    } else {
                        childAt3.setScaleX(1.0f);
                        childAt3.setScaleY(1.0f);
                    }
                }
                jd9Var.invalidate();
                break;
            case 12:
                dg9 dg9Var = (dg9) obj;
                Rect rect = dg9Var.F1;
                ug9 ug9Var = dg9Var.Z0;
                if (ug9Var != null) {
                    ug9Var.b(recyclerView, i, i2);
                }
                if (dg9Var.D1 != -1) {
                    rect.offset(-i, -i2);
                    wv9 wv9Var = dg9Var.C1;
                    if (wv9Var != null) {
                        wv9Var.setBounds(rect);
                    }
                    dg9Var.invalidate();
                } else {
                    rect.setEmpty();
                }
                dg9Var.R0(false);
                if (i2 != 0 && (kf9Var = dg9Var.e1) != null) {
                    kf9Var.c();
                }
                of9 of9Var = dg9Var.T1;
                if (of9Var != null) {
                    dg9Var.k1(of9Var, 700, false);
                    break;
                }
                break;
            case 13:
                nk9 nk9Var = (nk9) obj;
                nk9Var.e.invalidate();
                ok9 ok9Var = nk9Var.w;
                int i5 = ok9.r1;
                ok9Var.b.invalidate();
                break;
            case 14:
                hm9 hm9Var = (hm9) obj;
                if (hm9Var.j0()) {
                    hm9Var.d.q(false);
                }
                hm9Var.z0();
                break;
            case 15:
                ((gm9) obj).T0();
                break;
            case 17:
                ((ua8) obj).run();
                break;
            case 19:
                qaa qaaVar = (qaa) obj;
                qaaVar.Z0();
                if (qaaVar.j1.J1 && !qaaVar.Z1) {
                    bm.w1(qaaVar.b);
                    break;
                }
                break;
            case 20:
                fba fbaVar = (fba) obj;
                if (fbaVar.U0()) {
                    fbaVar.P1.a();
                    break;
                }
                break;
            case 21:
                ((iba) obj).T0();
                break;
            case 23:
                xca xcaVar = (xca) obj;
                xcaVar.a();
                xcaVar.invalidate();
                break;
            case 24:
                zka zkaVar = (zka) obj;
                zkaVar.p0(false, true);
                zkaVar.q0();
                if (zkaVar.c.J1) {
                    bm.w1(zkaVar.fragmentView);
                    break;
                }
                break;
            case 25:
                ((nta) obj).z0();
                break;
            case 26:
                hua huaVar = (hua) obj;
                if (recyclerView == huaVar.H) {
                    huaVar.S += i2;
                }
                if (huaVar.Q == null && huaVar.R == 0) {
                    huaVar.C();
                    break;
                }
                break;
            case 27:
                ((n0b) obj).O1.W();
                break;
            case 28:
                x0b x0bVar = (x0b) obj;
                View view2 = x0bVar.h2;
                FrameLayout frameLayout = x0bVar.c2;
                dg9 dg9Var2 = x0bVar.j1;
                for (int childCount = dg9Var2.getChildCount() - 1; childCount >= 0; childCount--) {
                    View childAt4 = dg9Var2.getChildAt(childCount);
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
                            if (x0bVar.m2 != z) {
                                x0bVar.m2 = z;
                                if (z) {
                                    view2.setVisibility(0);
                                }
                                view2.animate().alpha(z ? 1.0f : 0.0f).setDuration(200L).withEndAction(new hc8((byte) 14, (Object) x0bVar, z)).start();
                            }
                            x0bVar.A1 = f <= 0.0f ? 0 : bm.M(6.0f);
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
                        if (x0bVar.m2 != z) {
                        }
                        x0bVar.A1 = f <= 0.0f ? 0 : bm.M(6.0f);
                        frameLayout.setVisibility(objArr == true ? 0 : 8);
                        frameLayout.setTranslationY(f);
                    }
                }
                f = 0.0f;
                objArr = false;
                float height22 = frameLayout.getHeight() + f;
                if (objArr != false) {
                }
                if (x0bVar.m2 != z) {
                }
                x0bVar.A1 = f <= 0.0f ? 0 : bm.M(6.0f);
                frameLayout.setVisibility(objArr == true ? 0 : 8);
                frameLayout.setTranslationY(f);
            case 29:
                ((s4b) obj).P1.c();
                break;
        }
    }

    private final void c(RecyclerView recyclerView, int i) {
    }

    private final void d(RecyclerView recyclerView, int i, int i2) {
    }
}
