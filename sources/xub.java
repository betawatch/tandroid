// default package

import android.view.GestureDetector;
import android.view.MotionEvent;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class xub implements GestureDetector.OnGestureListener {
    public final /* synthetic */ nvb a;

    public xub(nvb nvbVar) {
        this.a = nvbVar;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        nvb nvbVar = this.a;
        nvbVar.j1 = false;
        return !nvbVar.v(nvbVar.s, motionEvent.getX(), motionEvent.getY(), false);
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        nvb nvbVar = this.a;
        if (nvbVar.d0 != 0.0f && nvbVar.x1 == null && f2 < -1000.0f && !nvbVar.e0) {
            nvbVar.e0 = true;
            try {
                nvbVar.s.performHapticFeedback(3);
            } catch (Exception unused) {
            }
            nvbVar.R();
        }
        if (nvbVar.i0 != 0.0f) {
            if (f2 < -1000.0f) {
                nvbVar.k(true);
            } else if (f2 > 1000.0f) {
                nvbVar.k(false);
            } else {
                nvbVar.k(nvbVar.x.f > 0.5f);
            }
        }
        nvbVar.j1 = true;
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        float f3;
        u51 u51Var;
        nvb nvbVar = this.a;
        if (!nvbVar.n0) {
            return false;
        }
        if (nvbVar.p0) {
            nvbVar.d0 += f2;
            float M = cn.M(200.0f);
            if (nvbVar.d0 > M && !nvbVar.e0) {
                nvbVar.e0 = true;
                nvbVar.R();
                try {
                    nvbVar.s.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
            nvbVar.h0 = Utilities.i(nvbVar.d0 / M, 1.0f, 0.0f);
            if (nvbVar.r0.getCurrentPeerView() != null) {
                nvbVar.r0.getCurrentPeerView().invalidate();
            }
            if (nvbVar.d0 < 0.0f) {
                nvbVar.d0 = 0.0f;
                nvbVar.p0 = false;
            }
            return true;
        }
        if (nvbVar.g0) {
            float f4 = nvbVar.i0;
            if (f4 <= nvbVar.x.c || f2 <= 0.0f) {
                nvbVar.i0 = f4 + f2;
            } else {
                nvbVar.i0 = (0.05f * f2) + f4;
            }
            bvb bvbVar = nvbVar.s;
            u51 u51Var2 = u51.x;
            if (u51Var2 != null && u51Var2.h == bvbVar) {
                u51Var2.b();
            }
            if (nvbVar.r0.getCurrentPeerView() != null) {
                nvbVar.r0.getCurrentPeerView().invalidate();
            }
            nvbVar.w.invalidate();
            if (nvbVar.i0 < 0.0f) {
                nvbVar.i0 = 0.0f;
                nvbVar.g0 = false;
            }
            return true;
        }
        if (nvbVar.Z > 0.8f) {
            float f5 = -f2;
            if ((f5 > 0.0f && nvbVar.a0 > 0.0f) || (f5 < 0.0f && nvbVar.a0 < 0.0f)) {
                f3 = 0.3f;
                nvbVar.a0 -= f2 * f3;
                bvb bvbVar2 = nvbVar.s;
                u51Var = u51.x;
                if (u51Var != null && u51Var.h == bvbVar2) {
                    u51Var.b();
                }
                nvbVar.V();
                return true;
            }
        }
        f3 = 0.6f;
        nvbVar.a0 -= f2 * f3;
        bvb bvbVar22 = nvbVar.s;
        u51Var = u51.x;
        if (u51Var != null) {
            u51Var.b();
        }
        nvbVar.V();
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        jm8 currentPeerView;
        nvb nvbVar = this.a;
        if (nvbVar.i0 == 0.0f && nvbVar.j0) {
            if (nvbVar.y || nvbVar.O0 || nvbVar.p1 || nvbVar.l1 || nvbVar.m1) {
                dvb dvbVar = nvbVar.r0;
                if (dvbVar != null && (currentPeerView = dvbVar.getCurrentPeerView()) != null) {
                    currentPeerView.c0();
                }
            } else {
                jm8 w = nvbVar.w();
                if (w == null || !w.s1.f) {
                    boolean z = motionEvent.getX() > ((float) nvbVar.w.getMeasuredWidth()) * 0.33f;
                    jm8 currentPeerView2 = nvbVar.r0.getCurrentPeerView();
                    if (currentPeerView2 != null && !currentPeerView2.T0(z)) {
                        if (nvbVar.r0.E(z)) {
                            dvb dvbVar2 = nvbVar.r0;
                            dvbVar2.P0 = true;
                            dvbVar2.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                            l2b l2bVar = dvbVar2.Q0;
                            cn.r(l2bVar);
                            cn.h3(l2bVar, 150L);
                            return false;
                        }
                        if (z) {
                            nvbVar.o(true);
                            return false;
                        }
                        mvb mvbVar = nvbVar.D0;
                        if (mvbVar != null) {
                            mvbVar.loopBack();
                            return false;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
