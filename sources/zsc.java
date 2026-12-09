// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class zsc extends FrameLayout {
    public float a;
    public float b;
    public boolean c;
    public long d;
    public final /* synthetic */ etc e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zsc(etc etcVar, Activity activity) {
        super(activity);
        this.e = etcVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x001a, code lost:
    
        if (r0.b0 == false) goto L20;
     */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean drawChild(Canvas canvas, View view, long j) {
        etc etcVar = this.e;
        if (view == etcVar.w) {
            if (etcVar.n0 || etcVar.m0) {
                return false;
            }
        } else if (view != etcVar.d0) {
            if (view == etcVar.Z) {
            }
            return super.drawChild(canvas, view, j);
        }
        if (etcVar.g1 || etcVar.i1 != null) {
            canvas.save();
            float f = etcVar.f1;
            canvas.scale(f, f, etcVar.b1, etcVar.c1);
            canvas.translate(etcVar.Y0, etcVar.Z0);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        etc etcVar = this.e;
        psc pscVar = etcVar.T0;
        if (motionEvent.getActionMasked() == 1) {
            etcVar.E.b(false, false);
            etcVar.w.a();
            bm.r(pscVar);
            if (etcVar.p0 == 3) {
                bm.g3(pscVar, 10000L);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        pvc pvcVar;
        etc etcVar = this.e;
        psc pscVar = etcVar.T0;
        if (motionEvent.getActionMasked() == 1) {
            etcVar.E.b(false, false);
            etcVar.w.a();
            bm.r(pscVar);
            if (etcVar.p0 == 3) {
                bm.g3(pscVar, 10000L);
            }
        }
        if (!etcVar.h1 && !etcVar.a1 && !etcVar.g1 && motionEvent.getActionMasked() != 0) {
            etcVar.e();
            return false;
        }
        if (motionEvent.getActionMasked() == 0) {
            etcVar.h1 = false;
            etcVar.a1 = false;
            etcVar.g1 = false;
        }
        yuc yucVar = etcVar.m0 ? etcVar.d0 : etcVar.e0;
        if (motionEvent.getActionMasked() == 0 || motionEvent.getActionMasked() == 5) {
            if (motionEvent.getActionMasked() == 0) {
                RectF rectF = bm.P;
                rectF.set(yucVar.getX(), yucVar.getY(), yucVar.getX() + yucVar.getMeasuredWidth(), yucVar.getY() + yucVar.getMeasuredHeight());
                rectF.inset(((yucVar.getMeasuredHeight() * yucVar.U) - yucVar.getMeasuredHeight()) / 2.0f, ((yucVar.getMeasuredWidth() * yucVar.U) - yucVar.getMeasuredWidth()) / 2.0f);
                boolean z = xe5.q5;
                float f = rectF.top;
                if (z) {
                    rectF.top = Math.max(f, a.getCurrentActionBarHeight());
                    rectF.right = Math.min(rectF.right, yucVar.getMeasuredWidth() - bm.M(90.0f));
                } else {
                    rectF.top = Math.max(f, a.getCurrentActionBarHeight());
                    rectF.bottom = Math.min(rectF.bottom, yucVar.getMeasuredHeight() - bm.M(90.0f));
                }
                boolean contains = rectF.contains(motionEvent.getX(), motionEvent.getY());
                etcVar.h1 = contains;
                if (!contains) {
                    etcVar.e();
                }
            }
            if (etcVar.h1 && !etcVar.a1 && motionEvent.getPointerCount() == 2) {
                etcVar.X0 = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                float x = (motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f;
                etcVar.b1 = x;
                etcVar.V0 = x;
                float y = (motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f;
                etcVar.c1 = y;
                etcVar.W0 = y;
                etcVar.f1 = 1.0f;
                etcVar.d1 = motionEvent.getPointerId(0);
                etcVar.e1 = motionEvent.getPointerId(1);
                etcVar.a1 = true;
            }
        } else if (motionEvent.getActionMasked() == 2 && etcVar.a1) {
            int i = -1;
            int i2 = -1;
            for (int i3 = 0; i3 < motionEvent.getPointerCount(); i3++) {
                if (etcVar.d1 == motionEvent.getPointerId(i3)) {
                    i = i3;
                }
                if (etcVar.e1 == motionEvent.getPointerId(i3)) {
                    i2 = i3;
                }
            }
            if (i == -1 || i2 == -1) {
                getParent().requestDisallowInterceptTouchEvent(false);
                etcVar.e();
            } else {
                float hypot = ((float) Math.hypot(motionEvent.getX(i2) - motionEvent.getX(i), motionEvent.getY(i2) - motionEvent.getY(i))) / etcVar.X0;
                etcVar.f1 = hypot;
                if (hypot > 1.005f && !etcVar.g1) {
                    etcVar.X0 = (float) Math.hypot(motionEvent.getX(i2) - motionEvent.getX(i), motionEvent.getY(i2) - motionEvent.getY(i));
                    float x2 = (motionEvent.getX(i2) + motionEvent.getX(i)) / 2.0f;
                    etcVar.b1 = x2;
                    etcVar.V0 = x2;
                    float y2 = (motionEvent.getY(i2) + motionEvent.getY(i)) / 2.0f;
                    etcVar.c1 = y2;
                    etcVar.W0 = y2;
                    etcVar.f1 = 1.0f;
                    etcVar.Y0 = 0.0f;
                    etcVar.Z0 = 0.0f;
                    getParent().requestDisallowInterceptTouchEvent(true);
                    etcVar.g1 = true;
                    etcVar.a1 = true;
                }
                float x3 = (motionEvent.getX(i2) + motionEvent.getX(i)) / 2.0f;
                float y3 = (motionEvent.getY(i2) + motionEvent.getY(i)) / 2.0f;
                float f2 = etcVar.V0 - x3;
                float f3 = etcVar.W0 - y3;
                float f4 = etcVar.f1;
                etcVar.Y0 = (-f2) / f4;
                etcVar.Z0 = (-f3) / f4;
                invalidate();
            }
        } else if (motionEvent.getActionMasked() == 1 || ((motionEvent.getActionMasked() == 6 && motionEvent.getPointerCount() >= 2 && ((etcVar.d1 == motionEvent.getPointerId(0) && etcVar.e1 == motionEvent.getPointerId(1)) || (etcVar.d1 == motionEvent.getPointerId(1) && etcVar.e1 == motionEvent.getPointerId(0)))) || motionEvent.getActionMasked() == 3)) {
            getParent().requestDisallowInterceptTouchEvent(false);
            etcVar.e();
        }
        etcVar.s.invalidate();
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
            float f6 = etcVar.t0;
            if (f5 < f6 * f6 && currentTimeMillis - this.d < 300 && currentTimeMillis - etcVar.K0 > 300) {
                etcVar.K0 = System.currentTimeMillis();
                if (etcVar.C0) {
                    etcVar.c(false);
                } else if (etcVar.z0) {
                    etcVar.r(!etcVar.x0);
                    etcVar.q0 = etcVar.p0;
                    if (!etcVar.x0 && (pvcVar = etcVar.N0) != null && pvcVar.W) {
                        pvcVar.f(true);
                    }
                    etcVar.y();
                }
            }
            this.c = false;
        }
        return etcVar.h1 || this.c;
    }
}
