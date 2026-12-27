// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class w3f extends FrameLayout {
    public static final /* synthetic */ int M = 0;
    public AnimatorSet H;
    public int I;
    public int J;
    public final xpe K;
    public final /* synthetic */ a4f L;
    public final ImageReceiver a;
    public boolean b;
    public final TextPaint c;
    public StaticLayout d;
    public StaticLayout e;
    public final Paint f;
    public final Paint h;
    public final Paint n;
    public int r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w3f(a4f a4fVar, Activity activity) {
        super(activity);
        this.L = a4fVar;
        this.y = true;
        this.K = new xpe(this, (byte) 27);
        setWillNotDraw(false);
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        textPaint.setColor(-1);
        textPaint.setTextSize(an.M(12.0f));
        Paint paint = new Paint(1);
        this.f = paint;
        paint.setColor(-15095832);
        Paint paint2 = new Paint();
        this.h = paint2;
        paint2.setColor(-6975081);
        Paint paint3 = new Paint(1);
        this.n = paint3;
        paint3.setColor(-1);
        this.a = new ImageReceiver(this);
    }

    public final void a() {
        xpe xpeVar = this.K;
        an.r(xpeVar);
        if (this.y && this.L.a.c0()) {
            an.i3(xpeVar, 3000L);
        }
    }

    public final void b(int i) {
        if (this.s == i || i < 0 || this.L.L) {
            return;
        }
        this.s = i;
        StaticLayout staticLayout = new StaticLayout(an.h0(this.s, false, false), this.c, an.M(1000.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.d = staticLayout;
        if (staticLayout.getLineCount() > 0) {
            this.r = (int) Math.ceil(this.d.getLineWidth(0));
        }
        invalidate();
    }

    public final void c(int i) {
        if (this.b || i < 0 || this.L.L) {
            return;
        }
        this.w = i;
        this.e = new StaticLayout(an.h0(this.w, false, false), this.c, an.M(1000.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        invalidate();
    }

    public final void d(boolean z, boolean z2) {
        if (this.y == z) {
            return;
        }
        this.y = z;
        AnimatorSet animatorSet = this.H;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        boolean z3 = this.y;
        Property property = View.ALPHA;
        if (z3) {
            if (z2) {
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.H = animatorSet2;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(this, (Property<w3f, Float>) property, 1.0f));
                this.H.setDuration(150L);
                this.H.addListener(new v3f(this, (byte) 0));
                this.H.start();
            } else {
                setAlpha(1.0f);
            }
        } else if (z2) {
            AnimatorSet animatorSet3 = new AnimatorSet();
            this.H = animatorSet3;
            animatorSet3.playTogether(ObjectAnimator.ofFloat(this, (Property<w3f, Float>) property, 0.0f));
            this.H.setDuration(150L);
            this.H.addListener(new v3f(this, (byte) 1));
            this.H.start();
        } else {
            setAlpha(0.0f);
        }
        a();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int M2;
        int M3;
        Canvas canvas2;
        int i;
        a4f a4fVar = this.L;
        if (a4fVar.T) {
            if (a4fVar.Q && a4fVar.R != 0.0f) {
                long currentTimeMillis = System.currentTimeMillis();
                long j = currentTimeMillis - a4fVar.P;
                a4fVar.P = currentTimeMillis;
                float f = a4fVar.R - (j / 150.0f);
                a4fVar.R = f;
                if (f < 0.0f) {
                    a4fVar.R = 0.0f;
                }
                invalidate();
            }
            float f2 = a4fVar.R;
            ImageReceiver imageReceiver = this.a;
            imageReceiver.setAlpha(f2);
            imageReceiver.g(canvas);
        }
        if (a4fVar.a.d == null || a4fVar.L) {
            return;
        }
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (!a4fVar.b0) {
            if (this.d != null) {
                canvas.save();
                canvas.translate((measuredWidth - an.M(58.0f)) - this.r, measuredHeight - an.M((a4fVar.a0 ? 6 : 10) + 29));
                this.d.draw(canvas);
                canvas.restore();
            }
            if (this.e != null) {
                canvas.save();
                canvas.translate(an.M(18.0f), measuredHeight - an.M((a4fVar.a0 ? 6 : 10) + 29));
                this.e.draw(canvas);
                canvas.restore();
            }
        }
        if (this.s != 0) {
            int i2 = 0;
            if (a4fVar.b0) {
                M2 = measuredHeight - an.M(3.0f);
                M3 = an.M(7.0f);
            } else if (a4fVar.a0) {
                M2 = measuredHeight - an.M(29.0f);
                i2 = an.M(36.0f) + this.r;
                measuredWidth = (measuredWidth - an.M(76.0f)) - this.r;
                M3 = an.M(28.0f);
            } else {
                M2 = measuredHeight - an.M(13.0f);
                M3 = an.M(12.0f);
            }
            int i3 = measuredHeight - M3;
            boolean z = a4fVar.a0;
            Paint paint = this.h;
            if (z) {
                canvas.drawRect(i2, M2, measuredWidth, an.M(3.0f) + M2, paint);
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
            }
            int i4 = this.b ? this.J : ((int) ((this.w / this.s) * (measuredWidth - i2))) + i2;
            int i5 = this.x;
            if (i5 != 0 && (i = this.s) != 0) {
                float f3 = i2;
                float f4 = M2;
                float B = w50.B(i5, i, measuredWidth - i2, f3);
                float M4 = an.M(3.0f) + M2;
                if (a4fVar.a0) {
                    paint = this.n;
                }
                canvas2.drawRect(f3, f4, B, M4, paint);
            }
            float f5 = i4;
            float M5 = an.M(3.0f) + M2;
            Paint paint2 = this.f;
            canvas2.drawRect(i2, M2, f5, M5, paint2);
            if (a4fVar.b0) {
                return;
            }
            canvas2.drawCircle(f5, i3, an.M(this.b ? 7.0f : 5.0f), paint2);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        if (this.y) {
            onTouchEvent(motionEvent);
            return this.b;
        }
        d(true, true);
        return true;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int measuredWidth;
        int measuredHeight;
        int i;
        int i2;
        a4f a4fVar = this.L;
        cke ckeVar = a4fVar.a;
        if (a4fVar.a0) {
            i = an.M(36.0f) + this.r;
            measuredWidth = (getMeasuredWidth() - an.M(76.0f)) - this.r;
            measuredHeight = getMeasuredHeight() - an.M(28.0f);
        } else {
            measuredWidth = getMeasuredWidth();
            measuredHeight = getMeasuredHeight() - an.M(12.0f);
            i = 0;
        }
        int i3 = this.s;
        if (i3 != 0) {
            i2 = (int) ((this.w / i3) * (measuredWidth - i));
        } else {
            i2 = 0;
        }
        int i4 = i2 + i;
        int action = motionEvent.getAction();
        xpe xpeVar = this.K;
        if (action == 0) {
            if (!this.y || a4fVar.b0 || a4fVar.L) {
                d(true, true);
            } else if (this.s != 0) {
                int x = (int) motionEvent.getX();
                int y = (int) motionEvent.getY();
                if (x >= i4 - an.M(10.0f) && x <= an.M(10.0f) + i4 && y >= measuredHeight - an.M(10.0f) && y <= an.M(10.0f) + measuredHeight) {
                    this.b = true;
                    this.I = x;
                    this.J = i4;
                    getParent().requestDisallowInterceptTouchEvent(true);
                    invalidate();
                }
            }
            an.r(xpeVar);
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (a4fVar.x && ckeVar.c0()) {
                an.i3(xpeVar, 3000L);
            }
            if (this.b) {
                this.b = false;
                if (a4fVar.x) {
                    int i5 = (int) (((this.J - i) / (measuredWidth - i)) * this.s);
                    this.w = i5;
                    ckeVar.p0(i5 * 1000, false);
                }
            }
        } else if (motionEvent.getAction() == 2 && this.b) {
            int x2 = (int) motionEvent.getX();
            int i6 = this.J - (this.I - x2);
            this.J = i6;
            this.I = x2;
            if (i6 < i) {
                this.J = i;
                i6 = i;
            } else if (i6 > measuredWidth) {
                this.J = measuredWidth;
                i6 = measuredWidth;
            }
            c((int) (((i6 - i) / (measuredWidth - i)) * this.s * 1000));
            invalidate();
        }
        super.onTouchEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        a();
    }
}
