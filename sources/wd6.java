// default package

import android.content.Context;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class wd6 extends jpa implements mm7 {
    public final /* synthetic */ byte g0 = 1;
    public final u29 h0;
    public boolean i0;
    public final /* synthetic */ e j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wd6(yd6 yd6Var, Context context) {
        super(context, null);
        this.j0 = yd6Var;
        this.i0 = true;
        this.h0 = new u29((byte) 3);
    }

    public final void X() {
        long uptimeMillis = SystemClock.uptimeMillis();
        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
        ktc ktcVar = ((otc) this.j0).t0;
        if (ktcVar != null) {
            ktcVar.e(obtain);
        }
        super.dispatchTouchEvent(obtain);
        obtain.recycle();
    }

    /* JADX WARN: Finally extract failed */
    public final int a0(hcc hccVar, int i) {
        int[] iArr = {0};
        v6b v6bVar = new v6b(iArr, (byte) 11);
        this.i0 = true;
        hccVar.j(v6bVar);
        try {
            hccVar.scrollBy(0, i);
            ArrayList arrayList = hccVar.x0;
            if (arrayList != null) {
                arrayList.remove(v6bVar);
            }
            this.i0 = false;
            return iArr[0];
        } catch (Throwable th) {
            ArrayList arrayList2 = hccVar.x0;
            if (arrayList2 != null) {
                arrayList2.remove(v6bVar);
            }
            this.i0 = false;
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r19v2 */
    /* JADX WARN: Type inference failed for: r19v7 */
    /* JADX WARN: Type inference failed for: r19v8 */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ktc ktcVar;
        utc utcVar;
        float f;
        float f2;
        svc svcVar;
        boolean z;
        int i;
        boolean z2;
        boolean z3;
        svc svcVar2;
        float f3;
        Iterator it;
        byte b;
        switch (this.g0) {
            case 1:
                otc otcVar = (otc) this.j0;
                tvc tvcVar = otcVar.k0;
                int i2 = 1;
                if (tvcVar != null) {
                    jvc jvcVar = tvcVar.C1;
                    LinkedHashMap linkedHashMap = tvcVar.f;
                    jvc jvcVar2 = tvcVar.B1;
                    boolean z4 = false;
                    if (!tvcVar.b && ((utcVar = tvcVar.c.E) == null || !utcVar.a || tvcVar.q0 || tvcVar.r0)) {
                        if (tvcVar.b1 || tvcVar.t0 || !tvcVar.B()) {
                            z4 = tvcVar.q0;
                        } else {
                            if (tvcVar.i1) {
                                tvcVar.h0();
                            }
                            int actionMasked = motionEvent.getActionMasked();
                            if (actionMasked == 0) {
                                tvcVar.removeCallbacks(jvcVar2);
                                tvcVar.removeCallbacks(jvcVar);
                                tvcVar.h0 = null;
                                tvcVar.p0 = false;
                                tvcVar.j0 = false;
                                tvcVar.o0 = false;
                                tvcVar.n0 = false;
                                tvcVar.r0 = false;
                                tvcVar.q0 = false;
                                tvcVar.w0 = motionEvent.getPointerId(0);
                                float x = motionEvent.getX();
                                float y = motionEvent.getY();
                                float[] fArr = {x, y};
                                tvcVar.s.mapPoints(fArr);
                                svc svcVar3 = tvcVar.i0;
                                if (svcVar3 == null || svcVar3.H != 2) {
                                    i = 1;
                                } else {
                                    float Q = (tvcVar.Q(svcVar3) * 0.5f) + gl.M(9.0f);
                                    double radians = Math.toRadians(svcVar3.i.a);
                                    int i3 = -1;
                                    while (true) {
                                        i = i2;
                                        if (i3 <= i2) {
                                            float f4 = i3 * Q;
                                            double d = radians;
                                            float[] M = tvcVar.M((((float) Math.cos(d)) * f4) + svcVar3.e.a + svcVar3.n.a, (f4 * ((float) Math.sin(d))) + svcVar3.f.a + svcVar3.o.a);
                                            if (Utilities.t(x, y, M[0], M[i == true ? 1 : 0]) < gl.M(22.0f)) {
                                                z2 = i == true ? 1 : 0;
                                                z3 = i;
                                            } else {
                                                i3 += 2;
                                                i2 = i == true ? 1 : 0;
                                                radians = d;
                                            }
                                        }
                                    }
                                }
                                z2 = false;
                                z3 = i;
                                tvcVar.j0 = z2;
                                if (z2) {
                                    svcVar2 = tvcVar.i0;
                                } else {
                                    float f5 = fArr[0];
                                    float f6 = fArr[z3];
                                    Iterator it2 = linkedHashMap.values().iterator();
                                    svc svcVar4 = null;
                                    while (it2.hasNext()) {
                                        svc svcVar5 = (svc) it2.next();
                                        if (svcVar5.H != 2 || Utilities.t(f5, f6, svcVar5.e.a, svcVar5.f.a) >= tvcVar.Q(svcVar5) * 0.44f) {
                                            f3 = f6;
                                            it = it2;
                                        } else {
                                            if (svcVar4 != null) {
                                                f3 = f6;
                                                it = it2;
                                                if (svcVar5.I <= svcVar4.I) {
                                                }
                                            } else {
                                                f3 = f6;
                                                it = it2;
                                            }
                                            svcVar4 = svcVar5;
                                        }
                                        f6 = f3;
                                        it2 = it;
                                    }
                                    svcVar2 = svcVar4;
                                }
                                tvcVar.h0 = svcVar2;
                                if (!tvcVar.j0 && svcVar2 != tvcVar.i0) {
                                    tvcVar.i0 = null;
                                    tvcVar.h0();
                                }
                                svc svcVar6 = tvcVar.h0;
                                tvcVar.v0 = svcVar6 != null ? z3 : false;
                                if (svcVar6 == null) {
                                    Iterator it3 = linkedHashMap.values().iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            svc svcVar7 = (svc) it3.next();
                                            RectF b0 = tvcVar.b0(svcVar7);
                                            if (b0 != null && b0.contains(x, y)) {
                                                if (tvc.b(svcVar7)) {
                                                    tvcVar.s0 = (Math.abs(x - b0.centerX()) >= b0.width() * 0.35f || Math.abs(y - b0.centerY()) >= b0.height() * 0.35f) ? false : z3;
                                                    tvcVar.h0 = svcVar7;
                                                }
                                            }
                                        }
                                    }
                                }
                                svc svcVar8 = tvcVar.h0;
                                if (svcVar8 == null || !((b = svcVar8.H) == 0 || b == 2)) {
                                    tvcVar.h0 = null;
                                } else {
                                    tvcVar.y0 = x;
                                    tvcVar.z0 = y;
                                    SystemClock.uptimeMillis();
                                    svc svcVar9 = tvcVar.h0;
                                    tvcVar.L0 = svcVar9.H;
                                    tvcVar.H0 = svcVar9.e.b;
                                    tvcVar.I0 = svcVar9.f.b;
                                    tvcVar.K0 = svcVar9.i.b;
                                    tvcVar.J0 = svcVar9.h.b;
                                    VelocityTracker velocityTracker = tvcVar.P0;
                                    if (velocityTracker != null) {
                                        velocityTracker.recycle();
                                    }
                                    VelocityTracker obtain = VelocityTracker.obtain();
                                    tvcVar.P0 = obtain;
                                    obtain.addMovement(motionEvent);
                                    if (tvcVar.j0) {
                                        tvcVar.C0 = Float.NaN;
                                        tvcVar.F0 = Float.NaN;
                                        tvcVar.D0 = 0.0f;
                                        svc svcVar10 = tvcVar.h0;
                                        tvcVar.E0 = svcVar10.i.b;
                                        tvcVar.M0 = false;
                                        long j = tvcVar.O0 + 1;
                                        tvcVar.O0 = j;
                                        svcVar10.I = j;
                                        tvcVar.N(svcVar10, x, y);
                                    } else {
                                        tvcVar.postDelayed(jvcVar2, tvcVar.v0 ? 450L : 500L);
                                    }
                                    if (tvcVar.v0) {
                                        boolean z5 = z3;
                                        tvcVar.q0 = z5;
                                        tvcVar.getParent().requestDisallowInterceptTouchEvent(z5);
                                        tvcVar.h0();
                                        z4 = z5;
                                    } else {
                                        tvcVar.r0 = z3;
                                        tvcVar.postDelayed(jvcVar, 170L);
                                    }
                                }
                                z4 = false;
                            } else {
                                if (tvcVar.q0 || tvcVar.r0) {
                                    VelocityTracker velocityTracker2 = tvcVar.P0;
                                    if (velocityTracker2 != null) {
                                        velocityTracker2.addMovement(motionEvent);
                                    }
                                    int findPointerIndex = motionEvent.findPointerIndex(tvcVar.w0);
                                    boolean z6 = actionMasked == 6 && motionEvent.getPointerId(motionEvent.getActionIndex()) == tvcVar.w0;
                                    if (findPointerIndex >= 0) {
                                        float x2 = motionEvent.getX(findPointerIndex);
                                        float y2 = motionEvent.getY(findPointerIndex);
                                        if (tvcVar.r0) {
                                            if (actionMasked != 2 || Utilities.t(x2, y2, tvcVar.y0, tvcVar.z0) <= ViewConfiguration.get(tvcVar.getContext()).getScaledTouchSlop()) {
                                                z = false;
                                                if (actionMasked == 1 || actionMasked == 3 || z6) {
                                                    tvcVar.a();
                                                }
                                            } else if (tvcVar.s0 && tvcVar.h0.H == 0) {
                                                tvcVar.r0 = false;
                                                tvcVar.q0 = true;
                                                tvcVar.removeCallbacks(jvcVar);
                                                ((wd6) tvcVar.d.b).X();
                                                tvcVar.getParent().requestDisallowInterceptTouchEvent(true);
                                                tvcVar.X(tvcVar.h0, x2, y2);
                                                tvcVar.q(tvcVar.h0, x2, y2);
                                                tvcVar.h0();
                                            } else {
                                                z = false;
                                                tvcVar.a();
                                            }
                                            z4 = z;
                                        } else {
                                            if (actionMasked == 2 && (svcVar = tvcVar.h0) != null) {
                                                if (tvcVar.o0 || tvcVar.j0) {
                                                    tvcVar.N(svcVar, x2, y2);
                                                } else if (Utilities.t(x2, y2, tvcVar.y0, tvcVar.z0) > ViewConfiguration.get(tvcVar.getContext()).getScaledTouchSlop()) {
                                                    tvcVar.removeCallbacks(jvcVar2);
                                                    if (!tvcVar.n0 && (tvcVar.v0 || tvcVar.h0.H == 0)) {
                                                        tvcVar.X(tvcVar.h0, x2, y2);
                                                    }
                                                    if (tvcVar.n0) {
                                                        tvcVar.q(tvcVar.h0, x2, y2);
                                                    }
                                                }
                                                tvcVar.h0();
                                            }
                                            if (actionMasked == 1 || actionMasked == 3 || z6) {
                                                VelocityTracker velocityTracker3 = tvcVar.P0;
                                                if (velocityTracker3 != null) {
                                                    velocityTracker3.computeCurrentVelocity(1000);
                                                    f = tvcVar.P0.getXVelocity(tvcVar.w0);
                                                    f2 = tvcVar.P0.getYVelocity(tvcVar.w0);
                                                } else {
                                                    f = 0.0f;
                                                    f2 = 0.0f;
                                                }
                                                tvcVar.x(f, f2, actionMasked == 3);
                                            }
                                        }
                                    } else if (tvcVar.r0) {
                                        tvcVar.a();
                                    } else {
                                        tvcVar.x(0.0f, 0.0f, true);
                                    }
                                    z4 = true;
                                }
                                z4 = false;
                            }
                        }
                    }
                    if (z4) {
                        return true;
                    }
                }
                ktc ktcVar2 = otcVar.t0;
                if (ktcVar2 != null) {
                    ktcVar2.e(motionEvent);
                }
                boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
                if (motionEvent.getActionMasked() == 1 && (ktcVar = otcVar.t0) != null) {
                    snc sncVar = ktcVar.i;
                    va vaVar = ktcVar.c;
                    if (vaVar != null) {
                        vaVar.removeCallbacks(sncVar);
                        ktcVar.c.post(sncVar);
                    }
                }
                return dispatchTouchEvent;
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override // android.view.ViewGroup
    public final int getNestedScrollAxes() {
        switch (this.g0) {
            case 1:
                return this.h0.b();
            default:
                return super.getNestedScrollAxes();
        }
    }

    @Override // lm7
    public final void k(int i, View view) {
        byte b = this.g0;
        u29 u29Var = this.h0;
        switch (b) {
            case 0:
                u29Var.b = 0;
                break;
            default:
                if (i == 1) {
                    u29Var.c = 0;
                } else {
                    u29Var.b = 0;
                }
                ktc ktcVar = ((otc) this.j0).t0;
                if (ktcVar != null) {
                    snc sncVar = ktcVar.i;
                    va vaVar = ktcVar.c;
                    if (vaVar != null) {
                        vaVar.removeCallbacks(sncVar);
                        ktcVar.c.post(sncVar);
                        break;
                    }
                }
                break;
        }
    }

    @Override // mm7
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        rd6 rd6Var;
        hcc p0;
        byte b = this.g0;
        e eVar = this.j0;
        switch (b) {
            case 0:
                yd6 yd6Var = (yd6) eVar;
                try {
                    if (view == yd6Var.R && (rd6Var = yd6Var.R0) != null && rd6Var.isAttachedToWindow()) {
                        l99 currentListView = yd6Var.R0.getCurrentListView();
                        int top = yd6Var.R0.getTop();
                        if (currentListView != null && top == 0) {
                            iArr[1] = i4;
                            currentListView.scrollBy(0, i4);
                            break;
                        }
                    }
                } catch (Throwable th) {
                    yc4.g(th, true);
                    gl.d3(new gb6(this, (byte) 2));
                    return;
                }
                break;
            default:
                otc otcVar = (otc) eVar;
                if (!this.i0 && i4 != 0 && (p0 = otcVar.p0()) != null) {
                    if (view != otcVar.a || !otcVar.t0()) {
                        if (view == p0 && i4 < 0) {
                            iArr[1] = a0(otcVar.a, i4) + iArr[1];
                            break;
                        }
                    } else {
                        iArr[1] = a0(p0, i4) + iArr[1];
                        break;
                    }
                }
                break;
        }
    }

    @Override // lm7
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
        switch (this.g0) {
            case 0:
                break;
            default:
                l(view, i, i2, i3, i4, i5, new int[2]);
                break;
        }
    }

    @Override // lm7
    public final boolean n(View view, View view2, int i, int i2) {
        switch (this.g0) {
            case 0:
                if (((yd6) this.j0).R0 != null && i == 2) {
                    break;
                }
                break;
            default:
                if ((i & 2) != 0) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // jpa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.g0) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                yd6 yd6Var = (yd6) this.j0;
                if (!z) {
                    yd6Var.M0(true);
                    break;
                } else {
                    yd6Var.l0(this.i0);
                    this.i0 = false;
                    break;
                }
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.g0) {
            case 1:
                int size = (int) (View.MeasureSpec.getSize(i2) * 0.75f);
                otc otcVar = (otc) this.j0;
                if (otcVar.r != size) {
                    otcVar.r = size;
                    ctc ctcVar = otcVar.e;
                    if (ctcVar != null) {
                        ctcVar.requestLayout();
                    }
                    atc atcVar = otcVar.f;
                    if (atcVar != null) {
                        atcVar.requestLayout();
                    }
                }
                super.onMeasure(i, i2);
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        ktc ktcVar;
        switch (this.g0) {
            case 1:
                otc otcVar = (otc) this.j0;
                if (view != otcVar.p0() || (ktcVar = otcVar.t0) == null) {
                    return false;
                }
                return ktcVar.a((int) f, (int) f2);
            default:
                return super.onNestedPreFling(view, f, f2);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        switch (this.g0) {
            case 0:
                break;
            default:
                super.onStopNestedScroll(view);
                break;
        }
    }

    @Override // lm7
    public final void q(View view, View view2, int i, int i2) {
        switch (this.g0) {
            case 0:
                this.h0.b = i;
                break;
            default:
                u29 u29Var = this.h0;
                if (i2 != 1) {
                    u29Var.b = i;
                    break;
                } else {
                    u29Var.c = i;
                    break;
                }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c3  */
    @Override // lm7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r(View view, int i, int i2, int[] iArr, int i3) {
        rd6 rd6Var;
        vna vnaVar;
        boolean z;
        int i4;
        l99 currentListView;
        vna vnaVar2;
        hcc p0;
        ktc ktcVar;
        byte b = this.g0;
        e eVar = this.j0;
        switch (b) {
            case 0:
                yd6 yd6Var = (yd6) eVar;
                if (view == yd6Var.R && (rd6Var = yd6Var.R0) != null && rd6Var.isAttachedToWindow()) {
                    vnaVar = ((e) yd6Var).simpleActionBar;
                    boolean z2 = false;
                    if (vnaVar != null) {
                        vnaVar2 = ((e) yd6Var).simpleActionBar;
                        if (vnaVar2.L) {
                            z = true;
                            int top = yd6Var.R0.getTop();
                            if (i2 < 0) {
                                if (z) {
                                    l99 currentListView2 = yd6Var.R0.getCurrentListView();
                                    iArr[1] = i2;
                                    if (top > 0) {
                                        iArr[1] = 0;
                                    }
                                    if (currentListView2 != null && (i4 = iArr[1]) > 0) {
                                        currentListView2.scrollBy(0, i4);
                                        break;
                                    }
                                }
                            } else {
                                if (top <= 0 && (currentListView = yd6Var.R0.getCurrentListView()) != null) {
                                    int K0 = ((a66) currentListView.getLayoutManager()).K0();
                                    if (K0 != -1) {
                                        na9 L = currentListView.L(K0);
                                        int top2 = L != null ? L.a.getTop() : -1;
                                        int paddingTop = currentListView.getPaddingTop();
                                        if (top2 != paddingTop || K0 != 0) {
                                            iArr[1] = K0 != 0 ? i2 : Math.max(i2, top2 - paddingTop);
                                            currentListView.scrollBy(0, i2);
                                            z2 = true;
                                        }
                                    }
                                }
                                if (z) {
                                    if (!z2 && top < 0) {
                                        iArr[1] = i2 - Math.max(top, i2);
                                        break;
                                    } else {
                                        iArr[1] = i2;
                                        break;
                                    }
                                }
                            }
                        }
                    }
                    z = false;
                    int top3 = yd6Var.R0.getTop();
                    if (i2 < 0) {
                    }
                }
                break;
            default:
                otc otcVar = (otc) eVar;
                if (!this.i0 && (p0 = otcVar.p0()) != null) {
                    if (i2 != 0 && i3 == 0 && ((view == otcVar.a || view == p0) && (ktcVar = otcVar.t0) != null && ktcVar.f)) {
                        ktcVar.d = true;
                    }
                    if (view != otcVar.a || i2 >= 0 || !otcVar.t0()) {
                        if (view == p0 && i2 > 0) {
                            iArr[1] = a0(otcVar.a, i2) + iArr[1];
                            break;
                        }
                    } else {
                        iArr[1] = a0(p0, i2) + iArr[1];
                        break;
                    }
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wd6(otc otcVar, Context context) {
        super(context, null);
        this.j0 = otcVar;
        this.h0 = new u29((byte) 3);
    }

    private final void Z(View view) {
    }

    private final void Y(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
