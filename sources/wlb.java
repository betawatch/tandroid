// default package

import android.animation.ValueAnimator;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class wlb extends mz4 {
    public final /* synthetic */ ylb a;

    public wlb(ylb ylbVar) {
        this.a = ylbVar;
    }

    @Override // mz4
    public final boolean a() {
        elb elbVar;
        zlb zlbVar = this.a.f0;
        if (zlbVar.g0 != 0 || (elbVar = zlbVar.C0) == null || zlbVar.T1 || !elbVar.isInited() || zlbVar.Q1 || zlbVar.P0.y0) {
            return false;
        }
        d3a d3aVar = zlbVar.E0;
        return (d3aVar == null || !(d3aVar.y.i || d3aVar.M)) && !zlbVar.I() && zlbVar.q2 == null;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        zlb zlbVar = this.a.f0;
        elb elbVar = zlbVar.C0;
        if (elbVar == null || zlbVar.T1 || zlbVar.Q1 || !elbVar.isInited() || zlbVar.g0 != 0 || zlbVar.P1 == -1) {
            return false;
        }
        zlbVar.C0.switchCamera();
        zlbVar.P0.d(180.0f);
        oj7.e1().edit().putBoolean("stories_camera", zlbVar.C0.isFrontface()).apply();
        if (zlbVar.q0()) {
            zlbVar.s.c(null);
            return true;
        }
        zlbVar.s.d();
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        elb elbVar = this.a.f0.C0;
        if (elbVar == null) {
            return false;
        }
        elbVar.O = null;
        elbVar.L = -1L;
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        ylb ylbVar = this.a;
        ylbVar.d0 = 0.0f;
        ylbVar.e0 = 0.0f;
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        d3a d3aVar;
        elb elbVar;
        ued uedVar;
        nlb nlbVar;
        ylb ylbVar = this.a;
        zlb zlbVar = ylbVar.f0;
        ValueAnimator valueAnimator = zlbVar.F;
        if ((valueAnimator != null && valueAnimator.isRunning()) || (((d3aVar = zlbVar.E0) != null && (d3aVar.y.i || d3aVar.M)) || zlbVar.P0.y0 || (((elbVar = zlbVar.C0) != null && elbVar.s) || ylbVar.b0 || (((uedVar = zlbVar.W0) != null && (uedVar.G || uedVar.H)) || zlbVar.H())))) {
            return false;
        }
        boolean z = true;
        ylbVar.W = true;
        if (zlbVar.X) {
            if (Math.abs(zlbVar.r.a) >= bm.M(1.0f)) {
                if ((f2 <= 0.0f || Math.abs(f2) <= 2000.0f || Math.abs(f2) <= Math.abs(f)) && zlbVar.L <= 0.4f) {
                    zlbVar.c();
                } else {
                    zlbVar.p(true);
                }
            } else if (zlbVar.N0 != null && !zlbVar.M0 && zlbVar.P1 != -1) {
                if (Math.abs(f2) <= 200.0f || (zlbVar.N0.d.canScrollVertically(-1) && zlbVar.L0)) {
                    zlbVar.d(!zlbVar.R1 && zlbVar.N0.getTranslationY() < ((float) zlbVar.N0.getPadding()));
                } else {
                    zlbVar.d(!zlbVar.R1 && f2 < 0.0f);
                }
            }
            zlbVar.M0 = false;
            zlbVar.X = false;
            zlbVar.Y = false;
            if (z && (nlbVar = zlbVar.B0) != null) {
                nlbVar.a();
            }
            return z;
        }
        z = false;
        zlbVar.M0 = false;
        zlbVar.X = false;
        zlbVar.Y = false;
        if (z) {
            nlbVar.a();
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
        d3a d3aVar;
        elb elbVar;
        ued uedVar;
        ky4 ky4Var;
        float max;
        ylb ylbVar = this.a;
        zlb zlbVar = ylbVar.f0;
        ValueAnimator valueAnimator = zlbVar.F;
        if ((valueAnimator != null && valueAnimator.isRunning()) || zlbVar.p2 != null || zlbVar.o2 != null || (((d3aVar = zlbVar.E0) != null && (d3aVar.y.i || d3aVar.M)) || zlbVar.P0.y0 || (((elbVar = zlbVar.C0) != null && elbVar.s) || ylbVar.b0 || (((uedVar = zlbVar.W0) != null && (uedVar.G || uedVar.H)) || zlbVar.H() || zlbVar.R1 || zlbVar.Q1 || zlbVar.g0 != 0)))) {
            return false;
        }
        if (!zlbVar.Y) {
            float f3 = ylbVar.d0 + f2;
            ylbVar.d0 = f3;
            if (!zlbVar.X && Math.abs(f3) >= bm.e) {
                nlb nlbVar = zlbVar.B0;
                if (nlbVar != null) {
                    nlbVar.a();
                }
                zlbVar.X = true;
            }
        }
        if (zlbVar.X) {
            int measuredHeight = (zlbVar.n.getMeasuredHeight() - ((int) (bm.q.y * 0.35f))) - (a.getCurrentActionBarHeight() + bm.m);
            ky4 ky4Var2 = zlbVar.N0;
            if (ky4Var2 != null) {
                float f4 = measuredHeight;
                if (ky4Var2.getTranslationY() < f4) {
                    ylbVar.c0 = zlbVar.N0.getTranslationY() - f4;
                    ky4Var = zlbVar.N0;
                    if (ky4Var != null && ky4Var.d.canScrollVertically(-1)) {
                        f2 = Math.max(0.0f, f2);
                    }
                    float f5 = ylbVar.c0 - f2;
                    ylbVar.c0 = f5;
                    max = Math.max(-measuredHeight, f5);
                    ylbVar.c0 = max;
                    if (zlbVar.g0 == 1) {
                        max = Math.max(0.0f, max);
                        ylbVar.c0 = max;
                    }
                    if (max < 0.0f) {
                        zlbVar.r.setTranslationY(max);
                        ky4 ky4Var3 = zlbVar.N0;
                        if (ky4Var3 != null) {
                            ky4Var3.setTranslationY(measuredHeight);
                        }
                    } else {
                        zlbVar.r.setTranslationY(0.0f);
                        if (zlbVar.N0 == null) {
                            zlbVar.s(false);
                        }
                        zlbVar.N0.setTranslationY(measuredHeight + ylbVar.c0);
                    }
                }
            }
            ylbVar.c0 = zlbVar.r.a;
            ky4Var = zlbVar.N0;
            if (ky4Var != null) {
                f2 = Math.max(0.0f, f2);
            }
            float f52 = ylbVar.c0 - f2;
            ylbVar.c0 = f52;
            max = Math.max(-measuredHeight, f52);
            ylbVar.c0 = max;
            if (zlbVar.g0 == 1) {
            }
            if (max < 0.0f) {
            }
        }
        if (!zlbVar.X) {
            float f6 = ylbVar.e0 + f;
            ylbVar.e0 = f6;
            if (!zlbVar.Y && Math.abs(f6) >= bm.e) {
                nlb nlbVar2 = zlbVar.B0;
                if (nlbVar2 != null) {
                    nlbVar2.a();
                }
                zlbVar.Y = true;
            }
        }
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        elb elbVar = this.a.f0.C0;
        if (elbVar == null) {
            return false;
        }
        av3 av3Var = elbVar.O;
        if (av3Var == null) {
            return true;
        }
        av3Var.run();
        elbVar.O = null;
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        zlb zlbVar = this.a.f0;
        zlbVar.X = false;
        zlbVar.Y = false;
        if (!a() && onSingleTapConfirmed(motionEvent)) {
            return true;
        }
        if (!zlbVar.I() || motionEvent.getY() >= zlbVar.N0.h()) {
            return false;
        }
        zlbVar.d(false);
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
