// default package

import android.animation.ValueAnimator;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class yib extends ly4 {
    public final /* synthetic */ ajb a;

    public yib(ajb ajbVar) {
        this.a = ajbVar;
    }

    @Override // ly4
    public final boolean a() {
        gib gibVar;
        bjb bjbVar = this.a.y0;
        if (bjbVar.g0 != 0 || (gibVar = bjbVar.C0) == null || bjbVar.T1 || !gibVar.isInited() || bjbVar.Q1 || bjbVar.P0.y0) {
            return false;
        }
        u0a u0aVar = bjbVar.E0;
        return (u0aVar == null || !(u0aVar.y.i || u0aVar.M)) && !bjbVar.I() && bjbVar.q2 == null;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        bjb bjbVar = this.a.y0;
        gib gibVar = bjbVar.C0;
        if (gibVar == null || bjbVar.T1 || bjbVar.Q1 || !gibVar.isInited() || bjbVar.g0 != 0 || bjbVar.P1 == -1) {
            return false;
        }
        bjbVar.C0.switchCamera();
        bjbVar.P0.d(180.0f);
        kh7.e1().edit().putBoolean("stories_camera", bjbVar.C0.isFrontface()).apply();
        if (bjbVar.q0()) {
            bjbVar.s.c(null);
            return true;
        }
        bjbVar.s.d();
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        gib gibVar = this.a.y0.C0;
        if (gibVar == null) {
            return false;
        }
        gibVar.O = null;
        gibVar.L = -1L;
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        ajb ajbVar = this.a;
        ajbVar.w0 = 0.0f;
        ajbVar.x0 = 0.0f;
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        u0a u0aVar;
        gib gibVar;
        xbd xbdVar;
        pib pibVar;
        ajb ajbVar = this.a;
        bjb bjbVar = ajbVar.y0;
        ValueAnimator valueAnimator = bjbVar.F;
        if ((valueAnimator != null && valueAnimator.isRunning()) || (((u0aVar = bjbVar.E0) != null && (u0aVar.y.i || u0aVar.M)) || bjbVar.P0.y0 || (((gibVar = bjbVar.C0) != null && gibVar.s) || ajbVar.u0 || (((xbdVar = bjbVar.W0) != null && (xbdVar.G || xbdVar.H)) || bjbVar.H())))) {
            return false;
        }
        boolean z = true;
        ajbVar.s0 = true;
        if (bjbVar.X) {
            if (Math.abs(bjbVar.r.a) >= pl.M(1.0f)) {
                if ((f2 <= 0.0f || Math.abs(f2) <= 2000.0f || Math.abs(f2) <= Math.abs(f)) && bjbVar.L <= 0.4f) {
                    bjbVar.c();
                } else {
                    bjbVar.p(true);
                }
            } else if (bjbVar.N0 != null && !bjbVar.M0 && bjbVar.P1 != -1) {
                if (Math.abs(f2) <= 200.0f || (bjbVar.N0.d.canScrollVertically(-1) && bjbVar.L0)) {
                    bjbVar.d(!bjbVar.R1 && bjbVar.N0.getTranslationY() < ((float) bjbVar.N0.getPadding()));
                } else {
                    bjbVar.d(!bjbVar.R1 && f2 < 0.0f);
                }
            }
            bjbVar.M0 = false;
            bjbVar.X = false;
            bjbVar.Y = false;
            if (z && (pibVar = bjbVar.B0) != null) {
                pibVar.a();
            }
            return z;
        }
        z = false;
        bjbVar.M0 = false;
        bjbVar.X = false;
        bjbVar.Y = false;
        if (z) {
            pibVar.a();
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
        u0a u0aVar;
        gib gibVar;
        xbd xbdVar;
        jx4 jx4Var;
        float max;
        ajb ajbVar = this.a;
        bjb bjbVar = ajbVar.y0;
        ValueAnimator valueAnimator = bjbVar.F;
        if ((valueAnimator != null && valueAnimator.isRunning()) || bjbVar.p2 != null || bjbVar.o2 != null || (((u0aVar = bjbVar.E0) != null && (u0aVar.y.i || u0aVar.M)) || bjbVar.P0.y0 || (((gibVar = bjbVar.C0) != null && gibVar.s) || ajbVar.u0 || (((xbdVar = bjbVar.W0) != null && (xbdVar.G || xbdVar.H)) || bjbVar.H() || bjbVar.R1 || bjbVar.Q1 || bjbVar.g0 != 0)))) {
            return false;
        }
        if (!bjbVar.Y) {
            float f3 = ajbVar.w0 + f2;
            ajbVar.w0 = f3;
            if (!bjbVar.X && Math.abs(f3) >= pl.e) {
                pib pibVar = bjbVar.B0;
                if (pibVar != null) {
                    pibVar.a();
                }
                bjbVar.X = true;
            }
        }
        if (bjbVar.X) {
            int measuredHeight = (bjbVar.n.getMeasuredHeight() - ((int) (pl.q.y * 0.35f))) - (a.getCurrentActionBarHeight() + pl.m);
            jx4 jx4Var2 = bjbVar.N0;
            if (jx4Var2 != null) {
                float f4 = measuredHeight;
                if (jx4Var2.getTranslationY() < f4) {
                    ajbVar.v0 = bjbVar.N0.getTranslationY() - f4;
                    jx4Var = bjbVar.N0;
                    if (jx4Var != null && jx4Var.d.canScrollVertically(-1)) {
                        f2 = Math.max(0.0f, f2);
                    }
                    float f5 = ajbVar.v0 - f2;
                    ajbVar.v0 = f5;
                    max = Math.max(-measuredHeight, f5);
                    ajbVar.v0 = max;
                    if (bjbVar.g0 == 1) {
                        max = Math.max(0.0f, max);
                        ajbVar.v0 = max;
                    }
                    if (max < 0.0f) {
                        bjbVar.r.setTranslationY(max);
                        jx4 jx4Var3 = bjbVar.N0;
                        if (jx4Var3 != null) {
                            jx4Var3.setTranslationY(measuredHeight);
                        }
                    } else {
                        bjbVar.r.setTranslationY(0.0f);
                        if (bjbVar.N0 == null) {
                            bjbVar.s(false);
                        }
                        bjbVar.N0.setTranslationY(measuredHeight + ajbVar.v0);
                    }
                }
            }
            ajbVar.v0 = bjbVar.r.a;
            jx4Var = bjbVar.N0;
            if (jx4Var != null) {
                f2 = Math.max(0.0f, f2);
            }
            float f52 = ajbVar.v0 - f2;
            ajbVar.v0 = f52;
            max = Math.max(-measuredHeight, f52);
            ajbVar.v0 = max;
            if (bjbVar.g0 == 1) {
            }
            if (max < 0.0f) {
            }
        }
        if (!bjbVar.X) {
            float f6 = ajbVar.x0 + f;
            ajbVar.x0 = f6;
            if (!bjbVar.Y && Math.abs(f6) >= pl.e) {
                pib pibVar2 = bjbVar.B0;
                if (pibVar2 != null) {
                    pibVar2.a();
                }
                bjbVar.Y = true;
            }
        }
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        gib gibVar = this.a.y0.C0;
        if (gibVar == null) {
            return false;
        }
        du3 du3Var = gibVar.O;
        if (du3Var == null) {
            return true;
        }
        du3Var.run();
        gibVar.O = null;
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        bjb bjbVar = this.a.y0;
        bjbVar.X = false;
        bjbVar.Y = false;
        if (!a() && onSingleTapConfirmed(motionEvent)) {
            return true;
        }
        if (!bjbVar.I() || motionEvent.getY() >= bjbVar.N0.h()) {
            return false;
        }
        bjbVar.d(false);
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
