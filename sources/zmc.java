// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class zmc extends FrameLayout {
    public float a;
    public float b;
    public boolean c;
    public long d;
    public final /* synthetic */ enc e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zmc(enc encVar, Activity activity) {
        super(activity);
        this.e = encVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x001a, code lost:
    
        if (r0.b0 == false) goto L20;
     */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean drawChild(Canvas canvas, View view, long j) {
        enc encVar = this.e;
        if (view == encVar.w) {
            if (encVar.n0 || encVar.m0) {
                return false;
            }
        } else if (view != encVar.d0) {
            if (view == encVar.Z) {
            }
            return super.drawChild(canvas, view, j);
        }
        if (encVar.g1 || encVar.i1 != null) {
            canvas.save();
            float f = encVar.f1;
            canvas.scale(f, f, encVar.b1, encVar.c1);
            canvas.translate(encVar.Y0, encVar.Z0);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        enc encVar = this.e;
        pmc pmcVar = encVar.T0;
        if (motionEvent.getActionMasked() == 1) {
            encVar.E.b(false, false);
            encVar.w.a();
            gl.r(pmcVar);
            if (encVar.p0 == 3) {
                gl.e3(pmcVar, 10000L);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        qpc qpcVar;
        enc encVar = this.e;
        pmc pmcVar = encVar.T0;
        if (motionEvent.getActionMasked() == 1) {
            encVar.E.b(false, false);
            encVar.w.a();
            gl.r(pmcVar);
            if (encVar.p0 == 3) {
                gl.e3(pmcVar, 10000L);
            }
        }
        if (!encVar.h1 && !encVar.a1 && !encVar.g1 && motionEvent.getActionMasked() != 0) {
            encVar.e();
            return false;
        }
        if (motionEvent.getActionMasked() == 0) {
            encVar.h1 = false;
            encVar.a1 = false;
            encVar.g1 = false;
        }
        apc apcVar = encVar.m0 ? encVar.d0 : encVar.e0;
        if (motionEvent.getActionMasked() == 0 || motionEvent.getActionMasked() == 5) {
            if (motionEvent.getActionMasked() == 0) {
                RectF rectF = gl.P;
                rectF.set(apcVar.getX(), apcVar.getY(), apcVar.getX() + apcVar.getMeasuredWidth(), apcVar.getY() + apcVar.getMeasuredHeight());
                rectF.inset(((apcVar.getMeasuredHeight() * apcVar.U) - apcVar.getMeasuredHeight()) / 2.0f, ((apcVar.getMeasuredWidth() * apcVar.U) - apcVar.getMeasuredWidth()) / 2.0f);
                boolean z = ha5.u5;
                float f = rectF.top;
                if (z) {
                    rectF.top = Math.max(f, a.getCurrentActionBarHeight());
                    rectF.right = Math.min(rectF.right, apcVar.getMeasuredWidth() - gl.M(90.0f));
                } else {
                    rectF.top = Math.max(f, a.getCurrentActionBarHeight());
                    rectF.bottom = Math.min(rectF.bottom, apcVar.getMeasuredHeight() - gl.M(90.0f));
                }
                boolean contains = rectF.contains(motionEvent.getX(), motionEvent.getY());
                encVar.h1 = contains;
                if (!contains) {
                    encVar.e();
                }
            }
            if (encVar.h1 && !encVar.a1 && motionEvent.getPointerCount() == 2) {
                encVar.X0 = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                float x = (motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f;
                encVar.b1 = x;
                encVar.V0 = x;
                float y = (motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f;
                encVar.c1 = y;
                encVar.W0 = y;
                encVar.f1 = 1.0f;
                encVar.d1 = motionEvent.getPointerId(0);
                encVar.e1 = motionEvent.getPointerId(1);
                encVar.a1 = true;
            }
        } else if (motionEvent.getActionMasked() == 2 && encVar.a1) {
            int i = -1;
            int i2 = -1;
            for (int i3 = 0; i3 < motionEvent.getPointerCount(); i3++) {
                if (encVar.d1 == motionEvent.getPointerId(i3)) {
                    i = i3;
                }
                if (encVar.e1 == motionEvent.getPointerId(i3)) {
                    i2 = i3;
                }
            }
            if (i == -1 || i2 == -1) {
                getParent().requestDisallowInterceptTouchEvent(false);
                encVar.e();
            } else {
                float hypot = ((float) Math.hypot(motionEvent.getX(i2) - motionEvent.getX(i), motionEvent.getY(i2) - motionEvent.getY(i))) / encVar.X0;
                encVar.f1 = hypot;
                if (hypot > 1.005f && !encVar.g1) {
                    encVar.X0 = (float) Math.hypot(motionEvent.getX(i2) - motionEvent.getX(i), motionEvent.getY(i2) - motionEvent.getY(i));
                    float x2 = (motionEvent.getX(i2) + motionEvent.getX(i)) / 2.0f;
                    encVar.b1 = x2;
                    encVar.V0 = x2;
                    float y2 = (motionEvent.getY(i2) + motionEvent.getY(i)) / 2.0f;
                    encVar.c1 = y2;
                    encVar.W0 = y2;
                    encVar.f1 = 1.0f;
                    encVar.Y0 = 0.0f;
                    encVar.Z0 = 0.0f;
                    getParent().requestDisallowInterceptTouchEvent(true);
                    encVar.g1 = true;
                    encVar.a1 = true;
                }
                float x3 = (motionEvent.getX(i2) + motionEvent.getX(i)) / 2.0f;
                float y3 = (motionEvent.getY(i2) + motionEvent.getY(i)) / 2.0f;
                float f2 = encVar.V0 - x3;
                float f3 = encVar.W0 - y3;
                float f4 = encVar.f1;
                encVar.Y0 = (-f2) / f4;
                encVar.Z0 = (-f3) / f4;
                invalidate();
            }
        } else if (motionEvent.getActionMasked() == 1 || ((motionEvent.getActionMasked() == 6 && motionEvent.getPointerCount() >= 2 && ((encVar.d1 == motionEvent.getPointerId(0) && encVar.e1 == motionEvent.getPointerId(1)) || (encVar.d1 == motionEvent.getPointerId(1) && encVar.e1 == motionEvent.getPointerId(0)))) || motionEvent.getActionMasked() == 3)) {
            getParent().requestDisallowInterceptTouchEvent(false);
            encVar.e();
        }
        encVar.s.invalidate();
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
            float f6 = encVar.t0;
            if (f5 < f6 * f6 && currentTimeMillis - this.d < 300 && currentTimeMillis - encVar.K0 > 300) {
                encVar.K0 = System.currentTimeMillis();
                if (encVar.C0) {
                    encVar.c(false);
                } else if (encVar.z0) {
                    encVar.r(!encVar.x0);
                    encVar.q0 = encVar.p0;
                    if (!encVar.x0 && (qpcVar = encVar.N0) != null && qpcVar.W) {
                        qpcVar.f(true);
                    }
                    encVar.y();
                }
            }
            this.c = false;
        }
        return encVar.h1 || this.c;
    }
}
