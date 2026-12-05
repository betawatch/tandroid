// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class zrc extends FrameLayout {
    public float a;
    public float b;
    public boolean c;
    public long d;
    public final /* synthetic */ esc e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zrc(esc escVar, Activity activity) {
        super(activity);
        this.e = escVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x001a, code lost:
    
        if (r0.b0 == false) goto L20;
     */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean drawChild(Canvas canvas, View view, long j) {
        esc escVar = this.e;
        if (view == escVar.w) {
            if (escVar.n0 || escVar.m0) {
                return false;
            }
        } else if (view != escVar.d0) {
            if (view == escVar.Z) {
            }
            return super.drawChild(canvas, view, j);
        }
        if (escVar.g1 || escVar.i1 != null) {
            canvas.save();
            float f = escVar.f1;
            canvas.scale(f, f, escVar.b1, escVar.c1);
            canvas.translate(escVar.Y0, escVar.Z0);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        esc escVar = this.e;
        prc prcVar = escVar.T0;
        if (motionEvent.getActionMasked() == 1) {
            escVar.E.b(false, false);
            escVar.w.a();
            pl.r(prcVar);
            if (escVar.p0 == 3) {
                pl.f3(prcVar, 10000L);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        puc pucVar;
        esc escVar = this.e;
        prc prcVar = escVar.T0;
        if (motionEvent.getActionMasked() == 1) {
            escVar.E.b(false, false);
            escVar.w.a();
            pl.r(prcVar);
            if (escVar.p0 == 3) {
                pl.f3(prcVar, 10000L);
            }
        }
        if (!escVar.h1 && !escVar.a1 && !escVar.g1 && motionEvent.getActionMasked() != 0) {
            escVar.e();
            return false;
        }
        if (motionEvent.getActionMasked() == 0) {
            escVar.h1 = false;
            escVar.a1 = false;
            escVar.g1 = false;
        }
        ztc ztcVar = escVar.m0 ? escVar.d0 : escVar.e0;
        if (motionEvent.getActionMasked() == 0 || motionEvent.getActionMasked() == 5) {
            if (motionEvent.getActionMasked() == 0) {
                RectF rectF = pl.P;
                rectF.set(ztcVar.getX(), ztcVar.getY(), ztcVar.getX() + ztcVar.getMeasuredWidth(), ztcVar.getY() + ztcVar.getMeasuredHeight());
                rectF.inset(((ztcVar.getMeasuredHeight() * ztcVar.U) - ztcVar.getMeasuredHeight()) / 2.0f, ((ztcVar.getMeasuredWidth() * ztcVar.U) - ztcVar.getMeasuredWidth()) / 2.0f);
                boolean z = nd5.q5;
                float f = rectF.top;
                if (z) {
                    rectF.top = Math.max(f, a.getCurrentActionBarHeight());
                    rectF.right = Math.min(rectF.right, ztcVar.getMeasuredWidth() - pl.M(90.0f));
                } else {
                    rectF.top = Math.max(f, a.getCurrentActionBarHeight());
                    rectF.bottom = Math.min(rectF.bottom, ztcVar.getMeasuredHeight() - pl.M(90.0f));
                }
                boolean contains = rectF.contains(motionEvent.getX(), motionEvent.getY());
                escVar.h1 = contains;
                if (!contains) {
                    escVar.e();
                }
            }
            if (escVar.h1 && !escVar.a1 && motionEvent.getPointerCount() == 2) {
                escVar.X0 = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                float x = (motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f;
                escVar.b1 = x;
                escVar.V0 = x;
                float y = (motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f;
                escVar.c1 = y;
                escVar.W0 = y;
                escVar.f1 = 1.0f;
                escVar.d1 = motionEvent.getPointerId(0);
                escVar.e1 = motionEvent.getPointerId(1);
                escVar.a1 = true;
            }
        } else if (motionEvent.getActionMasked() == 2 && escVar.a1) {
            int i = -1;
            int i2 = -1;
            for (int i3 = 0; i3 < motionEvent.getPointerCount(); i3++) {
                if (escVar.d1 == motionEvent.getPointerId(i3)) {
                    i = i3;
                }
                if (escVar.e1 == motionEvent.getPointerId(i3)) {
                    i2 = i3;
                }
            }
            if (i == -1 || i2 == -1) {
                getParent().requestDisallowInterceptTouchEvent(false);
                escVar.e();
            } else {
                float hypot = ((float) Math.hypot(motionEvent.getX(i2) - motionEvent.getX(i), motionEvent.getY(i2) - motionEvent.getY(i))) / escVar.X0;
                escVar.f1 = hypot;
                if (hypot > 1.005f && !escVar.g1) {
                    escVar.X0 = (float) Math.hypot(motionEvent.getX(i2) - motionEvent.getX(i), motionEvent.getY(i2) - motionEvent.getY(i));
                    float x2 = (motionEvent.getX(i2) + motionEvent.getX(i)) / 2.0f;
                    escVar.b1 = x2;
                    escVar.V0 = x2;
                    float y2 = (motionEvent.getY(i2) + motionEvent.getY(i)) / 2.0f;
                    escVar.c1 = y2;
                    escVar.W0 = y2;
                    escVar.f1 = 1.0f;
                    escVar.Y0 = 0.0f;
                    escVar.Z0 = 0.0f;
                    getParent().requestDisallowInterceptTouchEvent(true);
                    escVar.g1 = true;
                    escVar.a1 = true;
                }
                float x3 = (motionEvent.getX(i2) + motionEvent.getX(i)) / 2.0f;
                float y3 = (motionEvent.getY(i2) + motionEvent.getY(i)) / 2.0f;
                float f2 = escVar.V0 - x3;
                float f3 = escVar.W0 - y3;
                float f4 = escVar.f1;
                escVar.Y0 = (-f2) / f4;
                escVar.Z0 = (-f3) / f4;
                invalidate();
            }
        } else if (motionEvent.getActionMasked() == 1 || ((motionEvent.getActionMasked() == 6 && motionEvent.getPointerCount() >= 2 && ((escVar.d1 == motionEvent.getPointerId(0) && escVar.e1 == motionEvent.getPointerId(1)) || (escVar.d1 == motionEvent.getPointerId(1) && escVar.e1 == motionEvent.getPointerId(0)))) || motionEvent.getActionMasked() == 3)) {
            getParent().requestDisallowInterceptTouchEvent(false);
            escVar.e();
        }
        escVar.s.invalidate();
        int action = motionEvent.getAction();
        if (action == 0) {
            this.a = motionEvent.getX();
            this.b = motionEvent.getY();
            this.c = true;
            this.d = System.currentTimeMillis();
        } else if (action != 1) {
            if (action == 3) {
                this.c = false;
            }
        } else if (this.c) {
            float x4 = motionEvent.getX() - this.a;
            float y4 = motionEvent.getY() - this.b;
            long currentTimeMillis = System.currentTimeMillis();
            float f5 = (y4 * y4) + (x4 * x4);
            float f6 = escVar.t0;
            if (f5 < f6 * f6 && currentTimeMillis - this.d < 300 && currentTimeMillis - escVar.K0 > 300) {
                escVar.K0 = System.currentTimeMillis();
                if (escVar.C0) {
                    escVar.c(false);
                } else if (escVar.z0) {
                    escVar.r(!escVar.x0);
                    escVar.q0 = escVar.p0;
                    if (!escVar.x0 && (pucVar = escVar.N0) != null && pucVar.W) {
                        pucVar.f(true);
                    }
                    escVar.y();
                }
            }
            this.c = false;
        }
        return escVar.h1 || this.c;
    }
}
