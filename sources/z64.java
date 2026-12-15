// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public abstract class z64 extends FrameLayout {
    public boolean a;
    public final wl4 b;
    public boolean c;
    public float d;
    public float e;
    public boolean f;

    public z64(Context context, wl4 wl4Var) {
        super(context);
        this.b = wl4Var;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (this.a && (view instanceof uc9)) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.view.ViewGroup
    public final void measureChildWithMargins(View view, int i, int i2, int i3, int i4) {
        if (!(view instanceof wvb)) {
            super.measureChildWithMargins(view, i, i2, i3, i4);
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width), 0);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        g74 g74Var;
        wl4 wl4Var = this.b;
        switch (wl4Var.a) {
            case 13:
                g74Var = ((yk8) wl4Var.b).t0;
                break;
            default:
                g74Var = ((ykb) wl4Var.b).k0;
                break;
        }
        if (g74Var == null) {
            return false;
        }
        if (motionEvent.getPointerCount() != 1) {
            g74Var.n = false;
            g74Var.r = true;
            this.c = false;
            this.f = true;
            invalidate();
            return true;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.c = false;
            g74Var.n = false;
            g74Var.r = false;
            this.d = motionEvent.getX();
            this.e = motionEvent.getY();
            this.f = false;
            return true;
        }
        if (!this.f && actionMasked == 2) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (this.c || l4f.a(x, y, this.d, this.e) > bm.e) {
                this.c = true;
                g74Var.n = true;
                g74Var.e(x - this.d, y - this.e);
                this.d = x;
                this.e = y;
                return true;
            }
        } else if (actionMasked == 1 || actionMasked == 3) {
            g74Var.n = false;
            g74Var.r = true;
            if (!this.c) {
                switch (wl4Var.a) {
                    case 13:
                        ((yk8) wl4Var.b).n0(null, true);
                        break;
                    default:
                        ykb ykbVar = (ykb) wl4Var.b;
                        ykbVar.x0(null, true);
                        if (ykbVar.n0) {
                            ulb ulbVar = ykbVar.f2;
                            ulbVar.d1.f.l();
                            ulbVar.l0(-1, false, true);
                            ykbVar.n0 = false;
                        }
                        ykbVar.I0(false);
                        break;
                }
            }
            invalidate();
            return false;
        }
        return true;
    }
}
