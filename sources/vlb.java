// default package

import android.view.GestureDetector;
import android.view.MotionEvent;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class vlb implements GestureDetector.OnGestureListener {
    public final /* synthetic */ lmb a;

    public vlb(lmb lmbVar) {
        this.a = lmbVar;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        lmb lmbVar = this.a;
        lmbVar.j1 = false;
        return !lmbVar.v(lmbVar.s, motionEvent.getX(), motionEvent.getY(), false);
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        lmb lmbVar = this.a;
        if (lmbVar.d0 != 0.0f && lmbVar.x1 == null && f2 < -1000.0f && !lmbVar.e0) {
            lmbVar.e0 = true;
            try {
                lmbVar.s.performHapticFeedback(3);
            } catch (Exception unused) {
            }
            lmbVar.R();
        }
        if (lmbVar.i0 != 0.0f) {
            if (f2 < -1000.0f) {
                lmbVar.k(true);
            } else if (f2 > 1000.0f) {
                lmbVar.k(false);
            } else {
                lmbVar.k(lmbVar.x.f > 0.5f);
            }
        }
        lmbVar.j1 = true;
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        float f3;
        o41 o41Var;
        lmb lmbVar = this.a;
        if (!lmbVar.n0) {
            return false;
        }
        if (lmbVar.p0) {
            lmbVar.d0 += f2;
            float M = nm.M(200.0f);
            if (lmbVar.d0 > M && !lmbVar.e0) {
                lmbVar.e0 = true;
                lmbVar.R();
                try {
                    lmbVar.s.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
            lmbVar.h0 = Utilities.i(lmbVar.d0 / M, 1.0f, 0.0f);
            if (lmbVar.r0.getCurrentPeerView() != null) {
                lmbVar.r0.getCurrentPeerView().invalidate();
            }
            if (lmbVar.d0 < 0.0f) {
                lmbVar.d0 = 0.0f;
                lmbVar.p0 = false;
            }
            return true;
        }
        if (lmbVar.g0) {
            float f4 = lmbVar.i0;
            if (f4 <= lmbVar.x.c || f2 <= 0.0f) {
                lmbVar.i0 = f4 + f2;
            } else {
                lmbVar.i0 = (0.05f * f2) + f4;
            }
            zlb zlbVar = lmbVar.s;
            o41 o41Var2 = o41.x;
            if (o41Var2 != null && o41Var2.h == zlbVar) {
                o41Var2.b();
            }
            if (lmbVar.r0.getCurrentPeerView() != null) {
                lmbVar.r0.getCurrentPeerView().invalidate();
            }
            lmbVar.w.invalidate();
            if (lmbVar.i0 < 0.0f) {
                lmbVar.i0 = 0.0f;
                lmbVar.g0 = false;
            }
            return true;
        }
        if (lmbVar.Z > 0.8f) {
            float f5 = -f2;
            if ((f5 > 0.0f && lmbVar.a0 > 0.0f) || (f5 < 0.0f && lmbVar.a0 < 0.0f)) {
                f3 = 0.3f;
                lmbVar.a0 -= f2 * f3;
                zlb zlbVar2 = lmbVar.s;
                o41Var = o41.x;
                if (o41Var != null && o41Var.h == zlbVar2) {
                    o41Var.b();
                }
                lmbVar.V();
                return true;
            }
        }
        f3 = 0.6f;
        lmbVar.a0 -= f2 * f3;
        zlb zlbVar22 = lmbVar.s;
        o41Var = o41.x;
        if (o41Var != null) {
            o41Var.b();
        }
        lmbVar.V();
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        tg8 currentPeerView;
        lmb lmbVar = this.a;
        if (lmbVar.i0 == 0.0f && lmbVar.j0) {
            if (lmbVar.y || lmbVar.O0 || lmbVar.p1 || lmbVar.l1 || lmbVar.m1) {
                bmb bmbVar = lmbVar.r0;
                if (bmbVar != null && (currentPeerView = bmbVar.getCurrentPeerView()) != null) {
                    currentPeerView.c0();
                }
            } else {
                tg8 x = lmbVar.x();
                if (x == null || !x.s1.f) {
                    boolean z = motionEvent.getX() > ((float) lmbVar.w.getMeasuredWidth()) * 0.33f;
                    tg8 currentPeerView2 = lmbVar.r0.getCurrentPeerView();
                    if (currentPeerView2 != null && !currentPeerView2.T0(z)) {
                        if (lmbVar.r0.E(z)) {
                            bmb bmbVar2 = lmbVar.r0;
                            bmbVar2.P0 = true;
                            bmbVar2.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                            oca ocaVar = bmbVar2.Q0;
                            nm.r(ocaVar);
                            nm.i3(ocaVar, 150L);
                            return false;
                        }
                        if (z) {
                            lmbVar.o(true);
                            return false;
                        }
                        kmb kmbVar = lmbVar.D0;
                        if (kmbVar != null) {
                            kmbVar.loopBack();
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
