// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class vuc extends FrameLayout {
    public float a;
    public float b;
    public boolean c;
    public long d;
    public final /* synthetic */ avc e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vuc(avc avcVar, Activity activity) {
        super(activity);
        this.e = avcVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x001a, code lost:
    
        if (r0.b0 == false) goto L20;
     */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean drawChild(Canvas canvas, View view, long j) {
        avc avcVar = this.e;
        if (view == avcVar.w) {
            if (avcVar.n0 || avcVar.m0) {
                return false;
            }
        } else if (view != avcVar.d0) {
            if (view == avcVar.Z) {
            }
            return super.drawChild(canvas, view, j);
        }
        if (avcVar.g1 || avcVar.i1 != null) {
            canvas.save();
            float f = avcVar.f1;
            canvas.scale(f, f, avcVar.b1, avcVar.c1);
            canvas.translate(avcVar.Y0, avcVar.Z0);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        avc avcVar = this.e;
        luc lucVar = avcVar.T0;
        if (motionEvent.getActionMasked() == 1) {
            avcVar.E.b(false, false);
            avcVar.w.a();
            bm.r(lucVar);
            if (avcVar.p0 == 3) {
                bm.g3(lucVar, 10000L);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        mxc mxcVar;
        avc avcVar = this.e;
        luc lucVar = avcVar.T0;
        if (motionEvent.getActionMasked() == 1) {
            avcVar.E.b(false, false);
            avcVar.w.a();
            bm.r(lucVar);
            if (avcVar.p0 == 3) {
                bm.g3(lucVar, 10000L);
            }
        }
        if (!avcVar.h1 && !avcVar.a1 && !avcVar.g1 && motionEvent.getActionMasked() != 0) {
            avcVar.e();
            return false;
        }
        if (motionEvent.getActionMasked() == 0) {
            avcVar.h1 = false;
            avcVar.a1 = false;
            avcVar.g1 = false;
        }
        vwc vwcVar = avcVar.m0 ? avcVar.d0 : avcVar.e0;
        if (motionEvent.getActionMasked() == 0 || motionEvent.getActionMasked() == 5) {
            if (motionEvent.getActionMasked() == 0) {
                RectF rectF = bm.P;
                rectF.set(vwcVar.getX(), vwcVar.getY(), vwcVar.getX() + vwcVar.getMeasuredWidth(), vwcVar.getY() + vwcVar.getMeasuredHeight());
                rectF.inset(((vwcVar.getMeasuredHeight() * vwcVar.U) - vwcVar.getMeasuredHeight()) / 2.0f, ((vwcVar.getMeasuredWidth() * vwcVar.U) - vwcVar.getMeasuredWidth()) / 2.0f);
                boolean z = xf5.q5;
                float f = rectF.top;
                if (z) {
                    rectF.top = Math.max(f, a.getCurrentActionBarHeight());
                    rectF.right = Math.min(rectF.right, vwcVar.getMeasuredWidth() - bm.M(90.0f));
                } else {
                    rectF.top = Math.max(f, a.getCurrentActionBarHeight());
                    rectF.bottom = Math.min(rectF.bottom, vwcVar.getMeasuredHeight() - bm.M(90.0f));
                }
                boolean contains = rectF.contains(motionEvent.getX(), motionEvent.getY());
                avcVar.h1 = contains;
                if (!contains) {
                    avcVar.e();
                }
            }
            if (avcVar.h1 && !avcVar.a1 && motionEvent.getPointerCount() == 2) {
                avcVar.X0 = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                float x = (motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f;
                avcVar.b1 = x;
                avcVar.V0 = x;
                float y = (motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f;
                avcVar.c1 = y;
                avcVar.W0 = y;
                avcVar.f1 = 1.0f;
                avcVar.d1 = motionEvent.getPointerId(0);
                avcVar.e1 = motionEvent.getPointerId(1);
                avcVar.a1 = true;
            }
        } else if (motionEvent.getActionMasked() == 2 && avcVar.a1) {
            int i = -1;
            int i2 = -1;
            for (int i3 = 0; i3 < motionEvent.getPointerCount(); i3++) {
                if (avcVar.d1 == motionEvent.getPointerId(i3)) {
                    i = i3;
                }
                if (avcVar.e1 == motionEvent.getPointerId(i3)) {
                    i2 = i3;
                }
            }
            if (i == -1 || i2 == -1) {
                getParent().requestDisallowInterceptTouchEvent(false);
                avcVar.e();
            } else {
                float hypot = ((float) Math.hypot(motionEvent.getX(i2) - motionEvent.getX(i), motionEvent.getY(i2) - motionEvent.getY(i))) / avcVar.X0;
                avcVar.f1 = hypot;
                if (hypot > 1.005f && !avcVar.g1) {
                    avcVar.X0 = (float) Math.hypot(motionEvent.getX(i2) - motionEvent.getX(i), motionEvent.getY(i2) - motionEvent.getY(i));
                    float x2 = (motionEvent.getX(i2) + motionEvent.getX(i)) / 2.0f;
                    avcVar.b1 = x2;
                    avcVar.V0 = x2;
                    float y2 = (motionEvent.getY(i2) + motionEvent.getY(i)) / 2.0f;
                    avcVar.c1 = y2;
                    avcVar.W0 = y2;
                    avcVar.f1 = 1.0f;
                    avcVar.Y0 = 0.0f;
                    avcVar.Z0 = 0.0f;
                    getParent().requestDisallowInterceptTouchEvent(true);
                    avcVar.g1 = true;
                    avcVar.a1 = true;
                }
                float x3 = (motionEvent.getX(i2) + motionEvent.getX(i)) / 2.0f;
                float y3 = (motionEvent.getY(i2) + motionEvent.getY(i)) / 2.0f;
                float f2 = avcVar.V0 - x3;
                float f3 = avcVar.W0 - y3;
                float f4 = avcVar.f1;
                avcVar.Y0 = (-f2) / f4;
                avcVar.Z0 = (-f3) / f4;
                invalidate();
            }
        } else if (motionEvent.getActionMasked() == 1 || ((motionEvent.getActionMasked() == 6 && motionEvent.getPointerCount() >= 2 && ((avcVar.d1 == motionEvent.getPointerId(0) && avcVar.e1 == motionEvent.getPointerId(1)) || (avcVar.d1 == motionEvent.getPointerId(1) && avcVar.e1 == motionEvent.getPointerId(0)))) || motionEvent.getActionMasked() == 3)) {
            getParent().requestDisallowInterceptTouchEvent(false);
            avcVar.e();
        }
        avcVar.s.invalidate();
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
            float f6 = avcVar.t0;
            if (f5 < f6 * f6 && currentTimeMillis - this.d < 300 && currentTimeMillis - avcVar.K0 > 300) {
                avcVar.K0 = System.currentTimeMillis();
                if (avcVar.C0) {
                    avcVar.c(false);
                } else if (avcVar.z0) {
                    avcVar.r(!avcVar.x0);
                    avcVar.q0 = avcVar.p0;
                    if (!avcVar.x0 && (mxcVar = avcVar.N0) != null && mxcVar.W) {
                        mxcVar.f(true);
                    }
                    avcVar.y();
                }
            }
            this.c = false;
        }
        return avcVar.h1 || this.c;
    }
}
