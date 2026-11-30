// default package

import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class vm4 extends lw4 {
    public float a;
    public float b;
    public final /* synthetic */ int c;
    public final /* synthetic */ zm4 d;

    public vm4(zm4 zm4Var, int i) {
        this.d = zm4Var;
        this.c = i;
    }

    @Override // lw4
    public final boolean a() {
        zm4 zm4Var = this.d;
        return (zm4Var.d || zm4Var.N || zm4Var.K || !zm4Var.c()) ? false : true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        zm4 zm4Var = this.d;
        qic qicVar = zm4Var.I;
        th8 th8Var = zm4Var.b;
        if (zm4Var.b() && zm4Var.c()) {
            boolean z = motionEvent.getX() >= ((float) zm4Var.A) * 0.5f;
            long duration = th8Var.getDuration();
            long k = th8Var.k();
            long j = (z ? 10000 : -10000) + k;
            if (j > duration) {
                j = duration;
            } else if (j < 0) {
                if (j >= -9000) {
                    j = 0;
                }
                return true;
            }
            if (k != j) {
                qicVar.c(true);
                qicVar.b(!z);
                long j2 = qicVar.o + 10000;
                qicVar.o = j2;
                qicVar.p = xd6.G((int) (j2 / 1000), "Seconds", new Object[0]);
                th8Var.g(j);
                qicVar.e(0L);
                zm4Var.L = j / duration;
                xm4 xm4Var = zm4Var.q;
                if (xm4Var != null) {
                    xm4Var.invalidate();
                }
                rm4 rm4Var = zm4Var.o;
                if (rm4Var != null) {
                    rm4Var.invalidate();
                }
                if (!zm4Var.x) {
                    zm4Var.x = true;
                    zm4Var.q(true);
                    if (!zm4Var.z) {
                        zm4Var.z = true;
                        hl.e3(zm4Var.V, 2500L);
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        zm4 zm4Var = this.d;
        if (zm4Var.x) {
            for (int i = 1; i < zm4Var.k.getChildCount(); i++) {
                View childAt = zm4Var.k.getChildAt(i);
                if (childAt.dispatchTouchEvent(motionEvent)) {
                    zm4Var.w = childAt;
                    return true;
                }
            }
        }
        this.a = zm4Var.E;
        this.b = zm4Var.F;
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        zm4 zm4Var = this.d;
        if (zm4Var.d && zm4Var.u && zm4Var.h() > 0.0f && Math.abs(f) > hl.M(800.0f)) {
            if ((f < 0.0f) == ((((float) zm4Var.A) / 2.0f) + zm4Var.E < ((float) hl.q.x) / 2.0f)) {
                zm4Var.o();
                return true;
            }
        }
        if (!zm4Var.u || zm4Var.v) {
            return false;
        }
        pta ptaVar = zm4Var.G;
        ptaVar.a = f;
        ptaVar.b = zm4Var.E;
        ptaVar.c = true;
        ptaVar.m.i = zm4.p((f / 7.0f) + r6, zm4Var.A);
        zm4Var.G.h();
        pta ptaVar2 = zm4Var.H;
        ptaVar2.a = f2;
        ptaVar2.b = zm4Var.F;
        ptaVar2.c = true;
        ptaVar2.m.i = zm4.e((f2 / 10.0f) + r6, zm4Var.B);
        zm4Var.H.h();
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        zm4 zm4Var = this.d;
        WindowManager.LayoutParams layoutParams = zm4Var.f;
        if (!zm4Var.u && zm4Var.y == null && !zm4Var.v) {
            float abs = Math.abs(f);
            float f3 = this.c;
            if (abs >= f3 || Math.abs(f2) >= f3) {
                zm4Var.u = true;
                zm4Var.G.d();
                zm4Var.H.d();
                zm4Var.R = false;
                zm4Var.b.S();
                hl.r(zm4Var.T);
            }
        }
        if (zm4Var.u && motionEvent != null) {
            float rawX = (motionEvent2.getRawX() + this.a) - motionEvent.getRawX();
            float rawY = (motionEvent2.getRawY() + this.b) - motionEvent.getRawY();
            zm4Var.F = rawY;
            pta ptaVar = zm4Var.G;
            if (ptaVar.f) {
                ptaVar.m.i = rawX;
            } else {
                zm4Var.E = rawX;
                layoutParams.x = (int) rawX;
            }
            layoutParams.y = (int) rawY;
            zm4Var.v();
            if (zm4Var.d) {
                zm4Var.j.setAlpha(1.0f - (xxe.a(zm4Var.h() / (zm4Var.A / 2.0f), 0.0f, 1.0f) * 0.5f));
            }
        }
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        zm4 zm4Var = this.d;
        sm4 sm4Var = zm4Var.V;
        if (zm4Var.d) {
            zm4Var.r();
            return true;
        }
        if (zm4Var.y == null) {
            if (zm4Var.z) {
                hl.r(sm4Var);
                zm4Var.z = false;
            }
            boolean z = !zm4Var.x;
            zm4Var.x = z;
            zm4Var.q(z);
            if (zm4Var.x) {
                hl.e3(sm4Var, 2500L);
                zm4Var.z = true;
            }
        }
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        if (a()) {
            return super.onSingleTapUp(motionEvent);
        }
        onSingleTapConfirmed(motionEvent);
        return true;
    }
}
