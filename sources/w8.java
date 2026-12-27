// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.text.Layout;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class w8 extends TextView {
    public final /* synthetic */ byte a = 5;
    public final Object b;
    public final Object c;

    public w8(Activity activity, foe foeVar) {
        super(activity);
        this.b = new RectF();
        this.c = foeVar;
        foeVar.a(this);
        setText(oo6.M0(2131742748, null));
        setContentDescription(oo6.M0(2131742748, null));
        setTextColor(-1);
        setTypeface(an.o());
        setPadding(an.M(14.0f), an.M(4.0f), an.M(14.0f), an.M(4.0f));
    }

    public final void a() {
        un6 un6Var = (un6) this.c;
        dj6 dj6Var = (dj6) this.b;
        if (dj6Var == null || un6Var == null) {
            return;
        }
        dj6Var.rewind();
        if (getLayout() != null && getLayout().getText() != null) {
            dj6Var.e(getLayout(), 0, getPaddingLeft(), getPaddingTop());
            getLayout().getSelectionPath(0, getLayout().getText().length(), dj6Var);
        }
        un6Var.l();
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 1:
                Paint paint = (Paint) obj2;
                int M = an.M(1.0f) + (getHeight() / 2);
                int max = Math.max(1, an.M(0.66f));
                Layout layout = getLayout();
                if (layout != null) {
                    paint.setColor(fqd.q1(0.45f, fqd.u0(fqd.s6, ((yt0) obj).J.c)));
                    float f = M;
                    float f2 = max / 2.0f;
                    float f3 = f - f2;
                    float f4 = f + f2;
                    canvas.drawRect(0.0f, f3, (getWidth() - (layout.getLineWidth(0) + an.M(16.0f))) / 2.0f, f4, paint);
                    canvas.drawRect(((layout.getLineWidth(0) + getWidth()) + an.M(16.0f)) / 2.0f, f3, getWidth(), f4, paint);
                }
                super.dispatchDraw(canvas);
                break;
            case 2:
                Paint paint2 = (Paint) obj2;
                int M2 = an.M(1.0f) + (getHeight() / 2);
                int max2 = Math.max(1, an.M(0.66f));
                Layout layout2 = getLayout();
                if (layout2 != null) {
                    paint2.setColor(fqd.q1(0.45f, fqd.u0(fqd.s6, (bqd) obj)));
                    float f5 = M2;
                    float f6 = max2 / 2.0f;
                    float f7 = f5 - f6;
                    float f8 = f5 + f6;
                    canvas.drawRect(0.0f, f7, (getWidth() - (layout2.getLineWidth(0) + an.M(16.0f))) / 2.0f, f8, paint2);
                    canvas.drawRect(((layout2.getLineWidth(0) + getWidth()) + an.M(16.0f)) / 2.0f, f7, getWidth(), f8, paint2);
                }
                super.dispatchDraw(canvas);
                break;
            case 7:
                Paint paint3 = (Paint) obj2;
                int i = fqd.t6;
                ih6 ih6Var = ((gh6) obj).e;
                int i2 = ih6.Q2;
                paint3.setColor(fqd.q1(0.8f, fqd.u0(i, ih6Var.K0)));
                paint3.setStyle(Paint.Style.STROKE);
                paint3.setStrokeWidth(1.0f);
                float height = getHeight() / 2.0f;
                Layout layout3 = getLayout();
                int i3 = 0;
                for (int i4 = 0; i4 < layout3.getLineCount(); i4++) {
                    i3 = Math.max(i3, (int) layout3.getLineWidth(i4));
                }
                float f9 = i3 / 2.0f;
                canvas.drawLine(0.0f, height, ((getWidth() / 2.0f) - f9) - an.M(8.0f), height, paint3);
                canvas.drawLine((getWidth() / 2.0f) + f9 + an.M(8.0f), height, getWidth(), height, paint3);
                super.dispatchDraw(canvas);
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((x8) obj).b.draw(canvas);
                super.draw(canvas);
                break;
            case 6:
                ((m46) obj).h.draw(canvas);
                super.draw(canvas);
                break;
            default:
                super.draw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        switch (this.a) {
            case 10:
                super.onDetachedFromWindow();
                ((un6) this.c).b = -1L;
                break;
            default:
                super.onDetachedFromWindow();
                break;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                super.onDraw(canvas);
                if (((x8) obj).x) {
                    RectF rectF = an.P;
                    rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    ((ch1) obj2).a(getMeasuredHeight() / 2.0f, canvas, rectF, null);
                    invalidate();
                    break;
                }
                break;
            case 1:
            case 2:
            case 7:
            default:
                super.onDraw(canvas);
                break;
            case 3:
                Paint paint = (Paint) obj2;
                paint.setColor(((hs2) obj).getThemedColor(fqd.xi));
                canvas.drawRoundRect(0.0f, (getHeight() / 2.0f) - an.M(14.0f), getWidth(), an.M(14.0f) + (getHeight() / 2.0f), an.M(14.0f), an.M(14.0f), paint);
                super.onDraw(canvas);
                break;
            case 4:
                Paint paint2 = (Paint) obj2;
                paint2.setColor(fqd.u0(fqd.xi, ((g33) obj).K0));
                canvas.drawRoundRect(0.0f, (getHeight() / 2.0f) - an.M(14.0f), getWidth(), (getHeight() / 2.0f) + an.M(14.0f), an.M(14.0f), an.M(14.0f), paint2);
                super.onDraw(canvas);
                break;
            case 5:
                RectF rectF2 = (RectF) obj2;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                foe foeVar = (foe) obj;
                foeVar.d(((View) getParent()).getX() + getX(), ((View) getParent()).getY() + getY());
                canvas.drawRoundRect(rectF2, an.M(16.0f), an.M(16.0f), foeVar.b());
                super.onDraw(canvas);
                break;
            case 6:
                super.onDraw(canvas);
                RectF rectF3 = an.P;
                rectF3.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                ((ch1) obj2).a(getMeasuredHeight() / 2.0f, canvas, rectF3, null);
                invalidate();
                break;
            case 8:
                RectF rectF4 = an.P;
                rectF4.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                Paint[] paintArr = (Paint[]) obj2;
                z39 z39Var = (z39) obj;
                paintArr[z39Var.y].setAlpha(q28.d4);
                canvas.drawRoundRect(rectF4, an.M(6.0f), an.M(6.0f), paintArr[z39Var.y]);
                float f = z39Var.x;
                if (f > 0.0f && (i = z39Var.y + 1) < paintArr.length) {
                    paintArr[i].setAlpha((int) (f * 255.0f));
                    canvas.drawRoundRect(rectF4, an.M(6.0f), an.M(6.0f), paintArr[z39Var.y + 1]);
                }
                super.onDraw(canvas);
                break;
            case 9:
                Paint paint3 = (Paint) obj2;
                jn0 jn0Var = ((q2a) obj).y;
                if (jn0Var != null && jn0Var.c > 0 && jn0Var.d == 0 && !jn0Var.e) {
                    paint3.setColor(getCurrentTextColor());
                    canvas.drawCircle(getWidth() / 2.0f, getBaseline() - (getTextSize() * 0.35f), an.O(4.3f) / 2.0f, paint3);
                    break;
                } else {
                    super.onDraw(canvas);
                    break;
                }
                break;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 6:
                if (View.MeasureSpec.getSize(i) <= an.M(260.0f)) {
                    super.onMeasure(i, i2);
                    break;
                } else {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(an.M(320.0f), TLObject.FLAG_30), i2);
                    break;
                }
            case 10:
                super.onMeasure(i, i2);
                a();
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005b  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                super.onSizeChanged(i, i2, i3, i4);
                x8 x8Var = (x8) obj2;
                x8Var.b.setBounds(0, 0, i, i2);
                x8Var.b.setCornerRadius(Math.min(i, i2) / 2.0f);
                ((ch1) obj).f = i;
                break;
            case 6:
                super.onSizeChanged(i, i2, i3, i4);
                m46 m46Var = (m46) obj2;
                m46Var.h.setBounds(0, 0, i, i2);
                m46Var.h.setCornerRadius(Math.min(i, i2) / 2.0f);
                ((ch1) obj).f = i;
                break;
            case 8:
                boolean z = ((z39) obj2).H;
                Paint[] paintArr = (Paint[]) obj;
                super.onSizeChanged(i, i2, i3, i4);
                for (int i7 = 0; i7 < paintArr.length; i7++) {
                    int i8 = -9015575;
                    if (i7 == 0) {
                        if (z) {
                            i8 = -8919716;
                            i5 = -11089922;
                            i6 = 0;
                            paintArr[i7].setShader(i6 != 0 ? new LinearGradient(0.0f, 0.0f, getMeasuredWidth(), 0.0f, new int[]{i8, i5, i6}, (float[]) null, Shader.TileMode.CLAMP) : new LinearGradient(0.0f, 0.0f, getMeasuredWidth(), 0.0f, new int[]{i8, i5}, (float[]) null, Shader.TileMode.CLAMP));
                        }
                    } else if (i7 != 1 || !z) {
                        i5 = -1026983;
                        i6 = -1792170;
                        paintArr[i7].setShader(i6 != 0 ? new LinearGradient(0.0f, 0.0f, getMeasuredWidth(), 0.0f, new int[]{i8, i5, i6}, (float[]) null, Shader.TileMode.CLAMP) : new LinearGradient(0.0f, 0.0f, getMeasuredWidth(), 0.0f, new int[]{i8, i5}, (float[]) null, Shader.TileMode.CLAMP));
                    }
                    i5 = -9015575;
                    i8 = -11033346;
                    i6 = 0;
                    paintArr[i7].setShader(i6 != 0 ? new LinearGradient(0.0f, 0.0f, getMeasuredWidth(), 0.0f, new int[]{i8, i5, i6}, (float[]) null, Shader.TileMode.CLAMP) : new LinearGradient(0.0f, 0.0f, getMeasuredWidth(), 0.0f, new int[]{i8, i5}, (float[]) null, Shader.TileMode.CLAMP));
                }
                break;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                break;
        }
    }

    @Override // android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        switch (this.a) {
            case 10:
                super.setText(charSequence, bufferType);
                a();
                break;
            default:
                super.setText(charSequence, bufferType);
                break;
        }
    }

    @Override // android.widget.TextView
    public final void setTextColor(int i) {
        switch (this.a) {
            case 10:
                super.setTextColor(fqd.q1(0.2f, i));
                ((un6) this.c).h(fqd.q1(0.03f, i), fqd.q1(0.175f, i), fqd.q1(0.2f, i), fqd.q1(0.45f, i));
                break;
            default:
                super.setTextColor(i);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w8(z39 z39Var, Context context) {
        super(context);
        this.c = z39Var;
        this.b = new Paint[z39Var.f.length];
        int i = 0;
        while (true) {
            Paint[] paintArr = (Paint[]) this.b;
            if (i >= paintArr.length) {
                return;
            }
            paintArr[i] = new Paint(1);
            i++;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w8(q2a q2aVar, Context context) {
        super(context);
        this.c = q2aVar;
        this.b = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w8(g33 g33Var, Context context) {
        super(context);
        this.c = g33Var;
        this.b = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w8(hs2 hs2Var, Context context) {
        super(context);
        this.c = hs2Var;
        this.b = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w8(m46 m46Var, Context context) {
        super(context);
        this.c = m46Var;
        ch1 ch1Var = new ch1();
        this.b = ch1Var;
        ch1Var.k = false;
        ch1Var.m = 2.0f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w8(x8 x8Var, Context context) {
        super(context);
        this.c = x8Var;
        ch1 ch1Var = new ch1();
        this.b = ch1Var;
        ch1Var.k = false;
        ch1Var.m = 2.0f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w8(yt0 yt0Var, Context context) {
        super(context);
        this.c = yt0Var;
        this.b = new Paint(1);
    }

    public w8(Context context) {
        super(context);
        dj6 dj6Var = new dj6(true);
        this.b = dj6Var;
        un6 un6Var = new un6();
        this.c = un6Var;
        un6Var.m(dj6Var);
        un6Var.u = 0.65f;
        un6Var.k(4.0f);
        setBackground(un6Var);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w8(Context context, bqd bqdVar) {
        super(context);
        this.c = bqdVar;
        this.b = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w8(gh6 gh6Var, Context context) {
        super(context);
        this.c = gh6Var;
        this.b = new Paint(1);
    }
}
