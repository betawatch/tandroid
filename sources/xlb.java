// default package

import android.view.GestureDetector;
import android.view.MotionEvent;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class xlb implements GestureDetector.OnGestureListener {
    public final /* synthetic */ nmb a;

    public xlb(nmb nmbVar) {
        this.a = nmbVar;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        nmb nmbVar = this.a;
        nmbVar.g1 = false;
        return !nmbVar.v(nmbVar.s, motionEvent.getX(), motionEvent.getY(), false);
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        nmb nmbVar = this.a;
        if (nmbVar.a0 != 0.0f && nmbVar.u1 == null && f2 < -1000.0f && !nmbVar.b0) {
            nmbVar.b0 = true;
            try {
                nmbVar.s.performHapticFeedback(3);
            } catch (Exception unused) {
            }
            nmbVar.R();
        }
        if (nmbVar.f0 != 0.0f) {
            if (f2 < -1000.0f) {
                nmbVar.k(true);
            } else if (f2 > 1000.0f) {
                nmbVar.k(false);
            } else {
                nmbVar.k(nmbVar.x.f > 0.5f);
            }
        }
        nmbVar.g1 = true;
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        float f3;
        e41 e41Var;
        nmb nmbVar = this.a;
        if (!nmbVar.k0) {
            return false;
        }
        if (nmbVar.m0) {
            nmbVar.a0 += f2;
            float M = bm.M(200.0f);
            if (nmbVar.a0 > M && !nmbVar.b0) {
                nmbVar.b0 = true;
                nmbVar.R();
                try {
                    nmbVar.s.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
            nmbVar.e0 = Utilities.i(nmbVar.a0 / M, 1.0f, 0.0f);
            if (nmbVar.o0.getCurrentPeerView() != null) {
                nmbVar.o0.getCurrentPeerView().invalidate();
            }
            if (nmbVar.a0 < 0.0f) {
                nmbVar.a0 = 0.0f;
                nmbVar.m0 = false;
            }
            return true;
        }
        if (nmbVar.d0) {
            float f4 = nmbVar.f0;
            if (f4 <= nmbVar.x.c || f2 <= 0.0f) {
                nmbVar.f0 = f4 + f2;
            } else {
                nmbVar.f0 = (0.05f * f2) + f4;
            }
            bmb bmbVar = nmbVar.s;
            e41 e41Var2 = e41.x;
            if (e41Var2 != null && e41Var2.h == bmbVar) {
                e41Var2.b();
            }
            if (nmbVar.o0.getCurrentPeerView() != null) {
                nmbVar.o0.getCurrentPeerView().invalidate();
            }
            nmbVar.w.invalidate();
            if (nmbVar.f0 < 0.0f) {
                nmbVar.f0 = 0.0f;
                nmbVar.d0 = false;
            }
            return true;
        }
        if (nmbVar.W > 0.8f) {
            float f5 = -f2;
            if ((f5 > 0.0f && nmbVar.X > 0.0f) || (f5 < 0.0f && nmbVar.X < 0.0f)) {
                f3 = 0.3f;
                nmbVar.X -= f2 * f3;
                bmb bmbVar2 = nmbVar.s;
                e41Var = e41.x;
                if (e41Var != null && e41Var.h == bmbVar2) {
                    e41Var.b();
                }
                nmbVar.V();
                return true;
            }
        }
        f3 = 0.6f;
        nmbVar.X -= f2 * f3;
        bmb bmbVar22 = nmbVar.s;
        e41Var = e41.x;
        if (e41Var != null) {
            e41Var.b();
        }
        nmbVar.V();
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        ef8 currentPeerView;
        nmb nmbVar = this.a;
        if (nmbVar.f0 == 0.0f && nmbVar.g0) {
            if (nmbVar.y || nmbVar.L0 || nmbVar.m1 || nmbVar.i1 || nmbVar.j1) {
                dmb dmbVar = nmbVar.o0;
                if (dmbVar != null && (currentPeerView = dmbVar.getCurrentPeerView()) != null) {
                    currentPeerView.c0();
                }
            } else {
                ef8 w = nmbVar.w();
                if (w == null || !w.p1.f) {
                    boolean z = motionEvent.getX() > ((float) nmbVar.w.getMeasuredWidth()) * 0.33f;
                    ef8 currentPeerView2 = nmbVar.o0.getCurrentPeerView();
                    if (currentPeerView2 != null && !currentPeerView2.T0(z)) {
                        if (nmbVar.o0.E(z)) {
                            dmb dmbVar2 = nmbVar.o0;
                            dmbVar2.M0 = true;
                            dmbVar2.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                            aua auaVar = dmbVar2.N0;
                            bm.r(auaVar);
                            bm.g3(auaVar, 150L);
                            return false;
                        }
                        if (z) {
                            nmbVar.o(true);
                            return false;
                        }
                        mmb mmbVar = nmbVar.A0;
                        if (mmbVar != null) {
                            mmbVar.loopBack();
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
