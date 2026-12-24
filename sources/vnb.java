// default package

import android.animation.ValueAnimator;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class vnb extends qz4 {
    public final /* synthetic */ wnb a;

    public vnb(wnb wnbVar) {
        this.a = wnbVar;
    }

    @Override // qz4
    public final boolean a() {
        cnb cnbVar;
        xnb xnbVar = this.a.f0;
        if (xnbVar.g0 != 0 || (cnbVar = xnbVar.C0) == null || xnbVar.T1 || !cnbVar.isInited() || xnbVar.Q1 || xnbVar.P0.y0) {
            return false;
        }
        x4a x4aVar = xnbVar.E0;
        return (x4aVar == null || !(x4aVar.y.i || x4aVar.M)) && !xnbVar.I() && xnbVar.q2 == null;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        xnb xnbVar = this.a.f0;
        cnb cnbVar = xnbVar.C0;
        if (cnbVar == null || xnbVar.T1 || xnbVar.Q1 || !cnbVar.isInited() || xnbVar.g0 != 0 || xnbVar.P1 == -1) {
            return false;
        }
        xnbVar.C0.switchCamera();
        xnbVar.P0.d(180.0f);
        pk7.e1().edit().putBoolean("stories_camera", xnbVar.C0.isFrontface()).apply();
        if (xnbVar.q0()) {
            xnbVar.s.c(null);
            return true;
        }
        xnbVar.s.d();
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        cnb cnbVar = this.a.f0.C0;
        if (cnbVar == null) {
            return false;
        }
        cnbVar.O = null;
        cnbVar.L = -1L;
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        wnb wnbVar = this.a;
        wnbVar.d0 = 0.0f;
        wnbVar.e0 = 0.0f;
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        x4a x4aVar;
        cnb cnbVar;
        eid eidVar;
        mnb mnbVar;
        wnb wnbVar = this.a;
        xnb xnbVar = wnbVar.f0;
        ValueAnimator valueAnimator = xnbVar.F;
        if ((valueAnimator != null && valueAnimator.isRunning()) || (((x4aVar = xnbVar.E0) != null && (x4aVar.y.i || x4aVar.M)) || xnbVar.P0.y0 || (((cnbVar = xnbVar.C0) != null && cnbVar.s) || wnbVar.b0 || (((eidVar = xnbVar.W0) != null && (eidVar.G || eidVar.H)) || xnbVar.H())))) {
            return false;
        }
        boolean z = true;
        wnbVar.W = true;
        if (xnbVar.X) {
            if (Math.abs(xnbVar.r.a) >= bm.M(1.0f)) {
                if ((f2 <= 0.0f || Math.abs(f2) <= 2000.0f || Math.abs(f2) <= Math.abs(f)) && xnbVar.L <= 0.4f) {
                    xnbVar.c();
                } else {
                    xnbVar.p(true);
                }
            } else if (xnbVar.N0 != null && !xnbVar.M0 && xnbVar.P1 != -1) {
                if (Math.abs(f2) <= 200.0f || (xnbVar.N0.d.canScrollVertically(-1) && xnbVar.L0)) {
                    xnbVar.d(!xnbVar.R1 && xnbVar.N0.getTranslationY() < ((float) xnbVar.N0.getPadding()));
                } else {
                    xnbVar.d(!xnbVar.R1 && f2 < 0.0f);
                }
            }
            xnbVar.M0 = false;
            xnbVar.X = false;
            xnbVar.Y = false;
            if (z && (mnbVar = xnbVar.B0) != null) {
                mnbVar.a();
            }
            return z;
        }
        z = false;
        xnbVar.M0 = false;
        xnbVar.X = false;
        xnbVar.Y = false;
        if (z) {
            mnbVar.a();
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00ed  */
    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        x4a x4aVar;
        cnb cnbVar;
        eid eidVar;
        oy4 oy4Var;
        float max;
        wnb wnbVar = this.a;
        xnb xnbVar = wnbVar.f0;
        ValueAnimator valueAnimator = xnbVar.F;
        if ((valueAnimator != null && valueAnimator.isRunning()) || xnbVar.p2 != null || xnbVar.o2 != null || (((x4aVar = xnbVar.E0) != null && (x4aVar.y.i || x4aVar.M)) || xnbVar.P0.y0 || (((cnbVar = xnbVar.C0) != null && cnbVar.s) || wnbVar.b0 || (((eidVar = xnbVar.W0) != null && (eidVar.G || eidVar.H)) || xnbVar.H() || xnbVar.R1 || xnbVar.Q1 || xnbVar.g0 != 0)))) {
            return false;
        }
        if (!xnbVar.Y) {
            float f3 = wnbVar.d0 + f2;
            wnbVar.d0 = f3;
            if (!xnbVar.X && Math.abs(f3) >= bm.e) {
                mnb mnbVar = xnbVar.B0;
                if (mnbVar != null) {
                    mnbVar.a();
                }
                xnbVar.X = true;
            }
        }
        if (xnbVar.X) {
            int measuredHeight = (xnbVar.n.getMeasuredHeight() - ((int) (bm.q.y * 0.35f))) - (a.getCurrentActionBarHeight() + bm.m);
            oy4 oy4Var2 = xnbVar.N0;
            if (oy4Var2 != null) {
                float f4 = measuredHeight;
                if (oy4Var2.getTranslationY() < f4) {
                    wnbVar.c0 = xnbVar.N0.getTranslationY() - f4;
                    oy4Var = xnbVar.N0;
                    if (oy4Var != null && oy4Var.d.canScrollVertically(-1)) {
                        f2 = Math.max(0.0f, f2);
                    }
                    float f5 = wnbVar.c0 - f2;
                    wnbVar.c0 = f5;
                    max = Math.max(-measuredHeight, f5);
                    wnbVar.c0 = max;
                    if (xnbVar.g0 == 1) {
                        max = Math.max(0.0f, max);
                        wnbVar.c0 = max;
                    }
                    if (max < 0.0f) {
                        xnbVar.r.setTranslationY(max);
                        oy4 oy4Var3 = xnbVar.N0;
                        if (oy4Var3 != null) {
                            oy4Var3.setTranslationY(measuredHeight);
                        }
                    } else {
                        xnbVar.r.setTranslationY(0.0f);
                        if (xnbVar.N0 == null) {
                            xnbVar.s(false);
                        }
                        xnbVar.N0.setTranslationY(measuredHeight + wnbVar.c0);
                    }
                }
            }
            wnbVar.c0 = xnbVar.r.a;
            oy4Var = xnbVar.N0;
            if (oy4Var != null) {
                f2 = Math.max(0.0f, f2);
            }
            float f52 = wnbVar.c0 - f2;
            wnbVar.c0 = f52;
            max = Math.max(-measuredHeight, f52);
            wnbVar.c0 = max;
            if (xnbVar.g0 == 1) {
            }
            if (max < 0.0f) {
            }
        }
        if (!xnbVar.X) {
            float f6 = wnbVar.e0 + f;
            wnbVar.e0 = f6;
            if (!xnbVar.Y && Math.abs(f6) >= bm.e) {
                mnb mnbVar2 = xnbVar.B0;
                if (mnbVar2 != null) {
                    mnbVar2.a();
                }
                xnbVar.Y = true;
            }
        }
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        cnb cnbVar = this.a.f0.C0;
        if (cnbVar == null) {
            return false;
        }
        bv3 bv3Var = cnbVar.O;
        if (bv3Var == null) {
            return true;
        }
        bv3Var.run();
        cnbVar.O = null;
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        xnb xnbVar = this.a.f0;
        xnbVar.X = false;
        xnbVar.Y = false;
        if (!a() && onSingleTapConfirmed(motionEvent)) {
            return true;
        }
        if (!xnbVar.I() || motionEvent.getY() >= xnbVar.N0.h()) {
            return false;
        }
        xnbVar.d(false);
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
