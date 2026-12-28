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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class ynf extends zua implements xr7 {
    public final b99 a0;
    public boolean b0;
    public g16 c0;
    public boolean d0;
    public float e0;
    public float f0;
    public final /* synthetic */ cof g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ynf(cof cofVar, Context context) {
        super(context, null);
        this.g0 = cofVar;
        this.a0 = new b99((byte) 3);
    }

    public final void Q() {
        long uptimeMillis = SystemClock.uptimeMillis();
        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
        xnf xnfVar = this.g0.B0;
        if (xnfVar != null) {
            xnfVar.f(obtain);
        }
        super.dispatchTouchEvent(obtain);
        obtain.recycle();
    }

    public final int S(t4f t4fVar, int i) {
        int[] iArr = {0};
        hsa hsaVar = new hsa(iArr, (byte) 23);
        this.b0 = true;
        t4fVar.l(hsaVar);
        try {
            t4fVar.scrollBy(0, i);
            t4fVar.w0(hsaVar);
            this.b0 = false;
            return iArr[0];
        } catch (Throwable th) {
            t4fVar.w0(hsaVar);
            this.b0 = false;
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r19v2 */
    /* JADX WARN: Type inference failed for: r19v7 */
    /* JADX WARN: Type inference failed for: r19v8 */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        xnf xnfVar;
        iof iofVar;
        float f;
        float f2;
        gqf gqfVar;
        int i;
        boolean z;
        boolean z2;
        gqf gqfVar2;
        gqf gqfVar3;
        byte b;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.c0 = null;
            this.e0 = motionEvent.getRawX();
            this.f0 = motionEvent.getRawY();
        }
        boolean z3 = false;
        int i2 = 1;
        if (this.c0 != null) {
            boolean z4 = this.d0 | (Math.hypot((double) (motionEvent.getRawX() - this.e0), (double) (motionEvent.getRawY() - this.f0)) > ((double) nm.e));
            this.d0 = z4;
            if (z4) {
                g16 g16Var = this.c0;
                g16Var.getClass();
                int actionMasked2 = motionEvent.getActionMasked();
                if (!g16Var.G() || actionMasked2 == 3) {
                    View view = g16Var.L0;
                    if (view != null) {
                        view.setPressed(false);
                        g16Var.L0 = null;
                    }
                } else if (actionMasked2 == 2) {
                    g16Var.e0((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
                } else if (actionMasked2 == 1) {
                    g16Var.e0((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
                    View view2 = g16Var.L0;
                    if (view2 != null) {
                        g16Var.L0 = null;
                        view2.setPressed(false);
                        view2.performClick();
                    }
                }
            }
            if (actionMasked != 1 && actionMasked != 3) {
                return true;
            }
            this.c0 = null;
            return true;
        }
        cof cofVar = this.g0;
        if (cofVar.s0 != null && !cofVar.closeOpenMenuOverlay(false)) {
            hqf hqfVar = cofVar.s0;
            LinkedHashMap linkedHashMap = hqfVar.f;
            wpf wpfVar = hqfVar.F1;
            wpf wpfVar2 = hqfVar.E1;
            if (!hqfVar.b && ((iofVar = hqfVar.c.H) == null || !iofVar.a || hqfVar.t0 || hqfVar.u0)) {
                if (hqfVar.e1 || hqfVar.w0 || !hqfVar.B()) {
                    z3 = hqfVar.t0;
                } else {
                    if (hqfVar.l1) {
                        hqfVar.h0();
                    }
                    int actionMasked3 = motionEvent.getActionMasked();
                    if (actionMasked3 == 0) {
                        hqfVar.removeCallbacks(wpfVar2);
                        hqfVar.removeCallbacks(wpfVar);
                        hqfVar.k0 = null;
                        hqfVar.s0 = false;
                        hqfVar.m0 = false;
                        hqfVar.r0 = false;
                        hqfVar.q0 = false;
                        hqfVar.u0 = false;
                        hqfVar.t0 = false;
                        hqfVar.z0 = motionEvent.getPointerId(0);
                        float x = motionEvent.getX();
                        float y = motionEvent.getY();
                        float[] fArr = {x, y};
                        hqfVar.s.mapPoints(fArr);
                        gqf gqfVar4 = hqfVar.l0;
                        if (gqfVar4 != null && gqfVar4.H == 2) {
                            float Q = (hqfVar.Q(gqfVar4) * 0.5f) + nm.M(9.0f);
                            float f3 = x;
                            double radians = Math.toRadians(gqfVar4.i.a);
                            int i3 = -1;
                            while (true) {
                                int i4 = i2;
                                if (i3 > i2) {
                                    x = f3;
                                    i = i4;
                                    break;
                                }
                                float f4 = i3 * Q;
                                double d = radians;
                                float f5 = Q;
                                float[] M = hqfVar.M((((float) Math.cos(d)) * f4) + gqfVar4.e.a + gqfVar4.n.a, (f4 * ((float) Math.sin(d))) + gqfVar4.f.a + gqfVar4.o.a);
                                x = f3;
                                if (Utilities.u(x, y, M[0], M[i4 == true ? 1 : 0]) < nm.M(22.0f)) {
                                    z = i4 == true ? 1 : 0;
                                    z2 = i4;
                                    break;
                                }
                                i3 += 2;
                                f3 = x;
                                Q = f5;
                                i2 = i4 == true ? 1 : 0;
                                radians = d;
                            }
                        } else {
                            i = 1;
                        }
                        z = false;
                        z2 = i;
                        hqfVar.m0 = z;
                        if (z) {
                            gqfVar2 = hqfVar.l0;
                        } else {
                            float f6 = fArr[0];
                            float f7 = fArr[z2];
                            gqf gqfVar5 = null;
                            for (gqf gqfVar6 : linkedHashMap.values()) {
                                if (gqfVar6.H == 2 && Utilities.u(f6, f7, gqfVar6.e.a, gqfVar6.f.a) < hqfVar.Q(gqfVar6) * 0.44f) {
                                    if (gqfVar5 != null) {
                                        gqfVar3 = gqfVar6;
                                        if (gqfVar6.I > gqfVar5.I) {
                                        }
                                    } else {
                                        gqfVar3 = gqfVar6;
                                    }
                                    gqfVar5 = gqfVar3;
                                }
                            }
                            gqfVar2 = gqfVar5;
                        }
                        hqfVar.k0 = gqfVar2;
                        if (!hqfVar.m0 && gqfVar2 != hqfVar.l0) {
                            hqfVar.l0 = null;
                            hqfVar.h0();
                        }
                        gqf gqfVar7 = hqfVar.k0;
                        hqfVar.y0 = gqfVar7 != null ? z2 : false;
                        if (gqfVar7 == null) {
                            Iterator it = linkedHashMap.values().iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                gqf gqfVar8 = (gqf) it.next();
                                RectF b0 = hqfVar.b0(gqfVar8);
                                if (b0 != null && b0.contains(x, y)) {
                                    if (hqf.b(gqfVar8)) {
                                        hqfVar.v0 = (Math.abs(x - b0.centerX()) >= b0.width() * 0.35f || Math.abs(y - b0.centerY()) >= b0.height() * 0.35f) ? false : z2;
                                        hqfVar.k0 = gqfVar8;
                                    }
                                }
                            }
                        }
                        gqf gqfVar9 = hqfVar.k0;
                        if (gqfVar9 == null || !((b = gqfVar9.H) == 0 || b == 2)) {
                            hqfVar.k0 = null;
                        } else {
                            hqfVar.B0 = x;
                            hqfVar.C0 = y;
                            SystemClock.uptimeMillis();
                            gqf gqfVar10 = hqfVar.k0;
                            hqfVar.O0 = gqfVar10.H;
                            hqfVar.K0 = gqfVar10.e.b;
                            hqfVar.L0 = gqfVar10.f.b;
                            hqfVar.N0 = gqfVar10.i.b;
                            hqfVar.M0 = gqfVar10.h.b;
                            VelocityTracker velocityTracker = hqfVar.S0;
                            if (velocityTracker != null) {
                                velocityTracker.recycle();
                            }
                            VelocityTracker obtain = VelocityTracker.obtain();
                            hqfVar.S0 = obtain;
                            obtain.addMovement(motionEvent);
                            if (hqfVar.m0) {
                                hqfVar.F0 = Float.NaN;
                                hqfVar.I0 = Float.NaN;
                                hqfVar.G0 = 0.0f;
                                gqf gqfVar11 = hqfVar.k0;
                                hqfVar.H0 = gqfVar11.i.b;
                                hqfVar.P0 = false;
                                long j = hqfVar.R0 + 1;
                                hqfVar.R0 = j;
                                gqfVar11.I = j;
                                hqfVar.N(gqfVar11, x, y);
                            } else {
                                hqfVar.postDelayed(wpfVar2, hqfVar.y0 ? 450L : 500L);
                            }
                            if (hqfVar.y0) {
                                boolean z5 = z2;
                                hqfVar.t0 = z5;
                                hqfVar.getParent().requestDisallowInterceptTouchEvent(z5);
                                hqfVar.h0();
                                z3 = z5;
                            } else {
                                hqfVar.u0 = z2;
                                hqfVar.postDelayed(wpfVar, 170L);
                            }
                        }
                        z3 = false;
                    } else {
                        if (hqfVar.t0 || hqfVar.u0) {
                            VelocityTracker velocityTracker2 = hqfVar.S0;
                            if (velocityTracker2 != null) {
                                velocityTracker2.addMovement(motionEvent);
                            }
                            int findPointerIndex = motionEvent.findPointerIndex(hqfVar.z0);
                            boolean z6 = actionMasked3 == 6 && motionEvent.getPointerId(motionEvent.getActionIndex()) == hqfVar.z0;
                            if (findPointerIndex >= 0) {
                                float x2 = motionEvent.getX(findPointerIndex);
                                float y2 = motionEvent.getY(findPointerIndex);
                                if (!hqfVar.u0) {
                                    if (actionMasked3 == 2 && (gqfVar = hqfVar.k0) != null) {
                                        if (hqfVar.r0 || hqfVar.m0) {
                                            hqfVar.N(gqfVar, x2, y2);
                                        } else if (Utilities.u(x2, y2, hqfVar.B0, hqfVar.C0) > ViewConfiguration.get(hqfVar.getContext()).getScaledTouchSlop()) {
                                            hqfVar.removeCallbacks(wpfVar2);
                                            if (!hqfVar.q0 && (hqfVar.y0 || hqfVar.k0.H == 0)) {
                                                hqfVar.X(hqfVar.k0, x2, y2);
                                            }
                                            if (hqfVar.q0) {
                                                hqfVar.q(hqfVar.k0, x2, y2);
                                            }
                                        }
                                        hqfVar.h0();
                                    }
                                    if (actionMasked3 == 1 || actionMasked3 == 3 || z6) {
                                        VelocityTracker velocityTracker3 = hqfVar.S0;
                                        if (velocityTracker3 != null) {
                                            velocityTracker3.computeCurrentVelocity(1000);
                                            f2 = hqfVar.S0.getXVelocity(hqfVar.z0);
                                            f = hqfVar.S0.getYVelocity(hqfVar.z0);
                                        } else {
                                            f = 0.0f;
                                            f2 = 0.0f;
                                        }
                                        hqfVar.x(f2, f, actionMasked3 == 3);
                                    }
                                } else if (actionMasked3 != 2 || Utilities.u(x2, y2, hqfVar.B0, hqfVar.C0) <= ViewConfiguration.get(hqfVar.getContext()).getScaledTouchSlop()) {
                                    if (actionMasked3 == 1 || actionMasked3 == 3 || z6) {
                                        hqfVar.a();
                                    }
                                } else if (hqfVar.v0 && hqfVar.k0.H == 0) {
                                    hqfVar.u0 = false;
                                    hqfVar.t0 = true;
                                    hqfVar.removeCallbacks(wpfVar);
                                    ((ynf) hqfVar.d.b).Q();
                                    hqfVar.getParent().requestDisallowInterceptTouchEvent(true);
                                    hqfVar.X(hqfVar.k0, x2, y2);
                                    hqfVar.q(hqfVar.k0, x2, y2);
                                    hqfVar.h0();
                                } else {
                                    hqfVar.a();
                                }
                            } else if (hqfVar.u0) {
                                hqfVar.a();
                            } else {
                                hqfVar.x(0.0f, 0.0f, true);
                            }
                            z3 = true;
                        }
                        z3 = false;
                    }
                }
            }
            if (z3) {
                return true;
            }
        }
        xnf xnfVar2 = cofVar.B0;
        if (xnfVar2 != null) {
            xnfVar2.f(motionEvent);
        }
        boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        if (motionEvent.getActionMasked() == 1 && (xnfVar = cofVar.B0) != null) {
            ehf ehfVar = xnfVar.i;
            xa xaVar = xnfVar.c;
            if (xaVar != null) {
                xaVar.removeCallbacks(ehfVar);
                xnfVar.c.post(ehfVar);
            }
        }
        return dispatchTouchEvent;
    }

    @Override // android.view.ViewGroup
    public final int getNestedScrollAxes() {
        return this.a0.b();
    }

    @Override // wr7
    public final void k(int i, View view) {
        b99 b99Var = this.a0;
        if (i == 1) {
            b99Var.c = 0;
        } else {
            b99Var.b = 0;
        }
        xnf xnfVar = this.g0.B0;
        if (xnfVar != null) {
            ehf ehfVar = xnfVar.i;
            xa xaVar = xnfVar.c;
            if (xaVar != null) {
                xaVar.removeCallbacks(ehfVar);
                xnfVar.c.post(ehfVar);
            }
        }
    }

    @Override // xr7
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        cof cofVar;
        t4f z0;
        if (this.b0 || i4 == 0 || (z0 = (cofVar = this.g0).z0()) == null) {
            return;
        }
        if (view == cofVar.a && cofVar.D0()) {
            iArr[1] = S(z0, i4) + iArr[1];
        } else {
            if (view != z0 || i4 >= 0) {
                return;
            }
            iArr[1] = S(cofVar.a, i4) + iArr[1];
        }
    }

    @Override // wr7
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
        l(view, i, i2, i3, i4, i5, new int[2]);
    }

    @Override // wr7
    public final boolean n(View view, View view2, int i, int i2) {
        return (i & 2) != 0;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = (int) (View.MeasureSpec.getSize(i2) * 0.75f);
        cof cofVar = this.g0;
        if (cofVar.r != size) {
            cofVar.r = size;
            pnf pnfVar = cofVar.e;
            if (pnfVar != null) {
                pnfVar.requestLayout();
            }
            nnf nnfVar = cofVar.f;
            if (nnfVar != null) {
                nnfVar.requestLayout();
            }
        }
        super.onMeasure(i, i2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        xnf xnfVar;
        cof cofVar = this.g0;
        if (view != cofVar.z0() || (xnfVar = cofVar.B0) == null) {
            return false;
        }
        return xnfVar.a((int) f, (int) f2);
    }

    @Override // wr7
    public final void q(View view, View view2, int i, int i2) {
        b99 b99Var = this.a0;
        if (i2 == 1) {
            b99Var.c = i;
        } else {
            b99Var.b = i;
        }
    }

    @Override // wr7
    public final void r(View view, int i, int i2, int[] iArr, int i3) {
        cof cofVar;
        t4f z0;
        xnf xnfVar;
        if (this.b0 || (z0 = (cofVar = this.g0).z0()) == null) {
            return;
        }
        if (i2 != 0 && i3 == 0 && ((view == cofVar.a || view == z0) && (xnfVar = cofVar.B0) != null && xnfVar.f)) {
            xnfVar.d = true;
        }
        if (view == cofVar.a && i2 < 0 && cofVar.D0()) {
            iArr[1] = S(z0, i2) + iArr[1];
        } else {
            if (view != z0 || i2 <= 0) {
                return;
            }
            iArr[1] = S(cofVar.a, i2) + iArr[1];
        }
    }
}
