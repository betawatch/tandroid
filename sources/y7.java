// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class y7 extends FrameLayout implements xue {
    public final Paint H;
    public final Paint I;
    public final Paint J;
    public final Paint K;
    public final Paint L;
    public final Paint M;
    public final Paint N;
    public final Paint O;
    public boolean P;
    public float[] Q;
    public boolean R;
    public LinearGradient S;
    public int T;
    public int U;
    public Matrix V;
    public int W;
    public float a;
    public ValueAnimator a0;
    public qjf b;
    public int b0;
    public final u7 c;
    public boolean c0;
    public final u7 d;
    public boolean d0;
    public final un e;
    public final b1 e0;
    public Bitmap f;
    public PorterDuffColorFilter f0;
    public float g0;
    public BitmapShader h;
    public float h0;
    public long i0;
    public boolean j0;
    public Matrix n;
    public final int[] r;
    public float s;
    public boolean w;
    public boolean x;
    public final ave y;

    public y7(Context context, ave aveVar) {
        super(context);
        this.a = 0.5f;
        q33 q33Var = q33.h;
        this.e = new un(1.0f, this, 0L, 320L, q33Var);
        this.r = new int[2];
        this.s = 0.0f;
        Paint paint = new Paint(1);
        this.H = paint;
        Paint paint2 = new Paint(1);
        this.I = paint2;
        this.J = new Paint(1);
        Paint paint3 = new Paint(1);
        this.K = paint3;
        Paint paint4 = new Paint(1);
        this.L = paint4;
        Paint paint5 = new Paint(1);
        this.M = paint5;
        this.N = new Paint(1);
        Paint paint6 = new Paint(1);
        this.O = paint6;
        this.R = true;
        this.d0 = false;
        this.e0 = new b1(this, (byte) 5);
        this.y = aveVar;
        setWillNotDraw(false);
        u7 u7Var = new u7(this, (byte) 0);
        this.c = u7Var;
        u7Var.setCallback(this);
        u7Var.x(pm.o());
        u7Var.n(0.3f, 165L, q33Var);
        u7Var.w(pm.O(14.0f));
        Paint.Style style = Paint.Style.FILL_AND_STROKE;
        TextPaint textPaint = u7Var.a;
        textPaint.setStyle(style);
        textPaint.setStrokeWidth(pm.O(0.3f));
        u7Var.b = md6.a0 ? 5 : 3;
        u7 u7Var2 = new u7(this, (byte) 1);
        this.d = u7Var2;
        u7Var2.setCallback(this);
        u7Var2.x(pm.o());
        u7Var2.n(0.3f, 165L, q33Var);
        u7Var2.w(pm.O(14.0f));
        TextPaint textPaint2 = u7Var2.a;
        textPaint2.setStyle(style);
        textPaint2.setStrokeWidth(pm.O(0.3f));
        u7Var2.b = md6.a0 ? 3 : 5;
        paint.setColor(0);
        paint.setShadowLayer(pm.O(1.33f), 0.0f, pm.O(0.33f), 1056964608);
        ColorMatrix colorMatrix = new ColorMatrix();
        pm.i(colorMatrix, -0.4f);
        pm.h(colorMatrix, 0.1f);
        paint5.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
        int u0 = eve.u0(eve.A8, aveVar);
        this.b0 = u0;
        paint2.setColor(u0);
        boolean z = pm.B(paint2.getColor()) <= 0.721f;
        this.P = z;
        u7Var.u(z ? -1 : -16777216);
        u7Var2.u(this.P ? -1 : -16777216);
        paint4.setColor(eve.q1(0.025f, -16777216));
        paint3.setColor(eve.q1(0.35f, -1));
        paint6.setColor(eve.q1(0.2f, -1));
    }

    public final void a(Canvas canvas) {
        if (this.Q == null) {
            return;
        }
        int i = 0;
        while (true) {
            float[] fArr = this.Q;
            if (i >= fArr.length) {
                return;
            }
            float f = fArr[i];
            RectF rectF = pm.P;
            canvas.drawRect((rectF.width() * f) + rectF.left, rectF.top, (rectF.width() * f) + rectF.left + pm.M(0.66f), rectF.bottom, this.O);
            i++;
        }
    }

    public final void b(Canvas canvas, boolean z) {
        PorterDuffColorFilter porterDuffColorFilter;
        PorterDuffColorFilter porterDuffColorFilter2 = null;
        if (z) {
            porterDuffColorFilter = this.f0;
            if (porterDuffColorFilter == null) {
                porterDuffColorFilter = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
                this.f0 = porterDuffColorFilter;
            }
        } else {
            porterDuffColorFilter = null;
        }
        u7 u7Var = this.c;
        u7Var.setColorFilter(porterDuffColorFilter);
        u7Var.setBounds(pm.M(20.0f) + getPaddingLeft(), getMeasuredHeight() / 2, (getMeasuredWidth() - getPaddingRight()) - pm.M(20.0f), getMeasuredHeight() / 2);
        u7Var.draw(canvas);
        if (z && (porterDuffColorFilter2 = this.f0) == null) {
            porterDuffColorFilter2 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
            this.f0 = porterDuffColorFilter2;
        }
        u7 u7Var2 = this.d;
        u7Var2.setColorFilter(porterDuffColorFilter2);
        u7Var2.setBounds(pm.M(20.0f) + getPaddingLeft(), getMeasuredHeight() / 2, (getMeasuredWidth() - getPaddingRight()) - pm.M(20.0f), getMeasuredHeight() / 2);
        u7Var2.draw(canvas);
    }

    public final int c(float f) {
        int i = eve.bk;
        ave aveVar = this.y;
        return im2.f(s3i.a((((f * 2.8f) + 0.2f) - 1.0f) / 1.0f, 0.0f, 1.0f), eve.u0(i, aveVar), eve.u0(eve.ck, aveVar));
    }

    public final void d(boolean z, float f) {
        ValueAnimator valueAnimator = this.a0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.a0 = null;
        }
        float a = s3i.a(f, 0.0f, 1.0f);
        byte b = 1;
        if (z) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a, a);
            this.a0 = ofFloat;
            ofFloat.addUpdateListener(new f0(this, b));
            this.a0.addListener(new v7(this, a, (byte) 0));
            this.a0.setInterpolator(q33.h);
            this.a0.setDuration(220L);
            this.a0.start();
        } else {
            this.a = a;
            invalidate();
        }
        x7 x7Var = (x7) this;
        String str = x7Var.l0;
        if (str == null) {
            str = hna.a((a * 2.8f) + 0.2f).concat("x");
        }
        u7 u7Var = this.c;
        if (!TextUtils.equals(u7Var.i, str)) {
            u7Var.a();
            u7Var.t(str, true, true);
        }
        String concat = x7Var.l0 != null ? hna.a((2.8f * a) + 0.2f).concat("x") : null;
        if (concat != null) {
            u7 u7Var2 = this.d;
            if (!TextUtils.equals(u7Var2.i, concat)) {
                u7Var2.a();
                u7Var2.t(concat, true, true);
            }
        }
        this.N.setColor(c(a));
    }

    public float getValue() {
        return this.a;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        RectF rectF = pm.P;
        rectF.set(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
        if (this.w) {
            canvas.drawRoundRect(rectF, pm.M(this.s), pm.M(this.s), this.H);
        }
        boolean z = this.x;
        Paint paint = this.N;
        if (z) {
            float f = this.e.f(false, this.f != null ? 1.0f : 0.0f);
            if (f < 1.0f) {
                if (this.V == null || this.W != ((int) rectF.width())) {
                    Matrix matrix = this.V;
                    if (matrix == null) {
                        this.V = new Matrix();
                    } else {
                        matrix.reset();
                    }
                    Matrix matrix2 = this.V;
                    int width = (int) rectF.width();
                    this.W = width;
                    matrix2.postScale(width, 1.0f);
                    this.S.setLocalMatrix(this.V);
                }
                Paint paint2 = this.M;
                paint2.setAlpha((int) ((1.0f - f) * 255.0f));
                canvas.drawRoundRect(rectF, pm.M(this.s), pm.M(this.s), paint2);
            }
            if (this.f != null && this.a < 1.0f && f > 0.0f) {
                Paint paint3 = this.J;
                paint3.setAlpha((int) (f * 255.0f));
                canvas.drawRoundRect(rectF, pm.M(this.s), pm.M(this.s), paint3);
            }
            canvas.drawRoundRect(rectF, pm.M(this.s), pm.M(this.s), this.K);
            canvas.drawRoundRect(rectF, pm.M(this.s), pm.M(this.s), this.L);
            paint.setColor(-1);
        } else {
            canvas.drawRoundRect(rectF, pm.M(this.s), pm.M(this.s), this.I);
        }
        a(canvas);
        if (!this.P) {
            b(canvas, false);
        }
        if (this.a < 1.0f) {
            canvas.save();
            canvas.clipRect(getPaddingLeft(), getPaddingTop(), (((getWidth() - getPaddingLeft()) - getPaddingRight()) * this.a) + getPaddingLeft(), getHeight() - getPaddingBottom());
        }
        canvas.drawRoundRect(rectF, pm.M(this.s), pm.M(this.s), paint);
        a(canvas);
        if (!this.P) {
            b(canvas, true);
        }
        if (this.a < 1.0f) {
            canvas.restore();
        }
        if (this.P) {
            b(canvas, false);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int u0;
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        int[] iArr = this.r;
        getLocationOnScreen(iArr);
        Matrix matrix = this.n;
        if (matrix != null) {
            matrix.reset();
            this.n.postScale(8.0f, 8.0f);
            this.n.postTranslate(-iArr[0], -iArr[1]);
            BitmapShader bitmapShader = this.h;
            if (bitmapShader != null) {
                bitmapShader.setLocalMatrix(this.n);
                invalidate();
            }
        }
        boolean z2 = this.R;
        ave aveVar = this.y;
        if (z2) {
            Drawable q0 = eve.q0();
            if (q0 instanceof ColorDrawable) {
                u0 = ((ColorDrawable) q0).getColor();
            } else {
                Pair pair = null;
                Bitmap bitmap = q0 instanceof gi7 ? ((gi7) q0).h : q0 instanceof BitmapDrawable ? ((BitmapDrawable) q0).getBitmap() : null;
                if (bitmap != null) {
                    int i6 = iArr[0];
                    Point point = pm.q;
                    float f = i6 / point.x;
                    int width = (int) (f * bitmap.getWidth());
                    int measuredWidth = (int) (((getMeasuredWidth() + i6) / point.x) * bitmap.getWidth());
                    int currentActionBarHeight = (int) ((((iArr[1] - pm.m) - a.getCurrentActionBarHeight()) / point.y) * bitmap.getHeight());
                    if (width >= 0 && width < bitmap.getWidth() && measuredWidth >= 0 && measuredWidth < bitmap.getWidth() && currentActionBarHeight >= 0 && currentActionBarHeight < bitmap.getHeight()) {
                        pair = new Pair(Integer.valueOf(bitmap.getPixel(width, currentActionBarHeight)), Integer.valueOf(bitmap.getPixel(measuredWidth, currentActionBarHeight)));
                    }
                }
                if (pair != null) {
                    u0 = ((Integer) pair.first).intValue();
                    i5 = ((Integer) pair.second).intValue();
                    if (this.S == null && this.T == u0 && this.U == i5) {
                        return;
                    }
                    this.T = u0;
                    this.U = i5;
                    LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, new int[]{u0, i5}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                    this.S = linearGradient;
                    this.M.setShader(linearGradient);
                }
                u0 = eve.q1(0.25f, eve.u0(eve.X5, aveVar));
            }
        } else {
            u0 = eve.u0(eve.X5, aveVar);
            if (!eve.I.o()) {
                u0 = eve.s(u0, eve.q1(0.18f, -16777216));
            }
        }
        i5 = u0;
        if (this.S == null) {
        }
        this.T = u0;
        this.U = i5;
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, new int[]{u0, i5}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.S = linearGradient2;
        this.M.setShader(linearGradient2);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.w) {
            i = View.MeasureSpec.makeMeasureSpec(getPaddingLeft() + getPaddingRight() + View.MeasureSpec.getSize(i), TLObject.FLAG_30);
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + pm.M(44.0f), TLObject.FLAG_30));
        boolean z = yda.o() >= 2 && a3i.e(256);
        if (this.x && this.f == null && !this.d0 && z) {
            this.e0.run();
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float x = motionEvent.getX() - getPaddingLeft();
        int action = motionEvent.getAction();
        if (action == 0) {
            this.j0 = true;
            this.g0 = x;
            this.h0 = this.a;
            this.i0 = System.currentTimeMillis();
            return true;
        }
        if (action == 2 || action == 1) {
            int i = 0;
            if (action == 1) {
                this.j0 = false;
                if (System.currentTimeMillis() - this.i0 < ViewConfiguration.getTapTimeout()) {
                    float paddingLeft = (x - getPaddingLeft()) / ((getWidth() - getPaddingLeft()) - getPaddingRight());
                    if (this.Q != null) {
                        while (true) {
                            float[] fArr = this.Q;
                            if (i >= fArr.length) {
                                break;
                            }
                            if (Math.abs(paddingLeft - fArr[i]) < 0.1f) {
                                paddingLeft = this.Q[i];
                                break;
                            }
                            i++;
                        }
                    }
                    qjf qjfVar = this.b;
                    if (qjfVar != null) {
                        qjfVar.a(Float.valueOf(paddingLeft), Boolean.TRUE);
                        return true;
                    }
                }
            }
            float max = ((x - this.g0) / Math.max(1, (getWidth() - getPaddingLeft()) - getPaddingRight())) + this.h0;
            if (this.Q != null) {
                int i2 = 0;
                while (true) {
                    float[] fArr2 = this.Q;
                    if (i2 >= fArr2.length) {
                        break;
                    }
                    if (Math.abs(max - fArr2[i2]) < 0.05f) {
                        max = this.Q[i2];
                        break;
                    }
                    i2++;
                }
            }
            boolean z = !this.j0;
            d(false, max);
            qjf qjfVar2 = this.b;
            if (qjfVar2 != null) {
                qjfVar2.a(Float.valueOf(this.a), Boolean.valueOf(z));
            }
        }
        return true;
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        Paint paint = this.I;
        paint.setColor(i);
        boolean z = pm.B(paint.getColor()) <= 0.721f;
        this.P = z;
        this.c.u(z ? -1 : -16777216);
        this.d.u(this.P ? -1 : -16777216);
    }

    public void setDrawBlur(boolean z) {
        this.x = z;
        invalidate();
    }

    public void setDrawShadow(boolean z) {
        this.w = z;
        int M = z ? pm.M(8.0f) : 0;
        setPadding(M, M, M, M);
        invalidate();
    }

    public void setOnValueChange(qjf qjfVar) {
        this.b = qjfVar;
    }

    public void setRoundRadiusDp(float f) {
        this.s = f;
        invalidate();
    }

    public void setStops(float[] fArr) {
        this.Q = fArr;
    }

    public void setTextColor(int i) {
        this.c0 = true;
        this.c.u(i);
        this.d.u(i);
    }

    @Override // xue
    public final void updateColors() {
        int u0;
        Paint paint = this.I;
        if (paint != null) {
            try {
                if (paint.getColor() == this.b0 && (u0 = eve.u0(eve.A8, this.y)) != this.b0) {
                    this.b0 = u0;
                    paint.setColor(u0);
                    boolean z = pm.B(u0) <= 0.721f;
                    this.P = z;
                    if (!this.c0) {
                        u7 u7Var = this.c;
                        if (u7Var != null) {
                            u7Var.u(z ? -1 : -16777216);
                        }
                        u7 u7Var2 = this.d;
                        if (u7Var2 != null) {
                            u7Var2.u(this.P ? -1 : -16777216);
                        }
                    }
                }
            } catch (Exception e) {
                xc4.g(e, true);
                return;
            }
        }
        Paint paint2 = this.N;
        if (paint2 != null) {
            paint2.setColor(c(this.a));
        }
        invalidate();
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }
}
