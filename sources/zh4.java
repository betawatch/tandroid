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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class zh4 extends TextView implements ypd {
    public nn a;
    public final Paint b;
    private final Path c;
    public final RectF d;
    public ValueAnimator e;
    public float f;
    public float h;
    public float n;
    public boolean r;
    public int s;
    public final /* synthetic */ ei4 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zh4(ei4 ei4Var, Context context) {
        super(context);
        this.w = ei4Var;
        this.b = new Paint(1);
        this.c = new Path();
        this.d = new RectF();
        this.h = -1.0f;
        int M = an.M(14.0f);
        int q1 = fqd.q1(0.25f, fqd.u0(fqd.h6, ei4Var.a));
        setForeground(fqd.h0(M, M, M, M, 0, q1, q1));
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
            this.e.setInterpolator(c93.h);
            this.e.addUpdateListener(new fh4((Object) this, (byte) 4));
            this.e.start();
        }
    }

    public final void b() {
        this.r = true;
        int i = fqd.h6;
        bqd bqdVar = this.w.a;
        int f = fr2.f(this.f, fqd.u0(i, bqdVar), fqd.u0(fqd.Bi, bqdVar));
        if (getCurrentTextColor() != f) {
            setTextColor(f);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        nn nnVar = this.a;
        if (nnVar != null) {
            nnVar.a();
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
        nn nnVar = this.a;
        if (nnVar != null) {
            nnVar.b();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        int i = fqd.h6;
        bqd bqdVar = this.w.a;
        int u0 = fqd.u0(i, bqdVar);
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.d;
        rectF.set(0.0f, 0.0f, width, height);
        this.c.rewind();
        Path path = this.c;
        float M = an.M(14.0f);
        float M2 = an.M(14.0f);
        Path.Direction direction = Path.Direction.CW;
        path.addRoundRect(rectF, M, M2, direction);
        canvas.save();
        canvas.clipPath(this.c);
        int q1 = fqd.q1(0.1f, u0);
        Paint paint = this.b;
        paint.setColor(q1);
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
            paint.setColor(fqd.u0(fqd.xi, bqdVar));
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

    @Override // ypd
    public final void updateColors() {
        try {
            if (this.r) {
                b();
            }
            int q1 = fqd.q1(0.25f, fqd.u0(fqd.h6, this.w.a));
            if (q1 != this.s) {
                this.s = q1;
                fqd.G1(getForeground(), q1, true);
            }
            invalidate();
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.a || super.verifyDrawable(drawable);
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}
