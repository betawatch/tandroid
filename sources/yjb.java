// default package

import android.animation.ValueAnimator;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class yjb extends ty4 {
    public final /* synthetic */ akb a;

    public yjb(akb akbVar) {
        this.a = akbVar;
    }

    @Override // ty4
    public final boolean a() {
        gjb gjbVar;
        bkb bkbVar = this.a.e0;
        if (bkbVar.g0 != 0 || (gjbVar = bkbVar.C0) == null || bkbVar.T1 || !gjbVar.isInited() || bkbVar.Q1 || bkbVar.P0.y0) {
            return false;
        }
        r1a r1aVar = bkbVar.E0;
        return (r1aVar == null || !(r1aVar.y.i || r1aVar.M)) && !bkbVar.I() && bkbVar.q2 == null;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        bkb bkbVar = this.a.e0;
        gjb gjbVar = bkbVar.C0;
        if (gjbVar == null || bkbVar.T1 || bkbVar.Q1 || !gjbVar.isInited() || bkbVar.g0 != 0 || bkbVar.P1 == -1) {
            return false;
        }
        bkbVar.C0.switchCamera();
        bkbVar.P0.d(180.0f);
        li7.e1().edit().putBoolean("stories_camera", bkbVar.C0.isFrontface()).apply();
        if (bkbVar.q0()) {
            bkbVar.s.c(null);
            return true;
        }
        bkbVar.s.d();
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        gjb gjbVar = this.a.e0.C0;
        if (gjbVar == null) {
            return false;
        }
        gjbVar.O = null;
        gjbVar.L = -1L;
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        akb akbVar = this.a;
        akbVar.c0 = 0.0f;
        akbVar.d0 = 0.0f;
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        r1a r1aVar;
        gjb gjbVar;
        ocd ocdVar;
        pjb pjbVar;
        akb akbVar = this.a;
        bkb bkbVar = akbVar.e0;
        ValueAnimator valueAnimator = bkbVar.F;
        if ((valueAnimator != null && valueAnimator.isRunning()) || (((r1aVar = bkbVar.E0) != null && (r1aVar.y.i || r1aVar.M)) || bkbVar.P0.y0 || (((gjbVar = bkbVar.C0) != null && gjbVar.s) || akbVar.a0 || (((ocdVar = bkbVar.W0) != null && (ocdVar.G || ocdVar.H)) || bkbVar.H())))) {
            return false;
        }
        boolean z = true;
        akbVar.V = true;
        if (bkbVar.X) {
            if (Math.abs(bkbVar.r.a) >= am.M(1.0f)) {
                if ((f2 <= 0.0f || Math.abs(f2) <= 2000.0f || Math.abs(f2) <= Math.abs(f)) && bkbVar.L <= 0.4f) {
                    bkbVar.c();
                } else {
                    bkbVar.p(true);
                }
            } else if (bkbVar.N0 != null && !bkbVar.M0 && bkbVar.P1 != -1) {
                if (Math.abs(f2) <= 200.0f || (bkbVar.N0.d.canScrollVertically(-1) && bkbVar.L0)) {
                    bkbVar.d(!bkbVar.R1 && bkbVar.N0.getTranslationY() < ((float) bkbVar.N0.getPadding()));
                } else {
                    bkbVar.d(!bkbVar.R1 && f2 < 0.0f);
                }
            }
            bkbVar.M0 = false;
            bkbVar.X = false;
            bkbVar.Y = false;
            if (z && (pjbVar = bkbVar.B0) != null) {
                pjbVar.a();
            }
            return z;
        }
        z = false;
        bkbVar.M0 = false;
        bkbVar.X = false;
        bkbVar.Y = false;
        if (z) {
            pjbVar.a();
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
        r1a r1aVar;
        gjb gjbVar;
        ocd ocdVar;
        rx4 rx4Var;
        float max;
        akb akbVar = this.a;
        bkb bkbVar = akbVar.e0;
        ValueAnimator valueAnimator = bkbVar.F;
        if ((valueAnimator != null && valueAnimator.isRunning()) || bkbVar.p2 != null || bkbVar.o2 != null || (((r1aVar = bkbVar.E0) != null && (r1aVar.y.i || r1aVar.M)) || bkbVar.P0.y0 || (((gjbVar = bkbVar.C0) != null && gjbVar.s) || akbVar.a0 || (((ocdVar = bkbVar.W0) != null && (ocdVar.G || ocdVar.H)) || bkbVar.H() || bkbVar.R1 || bkbVar.Q1 || bkbVar.g0 != 0)))) {
            return false;
        }
        if (!bkbVar.Y) {
            float f3 = akbVar.c0 + f2;
            akbVar.c0 = f3;
            if (!bkbVar.X && Math.abs(f3) >= am.e) {
                pjb pjbVar = bkbVar.B0;
                if (pjbVar != null) {
                    pjbVar.a();
                }
                bkbVar.X = true;
            }
        }
        if (bkbVar.X) {
            int measuredHeight = (bkbVar.n.getMeasuredHeight() - ((int) (am.q.y * 0.35f))) - (a.getCurrentActionBarHeight() + am.m);
            rx4 rx4Var2 = bkbVar.N0;
            if (rx4Var2 != null) {
                float f4 = measuredHeight;
                if (rx4Var2.getTranslationY() < f4) {
                    akbVar.b0 = bkbVar.N0.getTranslationY() - f4;
                    rx4Var = bkbVar.N0;
                    if (rx4Var != null && rx4Var.d.canScrollVertically(-1)) {
                        f2 = Math.max(0.0f, f2);
                    }
                    float f5 = akbVar.b0 - f2;
                    akbVar.b0 = f5;
                    max = Math.max(-measuredHeight, f5);
                    akbVar.b0 = max;
                    if (bkbVar.g0 == 1) {
                        max = Math.max(0.0f, max);
                        akbVar.b0 = max;
                    }
                    if (max < 0.0f) {
                        bkbVar.r.setTranslationY(max);
                        rx4 rx4Var3 = bkbVar.N0;
                        if (rx4Var3 != null) {
                            rx4Var3.setTranslationY(measuredHeight);
                        }
                    } else {
                        bkbVar.r.setTranslationY(0.0f);
                        if (bkbVar.N0 == null) {
                            bkbVar.s(false);
                        }
                        bkbVar.N0.setTranslationY(measuredHeight + akbVar.b0);
                    }
                }
            }
            akbVar.b0 = bkbVar.r.a;
            rx4Var = bkbVar.N0;
            if (rx4Var != null) {
                f2 = Math.max(0.0f, f2);
            }
            float f52 = akbVar.b0 - f2;
            akbVar.b0 = f52;
            max = Math.max(-measuredHeight, f52);
            akbVar.b0 = max;
            if (bkbVar.g0 == 1) {
            }
            if (max < 0.0f) {
            }
        }
        if (!bkbVar.X) {
            float f6 = akbVar.d0 + f;
            akbVar.d0 = f6;
            if (!bkbVar.Y && Math.abs(f6) >= am.e) {
                pjb pjbVar2 = bkbVar.B0;
                if (pjbVar2 != null) {
                    pjbVar2.a();
                }
                bkbVar.Y = true;
            }
        }
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        gjb gjbVar = this.a.e0.C0;
        if (gjbVar == null) {
            return false;
        }
        ju3 ju3Var = gjbVar.O;
        if (ju3Var == null) {
            return true;
        }
        ju3Var.run();
        gjbVar.O = null;
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        bkb bkbVar = this.a.e0;
        bkbVar.X = false;
        bkbVar.Y = false;
        if (!a() && onSingleTapConfirmed(motionEvent)) {
            return true;
        }
        if (!bkbVar.I() || motionEvent.getY() >= bkbVar.N0.h()) {
            return false;
        }
        bkbVar.d(false);
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
