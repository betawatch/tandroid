// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Region;
import android.text.TextPaint;
import android.text.TextUtils;
import android.widget.EditText;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class y98 extends FrameLayout implements ypd {
    public static final g4b M;
    public static final g4b N;
    public static final g4b O;
    public boolean H;
    public boolean I;
    public boolean J;
    public final bqd K;
    public float L;
    public final RectF a;
    public String b;
    public final Paint c;
    public final TextPaint d;
    public final a8b e;
    public float f;
    public final a8b h;
    public float n;
    public final a8b r;
    public float s;
    public final float w;
    public final float x;
    public EditTextBoldCursor y;

    static {
        g4b g4bVar = new g4b(new ns7((byte) 15), new ns7((byte) 16));
        g4bVar.c = 100.0f;
        M = g4bVar;
        g4b g4bVar2 = new g4b(new ns7((byte) 17), new ns7((byte) 18));
        g4bVar2.c = 100.0f;
        N = g4bVar2;
        g4b g4bVar3 = new g4b(new ns7((byte) 19), new ns7((byte) 20));
        g4bVar3.c = 100.0f;
        O = g4bVar3;
    }

    public y98(Context context, bqd bqdVar) {
        super(context);
        this.a = new RectF();
        this.b = "";
        Paint paint = new Paint(1);
        this.c = paint;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        this.e = new a8b(this, M);
        this.h = new a8b(this, N);
        this.r = new a8b(this, O);
        float max = Math.max(2, an.M(0.5f));
        this.w = max;
        this.x = an.M(1.6667f);
        this.K = bqdVar;
        setWillNotDraw(false);
        textPaint.setTextSize(an.M(16.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(max);
        f();
        setPadding(0, an.M(6.0f), 0, 0);
    }

    public static void d(a8b a8bVar, float f) {
        float f2 = f * 100.0f;
        b8b b8bVar = a8bVar.m;
        if (b8bVar == null || f2 != ((float) b8bVar.i)) {
            a8bVar.d();
            b8b b8bVar2 = new b8b(f2);
            b8bVar2.b(500.0f);
            b8bVar2.a(1.0f);
            b8bVar2.i = f2;
            a8bVar.m = b8bVar2;
            a8bVar.h();
        }
    }

    private void setColor(int i) {
        this.c.setColor(i);
        invalidate();
    }

    public final void a(float f) {
        d(this.r, f);
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(fqd.B6));
        hashSet.add(Integer.valueOf(fqd.C6));
        hashSet.add(Integer.valueOf(fqd.k7));
        hashSet.add(Integer.valueOf(fqd.e6));
        hashSet.add(Integer.valueOf(fqd.f6));
    }

    public final void b(float f, float f2, boolean z) {
        if (z) {
            d(this.e, f);
            d(this.h, f2);
            return;
        }
        this.f = f;
        this.n = f2;
        if (!this.H) {
            float f3 = this.x;
            float f4 = this.w;
            this.c.setStrokeWidth(((f3 - f4) * f) + f4);
        }
        f();
    }

    public final void c(boolean z, boolean z2) {
        b(z ? 1.0f : 0.0f, z2 ? 1.0f : 0.0f, true);
    }

    public final void e(EditTextBoldCursor editTextBoldCursor) {
        this.y = editTextBoldCursor;
        invalidate();
    }

    public final void f() {
        int i = fqd.B6;
        bqd bqdVar = this.K;
        int f = fr2.f((!this.H || this.J) ? this.n : 0.0f, fqd.u0(i, bqdVar), fqd.u0(fqd.C6, bqdVar));
        int i2 = fqd.k7;
        this.d.setColor(fr2.f(this.s, f, fqd.u0(i2, bqdVar)));
        setColor(fr2.f(this.s, fr2.f((!this.H || this.J) ? this.f : 0.0f, fqd.u0(fqd.e6, bqdVar), fqd.u0(fqd.f6, bqdVar)), fqd.u0(i2, bqdVar)));
    }

    public EditText getAttachedEditText() {
        return this.y;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        super.onDraw(canvas);
        int i = fqd.B6;
        bqd bqdVar = this.K;
        int f2 = fr2.f((!this.H || this.J) ? this.n : 0.0f, fqd.u0(i, bqdVar), fqd.u0(fqd.C6, bqdVar));
        int i2 = fqd.k7;
        int f3 = fr2.f(this.s, f2, fqd.u0(i2, bqdVar));
        TextPaint textPaint = this.d;
        textPaint.setColor(f3);
        int f4 = fr2.f(this.s, fr2.f((!this.H || this.J) ? this.f : 0.0f, fqd.u0(fqd.e6, bqdVar), fqd.u0(fqd.f6, bqdVar)), fqd.u0(i2, bqdVar));
        Paint paint = this.c;
        paint.setColor(f4);
        float paddingTop = getPaddingTop() + ((textPaint.getTextSize() / 2.0f) - an.M(1.75f));
        float textSize = (textPaint.getTextSize() / 2.0f) + (getHeight() / 2.0f);
        EditTextBoldCursor editTextBoldCursor = this.y;
        boolean z = (editTextBoldCursor != null && editTextBoldCursor.length() == 0 && TextUtils.isEmpty(this.y.getHint())) || this.H || this.I;
        if (z) {
            float f5 = 1.0f - this.n;
            paddingTop += (textSize - paddingTop) * f5;
            f = f5 * this.L;
        } else {
            f = 0.0f;
        }
        float f6 = paddingTop;
        float strokeWidth = paint.getStrokeWidth();
        float z2 = z ? jl4.z(1.0f, this.n, 0.25f, 0.75f) : 0.75f;
        float measureText = textPaint.measureText(this.b) * z2;
        canvas.save();
        RectF rectF = this.a;
        rectF.set(an.M(10.0f) + getPaddingLeft(), getPaddingTop(), (getWidth() - an.M(18.0f)) - getPaddingRight(), (strokeWidth * 2.0f) + getPaddingTop());
        canvas.clipRect(rectF, Region.Op.DIFFERENCE);
        rectF.set(getPaddingLeft() + strokeWidth, getPaddingTop() + strokeWidth, (getWidth() - strokeWidth) - getPaddingRight(), (getHeight() - strokeWidth) - getPaddingBottom());
        canvas.drawRoundRect(rectF, an.M(8.0f), an.M(8.0f), paint);
        canvas.restore();
        float M2 = an.M(10.0f) + getPaddingLeft();
        float paddingTop2 = getPaddingTop() + strokeWidth;
        float f7 = (measureText / 2.0f) + M2;
        canvas.drawLine(((((M2 + measureText) + an.M(10.0f)) - f7) * (z ? this.n : 1.0f)) + f7, paddingTop2, ((getWidth() - strokeWidth) - getPaddingRight()) - an.M(6.0f), paddingTop2, paint);
        float M3 = f7 + an.M(4.0f);
        canvas.drawLine(M2, paddingTop2, ((M2 - M3) * (z ? this.n : 1.0f)) + M3, paddingTop2, paint);
        canvas.save();
        canvas.scale(z2, z2, an.M(18.0f) + getPaddingLeft(), f6);
        canvas.drawText(this.b, an.M(14.0f) + getPaddingLeft() + f, f6, textPaint);
        canvas.restore();
    }

    public void setForceForceUseCenter(boolean z) {
        this.H = z;
        this.J = z;
        invalidate();
    }

    public void setForceUseCenter(boolean z) {
        this.H = z;
        invalidate();
    }

    public void setForceUseCenter2(boolean z) {
        this.I = z;
    }

    public void setLeftPadding(float f) {
        this.L = f;
        invalidate();
    }

    public void setText(String str) {
        this.b = str;
        invalidate();
    }

    public void updateColors() {
        try {
            f();
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }
}
