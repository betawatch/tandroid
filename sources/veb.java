// default package

import android.view.GestureDetector;
import android.view.MotionEvent;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class veb implements GestureDetector.OnGestureListener {
    public final /* synthetic */ lfb a;

    public veb(lfb lfbVar) {
        this.a = lfbVar;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        lfb lfbVar = this.a;
        lfbVar.g1 = false;
        return !lfbVar.v(lfbVar.s, motionEvent.getX(), motionEvent.getY(), false);
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        lfb lfbVar = this.a;
        if (lfbVar.a0 != 0.0f && lfbVar.u1 == null && f2 < -1000.0f && !lfbVar.b0) {
            lfbVar.b0 = true;
            try {
                lfbVar.s.performHapticFeedback(3);
            } catch (Exception unused) {
            }
            lfbVar.R();
        }
        if (lfbVar.f0 != 0.0f) {
            if (f2 < -1000.0f) {
                lfbVar.k(true);
            } else if (f2 > 1000.0f) {
                lfbVar.k(false);
            } else {
                lfbVar.k(lfbVar.x.f > 0.5f);
            }
        }
        lfbVar.g1 = true;
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        float f3;
        v31 v31Var;
        lfb lfbVar = this.a;
        if (!lfbVar.k0) {
            return false;
        }
        if (lfbVar.m0) {
            lfbVar.a0 += f2;
            float L = hm.L(200.0f);
            if (lfbVar.a0 > L && !lfbVar.b0) {
                lfbVar.b0 = true;
                lfbVar.R();
                try {
                    lfbVar.s.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
            lfbVar.e0 = Utilities.i(lfbVar.a0 / L, 1.0f, 0.0f);
            if (lfbVar.o0.getCurrentPeerView() != null) {
                lfbVar.o0.getCurrentPeerView().invalidate();
            }
            if (lfbVar.a0 < 0.0f) {
                lfbVar.a0 = 0.0f;
                lfbVar.m0 = false;
            }
            return true;
        }
        if (lfbVar.d0) {
            float f4 = lfbVar.f0;
            if (f4 <= lfbVar.x.c || f2 <= 0.0f) {
                lfbVar.f0 = f4 + f2;
            } else {
                lfbVar.f0 = (0.05f * f2) + f4;
            }
            zeb zebVar = lfbVar.s;
            v31 v31Var2 = v31.x;
            if (v31Var2 != null && v31Var2.h == zebVar) {
                v31Var2.b();
            }
            if (lfbVar.o0.getCurrentPeerView() != null) {
                lfbVar.o0.getCurrentPeerView().invalidate();
            }
            lfbVar.w.invalidate();
            if (lfbVar.f0 < 0.0f) {
                lfbVar.f0 = 0.0f;
                lfbVar.d0 = false;
            }
            return true;
        }
        if (lfbVar.W > 0.8f) {
            float f5 = -f2;
            if ((f5 > 0.0f && lfbVar.X > 0.0f) || (f5 < 0.0f && lfbVar.X < 0.0f)) {
                f3 = 0.3f;
                lfbVar.X -= f2 * f3;
                zeb zebVar2 = lfbVar.s;
                v31Var = v31.x;
                if (v31Var != null && v31Var.h == zebVar2) {
                    v31Var.b();
                }
                lfbVar.V();
                return true;
            }
        }
        f3 = 0.6f;
        lfbVar.X -= f2 * f3;
        zeb zebVar22 = lfbVar.s;
        v31Var = v31.x;
        if (v31Var != null) {
            v31Var.b();
        }
        lfbVar.V();
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        x88 currentPeerView;
        lfb lfbVar = this.a;
        if (lfbVar.f0 == 0.0f && lfbVar.g0) {
            if (lfbVar.y || lfbVar.L0 || lfbVar.m1 || lfbVar.i1 || lfbVar.j1) {
                bfb bfbVar = lfbVar.o0;
                if (bfbVar != null && (currentPeerView = bfbVar.getCurrentPeerView()) != null) {
                    currentPeerView.i0();
                }
            } else {
                x88 w = lfbVar.w();
                if (w == null || !w.E1.f) {
                    boolean z = motionEvent.getX() > ((float) lfbVar.w.getMeasuredWidth()) * 0.33f;
                    x88 currentPeerView2 = lfbVar.o0.getCurrentPeerView();
                    if (currentPeerView2 != null && !currentPeerView2.Z0(z)) {
                        if (lfbVar.o0.E(z)) {
                            bfb bfbVar2 = lfbVar.o0;
                            bfbVar2.M0 = true;
                            bfbVar2.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                            mpa mpaVar = bfbVar2.N0;
                            hm.r(mpaVar);
                            hm.d3(mpaVar, 150L);
                            return false;
                        }
                        if (z) {
                            lfbVar.o(true);
                            return false;
                        }
                        kfb kfbVar = lfbVar.A0;
                        if (kfbVar != null) {
                            kfbVar.loopBack();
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
