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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class xkd extends FrameLayout {
    public static final /* synthetic */ int M = 0;
    public AnimatorSet H;
    public int I;
    public int J;
    public final z5d K;
    public final /* synthetic */ bld L;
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
    public xkd(bld bldVar, Activity activity) {
        super(activity);
        this.L = bldVar;
        this.y = true;
        this.K = new z5d(this, (byte) 29);
        setWillNotDraw(false);
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        textPaint.setColor(-1);
        textPaint.setTextSize(cn.M(12.0f));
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
        z5d z5dVar = this.K;
        cn.r(z5dVar);
        if (this.y && this.L.a.c0()) {
            cn.h3(z5dVar, 3000L);
        }
    }

    public final void b(int i) {
        if (this.s == i || i < 0 || this.L.L) {
            return;
        }
        this.s = i;
        StaticLayout staticLayout = new StaticLayout(cn.h0(this.s, false, false), this.c, cn.M(1000.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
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
        this.e = new StaticLayout(cn.h0(this.w, false, false), this.c, cn.M(1000.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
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
                animatorSet2.playTogether(ObjectAnimator.ofFloat(this, (Property<xkd, Float>) property, 1.0f));
                this.H.setDuration(150L);
                this.H.addListener(new wkd(this, (byte) 0));
                this.H.start();
            } else {
                setAlpha(1.0f);
            }
        } else if (z2) {
            AnimatorSet animatorSet3 = new AnimatorSet();
            this.H = animatorSet3;
            animatorSet3.playTogether(ObjectAnimator.ofFloat(this, (Property<xkd, Float>) property, 0.0f));
            this.H.setDuration(150L);
            this.H.addListener(new wkd(this, (byte) 1));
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
        bld bldVar = this.L;
        if (bldVar.T) {
            if (bldVar.Q && bldVar.R != 0.0f) {
                long currentTimeMillis = System.currentTimeMillis();
                long j = currentTimeMillis - bldVar.P;
                bldVar.P = currentTimeMillis;
                float f = bldVar.R - (j / 150.0f);
                bldVar.R = f;
                if (f < 0.0f) {
                    bldVar.R = 0.0f;
                }
                invalidate();
            }
            float f2 = bldVar.R;
            ImageReceiver imageReceiver = this.a;
            imageReceiver.setAlpha(f2);
            imageReceiver.g(canvas);
        }
        if (bldVar.a.d == null || bldVar.L) {
            return;
        }
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (!bldVar.b0) {
            if (this.d != null) {
                canvas.save();
                canvas.translate((measuredWidth - cn.M(58.0f)) - this.r, measuredHeight - cn.M((bldVar.a0 ? 6 : 10) + 29));
                this.d.draw(canvas);
                canvas.restore();
            }
            if (this.e != null) {
                canvas.save();
                canvas.translate(cn.M(18.0f), measuredHeight - cn.M((bldVar.a0 ? 6 : 10) + 29));
                this.e.draw(canvas);
                canvas.restore();
            }
        }
        if (this.s != 0) {
            int i2 = 0;
            if (bldVar.b0) {
                M2 = measuredHeight - cn.M(3.0f);
                M3 = cn.M(7.0f);
            } else if (bldVar.a0) {
                M2 = measuredHeight - cn.M(29.0f);
                i2 = cn.M(36.0f) + this.r;
                measuredWidth = (measuredWidth - cn.M(76.0f)) - this.r;
                M3 = cn.M(28.0f);
            } else {
                M2 = measuredHeight - cn.M(13.0f);
                M3 = cn.M(12.0f);
            }
            int i3 = measuredHeight - M3;
            boolean z = bldVar.a0;
            Paint paint = this.h;
            if (z) {
                canvas.drawRect(i2, M2, measuredWidth, cn.M(3.0f) + M2, paint);
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
            }
            int i4 = this.b ? this.J : ((int) ((this.w / this.s) * (measuredWidth - i2))) + i2;
            int i5 = this.x;
            if (i5 != 0 && (i = this.s) != 0) {
                float f3 = i2;
                float f4 = M2;
                float B = y50.B(i5, i, measuredWidth - i2, f3);
                float M4 = cn.M(3.0f) + M2;
                if (bldVar.a0) {
                    paint = this.n;
                }
                canvas2.drawRect(f3, f4, B, M4, paint);
            }
            float f5 = i4;
            float M5 = cn.M(3.0f) + M2;
            Paint paint2 = this.f;
            canvas2.drawRect(i2, M2, f5, M5, paint2);
            if (bldVar.b0) {
                return;
            }
            canvas2.drawCircle(f5, i3, cn.M(this.b ? 7.0f : 5.0f), paint2);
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
        bld bldVar = this.L;
        a1d a1dVar = bldVar.a;
        if (bldVar.a0) {
            i = cn.M(36.0f) + this.r;
            measuredWidth = (getMeasuredWidth() - cn.M(76.0f)) - this.r;
            measuredHeight = getMeasuredHeight() - cn.M(28.0f);
        } else {
            measuredWidth = getMeasuredWidth();
            measuredHeight = getMeasuredHeight() - cn.M(12.0f);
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
        z5d z5dVar = this.K;
        if (action == 0) {
            if (!this.y || bldVar.b0 || bldVar.L) {
                d(true, true);
            } else if (this.s != 0) {
                int x = (int) motionEvent.getX();
                int y = (int) motionEvent.getY();
                if (x >= i4 - cn.M(10.0f) && x <= cn.M(10.0f) + i4 && y >= measuredHeight - cn.M(10.0f) && y <= cn.M(10.0f) + measuredHeight) {
                    this.b = true;
                    this.I = x;
                    this.J = i4;
                    getParent().requestDisallowInterceptTouchEvent(true);
                    invalidate();
                }
            }
            cn.r(z5dVar);
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (bldVar.x && a1dVar.c0()) {
                cn.h3(z5dVar, 3000L);
            }
            if (this.b) {
                this.b = false;
                if (bldVar.x) {
                    int i5 = (int) (((this.J - i) / (measuredWidth - i)) * this.s);
                    this.w = i5;
                    a1dVar.p0(i5 * 1000, false);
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
