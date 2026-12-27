// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.SystemClock;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class ye1 extends View {
    public Layout.Alignment H;
    public int I;
    public float J;
    public float K;
    public float L;
    public int M;
    public float N;
    public float O;
    public float P;
    public final StaticLayout[] Q;
    public final String[] R;
    public final float[] S;
    public long T;
    public xe1 U;
    public String V;
    public String W;
    public final xe1[] a;
    public ege a0;
    public final Paint b;
    public ege b0;
    public final TextPaint c;
    public xe1 d;
    public float e;
    public float f;
    public float h;
    public float n;
    public float r;
    public float s;
    public float w;
    public float x;
    public float y;

    public ye1(Context context) {
        super(context);
        this.a = new xe1[]{new xe1(this, -1), new xe1(this, 1)};
        this.b = new Paint(1);
        this.c = new TextPaint(1);
        this.s = 1.0f;
        this.H = Layout.Alignment.ALIGN_CENTER;
        this.I = -1;
        this.Q = new StaticLayout[2];
        this.R = new String[2];
        this.S = new float[4];
    }

    public static float c(float f, float f2, float f3) {
        return Utilities.i((f - f2) / (f3 - f2), 1.0f, 0.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x006b, code lost:
    
        if (r9[r8 + 1] == r7.getTextSize()) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Canvas canvas, int i, String str, xe1 xe1Var, float f, float f2, float f3, float f4, float f5) {
        if (TextUtils.isEmpty(str) || f5 <= 0.0f || f4 <= 0.0f) {
            return;
        }
        int q1 = fqd.q1(f5, this.I);
        TextPaint textPaint = this.c;
        textPaint.setColor(q1);
        float f6 = this.J;
        if (f6 > 0.0f) {
            textPaint.setShadowLayer(f6, this.K, this.L, fqd.q1(f5 * f5, this.M));
        } else {
            textPaint.clearShadowLayer();
        }
        int max = Math.max(1, (int) Math.ceil(f4));
        StaticLayout[] staticLayoutArr = this.Q;
        StaticLayout staticLayout = staticLayoutArr[i];
        float[] fArr = this.S;
        String[] strArr = this.R;
        if (staticLayout != null && str.equals(strArr[i])) {
            int i2 = i << 1;
            if (fArr[i2] == max) {
            }
        }
        strArr[i] = str;
        int i3 = i << 1;
        fArr[i3] = max;
        fArr[i3 + 1] = textPaint.getTextSize();
        staticLayoutArr[i] = StaticLayout.Builder.obtain(str, 0, str.length(), textPaint, max).setAlignment(this.H).setBreakStrategy(0).setHyphenationFrequency(0).setIncludePad(true).setMaxLines(3).build();
        StaticLayout staticLayout2 = staticLayoutArr[i];
        float O = an.O(14.0f) / Math.max(1.0f, textPaint.getTextSize());
        float f7 = (-staticLayout2.getWidth()) / 2.0f;
        float f8 = (-staticLayout2.getHeight()) / 2.0f;
        float V1 = an.V1(this.s, O, f);
        canvas.save();
        canvas.translate(an.V1(this.e, xe1Var.f.isEmpty() ? this.e : xe1Var.f.centerX(), f), an.V1(this.f, xe1Var.a(), f));
        canvas.rotate(an.V1(this.r, 0.0f, f));
        canvas.scale(V1, V1);
        canvas.translate(an.V1(f2, f7, f), an.V1(f3, f8, f));
        staticLayout2.draw(canvas);
        canvas.restore();
    }

    public final void b() {
        if (this.U == null) {
            return;
        }
        this.U = null;
        for (xe1 xe1Var : this.a) {
            xe1Var.i = null;
            go goVar = xe1Var.e;
            vmd vmdVar = xe1Var.h;
            goVar.f(true, vmdVar == null ? 0.0f : vmdVar.j() + an.M(31.0f) + an.M(31.0f));
        }
        ege egeVar = this.b0;
        if (egeVar != null) {
            egeVar.a(Float.valueOf(1.0f));
        }
        invalidate();
    }

    public final void d(float f, float f2, float f3, float f4, float f5, float f6, TextPaint textPaint, int i, float f7, float f8, float f9, Layout.Alignment alignment) {
        boolean z = (this.e == f && this.f == f2 && this.h == f3 && this.n == f4) ? false : true;
        this.e = f;
        this.f = f2;
        this.h = f3;
        this.n = f4;
        this.r = f5;
        this.s = f6;
        this.w = f7;
        this.x = f8;
        this.y = f9;
        if (alignment != null && alignment != this.H) {
            this.H = alignment;
            StaticLayout[] staticLayoutArr = this.Q;
            staticLayoutArr[1] = null;
            staticLayoutArr[0] = null;
        }
        this.I = i;
        TextPaint textPaint2 = this.c;
        textPaint2.set(textPaint);
        textPaint2.setTextAlign(Paint.Align.LEFT);
        if (Build.VERSION.SDK_INT >= 29) {
            this.J = textPaint.getShadowLayerRadius();
            this.K = textPaint.getShadowLayerDx();
            this.L = textPaint.getShadowLayerDy();
            this.M = textPaint.getShadowLayerColor();
        } else {
            this.J = 0.0f;
        }
        if (z || this.U != null) {
            invalidate();
        }
    }

    public final void e(CharSequence charSequence, CharSequence charSequence2) {
        if (this.U != null) {
            return;
        }
        xe1[] xe1VarArr = this.a;
        xe1VarArr[0].b(charSequence == null ? null : charSequence.toString());
        xe1VarArr[1].b(charSequence2 != null ? charSequence2.toString() : null);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        boolean z;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        boolean z2;
        xe1[] xe1VarArr;
        xe1 xe1Var;
        float f6;
        float c;
        Canvas canvas2 = canvas;
        boolean z3 = true;
        boolean z4 = this.U != null;
        float f7 = 1.0f;
        if (z4) {
            float elapsedRealtime = (SystemClock.elapsedRealtime() - this.T) / 320.0f;
            if (elapsedRealtime >= 1.0f) {
                b();
                f = 1.0f;
                z = false;
            } else {
                float interpolation = c93.h.getInterpolation(elapsedRealtime);
                ege egeVar = this.b0;
                if (egeVar != null) {
                    egeVar.a(Float.valueOf(interpolation));
                }
                invalidate();
                z = z4;
                f = interpolation;
            }
        } else {
            z = z4;
            f = 1.0f;
        }
        xe1[] xe1VarArr2 = this.a;
        int length = xe1VarArr2.length;
        int i = 0;
        while (i < length) {
            xe1 xe1Var2 = xe1VarArr2[i];
            go goVar = xe1Var2.d;
            go goVar2 = xe1Var2.e;
            Drawable drawable = xe1Var2.b;
            RectF rectF = xe1Var2.f;
            float f8 = f7;
            float e = goVar.e(xe1Var2.h != null ? z3 : false);
            vmd vmdVar = xe1Var2.h;
            float j = vmdVar == null ? 0.0f : vmdVar.j() + an.M(31.0f) + an.M(31.0f);
            if (z) {
                float f9 = xe1Var2.k ? xe1Var2.j : j;
                if (xe1Var2.h == null) {
                    j = xe1Var2.j;
                }
                f3 = an.V1(f9, j, f);
                goVar2.f(z3, f3);
                if (xe1Var2 == this.U) {
                    f2 = 0.0f;
                    c = f8 - c(f, 0.0f, 0.25f);
                    f5 = c(f, 0.5f, f8);
                } else {
                    f2 = 0.0f;
                    c = f8 - c(f, 0.0f, 0.4f);
                    f5 = c(f, 0.75f, f8);
                }
                f4 = c;
            } else {
                f2 = 0.0f;
                f3 = goVar2.f(e <= 0.0f ? z3 : false, j);
                f4 = 0.0f;
                f5 = 1.0f;
            }
            if (e <= f2 || f3 <= f2) {
                z2 = z;
                xe1VarArr = xe1VarArr2;
                rectF.setEmpty();
            } else {
                float a = xe1Var2.a();
                float M = an.M(30.0f);
                float f10 = f3 / 2.0f;
                float f11 = f4;
                float i2 = Utilities.i(this.e, (getWidth() - an.M(8.0f)) - f10, an.M(8.0f) + f10);
                float f12 = M / 2.0f;
                z2 = z;
                float f13 = i2 + f10;
                xe1VarArr = xe1VarArr2;
                rectF.set(i2 - f10, a - f12, f13, a + f12);
                float V1 = an.V1(0.8f, 1.0f, e) * xe1Var2.c.a(0.04f);
                canvas2.save();
                canvas2.scale(V1, V1, i2, a);
                int q1 = fqd.q1(e, -1946157056);
                Paint paint = this.b;
                paint.setColor(q1);
                canvas2.drawRoundRect(rectF, f12, f12, paint);
                int M2 = an.M(14.0f);
                drawable.setAlpha((int) (217.0f * e));
                int i3 = 0;
                while (i3 < 2) {
                    int M3 = (int) (i3 == 0 ? rectF.left + an.M(10.0f) : (rectF.right - an.M(10.0f)) - M2);
                    int i4 = (int) (a - (M2 / 2.0f));
                    int i5 = M2;
                    drawable.setBounds(M3, i4, M3 + M2, i4 + i5);
                    drawable.draw(canvas2);
                    i3++;
                    M2 = i5;
                }
                canvas2.save();
                canvas2.clipRect(rectF.left + an.M(24.0f), rectF.top, rectF.right - an.M(24.0f), rectF.bottom);
                vmd vmdVar2 = xe1Var2.i;
                if (vmdVar2 == null) {
                    xe1Var = xe1Var2;
                    f6 = 0.0f;
                } else if (f11 > 0.0f) {
                    xe1Var = xe1Var2;
                    f6 = 0.0f;
                    vmdVar2.c(i2 - (vmdVar2.j() / 2.0f), a, e * 0.85f * f11, -1, canvas);
                } else {
                    xe1Var = xe1Var2;
                    f6 = 0.0f;
                }
                vmd vmdVar3 = xe1Var.h;
                if (vmdVar3 != null && f5 > f6) {
                    vmdVar3.c(i2 - (vmdVar3.j() / 2.0f), a, e * 0.85f * f5, -1, canvas);
                }
                canvas.restore();
                canvas.restore();
            }
            i++;
            canvas2 = canvas;
            z = z2;
            xe1VarArr2 = xe1VarArr;
            z3 = true;
            f7 = 1.0f;
        }
        xe1[] xe1VarArr3 = xe1VarArr2;
        if (z) {
            xe1 xe1Var3 = this.U;
            xe1 xe1Var4 = xe1VarArr3[xe1Var3 == xe1VarArr3[0] ? (char) 1 : (char) 0];
            a(canvas, 0, this.V, xe1Var3, 1.0f - f, this.w, this.x, this.y, c(f, 0.0f, 0.25f));
            a(canvas, 1, this.W, xe1Var4, f, this.N, this.O, this.P, 1.0f - c(f, 0.75f, 1.0f));
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3) {
            for (xe1 xe1Var : this.a) {
                String str = xe1Var.g;
                xe1Var.g = null;
                xe1Var.h = null;
                xe1Var.b(str);
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ege egeVar;
        if (motionEvent.getAction() == 0) {
            this.d = null;
            for (xe1 xe1Var : this.a) {
                if (xe1Var.h != null && xe1Var.f.contains(motionEvent.getX(), motionEvent.getY())) {
                    this.d = xe1Var;
                    xe1Var.c.c(true);
                    return true;
                }
            }
        } else if (this.d != null) {
            if (motionEvent.getAction() == 2) {
                if (!this.d.f.contains(motionEvent.getX(), motionEvent.getY())) {
                    this.d.c.c(false);
                    this.d = null;
                    return true;
                }
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                xe1 xe1Var2 = this.d;
                this.d = null;
                xe1Var2.c.c(false);
                if (motionEvent.getAction() == 1 && (egeVar = this.a0) != null) {
                    egeVar.a(Integer.valueOf(xe1Var2.a));
                }
            }
            return true;
        }
        return false;
    }

    public void setOnClick(ege egeVar) {
        this.a0 = egeVar;
    }

    public void setOnSwitchProgress(ege egeVar) {
        this.b0 = egeVar;
    }
}
