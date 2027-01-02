// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.BubbleActivity;
import org.telegram.ui.Components.Crop.CropAreaView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class xa8 extends FrameLayout {
    public final ave H;
    public final ua8 I;
    public final ua8 J;
    public wa8 a;
    public final h33 b;
    public final z23 c;
    public final boolean d;
    public final ImageReceiver e;
    public boolean f;
    public boolean h;
    public float n;
    public float r;
    public AnimatorSet s;
    public AnimatorSet w;
    public float x;
    public final Paint y;

    public xa8(ContextThemeWrapper contextThemeWrapper, ave aveVar) {
        super(contextThemeWrapper);
        this.h = true;
        this.r = 1.0f;
        this.x = 0.0f;
        this.y = new Paint(1);
        this.I = new ua8(this, (byte) 0);
        this.J = new ua8(this, (byte) 1);
        this.H = aveVar;
        this.d = contextThemeWrapper instanceof BubbleActivity;
        h33 h33Var = new h33(contextThemeWrapper);
        this.b = h33Var;
        h33Var.setListener(new vm7(this, (byte) 4));
        h33Var.setBottomPadding(pm.M(64.0f));
        addView(h33Var);
        this.e = new ImageReceiver(this);
        z23 z23Var = new z23(contextThemeWrapper);
        this.c = z23Var;
        z23Var.setListener(new p23(this, (byte) 2));
        addView(z23Var, f2i.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void a() {
        h33 h33Var = this.b;
        h33Var.b.setVisibility(4);
        CropAreaView cropAreaView = h33Var.a;
        cropAreaView.setDimVisibility(false);
        cropAreaView.f(false, false);
        cropAreaView.invalidate();
    }

    public final void b(Bitmap bitmap, int i, boolean z, boolean z2, a33 a33Var, xlf xlfVar, op6 op6Var) {
        op6 op6Var2;
        requestLayout();
        this.f = false;
        this.e.e0(null);
        h33 h33Var = this.b;
        ImageView imageView = h33Var.b;
        h33Var.y = z;
        h33Var.d = xlfVar;
        h33Var.e = a33Var;
        h33Var.O = i;
        h33Var.x = bitmap;
        CropAreaView cropAreaView = h33Var.a;
        cropAreaView.setIsVideo(xlfVar != null);
        if (bitmap == null && xlfVar == null) {
            h33Var.P = null;
            imageView.setImageDrawable(null);
            op6Var2 = op6Var;
        } else {
            int currentWidth = h33Var.getCurrentWidth();
            int currentHeight = h33Var.getCurrentHeight();
            f33 f33Var = h33Var.P;
            if (f33Var == null || !z2) {
                h33Var.P = new f33(h33Var, currentWidth, currentHeight);
                op6Var2 = op6Var;
                cropAreaView.getViewTreeObserver().addOnPreDrawListener(new d33(h33Var, op6Var2, currentHeight, currentWidth, (byte) 1));
            } else {
                float f = currentWidth;
                f33Var.e *= f33Var.a / f;
                f33Var.a = f;
                f33Var.b = currentHeight;
                f33Var.h();
                Matrix matrix = f33Var.k;
                h33 h33Var2 = f33Var.l;
                matrix.getValues(h33Var2.L);
                matrix.reset();
                float f2 = f33Var.e;
                matrix.postScale(f2, f2);
                float[] fArr = h33Var2.L;
                matrix.postTranslate(fArr[2], fArr[5]);
                h33Var2.r(false);
                op6Var2 = op6Var;
            }
            imageView.setImageBitmap(xlfVar == null ? h33Var.x : null);
        }
        z23 z23Var = this.c;
        z23Var.setFreeform(z);
        z23Var.b(0.0f);
        z23Var.setMirrored(false);
        z23Var.setRotated(false);
        if (op6Var2 != null) {
            z23Var.b(op6Var2.d);
            z23Var.setRotated(op6Var2.k != 0);
            z23Var.setMirrored(op6Var2.l);
        } else {
            z23Var.setRotated(false);
            z23Var.setMirrored(false);
        }
        z23Var.setVisibility(z ? 0 : 4);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        h33 h33Var;
        boolean drawChild = super.drawChild(canvas, view, j);
        if (this.f && view == (h33Var = this.b)) {
            RectF actualRect = h33Var.getActualRect();
            int M = pm.M(32.0f);
            ud8 ud8Var = (ud8) this.a;
            ud8Var.getClass();
            int M2 = pm.M(2.0f) + (((int) (((r1.g8.getMeasuredWidth() - pm.M(32.0f)) * ud8Var.a.K8) + pm.M(16.0f))) - (M / 2));
            int measuredHeight = getMeasuredHeight() - pm.M(156.0f);
            float f = actualRect.left;
            float f2 = this.r;
            float f3 = ((M2 - f) * f2) + f;
            float f4 = actualRect.top;
            float A = vd4.A(measuredHeight, f4, f2, f4);
            float width = ((M - actualRect.width()) * this.r) + actualRect.width();
            ImageReceiver imageReceiver = this.e;
            imageReceiver.o0((int) (width / 2.0f));
            imageReceiver.g0(f3, A, width, width);
            imageReceiver.setAlpha(this.n);
            imageReceiver.g(canvas);
            float f5 = this.x;
            Paint paint = this.y;
            if (f5 > 0.0f) {
                paint.setColor(-1);
                paint.setAlpha((int) (this.x * 255.0f));
                canvas.drawCircle(actualRect.centerX(), actualRect.centerY(), actualRect.width() / 2.0f, paint);
            }
            paint.setColor(eve.u0(eve.ig, this.H));
            paint.setAlpha(Math.min(jq7.d4, (int) (this.r * 255.0f * this.n)));
            canvas.drawCircle(M2 + r1, pm.M(8.0f) + measuredHeight + M, pm.M(3.0f), paint);
        }
        return drawChild;
    }

    public float getRectSizeX() {
        return this.b.getCropWidth();
    }

    public float getRectSizeY() {
        return this.b.getCropHeight();
    }

    public float getRectX() {
        return this.b.getCropLeft() - pm.M(14.0f);
    }

    public float getRectY() {
        return (this.b.getCropTop() - pm.M(14.0f)) - (!this.d ? pm.m : 0);
    }

    public Bitmap getVideoThumb() {
        if (this.f && this.h) {
            return this.e.m();
        }
        return null;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.b.invalidate();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.h && this.f) {
            if (this.e.G(motionEvent.getX(), motionEvent.getY())) {
                if (motionEvent.getAction() == 1) {
                    ((ud8) this.a).b();
                }
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        f33 f33Var;
        super.onLayout(z, i, i2, i3, i4);
        h33 h33Var = this.b;
        CropAreaView cropAreaView = h33Var.a;
        float cropWidth = cropAreaView.getCropWidth();
        if (cropWidth == 0.0f || (f33Var = h33Var.P) == null) {
            return;
        }
        cropAreaView.a(h33Var.h, f33Var.a / f33Var.b);
        cropAreaView.setActualRect(cropAreaView.getAspectRatio());
        cropAreaView.d(h33Var.f);
        h33Var.P.f(cropAreaView.getCropWidth() / cropWidth, 0.0f, 0.0f);
        h33Var.r(false);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.h && this.f) {
            if (this.e.G(motionEvent.getX(), motionEvent.getY())) {
                if (motionEvent.getAction() == 1) {
                    ((ud8) this.a).b();
                }
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setAspectRatio(float f) {
        this.b.setAspectRatio(f);
    }

    public void setDelegate(wa8 wa8Var) {
        this.a = wa8Var;
    }

    public void setFreeform(boolean z) {
        this.b.setFreeform(z);
    }

    public void setSubtitle(String str) {
        this.b.setSubtitle(str);
    }

    public void setVideoThumbFlashAlpha(float f) {
        this.x = f;
        invalidate();
    }

    public void setVideoThumbVisible(boolean z) {
        if (this.h == z) {
            return;
        }
        this.h = z;
        AnimatorSet animatorSet = this.w;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.w = animatorSet2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this, this.J, z ? 1.0f : 0.0f));
        this.w.setDuration(180L);
        this.w.addListener(new va8(this, (byte) 1));
        this.w.start();
    }
}
