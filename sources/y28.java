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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public class y28 extends FrameLayout implements xxb {
    public static final tva J;
    public static final tva K;
    public static final tva L;
    public boolean E;
    public boolean F;
    public boolean G;
    public final ayb H;
    public float I;
    public final RectF a;
    public String b;
    public final Paint c;
    public final TextPaint d;
    public final nza e;
    public float f;
    public final nza h;
    public float n;
    public final nza r;
    public float s;
    public final float w;
    public final float x;
    public EditTextBoldCursor y;

    static {
        tva tvaVar = new tva(new qs7((byte) 10), new qs7((byte) 11));
        tvaVar.c = 100.0f;
        J = tvaVar;
        tva tvaVar2 = new tva(new qs7((byte) 12), new qs7((byte) 13));
        tvaVar2.c = 100.0f;
        K = tvaVar2;
        tva tvaVar3 = new tva(new qs7((byte) 14), new qs7((byte) 15));
        tvaVar3.c = 100.0f;
        L = tvaVar3;
    }

    public y28(Context context, ayb aybVar) {
        super(context);
        this.a = new RectF();
        this.b = "";
        Paint paint = new Paint(1);
        this.c = paint;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        this.e = new nza(this, J);
        this.h = new nza(this, K);
        this.r = new nza(this, L);
        float max = Math.max(2, bm.M(0.5f));
        this.w = max;
        this.x = bm.M(1.6667f);
        this.H = aybVar;
        setWillNotDraw(false);
        textPaint.setTextSize(bm.M(16.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(max);
        f();
        setPadding(0, bm.M(6.0f), 0, 0);
    }

    public static void d(nza nzaVar, float f) {
        float f2 = f * 100.0f;
        oza ozaVar = nzaVar.m;
        if (ozaVar == null || f2 != ((float) ozaVar.i)) {
            nzaVar.d();
            oza ozaVar2 = new oza(f2);
            ozaVar2.b(500.0f);
            ozaVar2.a(1.0f);
            ozaVar2.i = f2;
            nzaVar.m = ozaVar2;
            nzaVar.h();
        }
    }

    private void setColor(int i) {
        this.c.setColor(i);
        invalidate();
    }

    public final void a(float f) {
        d(this.r, f);
    }

    @Override // xxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eyb.B6));
        hashSet.add(Integer.valueOf(eyb.C6));
        hashSet.add(Integer.valueOf(eyb.k7));
        hashSet.add(Integer.valueOf(eyb.e6));
        hashSet.add(Integer.valueOf(eyb.f6));
    }

    public final void b(float f, float f2, boolean z) {
        if (z) {
            d(this.e, f);
            d(this.h, f2);
            return;
        }
        this.f = f;
        this.n = f2;
        if (!this.E) {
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
        int i = eyb.B6;
        ayb aybVar = this.H;
        int f = hp2.f((!this.E || this.G) ? this.n : 0.0f, eyb.u0(i, aybVar), eyb.u0(eyb.C6, aybVar));
        int i2 = eyb.k7;
        this.d.setColor(hp2.f(this.s, f, eyb.u0(i2, aybVar)));
        setColor(hp2.f(this.s, hp2.f((!this.E || this.G) ? this.f : 0.0f, eyb.u0(eyb.e6, aybVar), eyb.u0(eyb.f6, aybVar)), eyb.u0(i2, aybVar)));
    }

    public EditText getAttachedEditText() {
        return this.y;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        super.onDraw(canvas);
        int i = eyb.B6;
        ayb aybVar = this.H;
        int f2 = hp2.f((!this.E || this.G) ? this.n : 0.0f, eyb.u0(i, aybVar), eyb.u0(eyb.C6, aybVar));
        int i2 = eyb.k7;
        int f3 = hp2.f(this.s, f2, eyb.u0(i2, aybVar));
        TextPaint textPaint = this.d;
        textPaint.setColor(f3);
        int f4 = hp2.f(this.s, hp2.f((!this.E || this.G) ? this.f : 0.0f, eyb.u0(eyb.e6, aybVar), eyb.u0(eyb.f6, aybVar)), eyb.u0(i2, aybVar));
        Paint paint = this.c;
        paint.setColor(f4);
        float paddingTop = getPaddingTop() + ((textPaint.getTextSize() / 2.0f) - bm.M(1.75f));
        float textSize = (textPaint.getTextSize() / 2.0f) + (getHeight() / 2.0f);
        EditTextBoldCursor editTextBoldCursor = this.y;
        boolean z = (editTextBoldCursor != null && editTextBoldCursor.length() == 0 && TextUtils.isEmpty(this.y.getHint())) || this.E || this.F;
        if (z) {
            float f5 = 1.0f - this.n;
            paddingTop += (textSize - paddingTop) * f5;
            f = f5 * this.I;
        } else {
            f = 0.0f;
        }
        float f6 = paddingTop;
        float strokeWidth = paint.getStrokeWidth();
        float z2 = z ? jo4.z(1.0f, this.n, 0.25f, 0.75f) : 0.75f;
        float measureText = textPaint.measureText(this.b) * z2;
        canvas.save();
        RectF rectF = this.a;
        rectF.set(bm.M(10.0f) + getPaddingLeft(), getPaddingTop(), (getWidth() - bm.M(18.0f)) - getPaddingRight(), (strokeWidth * 2.0f) + getPaddingTop());
        canvas.clipRect(rectF, Region.Op.DIFFERENCE);
        rectF.set(getPaddingLeft() + strokeWidth, getPaddingTop() + strokeWidth, (getWidth() - strokeWidth) - getPaddingRight(), (getHeight() - strokeWidth) - getPaddingBottom());
        canvas.drawRoundRect(rectF, bm.M(8.0f), bm.M(8.0f), paint);
        canvas.restore();
        float M = bm.M(10.0f) + getPaddingLeft();
        float paddingTop2 = getPaddingTop() + strokeWidth;
        float f7 = (measureText / 2.0f) + M;
        canvas.drawLine(((((M + measureText) + bm.M(10.0f)) - f7) * (z ? this.n : 1.0f)) + f7, paddingTop2, ((getWidth() - strokeWidth) - getPaddingRight()) - bm.M(6.0f), paddingTop2, paint);
        float M2 = f7 + bm.M(4.0f);
        canvas.drawLine(M, paddingTop2, ((M - M2) * (z ? this.n : 1.0f)) + M2, paddingTop2, paint);
        canvas.save();
        canvas.scale(z2, z2, bm.M(18.0f) + getPaddingLeft(), f6);
        canvas.drawText(this.b, bm.M(14.0f) + getPaddingLeft() + f, f6, textPaint);
        canvas.restore();
    }

    public void setForceForceUseCenter(boolean z) {
        this.E = z;
        this.G = z;
        invalidate();
    }

    public void setForceUseCenter(boolean z) {
        this.E = z;
        invalidate();
    }

    public void setForceUseCenter2(boolean z) {
        this.F = z;
    }

    public void setLeftPadding(float f) {
        this.I = f;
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
            cg4.g(e, true);
        }
    }
}
