// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public abstract class vl2 extends LinearLayout {
    public final Paint a;
    public final Paint b;
    public float c;
    public boolean d;
    public boolean e;
    public jm2[] f;

    public vl2(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        setOrientation(0);
    }

    public abstract void a();

    /* JADX WARN: Removed duplicated region for block: B:26:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(int i, int i2) {
        int i3;
        int i4;
        int i5;
        jm2[] jm2VarArr = this.f;
        int i6 = 0;
        if (jm2VarArr != null) {
            if (jm2VarArr.length != i) {
                for (jm2 jm2Var : jm2VarArr) {
                    removeView(jm2Var);
                }
            } else {
                while (true) {
                    jm2[] jm2VarArr2 = this.f;
                    if (i6 >= jm2VarArr2.length) {
                        return;
                    }
                    jm2VarArr2[i6].setText("");
                    i6++;
                }
            }
        }
        this.f = new jm2[i];
        int i7 = 0;
        while (i7 < i) {
            this.f[i7] = new tl2(this, getContext(), i7, i);
            this.f[i7].setImeOptions(268435461);
            this.f[i7].setTextSize(1, 20.0f);
            this.f[i7].setMaxLines(1);
            this.f[i7].setTypeface(ul.o());
            this.f[i7].setPadding(0, 0, 0, 0);
            this.f[i7].setGravity(17);
            jm2[] jm2VarArr3 = this.f;
            byte b = 8;
            if (i2 == 3) {
                jm2VarArr3[i7].setEnabled(false);
                this.f[i7].setInputType(0);
                this.f[i7].setVisibility(8);
            } else {
                jm2VarArr3[i7].setInputType(3);
            }
            int i8 = 42;
            int i9 = 10;
            if (i2 == 10) {
                i3 = 47;
            } else {
                i3 = 34;
                if (i2 == 11) {
                    i8 = 28;
                    i9 = 5;
                } else {
                    i9 = 7;
                    i4 = 42;
                    i5 = 34;
                    addView(this.f[i7], n0f.t(i5, i4, 1, 0, 0, i7 == i + (-1) ? i9 : 0, 0));
                    this.f[i7].addTextChangedListener(new ul2(this, i7, i));
                    this.f[i7].setOnEditorActionListener(new t6(this, b));
                    i7++;
                }
            }
            i5 = i8;
            i4 = i3;
            addView(this.f[i7], n0f.t(i5, i4, 1, 0, 0, i7 == i + (-1) ? i9 : 0, 0));
            this.f[i7].addTextChangedListener(new ul2(this, i7, i));
            this.f[i7].setOnEditorActionListener(new t6(this, b));
            i7++;
        }
    }

    public final void c(String str, boolean z) {
        if (this.f != null) {
            int i = 0;
            if (z) {
                int i2 = 0;
                while (true) {
                    jm2[] jm2VarArr = this.f;
                    if (i2 >= jm2VarArr.length) {
                        break;
                    }
                    if (jm2VarArr[i2].isFocused()) {
                        i = i2;
                        break;
                    }
                    i2++;
                }
            }
            for (int i3 = i; i3 < Math.min(this.f.length, str.length() + i); i3++) {
                this.f[i3].setText(Character.toString(str.charAt(i3 - i)));
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof jm2) {
                jm2 jm2Var = (jm2) childAt;
                if (!this.e) {
                    if (childAt.isFocused()) {
                        jm2Var.C(1.0f);
                    } else if (!childAt.isFocused()) {
                        jm2Var.C(0.0f);
                    }
                }
                float successProgress = jm2Var.getSuccessProgress();
                int f = qo2.f(successProgress, qo2.f(jm2Var.getErrorProgress(), qo2.f(jm2Var.getFocusedProgress(), svb.x0(null, svb.k6, false), svb.x0(null, svb.l6, false)), svb.x0(null, svb.q7, false)), svb.x0(null, svb.i7, false));
                Paint paint = this.a;
                paint.setColor(f);
                RectF rectF = ul.P;
                rectF.set(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom());
                float f2 = this.c;
                rectF.inset(f2, f2);
                if (successProgress != 0.0f) {
                    float f3 = -Math.max(0.0f, (jm2Var.getSuccessScaleProgress() - 1.0f) * this.c);
                    rectF.inset(f3, f3);
                }
                canvas.drawRoundRect(rectF, ul.M(4.0f), ul.M(4.0f), paint);
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (!(view instanceof jm2)) {
            return super.drawChild(canvas, view, j);
        }
        jm2 jm2Var = (jm2) view;
        canvas.save();
        float f = jm2Var.W1;
        RectF rectF = ul.P;
        rectF.set(view.getX(), view.getY(), view.getX() + view.getMeasuredWidth(), view.getY() + view.getMeasuredHeight());
        float f2 = this.c;
        rectF.inset(f2, f2);
        canvas.clipRect(rectF);
        if (jm2Var.Y1) {
            float f3 = (f * 0.5f) + 0.5f;
            view.setAlpha(f);
            canvas.scale(f3, f3, (jm2Var.getMeasuredWidth() / 2.0f) + jm2Var.getX(), (jm2Var.getMeasuredHeight() / 2.0f) + jm2Var.getY());
        } else {
            view.setAlpha(1.0f);
            canvas.translate(0.0f, (1.0f - f) * view.getMeasuredHeight());
        }
        super.drawChild(canvas, view, j);
        canvas.restore();
        float f4 = jm2Var.X1;
        if (f4 >= 1.0f) {
            return true;
        }
        canvas.save();
        float f5 = 1.0f - f4;
        float f6 = (f5 * 0.5f) + 0.5f;
        canvas.scale(f6, f6, (jm2Var.getMeasuredWidth() / 2.0f) + jm2Var.getX(), (jm2Var.getMeasuredHeight() / 2.0f) + jm2Var.getY());
        Paint paint = this.b;
        paint.setAlpha((int) (f5 * 255.0f));
        canvas.drawBitmap(jm2Var.Z1, jm2Var.getX(), jm2Var.getY(), paint);
        canvas.restore();
        return true;
    }

    public String getCode() {
        if (this.f == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (true) {
            jm2[] jm2VarArr = this.f;
            if (i >= jm2VarArr.length) {
                return sb.toString();
            }
            sb.append(ud8.i(jm2VarArr[i].getText().toString(), false));
            i++;
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        float M = ul.M(1.5f);
        this.c = M;
        this.a.setStrokeWidth(M);
    }

    public void setCode(String str) {
        this.f[0].setText(str);
    }

    public void setText(String str) {
        c(str, false);
    }
}
