// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class wa4 extends FrameLayout {
    public boolean a;
    public final va4 b;
    public boolean c;
    public float d;
    public float e;
    public boolean f;

    public wa4(Context context, va4 va4Var) {
        super(context);
        this.b = va4Var;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (this.a && (view instanceof hl9)) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.view.ViewGroup
    public final void measureChildWithMargins(View view, int i, int i2, int i3, int i4) {
        if (!(view instanceof hpd)) {
            super.measureChildWithMargins(view, i, i2, i3, i4);
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width), 0);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        va4 va4Var = this.b;
        db4 v = va4Var.v();
        if (v == null) {
            return false;
        }
        if (motionEvent.getPointerCount() != 1) {
            v.n = false;
            v.r = true;
            this.c = false;
            this.f = true;
            invalidate();
            return true;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.c = false;
            v.n = false;
            v.r = false;
            this.d = motionEvent.getX();
            this.e = motionEvent.getY();
            this.f = false;
            return true;
        }
        if (!this.f && actionMasked == 2) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (this.c || w0h.a(x, y, this.d, this.e) > an.e) {
                this.c = true;
                v.n = true;
                v.e(x - this.d, y - this.e);
                this.d = x;
                this.e = y;
                return true;
            }
        } else if (actionMasked == 1 || actionMasked == 3) {
            v.n = false;
            v.r = true;
            if (!this.c) {
                va4Var.e();
            }
            invalidate();
            return false;
        }
        return true;
    }
}
