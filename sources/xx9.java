// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.view.TextureView;
import android.view.animation.LinearInterpolator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class xx9 extends nb2 {
    public boolean Ye;
    public final RectF Ze;
    public final RectF af;
    public final RectF bf;
    public RadialGradient cf;
    public Paint df;
    public Matrix ef;
    private Path ff;
    public Paint gf;
    public final Paint hf;
    public b0f jf;
    public final un kf;
    public final /* synthetic */ int lf;
    public final /* synthetic */ int mf;
    public final /* synthetic */ yx9 nf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xx9(yx9 yx9Var, Context context, int i, ave aveVar, int i2, int i3) {
        super(context, i, false, null, aveVar);
        this.nf = yx9Var;
        this.lf = i2;
        this.mf = i3;
        this.Ye = false;
        this.Ze = new RectF();
        this.af = new RectF();
        this.bf = new RectF();
        this.ff = new Path();
        this.hf = new Paint(1);
        this.kf = new un(0.0f, this, 0L, 120L, new LinearInterpolator());
    }

    @Override // nb2
    public final void D1(float f, Canvas canvas, boolean z) {
        canvas.save();
        yx9 yx9Var = this.nf;
        if (yx9Var.W) {
            int i = this.ia;
            n57 n57Var = yx9Var.Q;
            int i2 = 0;
            if (n57Var != null && n57Var.c4()) {
                n57 n57Var2 = yx9Var.Q;
                if (n57Var2 != null && n57Var2.D == 19) {
                    i2 = 4;
                }
                i2 += 20;
            }
            canvas.translate(((this.af.right - (pm.M(8 + i2) + i)) - this.ka) * yx9Var.s, 0.0f);
        }
        super.D1(f, canvas, z);
        canvas.restore();
    }

    @Override // nb2
    public final void N0(Canvas canvas) {
        Paint paint = this.df;
        yx9 yx9Var = this.nf;
        if (paint != null) {
            float f = yx9Var.s;
            RectF rectF = yx9Var.V;
            if (f > 0.0f) {
                if (yx9Var.U) {
                    if (this.Fd) {
                        Bitmap bitmap = yx9Var.T.getBitmap();
                        if (bitmap != null) {
                            canvas.save();
                            this.ff.rewind();
                            this.ff.addCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, Path.Direction.CW);
                            canvas.clipPath(this.ff);
                            canvas.scale(rectF.width() / bitmap.getWidth(), rectF.height() / bitmap.getHeight());
                            canvas.translate(rectF.left, rectF.top);
                            canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                            canvas.restore();
                            bitmap.recycle();
                        }
                    } else {
                        float centerX = rectF.centerX();
                        float centerY = rectF.centerY();
                        float width = rectF.width() / 2.0f;
                        if (this.gf == null) {
                            Paint paint2 = new Paint(1);
                            this.gf = paint2;
                            paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        }
                        canvas.drawCircle(centerX, centerY, width, this.gf);
                    }
                    getPhotoImage().setAlpha(Math.max(1.0f - this.kf.e(yx9Var.U), 1.0f - yx9Var.s));
                    getPhotoImage().g(canvas);
                } else {
                    getPhotoImage().g(canvas);
                }
            }
            this.ef.reset();
            float width2 = (rectF.width() / 76.8f) * yx9Var.w;
            this.ef.postScale(width2, width2);
            this.ef.postTranslate(rectF.centerX(), rectF.centerY());
            this.cf.setLocalMatrix(this.ef);
            canvas.saveLayerAlpha(rectF, jq7.d4, 31);
            super.N0(canvas);
            canvas.save();
            canvas.drawRect(rectF, this.df);
            canvas.restore();
            canvas.restore();
        } else {
            super.N0(canvas);
        }
        canvas.saveLayerAlpha(yx9Var.V, (int) (yx9Var.w * 178.0f), 31);
        Paint.Style style = Paint.Style.STROKE;
        Paint paint3 = this.hf;
        paint3.setStyle(style);
        paint3.setStrokeWidth(pm.M(3.33f));
        paint3.setColor(-1);
        paint3.setStrokeCap(Paint.Cap.ROUND);
        RectF rectF2 = pm.P;
        rectF2.set(yx9Var.V);
        rectF2.inset(pm.M(7.0f), pm.M(7.0f));
        canvas.drawArc(rectF2, -90.0f, (1.0f - yx9Var.f0) * (-360.0f), false, paint3);
        if (this.jf == null) {
            b0f b0fVar = new b0f(jq7.E1);
            this.jf = b0fVar;
            b0fVar.b = true;
        }
        paint3.setStrokeWidth(pm.M(2.8f));
        this.jf.a((1.0f - yx9Var.f0) * (-360.0f), 1.0f, canvas, paint3, rectF2);
        canvas.restore();
    }

    @Override // nb2
    public final void O0(Canvas canvas) {
        float f = this.nf.w;
        Typeface typeface = pm.a;
        super.O0(canvas);
    }

    @Override // nb2, ah0
    public final int getBoundsLeft() {
        return 0;
    }

    @Override // nb2, ah0
    public final int getBoundsRight() {
        return getWidth();
    }

    @Override // nb2, android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        yx9 yx9Var = this.nf;
        boolean z = yx9Var.W;
        RectF rectF = yx9Var.V;
        if (z) {
            boolean z2 = this.Ye;
            RectF rectF2 = this.af;
            RectF rectF3 = this.Ze;
            if (!z2) {
                rectF3.set(getPhotoImage().O0, getPhotoImage().P0, getPhotoImage().v(), getPhotoImage().w());
                float min = Math.min(getMeasuredWidth(), getMeasuredHeight()) * 0.92f;
                rectF2.set((getMeasuredWidth() - min) / 2.0f, (getMeasuredHeight() - min) / 2.0f, (getMeasuredWidth() + min) / 2.0f, (getMeasuredHeight() + min) / 2.0f);
                this.Ye = true;
                this.cf = new RadialGradient(0.0f, 0.0f, 48.0f, new int[]{-1, -1, 0}, new float[]{0.0f, 0.8f, 1.0f}, Shader.TileMode.CLAMP);
                Paint paint = new Paint(1);
                this.df = paint;
                paint.setShader(this.cf);
                this.df.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                this.ef = new Matrix();
            }
            pm.Z1(yx9Var.s, rectF3, rectF2, rectF);
            RectF rectF4 = this.bf;
            if (!rectF4.equals(rectF)) {
                rectF4.set(rectF);
                yx9Var.c.invalidate();
            }
            M3(rectF.left, rectF.top, rectF.width(), rectF.height());
            getPhotoImage().o0((int) rectF.width());
            if (yx9Var.s <= 0.0f || !yx9Var.U) {
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), jq7.d4, 31);
            }
            this.ve = 1.0f - yx9Var.s;
        } else {
            canvas2 = canvas;
        }
        f1(canvas2);
        if (yx9Var.W && yx9Var.s > 0.0f && yx9Var.U) {
            canvas2.restore();
        }
    }

    @Override // nb2, android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(this.lf, this.mf);
    }

    @Override // nb2
    public final void s1(Canvas canvas, float f, Integer num) {
        canvas.save();
        int i = -this.R.b;
        yx9 yx9Var = this.nf;
        canvas.translate(pm.Y1(yx9Var.s, 0, i), pm.Y1(yx9Var.s, yx9Var.S.getBackgroundDrawableBottom() - getBackgroundDrawableBottom(), r0.n));
        super.s1(canvas, (1.0f - yx9Var.s) * f, num);
        canvas.restore();
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        super.setVisibility(i);
        TextureView textureView = this.nf.T;
        if (textureView == null || i != 8) {
            return;
        }
        textureView.setVisibility(i);
    }

    @Override // nb2, android.view.View
    public final void setPressed(boolean z) {
    }
}
