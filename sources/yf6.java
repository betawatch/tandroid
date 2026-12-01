// default package

import android.content.Context;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import java.util.Iterator;
import java.util.LinkedHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final class yf6 extends wra implements oo7 {
    public final /* synthetic */ byte m0 = 0;
    public final e59 n0;
    public boolean o0;
    public final /* synthetic */ e p0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yf6(ag6 ag6Var, Context context) {
        super(context, null);
        this.p0 = ag6Var;
        this.o0 = true;
        this.n0 = new e59((byte) 3);
    }

    public final void X() {
        long uptimeMillis = SystemClock.uptimeMillis();
        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
        zvc zvcVar = ((dwc) this.p0).y0;
        if (zvcVar != null) {
            zvcVar.f(obtain);
        }
        super.dispatchTouchEvent(obtain);
        obtain.recycle();
    }

    public final int a0(vec vecVar, int i) {
        int[] iArr = {0};
        x5b x5bVar = new x5b(iArr, (byte) 12);
        this.o0 = true;
        vecVar.j(x5bVar);
        try {
            vecVar.scrollBy(0, i);
            vecVar.u0(x5bVar);
            this.o0 = false;
            return iArr[0];
        } catch (Throwable th) {
            vecVar.u0(x5bVar);
            this.o0 = false;
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r19v2 */
    /* JADX WARN: Type inference failed for: r19v7 */
    /* JADX WARN: Type inference failed for: r19v8 */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        zvc zvcVar;
        jwc jwcVar;
        float f;
        float f2;
        hyc hycVar;
        boolean z;
        int i;
        boolean z2;
        boolean z3;
        hyc hycVar2;
        float f3;
        Iterator it;
        byte b;
        switch (this.m0) {
            case 1:
                dwc dwcVar = (dwc) this.p0;
                iyc iycVar = dwcVar.p0;
                int i2 = 1;
                if (iycVar != null) {
                    yxc yxcVar = iycVar.C1;
                    LinkedHashMap linkedHashMap = iycVar.f;
                    yxc yxcVar2 = iycVar.B1;
                    boolean z4 = false;
                    if (!iycVar.b && ((jwcVar = iycVar.c.E) == null || !jwcVar.a || iycVar.q0 || iycVar.r0)) {
                        if (iycVar.b1 || iycVar.t0 || !iycVar.B()) {
                            z4 = iycVar.q0;
                        } else {
                            if (iycVar.i1) {
                                iycVar.h0();
                            }
                            int actionMasked = motionEvent.getActionMasked();
                            if (actionMasked == 0) {
                                iycVar.removeCallbacks(yxcVar2);
                                iycVar.removeCallbacks(yxcVar);
                                iycVar.h0 = null;
                                iycVar.p0 = false;
                                iycVar.j0 = false;
                                iycVar.o0 = false;
                                iycVar.n0 = false;
                                iycVar.r0 = false;
                                iycVar.q0 = false;
                                iycVar.w0 = motionEvent.getPointerId(0);
                                float x = motionEvent.getX();
                                float y = motionEvent.getY();
                                float[] fArr = {x, y};
                                iycVar.s.mapPoints(fArr);
                                hyc hycVar3 = iycVar.i0;
                                if (hycVar3 == null || hycVar3.H != 2) {
                                    i = 1;
                                } else {
                                    float Q = (iycVar.Q(hycVar3) * 0.5f) + gl.M(9.0f);
                                    double radians = Math.toRadians(hycVar3.i.a);
                                    int i3 = -1;
                                    while (true) {
                                        i = i2;
                                        if (i3 <= i2) {
                                            float f4 = i3 * Q;
                                            double d = radians;
                                            float[] M = iycVar.M((((float) Math.cos(d)) * f4) + hycVar3.e.a + hycVar3.n.a, (f4 * ((float) Math.sin(d))) + hycVar3.f.a + hycVar3.o.a);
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
                                iycVar.j0 = z2;
                                if (z2) {
                                    hycVar2 = iycVar.i0;
                                } else {
                                    float f5 = fArr[0];
                                    float f6 = fArr[z3];
                                    Iterator it2 = linkedHashMap.values().iterator();
                                    hyc hycVar4 = null;
                                    while (it2.hasNext()) {
                                        hyc hycVar5 = (hyc) it2.next();
                                        if (hycVar5.H != 2 || Utilities.t(f5, f6, hycVar5.e.a, hycVar5.f.a) >= iycVar.Q(hycVar5) * 0.44f) {
                                            f3 = f6;
                                            it = it2;
                                        } else {
                                            if (hycVar4 != null) {
                                                f3 = f6;
                                                it = it2;
                                                if (hycVar5.I <= hycVar4.I) {
                                                }
                                            } else {
                                                f3 = f6;
                                                it = it2;
                                            }
                                            hycVar4 = hycVar5;
                                        }
                                        f6 = f3;
                                        it2 = it;
                                    }
                                    hycVar2 = hycVar4;
                                }
                                iycVar.h0 = hycVar2;
                                if (!iycVar.j0 && hycVar2 != iycVar.i0) {
                                    iycVar.i0 = null;
                                    iycVar.h0();
                                }
                                hyc hycVar6 = iycVar.h0;
                                iycVar.v0 = hycVar6 != null ? z3 : false;
                                if (hycVar6 == null) {
                                    Iterator it3 = linkedHashMap.values().iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            hyc hycVar7 = (hyc) it3.next();
                                            RectF b0 = iycVar.b0(hycVar7);
                                            if (b0 != null && b0.contains(x, y)) {
                                                if (iyc.b(hycVar7)) {
                                                    iycVar.s0 = (Math.abs(x - b0.centerX()) >= b0.width() * 0.35f || Math.abs(y - b0.centerY()) >= b0.height() * 0.35f) ? false : z3;
                                                    iycVar.h0 = hycVar7;
                                                }
                                            }
                                        }
                                    }
                                }
                                hyc hycVar8 = iycVar.h0;
                                if (hycVar8 == null || !((b = hycVar8.H) == 0 || b == 2)) {
                                    iycVar.h0 = null;
                                } else {
                                    iycVar.y0 = x;
                                    iycVar.z0 = y;
                                    SystemClock.uptimeMillis();
                                    hyc hycVar9 = iycVar.h0;
                                    iycVar.L0 = hycVar9.H;
                                    iycVar.H0 = hycVar9.e.b;
                                    iycVar.I0 = hycVar9.f.b;
                                    iycVar.K0 = hycVar9.i.b;
                                    iycVar.J0 = hycVar9.h.b;
                                    VelocityTracker velocityTracker = iycVar.P0;
                                    if (velocityTracker != null) {
                                        velocityTracker.recycle();
                                    }
                                    VelocityTracker obtain = VelocityTracker.obtain();
                                    iycVar.P0 = obtain;
                                    obtain.addMovement(motionEvent);
                                    if (iycVar.j0) {
                                        iycVar.C0 = Float.NaN;
                                        iycVar.F0 = Float.NaN;
                                        iycVar.D0 = 0.0f;
                                        hyc hycVar10 = iycVar.h0;
                                        iycVar.E0 = hycVar10.i.b;
                                        iycVar.M0 = false;
                                        long j = iycVar.O0 + 1;
                                        iycVar.O0 = j;
                                        hycVar10.I = j;
                                        iycVar.N(hycVar10, x, y);
                                    } else {
                                        iycVar.postDelayed(yxcVar2, iycVar.v0 ? 450L : 500L);
                                    }
                                    if (iycVar.v0) {
                                        boolean z5 = z3;
                                        iycVar.q0 = z5;
                                        iycVar.getParent().requestDisallowInterceptTouchEvent(z5);
                                        iycVar.h0();
                                        z4 = z5;
                                    } else {
                                        iycVar.r0 = z3;
                                        iycVar.postDelayed(yxcVar, 170L);
                                    }
                                }
                                z4 = false;
                            } else {
                                if (iycVar.q0 || iycVar.r0) {
                                    VelocityTracker velocityTracker2 = iycVar.P0;
                                    if (velocityTracker2 != null) {
                                        velocityTracker2.addMovement(motionEvent);
                                    }
                                    int findPointerIndex = motionEvent.findPointerIndex(iycVar.w0);
                                    boolean z6 = actionMasked == 6 && motionEvent.getPointerId(motionEvent.getActionIndex()) == iycVar.w0;
                                    if (findPointerIndex >= 0) {
                                        float x2 = motionEvent.getX(findPointerIndex);
                                        float y2 = motionEvent.getY(findPointerIndex);
                                        if (iycVar.r0) {
                                            if (actionMasked != 2 || Utilities.t(x2, y2, iycVar.y0, iycVar.z0) <= ViewConfiguration.get(iycVar.getContext()).getScaledTouchSlop()) {
                                                z = false;
                                                if (actionMasked == 1 || actionMasked == 3 || z6) {
                                                    iycVar.a();
                                                }
                                            } else if (iycVar.s0 && iycVar.h0.H == 0) {
                                                iycVar.r0 = false;
                                                iycVar.q0 = true;
                                                iycVar.removeCallbacks(yxcVar);
                                                ((yf6) iycVar.d.b).X();
                                                iycVar.getParent().requestDisallowInterceptTouchEvent(true);
                                                iycVar.X(iycVar.h0, x2, y2);
                                                iycVar.q(iycVar.h0, x2, y2);
                                                iycVar.h0();
                                            } else {
                                                z = false;
                                                iycVar.a();
                                            }
                                            z4 = z;
                                        } else {
                                            if (actionMasked == 2 && (hycVar = iycVar.h0) != null) {
                                                if (iycVar.o0 || iycVar.j0) {
                                                    iycVar.N(hycVar, x2, y2);
                                                } else if (Utilities.t(x2, y2, iycVar.y0, iycVar.z0) > ViewConfiguration.get(iycVar.getContext()).getScaledTouchSlop()) {
                                                    iycVar.removeCallbacks(yxcVar2);
                                                    if (!iycVar.n0 && (iycVar.v0 || iycVar.h0.H == 0)) {
                                                        iycVar.X(iycVar.h0, x2, y2);
                                                    }
                                                    if (iycVar.n0) {
                                                        iycVar.q(iycVar.h0, x2, y2);
                                                    }
                                                }
                                                iycVar.h0();
                                            }
                                            if (actionMasked == 1 || actionMasked == 3 || z6) {
                                                VelocityTracker velocityTracker3 = iycVar.P0;
                                                if (velocityTracker3 != null) {
                                                    velocityTracker3.computeCurrentVelocity(1000);
                                                    f = iycVar.P0.getXVelocity(iycVar.w0);
                                                    f2 = iycVar.P0.getYVelocity(iycVar.w0);
                                                } else {
                                                    f = 0.0f;
                                                    f2 = 0.0f;
                                                }
                                                iycVar.x(f, f2, actionMasked == 3);
                                            }
                                        }
                                    } else if (iycVar.r0) {
                                        iycVar.a();
                                    } else {
                                        iycVar.x(0.0f, 0.0f, true);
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
                zvc zvcVar2 = dwcVar.y0;
                if (zvcVar2 != null) {
                    zvcVar2.f(motionEvent);
                }
                boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
                if (motionEvent.getActionMasked() == 1 && (zvcVar = dwcVar.y0) != null) {
                    lpc lpcVar = zvcVar.i;
                    va vaVar = zvcVar.c;
                    if (vaVar != null) {
                        vaVar.removeCallbacks(lpcVar);
                        zvcVar.c.post(lpcVar);
                    }
                }
                return dispatchTouchEvent;
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override // android.view.ViewGroup
    public final int getNestedScrollAxes() {
        switch (this.m0) {
            case 1:
                return this.n0.b();
            default:
                return super.getNestedScrollAxes();
        }
    }

    @Override // no7
    public final void k(int i, View view) {
        byte b = this.m0;
        e59 e59Var = this.n0;
        switch (b) {
            case 0:
                e59Var.b = 0;
                break;
            default:
                if (i == 1) {
                    e59Var.c = 0;
                } else {
                    e59Var.b = 0;
                }
                zvc zvcVar = ((dwc) this.p0).y0;
                if (zvcVar != null) {
                    lpc lpcVar = zvcVar.i;
                    va vaVar = zvcVar.c;
                    if (vaVar != null) {
                        vaVar.removeCallbacks(lpcVar);
                        zvcVar.c.post(lpcVar);
                        break;
                    }
                }
                break;
        }
    }

    @Override // oo7
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        tf6 tf6Var;
        vec r0;
        byte b = this.m0;
        e eVar = this.p0;
        switch (b) {
            case 0:
                ag6 ag6Var = (ag6) eVar;
                try {
                    if (view == ag6Var.R && (tf6Var = ag6Var.R0) != null && tf6Var.isAttachedToWindow()) {
                        ub9 currentListView = ag6Var.R0.getCurrentListView();
                        int top = ag6Var.R0.getTop();
                        if (currentListView != null && top == 0) {
                            iArr[1] = i4;
                            currentListView.scrollBy(0, i4);
                            break;
                        }
                    }
                } catch (Throwable th) {
                    zd4.g(th, true);
                    gl.d3(new f96(this, (byte) 7));
                    return;
                }
                break;
            default:
                dwc dwcVar = (dwc) eVar;
                if (!this.o0 && i4 != 0 && (r0 = dwcVar.r0()) != null) {
                    if (view != dwcVar.a || !dwcVar.v0()) {
                        if (view == r0 && i4 < 0) {
                            iArr[1] = a0(dwcVar.a, i4) + iArr[1];
                            break;
                        }
                    } else {
                        iArr[1] = a0(r0, i4) + iArr[1];
                        break;
                    }
                }
                break;
        }
    }

    @Override // no7
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
        switch (this.m0) {
            case 0:
                break;
            default:
                l(view, i, i2, i3, i4, i5, new int[2]);
                break;
        }
    }

    @Override // no7
    public final boolean n(View view, View view2, int i, int i2) {
        switch (this.m0) {
            case 0:
                if (((ag6) this.p0).R0 != null && i == 2) {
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

    @Override // wra, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.m0) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                ag6 ag6Var = (ag6) this.p0;
                if (!z) {
                    ag6Var.N0(true);
                    break;
                } else {
                    ag6Var.n0(this.o0);
                    this.o0 = false;
                    break;
                }
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.m0) {
            case 1:
                int size = (int) (View.MeasureSpec.getSize(i2) * 0.75f);
                dwc dwcVar = (dwc) this.p0;
                if (dwcVar.r != size) {
                    dwcVar.r = size;
                    rvc rvcVar = dwcVar.e;
                    if (rvcVar != null) {
                        rvcVar.requestLayout();
                    }
                    pvc pvcVar = dwcVar.f;
                    if (pvcVar != null) {
                        pvcVar.requestLayout();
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
        zvc zvcVar;
        switch (this.m0) {
            case 1:
                dwc dwcVar = (dwc) this.p0;
                if (view != dwcVar.r0() || (zvcVar = dwcVar.y0) == null) {
                    return false;
                }
                return zvcVar.a((int) f, (int) f2);
            default:
                return super.onNestedPreFling(view, f, f2);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        switch (this.m0) {
            case 0:
                break;
            default:
                super.onStopNestedScroll(view);
                break;
        }
    }

    @Override // no7
    public final void q(View view, View view2, int i, int i2) {
        switch (this.m0) {
            case 0:
                this.n0.b = i;
                break;
            default:
                e59 e59Var = this.n0;
                if (i2 != 1) {
                    e59Var.b = i;
                    break;
                } else {
                    e59Var.c = i;
                    break;
                }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c3  */
    @Override // no7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r(View view, int i, int i2, int[] iArr, int i3) {
        tf6 tf6Var;
        lqa lqaVar;
        boolean z;
        int i4;
        ub9 currentListView;
        lqa lqaVar2;
        vec r0;
        zvc zvcVar;
        byte b = this.m0;
        e eVar = this.p0;
        switch (b) {
            case 0:
                ag6 ag6Var = (ag6) eVar;
                if (view == ag6Var.R && (tf6Var = ag6Var.R0) != null && tf6Var.isAttachedToWindow()) {
                    lqaVar = ((e) ag6Var).simpleActionBar;
                    boolean z2 = false;
                    if (lqaVar != null) {
                        lqaVar2 = ((e) ag6Var).simpleActionBar;
                        if (lqaVar2.N) {
                            z = true;
                            int top = ag6Var.R0.getTop();
                            if (i2 < 0) {
                                if (z) {
                                    ub9 currentListView2 = ag6Var.R0.getCurrentListView();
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
                                if (top <= 0 && (currentListView = ag6Var.R0.getCurrentListView()) != null) {
                                    int K0 = ((a86) currentListView.getLayoutManager()).K0();
                                    if (K0 != -1) {
                                        zc9 L = currentListView.L(K0);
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
                    int top3 = ag6Var.R0.getTop();
                    if (i2 < 0) {
                    }
                }
                break;
            default:
                dwc dwcVar = (dwc) eVar;
                if (!this.o0 && (r0 = dwcVar.r0()) != null) {
                    if (i2 != 0 && i3 == 0 && ((view == dwcVar.a || view == r0) && (zvcVar = dwcVar.y0) != null && zvcVar.f)) {
                        zvcVar.d = true;
                    }
                    if (view != dwcVar.a || i2 >= 0 || !dwcVar.v0()) {
                        if (view == r0 && i2 > 0) {
                            iArr[1] = a0(dwcVar.a, i2) + iArr[1];
                            break;
                        }
                    } else {
                        iArr[1] = a0(r0, i2) + iArr[1];
                        break;
                    }
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yf6(dwc dwcVar, Context context) {
        super(context, null);
        this.p0 = dwcVar;
        this.n0 = new e59((byte) 3);
    }

    private final void Z(View view) {
    }

    private final void Y(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
