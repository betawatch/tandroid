// default package

import android.content.Context;
import android.graphics.Canvas;
import android.os.Build;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class zmb extends View {
    public final TextPaint a;
    public final ymb b;
    public CharSequence c;
    public Runnable d;
    public boolean e;
    public boolean f;
    public CharSequence h;
    public StaticLayout n;

    public zmb(Context context) {
        super(context);
        TextPaint textPaint = new TextPaint(1);
        this.a = textPaint;
        this.b = new ymb(this, textPaint);
    }

    public final int a() {
        if (this.e) {
            return getPaddingBottom() + getPaddingTop() + (getWidth() > 0 ? b().getHeight() : 0);
        }
        return getPaddingBottom() + getPaddingTop() + ((int) Math.ceil(this.b.B.a()));
    }

    public final StaticLayout b() {
        int max = Math.max(1, (getWidth() - getPaddingLeft()) - getPaddingRight());
        CharSequence charSequence = this.h;
        if (charSequence == null) {
            charSequence = "";
        }
        StaticLayout staticLayout = this.n;
        if (staticLayout == null || staticLayout.getText() != charSequence || this.n.getWidth() != max) {
            this.n = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), this.a, max).build();
        }
        return this.n;
    }

    public final void c(CharSequence charSequence, int i, int i2, int i3, int i4, boolean z) {
        int i5;
        this.h = charSequence;
        CharSequence charSequence2 = this.c;
        boolean z2 = charSequence2 != null && i2 >= 0 && i4 > i2 && i4 <= charSequence2.length();
        this.f = !z2;
        if (!this.e) {
            try {
                if (z2) {
                    this.b.j(charSequence, i, this.c.subSequence(i2, i4), Math.max(i2, Math.min(i3, i4)) - i2, z);
                } else {
                    ymb ymbVar = this.b;
                    ymbVar.getClass();
                    ymbVar.j(charSequence, charSequence.length(), null, 0, z);
                }
            } catch (Exception e) {
                ug4.g(e, true);
                this.e = true;
                this.n = null;
            }
        }
        try {
            i5 = a();
        } catch (Exception unused) {
            i5 = -1;
        }
        if (getMeasuredHeight() == 0 || i5 != getMeasuredHeight()) {
            requestLayout();
        }
        invalidate();
    }

    public final void d(od6 od6Var) {
        float lineSpacingExtra = od6Var.getLineSpacingExtra();
        float lineSpacingMultiplier = od6Var.getLineSpacingMultiplier();
        ymb ymbVar = this.b;
        ymbVar.m = lineSpacingExtra;
        ymbVar.n = lineSpacingMultiplier;
        if (Build.VERSION.SDK_INT >= 28) {
            ymbVar.o = od6Var.isFallbackLineSpacing();
        }
        this.a.setLetterSpacing(od6Var.getLetterSpacing());
    }

    public TextPaint getPaint() {
        return this.a;
    }

    public CharSequence getText() {
        return this.b.q;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        try {
            ymb ymbVar = this.b;
            View view = ymbVar.a;
            StaticLayout staticLayout = ymbVar.r;
            if (staticLayout != null) {
                ymbVar.C = nn.update(0, view, ymbVar.C, staticLayout);
            }
            StaticLayout staticLayout2 = ymbVar.u;
            if (staticLayout2 != null) {
                ymbVar.D = nn.update(0, view, ymbVar.D, staticLayout2);
            }
        } catch (Exception e) {
            ug4.g(e, true);
            this.e = true;
            this.n = null;
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        try {
            ymb ymbVar = this.b;
            ymbVar.e.b = -1L;
            View view = ymbVar.a;
            nn.release(view, ymbVar.C);
            nn.release(view, ymbVar.D);
            ymbVar.D = null;
            ymbVar.C = null;
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0042 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0078 A[Catch: Exception -> 0x0082, TryCatch #4 {Exception -> 0x0082, blocks: (B:23:0x0074, B:25:0x0078, B:34:0x007b), top: B:22:0x0074 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007b A[Catch: Exception -> 0x0082, TRY_LEAVE, TryCatch #4 {Exception -> 0x0082, blocks: (B:23:0x0074, B:25:0x0078, B:34:0x007b), top: B:22:0x0074 }] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        int measuredHeight;
        boolean z;
        Runnable runnable;
        if (this.e) {
            canvas2 = canvas;
        } else {
            int save = canvas.save();
            try {
                canvas2 = canvas;
            } catch (Exception e) {
                e = e;
                canvas2 = canvas;
            }
            try {
                this.b.b(getPaddingLeft(), getPaddingTop(), -1.0f, (getWidth() - getPaddingLeft()) - getPaddingRight(), canvas2);
            } catch (Exception e2) {
                e = e2;
                ug4.g(e, true);
                this.e = true;
                this.n = null;
                canvas2.restoreToCount(save);
                if (this.e) {
                }
                measuredHeight = a();
                if (getMeasuredHeight() != measuredHeight) {
                }
                if (!this.e) {
                }
                runnable = this.d;
                if (runnable == null) {
                } else {
                    return;
                }
            }
            canvas2.restoreToCount(save);
        }
        if (this.e) {
            try {
                canvas2.save();
                canvas2.translate(getPaddingLeft(), getPaddingTop());
                b().draw(canvas2);
                canvas2.restore();
            } catch (Exception e3) {
                ug4.g(e3, true);
            }
        }
        try {
            measuredHeight = a();
        } catch (Exception unused) {
            measuredHeight = getMeasuredHeight();
        }
        if (getMeasuredHeight() != measuredHeight) {
            requestLayout();
        }
        try {
            z = !this.e ? this.f : this.b.f();
        } catch (Exception e4) {
            ug4.g(e4, true);
            z = this.f;
        }
        runnable = this.d;
        if (runnable == null && z) {
            this.d = null;
            post(runnable);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int paddingTop;
        int size = View.MeasureSpec.getSize(i);
        if (!this.e) {
            try {
                this.b.k((size - getPaddingLeft()) - getPaddingRight());
            } catch (Exception e) {
                ug4.g(e, true);
                this.e = true;
                this.n = null;
            }
        }
        try {
            paddingTop = a();
        } catch (Exception e2) {
            ug4.g(e2, true);
            paddingTop = getPaddingTop() + getPaddingBottom();
        }
        setMeasuredDimension(size, paddingTop);
    }

    public void setLinkColor(int i) {
        this.a.linkColor = i;
    }

    public void setOnSettled(Runnable runnable) {
        this.d = runnable;
    }

    public void setOriginal(CharSequence charSequence) {
        this.c = charSequence;
    }

    public void setTextColor(int i) {
        TextPaint textPaint = this.a;
        textPaint.setColor(i);
        textPaint.linkColor = i;
        this.b.e.g(yle.q1(0.03f, i), yle.q1(0.175f, i), yle.q1(0.2f, i), yle.q1(0.45f, i));
        invalidate();
    }

    public void setUntranslatedAlpha(float f) {
        this.b.k = f;
    }
}
