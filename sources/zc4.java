// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import java.util.HashSet;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class zc4 extends TextView implements bwb {
    public nm a;
    public final Paint b;
    private final Path c;
    public final RectF d;
    public ValueAnimator e;
    public float f;
    public float h;
    public float n;
    public boolean r;
    public int s;
    public final /* synthetic */ ed4 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zc4(ed4 ed4Var, Context context) {
        super(context);
        this.w = ed4Var;
        this.b = new Paint(1);
        this.c = new Path();
        this.d = new RectF();
        this.h = -1.0f;
        int M = am.M(14.0f);
        int r1 = jwb.r1(0.25f, jwb.w0(jwb.n6, ed4Var.a));
        setForeground(jwb.i0(M, M, M, M, 0, r1, r1));
    }

    public final void a(boolean z, boolean z2) {
        if (z2 && isSelected() == z) {
            return;
        }
        setSelected(z);
        ValueAnimator valueAnimator = this.e;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (!z2) {
            this.f = z ? 1.0f : 0.0f;
            b();
            invalidate();
        } else {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.f, z ? 1.0f : 0.0f);
            this.e = ofFloat;
            ofFloat.setDuration(280L);
            this.e.setInterpolator(r63.h);
            this.e.addUpdateListener(new wc4((Object) this, (byte) 2));
            this.e.start();
        }
    }

    public final void b() {
        this.r = true;
        int i = jwb.n6;
        ewb ewbVar = this.w.a;
        int f = vo2.f(this.f, jwb.w0(i, ewbVar), jwb.w0(jwb.Hi, ewbVar));
        if (getCurrentTextColor() != f) {
            setTextColor(f);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        nm nmVar = this.a;
        if (nmVar != null) {
            nmVar.a();
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        ValueAnimator valueAnimator = this.e;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.f = isSelected() ? 1.0f : 0.0f;
        b();
        nm nmVar = this.a;
        if (nmVar != null) {
            nmVar.b();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        int i = jwb.n6;
        ewb ewbVar = this.w.a;
        int w0 = jwb.w0(i, ewbVar);
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.d;
        rectF.set(0.0f, 0.0f, width, height);
        this.c.rewind();
        Path path = this.c;
        float M = am.M(14.0f);
        float M2 = am.M(14.0f);
        Path.Direction direction = Path.Direction.CW;
        path.addRoundRect(rectF, M, M2, direction);
        canvas.save();
        canvas.clipPath(this.c);
        int r1 = jwb.r1(0.1f, w0);
        Paint paint = this.b;
        paint.setColor(r1);
        canvas.drawRect(rectF, paint);
        if (this.f > 0.0f) {
            float f = this.h;
            if (f < 0.0f) {
                f = getWidth() / 2.0f;
            }
            float height2 = this.h < 0.0f ? getHeight() / 2.0f : this.n;
            float hypot = (float) Math.hypot(Math.max(f, getWidth() - f), Math.max(height2, getHeight() - height2));
            this.c.rewind();
            this.c.addCircle(f, height2, hypot * this.f, direction);
            canvas.clipPath(this.c);
            paint.setColor(jwb.w0(jwb.Di, ewbVar));
            canvas.drawRect(rectF, paint);
        }
        canvas.restore();
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.CheckBox");
        accessibilityNodeInfo.setCheckable(true);
        accessibilityNodeInfo.setChecked(isSelected());
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 0) {
            this.h = motionEvent.getX();
            this.n = motionEvent.getY();
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // bwb
    public final void updateColors() {
        try {
            if (this.r) {
                b();
            }
            int r1 = jwb.r1(0.25f, jwb.w0(jwb.n6, this.w.a));
            if (r1 != this.s) {
                this.s = r1;
                jwb.H1(getForeground(), r1, true);
            }
            invalidate();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.a || super.verifyDrawable(drawable);
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
    }
}
