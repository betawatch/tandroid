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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class zf6 extends vra implements oo7 {
    public final /* synthetic */ byte m0 = 0;
    public final c59 n0;
    public boolean o0;
    public final /* synthetic */ e p0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zf6(bg6 bg6Var, Context context) {
        super(context, null);
        this.p0 = bg6Var;
        this.o0 = true;
        this.n0 = new c59((byte) 3);
    }

    public final void X() {
        long uptimeMillis = SystemClock.uptimeMillis();
        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
        yvc yvcVar = ((cwc) this.p0).y0;
        if (yvcVar != null) {
            yvcVar.f(obtain);
        }
        super.dispatchTouchEvent(obtain);
        obtain.recycle();
    }

    public final int a0(tec tecVar, int i) {
        int[] iArr = {0};
        w5b w5bVar = new w5b(iArr, (byte) 12);
        this.o0 = true;
        tecVar.j(w5bVar);
        try {
            tecVar.scrollBy(0, i);
            tecVar.u0(w5bVar);
            this.o0 = false;
            return iArr[0];
        } catch (Throwable th) {
            tecVar.u0(w5bVar);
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
        yvc yvcVar;
        iwc iwcVar;
        float f;
        float f2;
        gyc gycVar;
        boolean z;
        int i;
        boolean z2;
        boolean z3;
        gyc gycVar2;
        float f3;
        Iterator it;
        byte b;
        switch (this.m0) {
            case 1:
                cwc cwcVar = (cwc) this.p0;
                hyc hycVar = cwcVar.p0;
                int i2 = 1;
                if (hycVar != null) {
                    xxc xxcVar = hycVar.C1;
                    LinkedHashMap linkedHashMap = hycVar.f;
                    xxc xxcVar2 = hycVar.B1;
                    boolean z4 = false;
                    if (!hycVar.b && ((iwcVar = hycVar.c.E) == null || !iwcVar.a || hycVar.q0 || hycVar.r0)) {
                        if (hycVar.b1 || hycVar.t0 || !hycVar.B()) {
                            z4 = hycVar.q0;
                        } else {
                            if (hycVar.i1) {
                                hycVar.h0();
                            }
                            int actionMasked = motionEvent.getActionMasked();
                            if (actionMasked == 0) {
                                hycVar.removeCallbacks(xxcVar2);
                                hycVar.removeCallbacks(xxcVar);
                                hycVar.h0 = null;
                                hycVar.p0 = false;
                                hycVar.j0 = false;
                                hycVar.o0 = false;
                                hycVar.n0 = false;
                                hycVar.r0 = false;
                                hycVar.q0 = false;
                                hycVar.w0 = motionEvent.getPointerId(0);
                                float x = motionEvent.getX();
                                float y = motionEvent.getY();
                                float[] fArr = {x, y};
                                hycVar.s.mapPoints(fArr);
                                gyc gycVar3 = hycVar.i0;
                                if (gycVar3 == null || gycVar3.H != 2) {
                                    i = 1;
                                } else {
                                    float Q = (hycVar.Q(gycVar3) * 0.5f) + gl.M(9.0f);
                                    double radians = Math.toRadians(gycVar3.i.a);
                                    int i3 = -1;
                                    while (true) {
                                        i = i2;
                                        if (i3 <= i2) {
                                            float f4 = i3 * Q;
                                            double d = radians;
                                            float[] M = hycVar.M((((float) Math.cos(d)) * f4) + gycVar3.e.a + gycVar3.n.a, (f4 * ((float) Math.sin(d))) + gycVar3.f.a + gycVar3.o.a);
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
                                hycVar.j0 = z2;
                                if (z2) {
                                    gycVar2 = hycVar.i0;
                                } else {
                                    float f5 = fArr[0];
                                    float f6 = fArr[z3];
                                    Iterator it2 = linkedHashMap.values().iterator();
                                    gyc gycVar4 = null;
                                    while (it2.hasNext()) {
                                        gyc gycVar5 = (gyc) it2.next();
                                        if (gycVar5.H != 2 || Utilities.t(f5, f6, gycVar5.e.a, gycVar5.f.a) >= hycVar.Q(gycVar5) * 0.44f) {
                                            f3 = f6;
                                            it = it2;
                                        } else {
                                            if (gycVar4 != null) {
                                                f3 = f6;
                                                it = it2;
                                                if (gycVar5.I <= gycVar4.I) {
                                                }
                                            } else {
                                                f3 = f6;
                                                it = it2;
                                            }
                                            gycVar4 = gycVar5;
                                        }
                                        f6 = f3;
                                        it2 = it;
                                    }
                                    gycVar2 = gycVar4;
                                }
                                hycVar.h0 = gycVar2;
                                if (!hycVar.j0 && gycVar2 != hycVar.i0) {
                                    hycVar.i0 = null;
                                    hycVar.h0();
                                }
                                gyc gycVar6 = hycVar.h0;
                                hycVar.v0 = gycVar6 != null ? z3 : false;
                                if (gycVar6 == null) {
                                    Iterator it3 = linkedHashMap.values().iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            gyc gycVar7 = (gyc) it3.next();
                                            RectF b0 = hycVar.b0(gycVar7);
                                            if (b0 != null && b0.contains(x, y)) {
                                                if (hyc.b(gycVar7)) {
                                                    hycVar.s0 = (Math.abs(x - b0.centerX()) >= b0.width() * 0.35f || Math.abs(y - b0.centerY()) >= b0.height() * 0.35f) ? false : z3;
                                                    hycVar.h0 = gycVar7;
                                                }
                                            }
                                        }
                                    }
                                }
                                gyc gycVar8 = hycVar.h0;
                                if (gycVar8 == null || !((b = gycVar8.H) == 0 || b == 2)) {
                                    hycVar.h0 = null;
                                } else {
                                    hycVar.y0 = x;
                                    hycVar.z0 = y;
                                    SystemClock.uptimeMillis();
                                    gyc gycVar9 = hycVar.h0;
                                    hycVar.L0 = gycVar9.H;
                                    hycVar.H0 = gycVar9.e.b;
                                    hycVar.I0 = gycVar9.f.b;
                                    hycVar.K0 = gycVar9.i.b;
                                    hycVar.J0 = gycVar9.h.b;
                                    VelocityTracker velocityTracker = hycVar.P0;
                                    if (velocityTracker != null) {
                                        velocityTracker.recycle();
                                    }
                                    VelocityTracker obtain = VelocityTracker.obtain();
                                    hycVar.P0 = obtain;
                                    obtain.addMovement(motionEvent);
                                    if (hycVar.j0) {
                                        hycVar.C0 = Float.NaN;
                                        hycVar.F0 = Float.NaN;
                                        hycVar.D0 = 0.0f;
                                        gyc gycVar10 = hycVar.h0;
                                        hycVar.E0 = gycVar10.i.b;
                                        hycVar.M0 = false;
                                        long j = hycVar.O0 + 1;
                                        hycVar.O0 = j;
                                        gycVar10.I = j;
                                        hycVar.N(gycVar10, x, y);
                                    } else {
                                        hycVar.postDelayed(xxcVar2, hycVar.v0 ? 450L : 500L);
                                    }
                                    if (hycVar.v0) {
                                        boolean z5 = z3;
                                        hycVar.q0 = z5;
                                        hycVar.getParent().requestDisallowInterceptTouchEvent(z5);
                                        hycVar.h0();
                                        z4 = z5;
                                    } else {
                                        hycVar.r0 = z3;
                                        hycVar.postDelayed(xxcVar, 170L);
                                    }
                                }
                                z4 = false;
                            } else {
                                if (hycVar.q0 || hycVar.r0) {
                                    VelocityTracker velocityTracker2 = hycVar.P0;
                                    if (velocityTracker2 != null) {
                                        velocityTracker2.addMovement(motionEvent);
                                    }
                                    int findPointerIndex = motionEvent.findPointerIndex(hycVar.w0);
                                    boolean z6 = actionMasked == 6 && motionEvent.getPointerId(motionEvent.getActionIndex()) == hycVar.w0;
                                    if (findPointerIndex >= 0) {
                                        float x2 = motionEvent.getX(findPointerIndex);
                                        float y2 = motionEvent.getY(findPointerIndex);
                                        if (hycVar.r0) {
                                            if (actionMasked != 2 || Utilities.t(x2, y2, hycVar.y0, hycVar.z0) <= ViewConfiguration.get(hycVar.getContext()).getScaledTouchSlop()) {
                                                z = false;
                                                if (actionMasked == 1 || actionMasked == 3 || z6) {
                                                    hycVar.a();
                                                }
                                            } else if (hycVar.s0 && hycVar.h0.H == 0) {
                                                hycVar.r0 = false;
                                                hycVar.q0 = true;
                                                hycVar.removeCallbacks(xxcVar);
                                                ((zf6) hycVar.d.b).X();
                                                hycVar.getParent().requestDisallowInterceptTouchEvent(true);
                                                hycVar.X(hycVar.h0, x2, y2);
                                                hycVar.q(hycVar.h0, x2, y2);
                                                hycVar.h0();
                                            } else {
                                                z = false;
                                                hycVar.a();
                                            }
                                            z4 = z;
                                        } else {
                                            if (actionMasked == 2 && (gycVar = hycVar.h0) != null) {
                                                if (hycVar.o0 || hycVar.j0) {
                                                    hycVar.N(gycVar, x2, y2);
                                                } else if (Utilities.t(x2, y2, hycVar.y0, hycVar.z0) > ViewConfiguration.get(hycVar.getContext()).getScaledTouchSlop()) {
                                                    hycVar.removeCallbacks(xxcVar2);
                                                    if (!hycVar.n0 && (hycVar.v0 || hycVar.h0.H == 0)) {
                                                        hycVar.X(hycVar.h0, x2, y2);
                                                    }
                                                    if (hycVar.n0) {
                                                        hycVar.q(hycVar.h0, x2, y2);
                                                    }
                                                }
                                                hycVar.h0();
                                            }
                                            if (actionMasked == 1 || actionMasked == 3 || z6) {
                                                VelocityTracker velocityTracker3 = hycVar.P0;
                                                if (velocityTracker3 != null) {
                                                    velocityTracker3.computeCurrentVelocity(1000);
                                                    f = hycVar.P0.getXVelocity(hycVar.w0);
                                                    f2 = hycVar.P0.getYVelocity(hycVar.w0);
                                                } else {
                                                    f = 0.0f;
                                                    f2 = 0.0f;
                                                }
                                                hycVar.x(f, f2, actionMasked == 3);
                                            }
                                        }
                                    } else if (hycVar.r0) {
                                        hycVar.a();
                                    } else {
                                        hycVar.x(0.0f, 0.0f, true);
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
                yvc yvcVar2 = cwcVar.y0;
                if (yvcVar2 != null) {
                    yvcVar2.f(motionEvent);
                }
                boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
                if (motionEvent.getActionMasked() == 1 && (yvcVar = cwcVar.y0) != null) {
                    kpc kpcVar = yvcVar.i;
                    va vaVar = yvcVar.c;
                    if (vaVar != null) {
                        vaVar.removeCallbacks(kpcVar);
                        yvcVar.c.post(kpcVar);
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
        c59 c59Var = this.n0;
        switch (b) {
            case 0:
                c59Var.b = 0;
                break;
            default:
                if (i == 1) {
                    c59Var.c = 0;
                } else {
                    c59Var.b = 0;
                }
                yvc yvcVar = ((cwc) this.p0).y0;
                if (yvcVar != null) {
                    kpc kpcVar = yvcVar.i;
                    va vaVar = yvcVar.c;
                    if (vaVar != null) {
                        vaVar.removeCallbacks(kpcVar);
                        yvcVar.c.post(kpcVar);
                        break;
                    }
                }
                break;
        }
    }

    @Override // oo7
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        uf6 uf6Var;
        tec q0;
        byte b = this.m0;
        e eVar = this.p0;
        switch (b) {
            case 0:
                bg6 bg6Var = (bg6) eVar;
                try {
                    if (view == bg6Var.R && (uf6Var = bg6Var.R0) != null && uf6Var.isAttachedToWindow()) {
                        tb9 currentListView = bg6Var.R0.getCurrentListView();
                        int top = bg6Var.R0.getTop();
                        if (currentListView != null && top == 0) {
                            iArr[1] = i4;
                            currentListView.scrollBy(0, i4);
                            break;
                        }
                    }
                } catch (Throwable th) {
                    ae4.g(th, true);
                    gl.d3(new ac6(this, (byte) 5));
                    return;
                }
                break;
            default:
                cwc cwcVar = (cwc) eVar;
                if (!this.o0 && i4 != 0 && (q0 = cwcVar.q0()) != null) {
                    if (view != cwcVar.a || !cwcVar.u0()) {
                        if (view == q0 && i4 < 0) {
                            iArr[1] = a0(cwcVar.a, i4) + iArr[1];
                            break;
                        }
                    } else {
                        iArr[1] = a0(q0, i4) + iArr[1];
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
                if (((bg6) this.p0).R0 != null && i == 2) {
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

    @Override // vra, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.m0) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                bg6 bg6Var = (bg6) this.p0;
                if (!z) {
                    bg6Var.M0(true);
                    break;
                } else {
                    bg6Var.m0(this.o0);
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
                cwc cwcVar = (cwc) this.p0;
                if (cwcVar.r != size) {
                    cwcVar.r = size;
                    qvc qvcVar = cwcVar.e;
                    if (qvcVar != null) {
                        qvcVar.requestLayout();
                    }
                    ovc ovcVar = cwcVar.f;
                    if (ovcVar != null) {
                        ovcVar.requestLayout();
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
        yvc yvcVar;
        switch (this.m0) {
            case 1:
                cwc cwcVar = (cwc) this.p0;
                if (view != cwcVar.q0() || (yvcVar = cwcVar.y0) == null) {
                    return false;
                }
                return yvcVar.a((int) f, (int) f2);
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
                c59 c59Var = this.n0;
                if (i2 != 1) {
                    c59Var.b = i;
                    break;
                } else {
                    c59Var.c = i;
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
        uf6 uf6Var;
        kqa kqaVar;
        boolean z;
        int i4;
        tb9 currentListView;
        kqa kqaVar2;
        tec q0;
        yvc yvcVar;
        byte b = this.m0;
        e eVar = this.p0;
        switch (b) {
            case 0:
                bg6 bg6Var = (bg6) eVar;
                if (view == bg6Var.R && (uf6Var = bg6Var.R0) != null && uf6Var.isAttachedToWindow()) {
                    kqaVar = ((e) bg6Var).simpleActionBar;
                    boolean z2 = false;
                    if (kqaVar != null) {
                        kqaVar2 = ((e) bg6Var).simpleActionBar;
                        if (kqaVar2.N) {
                            z = true;
                            int top = bg6Var.R0.getTop();
                            if (i2 < 0) {
                                if (z) {
                                    tb9 currentListView2 = bg6Var.R0.getCurrentListView();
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
                                if (top <= 0 && (currentListView = bg6Var.R0.getCurrentListView()) != null) {
                                    int K0 = ((b86) currentListView.getLayoutManager()).K0();
                                    if (K0 != -1) {
                                        yc9 L = currentListView.L(K0);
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
                    int top3 = bg6Var.R0.getTop();
                    if (i2 < 0) {
                    }
                }
                break;
            default:
                cwc cwcVar = (cwc) eVar;
                if (!this.o0 && (q0 = cwcVar.q0()) != null) {
                    if (i2 != 0 && i3 == 0 && ((view == cwcVar.a || view == q0) && (yvcVar = cwcVar.y0) != null && yvcVar.f)) {
                        yvcVar.d = true;
                    }
                    if (view != cwcVar.a || i2 >= 0 || !cwcVar.u0()) {
                        if (view == q0 && i2 > 0) {
                            iArr[1] = a0(cwcVar.a, i2) + iArr[1];
                            break;
                        }
                    } else {
                        iArr[1] = a0(q0, i2) + iArr[1];
                        break;
                    }
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zf6(cwc cwcVar, Context context) {
        super(context, null);
        this.p0 = cwcVar;
        this.n0 = new c59((byte) 3);
    }

    private final void Z(View view) {
    }

    private final void Y(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
