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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class w48 extends FrameLayout implements rle {
    public static final yva M;
    public static final yva N;
    public static final yva O;
    public boolean H;
    public boolean I;
    public boolean J;
    public final ule K;
    public float L;
    public final RectF a;
    public String b;
    public final Paint c;
    public final TextPaint d;
    public final sza e;
    public float f;
    public final sza h;
    public float n;
    public final sza r;
    public float s;
    public final float w;
    public final float x;
    public EditTextBoldCursor y;

    static {
        yva yvaVar = new yva(new dn7((byte) 14), new dn7((byte) 15));
        yvaVar.c = 100.0f;
        M = yvaVar;
        yva yvaVar2 = new yva(new dn7((byte) 16), new dn7((byte) 17));
        yvaVar2.c = 100.0f;
        N = yvaVar2;
        yva yvaVar3 = new yva(new dn7((byte) 18), new dn7((byte) 19));
        yvaVar3.c = 100.0f;
        O = yvaVar3;
    }

    public w48(Context context, ule uleVar) {
        super(context);
        this.a = new RectF();
        this.b = "";
        Paint paint = new Paint(1);
        this.c = paint;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        this.e = new sza(this, M);
        this.h = new sza(this, N);
        this.r = new sza(this, O);
        float max = Math.max(2, nm.M(0.5f));
        this.w = max;
        this.x = nm.M(1.6667f);
        this.K = uleVar;
        setWillNotDraw(false);
        textPaint.setTextSize(nm.M(16.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(max);
        f();
        setPadding(0, nm.M(6.0f), 0, 0);
    }

    public static void d(sza szaVar, float f) {
        float f2 = f * 100.0f;
        tza tzaVar = szaVar.m;
        if (tzaVar == null || f2 != ((float) tzaVar.i)) {
            szaVar.d();
            tza tzaVar2 = new tza(f2);
            tzaVar2.b(500.0f);
            tzaVar2.a(1.0f);
            tzaVar2.i = f2;
            szaVar.m = tzaVar2;
            szaVar.h();
        }
    }

    private void setColor(int i) {
        this.c.setColor(i);
        invalidate();
    }

    public final void a(float f) {
        d(this.r, f);
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.B6));
        hashSet.add(Integer.valueOf(yle.C6));
        hashSet.add(Integer.valueOf(yle.k7));
        hashSet.add(Integer.valueOf(yle.e6));
        hashSet.add(Integer.valueOf(yle.f6));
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
        int i = yle.B6;
        ule uleVar = this.K;
        int f = so2.f((!this.H || this.J) ? this.n : 0.0f, yle.u0(i, uleVar), yle.u0(yle.C6, uleVar));
        int i2 = yle.k7;
        this.d.setColor(so2.f(this.s, f, yle.u0(i2, uleVar)));
        setColor(so2.f(this.s, so2.f((!this.H || this.J) ? this.f : 0.0f, yle.u0(yle.e6, uleVar), yle.u0(yle.f6, uleVar)), yle.u0(i2, uleVar)));
    }

    public EditText getAttachedEditText() {
        return this.y;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        super.onDraw(canvas);
        int i = yle.B6;
        ule uleVar = this.K;
        int f2 = so2.f((!this.H || this.J) ? this.n : 0.0f, yle.u0(i, uleVar), yle.u0(yle.C6, uleVar));
        int i2 = yle.k7;
        int f3 = so2.f(this.s, f2, yle.u0(i2, uleVar));
        TextPaint textPaint = this.d;
        textPaint.setColor(f3);
        int f4 = so2.f(this.s, so2.f((!this.H || this.J) ? this.f : 0.0f, yle.u0(yle.e6, uleVar), yle.u0(yle.f6, uleVar)), yle.u0(i2, uleVar));
        Paint paint = this.c;
        paint.setColor(f4);
        float paddingTop = getPaddingTop() + ((textPaint.getTextSize() / 2.0f) - nm.M(1.75f));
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
        float z2 = z ? sh4.z(1.0f, this.n, 0.25f, 0.75f) : 0.75f;
        float measureText = textPaint.measureText(this.b) * z2;
        canvas.save();
        RectF rectF = this.a;
        rectF.set(nm.M(10.0f) + getPaddingLeft(), getPaddingTop(), (getWidth() - nm.M(18.0f)) - getPaddingRight(), (strokeWidth * 2.0f) + getPaddingTop());
        canvas.clipRect(rectF, Region.Op.DIFFERENCE);
        rectF.set(getPaddingLeft() + strokeWidth, getPaddingTop() + strokeWidth, (getWidth() - strokeWidth) - getPaddingRight(), (getHeight() - strokeWidth) - getPaddingBottom());
        canvas.drawRoundRect(rectF, nm.M(8.0f), nm.M(8.0f), paint);
        canvas.restore();
        float M2 = nm.M(10.0f) + getPaddingLeft();
        float paddingTop2 = getPaddingTop() + strokeWidth;
        float f7 = (measureText / 2.0f) + M2;
        canvas.drawLine(((((M2 + measureText) + nm.M(10.0f)) - f7) * (z ? this.n : 1.0f)) + f7, paddingTop2, ((getWidth() - strokeWidth) - getPaddingRight()) - nm.M(6.0f), paddingTop2, paint);
        float M3 = f7 + nm.M(4.0f);
        canvas.drawLine(M2, paddingTop2, ((M2 - M3) * (z ? this.n : 1.0f)) + M3, paddingTop2, paint);
        canvas.save();
        canvas.scale(z2, z2, nm.M(18.0f) + getPaddingLeft(), f6);
        canvas.drawText(this.b, nm.M(14.0f) + getPaddingLeft() + f, f6, textPaint);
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
            ug4.g(e, true);
        }
    }
}
