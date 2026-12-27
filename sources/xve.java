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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class xve extends c5b implements py7 {
    public final bh9 a0;
    public boolean b0;
    public w66 c0;
    public boolean d0;
    public float e0;
    public float f0;
    public final /* synthetic */ bwe g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xve(bwe bweVar, Context context) {
        super(context, null);
        this.g0 = bweVar;
        this.a0 = new bh9((byte) 3);
    }

    public final void R() {
        long uptimeMillis = SystemClock.uptimeMillis();
        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
        wve wveVar = this.g0.B0;
        if (wveVar != null) {
            wveVar.f(obtain);
        }
        super.dispatchTouchEvent(obtain);
        obtain.recycle();
    }

    public final int S(qce qceVar, int i) {
        int[] iArr = {0};
        obb obbVar = new obb(iArr, (byte) 17);
        this.b0 = true;
        qceVar.l(obbVar);
        try {
            qceVar.scrollBy(0, i);
            qceVar.w0(obbVar);
            this.b0 = false;
            return iArr[0];
        } catch (Throwable th) {
            qceVar.w0(obbVar);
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
        wve wveVar;
        hwe hweVar;
        float f;
        float f2;
        fye fyeVar;
        int i;
        boolean z;
        boolean z2;
        fye fyeVar2;
        fye fyeVar3;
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
            boolean z4 = this.d0 | (Math.hypot((double) (motionEvent.getRawX() - this.e0), (double) (motionEvent.getRawY() - this.f0)) > ((double) an.e));
            this.d0 = z4;
            if (z4) {
                w66 w66Var = this.c0;
                w66Var.getClass();
                int actionMasked2 = motionEvent.getActionMasked();
                if (!w66Var.G() || actionMasked2 == 3) {
                    View view = w66Var.L0;
                    if (view != null) {
                        view.setPressed(false);
                        w66Var.L0 = null;
                    }
                } else if (actionMasked2 == 2) {
                    w66Var.e0((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
                } else if (actionMasked2 == 1) {
                    w66Var.e0((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
                    View view2 = w66Var.L0;
                    if (view2 != null) {
                        w66Var.L0 = null;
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
        bwe bweVar = this.g0;
        if (bweVar.s0 != null && !bweVar.closeOpenMenuOverlay(false)) {
            gye gyeVar = bweVar.s0;
            LinkedHashMap linkedHashMap = gyeVar.f;
            vxe vxeVar = gyeVar.F1;
            vxe vxeVar2 = gyeVar.E1;
            if (!gyeVar.b && ((hweVar = gyeVar.c.H) == null || !hweVar.a || gyeVar.t0 || gyeVar.u0)) {
                if (gyeVar.e1 || gyeVar.w0 || !gyeVar.B()) {
                    z3 = gyeVar.t0;
                } else {
                    if (gyeVar.l1) {
                        gyeVar.h0();
                    }
                    int actionMasked3 = motionEvent.getActionMasked();
                    if (actionMasked3 == 0) {
                        gyeVar.removeCallbacks(vxeVar2);
                        gyeVar.removeCallbacks(vxeVar);
                        gyeVar.k0 = null;
                        gyeVar.s0 = false;
                        gyeVar.m0 = false;
                        gyeVar.r0 = false;
                        gyeVar.q0 = false;
                        gyeVar.u0 = false;
                        gyeVar.t0 = false;
                        gyeVar.z0 = motionEvent.getPointerId(0);
                        float x = motionEvent.getX();
                        float y = motionEvent.getY();
                        float[] fArr = {x, y};
                        gyeVar.s.mapPoints(fArr);
                        fye fyeVar4 = gyeVar.l0;
                        if (fyeVar4 != null && fyeVar4.H == 2) {
                            float Q = (gyeVar.Q(fyeVar4) * 0.5f) + an.M(9.0f);
                            float f3 = x;
                            double radians = Math.toRadians(fyeVar4.i.a);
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
                                float[] M = gyeVar.M((((float) Math.cos(d)) * f4) + fyeVar4.e.a + fyeVar4.n.a, (f4 * ((float) Math.sin(d))) + fyeVar4.f.a + fyeVar4.o.a);
                                x = f3;
                                if (Utilities.t(x, y, M[0], M[i4 == true ? 1 : 0]) < an.M(22.0f)) {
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
                        gyeVar.m0 = z;
                        if (z) {
                            fyeVar2 = gyeVar.l0;
                        } else {
                            float f6 = fArr[0];
                            float f7 = fArr[z2];
                            fye fyeVar5 = null;
                            for (fye fyeVar6 : linkedHashMap.values()) {
                                if (fyeVar6.H == 2 && Utilities.t(f6, f7, fyeVar6.e.a, fyeVar6.f.a) < gyeVar.Q(fyeVar6) * 0.44f) {
                                    if (fyeVar5 != null) {
                                        fyeVar3 = fyeVar6;
                                        if (fyeVar6.I > fyeVar5.I) {
                                        }
                                    } else {
                                        fyeVar3 = fyeVar6;
                                    }
                                    fyeVar5 = fyeVar3;
                                }
                            }
                            fyeVar2 = fyeVar5;
                        }
                        gyeVar.k0 = fyeVar2;
                        if (!gyeVar.m0 && fyeVar2 != gyeVar.l0) {
                            gyeVar.l0 = null;
                            gyeVar.h0();
                        }
                        fye fyeVar7 = gyeVar.k0;
                        gyeVar.y0 = fyeVar7 != null ? z2 : false;
                        if (fyeVar7 == null) {
                            Iterator it = linkedHashMap.values().iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                fye fyeVar8 = (fye) it.next();
                                RectF b0 = gyeVar.b0(fyeVar8);
                                if (b0 != null && b0.contains(x, y)) {
                                    if (gye.b(fyeVar8)) {
                                        gyeVar.v0 = (Math.abs(x - b0.centerX()) >= b0.width() * 0.35f || Math.abs(y - b0.centerY()) >= b0.height() * 0.35f) ? false : z2;
                                        gyeVar.k0 = fyeVar8;
                                    }
                                }
                            }
                        }
                        fye fyeVar9 = gyeVar.k0;
                        if (fyeVar9 == null || !((b = fyeVar9.H) == 0 || b == 2)) {
                            gyeVar.k0 = null;
                        } else {
                            gyeVar.B0 = x;
                            gyeVar.C0 = y;
                            SystemClock.uptimeMillis();
                            fye fyeVar10 = gyeVar.k0;
                            gyeVar.O0 = fyeVar10.H;
                            gyeVar.K0 = fyeVar10.e.b;
                            gyeVar.L0 = fyeVar10.f.b;
                            gyeVar.N0 = fyeVar10.i.b;
                            gyeVar.M0 = fyeVar10.h.b;
                            VelocityTracker velocityTracker = gyeVar.S0;
                            if (velocityTracker != null) {
                                velocityTracker.recycle();
                            }
                            VelocityTracker obtain = VelocityTracker.obtain();
                            gyeVar.S0 = obtain;
                            obtain.addMovement(motionEvent);
                            if (gyeVar.m0) {
                                gyeVar.F0 = Float.NaN;
                                gyeVar.I0 = Float.NaN;
                                gyeVar.G0 = 0.0f;
                                fye fyeVar11 = gyeVar.k0;
                                gyeVar.H0 = fyeVar11.i.b;
                                gyeVar.P0 = false;
                                long j = gyeVar.R0 + 1;
                                gyeVar.R0 = j;
                                fyeVar11.I = j;
                                gyeVar.N(fyeVar11, x, y);
                            } else {
                                gyeVar.postDelayed(vxeVar2, gyeVar.y0 ? 450L : 500L);
                            }
                            if (gyeVar.y0) {
                                boolean z5 = z2;
                                gyeVar.t0 = z5;
                                gyeVar.getParent().requestDisallowInterceptTouchEvent(z5);
                                gyeVar.h0();
                                z3 = z5;
                            } else {
                                gyeVar.u0 = z2;
                                gyeVar.postDelayed(vxeVar, 170L);
                            }
                        }
                        z3 = false;
                    } else {
                        if (gyeVar.t0 || gyeVar.u0) {
                            VelocityTracker velocityTracker2 = gyeVar.S0;
                            if (velocityTracker2 != null) {
                                velocityTracker2.addMovement(motionEvent);
                            }
                            int findPointerIndex = motionEvent.findPointerIndex(gyeVar.z0);
                            boolean z6 = actionMasked3 == 6 && motionEvent.getPointerId(motionEvent.getActionIndex()) == gyeVar.z0;
                            if (findPointerIndex >= 0) {
                                float x2 = motionEvent.getX(findPointerIndex);
                                float y2 = motionEvent.getY(findPointerIndex);
                                if (!gyeVar.u0) {
                                    if (actionMasked3 == 2 && (fyeVar = gyeVar.k0) != null) {
                                        if (gyeVar.r0 || gyeVar.m0) {
                                            gyeVar.N(fyeVar, x2, y2);
                                        } else if (Utilities.t(x2, y2, gyeVar.B0, gyeVar.C0) > ViewConfiguration.get(gyeVar.getContext()).getScaledTouchSlop()) {
                                            gyeVar.removeCallbacks(vxeVar2);
                                            if (!gyeVar.q0 && (gyeVar.y0 || gyeVar.k0.H == 0)) {
                                                gyeVar.X(gyeVar.k0, x2, y2);
                                            }
                                            if (gyeVar.q0) {
                                                gyeVar.q(gyeVar.k0, x2, y2);
                                            }
                                        }
                                        gyeVar.h0();
                                    }
                                    if (actionMasked3 == 1 || actionMasked3 == 3 || z6) {
                                        VelocityTracker velocityTracker3 = gyeVar.S0;
                                        if (velocityTracker3 != null) {
                                            velocityTracker3.computeCurrentVelocity(1000);
                                            f2 = gyeVar.S0.getXVelocity(gyeVar.z0);
                                            f = gyeVar.S0.getYVelocity(gyeVar.z0);
                                        } else {
                                            f = 0.0f;
                                            f2 = 0.0f;
                                        }
                                        gyeVar.x(f2, f, actionMasked3 == 3);
                                    }
                                } else if (actionMasked3 != 2 || Utilities.t(x2, y2, gyeVar.B0, gyeVar.C0) <= ViewConfiguration.get(gyeVar.getContext()).getScaledTouchSlop()) {
                                    if (actionMasked3 == 1 || actionMasked3 == 3 || z6) {
                                        gyeVar.a();
                                    }
                                } else if (gyeVar.v0 && gyeVar.k0.H == 0) {
                                    gyeVar.u0 = false;
                                    gyeVar.t0 = true;
                                    gyeVar.removeCallbacks(vxeVar);
                                    ((xve) gyeVar.d.b).R();
                                    gyeVar.getParent().requestDisallowInterceptTouchEvent(true);
                                    gyeVar.X(gyeVar.k0, x2, y2);
                                    gyeVar.q(gyeVar.k0, x2, y2);
                                    gyeVar.h0();
                                } else {
                                    gyeVar.a();
                                }
                            } else if (gyeVar.u0) {
                                gyeVar.a();
                            } else {
                                gyeVar.x(0.0f, 0.0f, true);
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
        wve wveVar2 = bweVar.B0;
        if (wveVar2 != null) {
            wveVar2.f(motionEvent);
        }
        boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        if (motionEvent.getActionMasked() == 1 && (wveVar = bweVar.B0) != null) {
            xpe xpeVar = wveVar.i;
            za zaVar = wveVar.c;
            if (zaVar != null) {
                zaVar.removeCallbacks(xpeVar);
                wveVar.c.post(xpeVar);
            }
        }
        return dispatchTouchEvent;
    }

    @Override // android.view.ViewGroup
    public final int getNestedScrollAxes() {
        return this.a0.b();
    }

    @Override // oy7
    public final void k(int i, View view) {
        bh9 bh9Var = this.a0;
        if (i == 1) {
            bh9Var.c = 0;
        } else {
            bh9Var.b = 0;
        }
        wve wveVar = this.g0.B0;
        if (wveVar != null) {
            xpe xpeVar = wveVar.i;
            za zaVar = wveVar.c;
            if (zaVar != null) {
                zaVar.removeCallbacks(xpeVar);
                wveVar.c.post(xpeVar);
            }
        }
    }

    @Override // py7
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        bwe bweVar;
        qce z0;
        if (this.b0 || i4 == 0 || (z0 = (bweVar = this.g0).z0()) == null) {
            return;
        }
        if (view == bweVar.a && bweVar.D0()) {
            iArr[1] = S(z0, i4) + iArr[1];
        } else {
            if (view != z0 || i4 >= 0) {
                return;
            }
            iArr[1] = S(bweVar.a, i4) + iArr[1];
        }
    }

    @Override // oy7
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
        l(view, i, i2, i3, i4, i5, new int[2]);
    }

    @Override // oy7
    public final boolean n(View view, View view2, int i, int i2) {
        return (i & 2) != 0;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = (int) (View.MeasureSpec.getSize(i2) * 0.75f);
        bwe bweVar = this.g0;
        if (bweVar.r != size) {
            bweVar.r = size;
            ove oveVar = bweVar.e;
            if (oveVar != null) {
                oveVar.requestLayout();
            }
            mve mveVar = bweVar.f;
            if (mveVar != null) {
                mveVar.requestLayout();
            }
        }
        super.onMeasure(i, i2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        wve wveVar;
        bwe bweVar = this.g0;
        if (view != bweVar.z0() || (wveVar = bweVar.B0) == null) {
            return false;
        }
        return wveVar.a((int) f, (int) f2);
    }

    @Override // oy7
    public final void q(View view, View view2, int i, int i2) {
        bh9 bh9Var = this.a0;
        if (i2 == 1) {
            bh9Var.c = i;
        } else {
            bh9Var.b = i;
        }
    }

    @Override // oy7
    public final void r(View view, int i, int i2, int[] iArr, int i3) {
        bwe bweVar;
        qce z0;
        wve wveVar;
        if (this.b0 || (z0 = (bweVar = this.g0).z0()) == null) {
            return;
        }
        if (i2 != 0 && i3 == 0 && ((view == bweVar.a || view == z0) && (wveVar = bweVar.B0) != null && wveVar.f)) {
            wveVar.d = true;
        }
        if (view == bweVar.a && i2 < 0 && bweVar.D0()) {
            iArr[1] = S(z0, i2) + iArr[1];
        } else {
            if (view != z0 || i2 <= 0) {
                return;
            }
            iArr[1] = S(bweVar.a, i2) + iArr[1];
        }
    }
}
