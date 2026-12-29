// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class vl2 extends LinearLayout {
    public final Paint a;
    public final Paint b;
    public float c;
    public boolean d;
    public boolean e;
    public im2[] f;

    public vl2(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        setOrientation(0);
    }

    public abstract void a();

    public final void b(int i, int i2) {
        int i3;
        int i4;
        int i5;
        im2[] im2VarArr = this.f;
        int i6 = 0;
        if (im2VarArr != null) {
            if (im2VarArr.length != i) {
                for (im2 im2Var : im2VarArr) {
                    removeView(im2Var);
                }
            } else {
                while (true) {
                    im2[] im2VarArr2 = this.f;
                    if (i6 >= im2VarArr2.length) {
                        return;
                    }
                    im2VarArr2[i6].setText("");
                    i6++;
                }
            }
        }
        this.f = new im2[i];
        int i7 = 0;
        while (i7 < i) {
            this.f[i7] = new tl2(this, getContext(), i7, i);
            this.f[i7].setImeOptions(268435461);
            this.f[i7].setTextSize(1, 20.0f);
            this.f[i7].setMaxLines(1);
            this.f[i7].setTypeface(nm.o());
            this.f[i7].setPadding(0, 0, 0, 0);
            this.f[i7].setGravity(17);
            im2[] im2VarArr3 = this.f;
            if (i2 == 3) {
                im2VarArr3[i7].setEnabled(false);
                this.f[i7].setInputType(0);
                this.f[i7].setVisibility(8);
            } else {
                im2VarArr3[i7].setInputType(3);
            }
            byte b = 10;
            if (i2 == 10) {
                i5 = 42;
                i4 = 47;
                i3 = 10;
            } else if (i2 == 11) {
                i3 = 5;
                i5 = 28;
                i4 = 34;
            } else {
                i3 = 7;
                i4 = 42;
                i5 = 34;
            }
            addView(this.f[i7], euh.t(i5, i4, 1, 0, 0, i7 != i + (-1) ? i3 : 0, 0));
            this.f[i7].addTextChangedListener(new ul2(this, i7, i));
            this.f[i7].setOnEditorActionListener(new s6(this, b));
            i7++;
        }
    }

    public final void c(String str, boolean z) {
        if (this.f != null) {
            int i = 0;
            if (z) {
                int i2 = 0;
                while (true) {
                    im2[] im2VarArr = this.f;
                    if (i2 >= im2VarArr.length) {
                        break;
                    }
                    if (im2VarArr[i2].isFocused()) {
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
            if (childAt instanceof im2) {
                im2 im2Var = (im2) childAt;
                if (!this.e) {
                    if (childAt.isFocused()) {
                        im2Var.C(1.0f);
                    } else if (!childAt.isFocused()) {
                        im2Var.C(0.0f);
                    }
                }
                float successProgress = im2Var.getSuccessProgress();
                int f = so2.f(successProgress, so2.f(im2Var.getErrorProgress(), so2.f(im2Var.getFocusedProgress(), yle.v0(null, yle.e6, false), yle.v0(null, yle.f6, false)), yle.v0(null, yle.k7, false)), yle.v0(null, yle.c7, false));
                Paint paint = this.a;
                paint.setColor(f);
                RectF rectF = nm.P;
                rectF.set(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom());
                float f2 = this.c;
                rectF.inset(f2, f2);
                if (successProgress != 0.0f) {
                    float f3 = -Math.max(0.0f, (im2Var.getSuccessScaleProgress() - 1.0f) * this.c);
                    rectF.inset(f3, f3);
                }
                canvas.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), paint);
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (!(view instanceof im2)) {
            return super.drawChild(canvas, view, j);
        }
        im2 im2Var = (im2) view;
        canvas.save();
        float f = im2Var.Z1;
        RectF rectF = nm.P;
        rectF.set(view.getX(), view.getY(), view.getX() + view.getMeasuredWidth(), view.getY() + view.getMeasuredHeight());
        float f2 = this.c;
        rectF.inset(f2, f2);
        canvas.clipRect(rectF);
        if (im2Var.b2) {
            float f3 = (f * 0.5f) + 0.5f;
            view.setAlpha(f);
            canvas.scale(f3, f3, (im2Var.getMeasuredWidth() / 2.0f) + im2Var.getX(), (im2Var.getMeasuredHeight() / 2.0f) + im2Var.getY());
        } else {
            view.setAlpha(1.0f);
            canvas.translate(0.0f, (1.0f - f) * view.getMeasuredHeight());
        }
        super.drawChild(canvas, view, j);
        canvas.restore();
        float f4 = im2Var.a2;
        if (f4 >= 1.0f) {
            return true;
        }
        canvas.save();
        float f5 = 1.0f - f4;
        float f6 = (f5 * 0.5f) + 0.5f;
        canvas.scale(f6, f6, (im2Var.getMeasuredWidth() / 2.0f) + im2Var.getX(), (im2Var.getMeasuredHeight() / 2.0f) + im2Var.getY());
        Paint paint = this.b;
        paint.setAlpha((int) (f5 * 255.0f));
        canvas.drawBitmap(im2Var.c2, im2Var.getX(), im2Var.getY(), paint);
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
            im2[] im2VarArr = this.f;
            if (i >= im2VarArr.length) {
                return sb.toString();
            }
            sb.append(kh8.i(im2VarArr[i].getText().toString(), false));
            i++;
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        float M = nm.M(1.5f);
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
