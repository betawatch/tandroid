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
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class w8 extends TextView {
    public final /* synthetic */ byte a = 7;
    public final Object b;
    public final Object c;

    public w8(Activity activity, ksf ksfVar) {
        super(activity);
        this.b = new RectF();
        this.c = ksfVar;
        ksfVar.a(this);
        setText(rf6.M0(2131742711, null));
        setContentDescription(rf6.M0(2131742711, null));
        setTextColor(-1);
        setTypeface(pm.o());
        setPadding(pm.M(14.0f), pm.M(4.0f), pm.M(14.0f), pm.M(4.0f));
    }

    public final void a() {
        ge6 ge6Var = (ge6) this.c;
        q96 q96Var = (q96) this.b;
        if (q96Var == null || ge6Var == null) {
            return;
        }
        q96Var.rewind();
        if (getLayout() != null && getLayout().getText() != null) {
            q96Var.e(getLayout(), 0, getPaddingLeft(), getPaddingTop());
            getLayout().getSelectionPath(0, getLayout().getText().length(), q96Var);
            q96Var.a();
        }
        ge6Var.k();
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 1:
                Paint paint = (Paint) obj2;
                int M = pm.M(1.0f) + (getHeight() / 2);
                int max = Math.max(1, pm.M(0.66f));
                Layout layout = getLayout();
                if (layout != null) {
                    paint.setColor(ave.q1(0.45f, ave.u0(ave.s6, ((qs0) obj).J.c)));
                    float f = M;
                    float f2 = max / 2.0f;
                    float f3 = f - f2;
                    float f4 = f + f2;
                    canvas.drawRect(0.0f, f3, (getWidth() - (layout.getLineWidth(0) + pm.M(16.0f))) / 2.0f, f4, paint);
                    canvas.drawRect(((layout.getLineWidth(0) + getWidth()) + pm.M(16.0f)) / 2.0f, f3, getWidth(), f4, paint);
                }
                super.dispatchDraw(canvas);
                break;
            case 5:
                RectF rectF = (RectF) obj2;
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                canvas.drawRoundRect(rectF, pm.M(8.0f), pm.M(8.0f), (Paint) obj);
                super.dispatchDraw(canvas);
                break;
            case 9:
                Paint paint2 = (Paint) obj2;
                int i = ave.t6;
                z76 z76Var = ((x76) obj).e;
                int i2 = z76.Q2;
                paint2.setColor(ave.q1(0.8f, ave.u0(i, z76Var.K0)));
                paint2.setStyle(Paint.Style.STROKE);
                paint2.setStrokeWidth(1.0f);
                float height = getHeight() / 2.0f;
                Layout layout2 = getLayout();
                int i3 = 0;
                for (int i4 = 0; i4 < layout2.getLineCount(); i4++) {
                    i3 = Math.max(i3, (int) layout2.getLineWidth(i4));
                }
                float f5 = i3 / 2.0f;
                canvas.drawLine(0.0f, height, ((getWidth() / 2.0f) - f5) - pm.M(8.0f), height, paint2);
                canvas.drawLine((getWidth() / 2.0f) + f5 + pm.M(8.0f), height, getWidth(), height, paint2);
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
            case 8:
                ((pv5) obj).h.draw(canvas);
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
            case 12:
                super.onDetachedFromWindow();
                ((ge6) this.c).b = -1L;
                break;
            default:
                super.onDetachedFromWindow();
                break;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        int i2;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                super.onDraw(canvas);
                if (((x8) obj).x) {
                    RectF rectF = pm.P;
                    rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    ((gf1) obj2).a(getMeasuredHeight() / 2.0f, canvas, rectF, null);
                    invalidate();
                    break;
                }
                break;
            case 1:
            case 9:
            default:
                super.onDraw(canvas);
                break;
            case 2:
                Paint paint = (Paint) obj2;
                paint.setColor(((go2) obj).getThemedColor(ave.xi));
                canvas.drawRoundRect(0.0f, (getHeight() / 2.0f) - pm.M(14.0f), getWidth(), pm.M(14.0f) + (getHeight() / 2.0f), pm.M(14.0f), pm.M(14.0f), paint);
                super.onDraw(canvas);
                break;
            case 3:
                Paint paint2 = (Paint) obj2;
                paint2.setColor(ave.u0(ave.xi, ((zy2) obj).K0));
                canvas.drawRoundRect(0.0f, (getHeight() / 2.0f) - pm.M(14.0f), getWidth(), (getHeight() / 2.0f) + pm.M(14.0f), pm.M(14.0f), pm.M(14.0f), paint2);
                super.onDraw(canvas);
                break;
            case 4:
                RectF rectF2 = (RectF) obj2;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                canvas.drawRoundRect(rectF2, pm.M(12.0f), pm.M(12.0f), ((rd5) obj).Y2);
                super.onDraw(canvas);
                break;
            case 5:
                Paint paint3 = (Paint) obj;
                paint3.setColor(-16711936);
                RectF rectF3 = (RectF) obj2;
                rectF3.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                canvas.drawRoundRect(rectF3, pm.M(8.0f), pm.M(8.0f), paint3);
                super.onDraw(canvas);
                break;
            case 6:
                RectF rectF4 = pm.P;
                rectF4.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                Paint[] paintArr = (Paint[]) obj2;
                uc5 uc5Var = (uc5) obj;
                paintArr[uc5Var.p1].setAlpha(ws7.d4);
                canvas.drawRoundRect(rectF4, pm.M(6.0f), pm.M(6.0f), paintArr[uc5Var.p1]);
                float f = uc5Var.o1;
                if (f > 0.0f && (i = uc5Var.p1 + 1) < paintArr.length) {
                    paintArr[i].setAlpha((int) (f * 255.0f));
                    canvas.drawRoundRect(rectF4, pm.M(6.0f), pm.M(6.0f), paintArr[uc5Var.p1 + 1]);
                }
                super.onDraw(canvas);
                break;
            case 7:
                RectF rectF5 = (RectF) obj2;
                rectF5.set(0.0f, 0.0f, getWidth(), getHeight());
                ksf ksfVar = (ksf) obj;
                ksfVar.d(((View) getParent()).getX() + getX(), ((View) getParent()).getY() + getY());
                canvas.drawRoundRect(rectF5, pm.M(16.0f), pm.M(16.0f), ksfVar.b());
                super.onDraw(canvas);
                break;
            case 8:
                super.onDraw(canvas);
                RectF rectF6 = pm.P;
                rectF6.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                ((gf1) obj2).a(getMeasuredHeight() / 2.0f, canvas, rectF6, null);
                invalidate();
                break;
            case 10:
                RectF rectF7 = pm.P;
                rectF7.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                Paint[] paintArr2 = (Paint[]) obj2;
                ct8 ct8Var = (ct8) obj;
                paintArr2[ct8Var.y].setAlpha(ws7.d4);
                canvas.drawRoundRect(rectF7, pm.M(6.0f), pm.M(6.0f), paintArr2[ct8Var.y]);
                float f2 = ct8Var.x;
                if (f2 > 0.0f && (i2 = ct8Var.y + 1) < paintArr2.length) {
                    paintArr2[i2].setAlpha((int) (f2 * 255.0f));
                    canvas.drawRoundRect(rectF7, pm.M(6.0f), pm.M(6.0f), paintArr2[ct8Var.y + 1]);
                }
                super.onDraw(canvas);
                break;
            case 11:
                Paint paint4 = (Paint) obj2;
                hm0 hm0Var = ((cq9) obj).y;
                if (hm0Var != null && hm0Var.c > 0 && hm0Var.d == 0 && !hm0Var.e) {
                    paint4.setColor(getCurrentTextColor());
                    canvas.drawCircle(getWidth() / 2.0f, getBaseline() - (getTextSize() * 0.35f), pm.O(4.3f) / 2.0f, paint4);
                    break;
                } else {
                    super.onDraw(canvas);
                    break;
                }
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 5:
                super.onMeasure(i, i2);
                break;
            case 8:
                if (View.MeasureSpec.getSize(i) <= pm.M(260.0f)) {
                    super.onMeasure(i, i2);
                    break;
                } else {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(pm.M(320.0f), TLObject.FLAG_30), i2);
                    break;
                }
            case 12:
                super.onMeasure(i, i2);
                a();
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00d9  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                super.onSizeChanged(i, i2, i3, i4);
                x8 x8Var = (x8) obj;
                x8Var.b.setBounds(0, 0, i, i2);
                x8Var.b.setCornerRadius(Math.min(i, i2) / 2.0f);
                ((gf1) obj2).f = i;
                break;
            case 6:
                Paint[] paintArr = (Paint[]) obj2;
                super.onSizeChanged(i, i2, i3, i4);
                for (int i11 = 0; i11 < paintArr.length; i11++) {
                    if (i11 == 0) {
                        i6 = -11033346;
                        i5 = -9015575;
                    } else if (i11 == 1) {
                        i5 = -11089922;
                        i6 = -8919716;
                    } else {
                        i5 = -1026983;
                        i6 = -9015575;
                        i7 = -1792170;
                        paintArr[i11].setShader(i7 == 0 ? new LinearGradient(0.0f, 0.0f, getMeasuredWidth(), 0.0f, new int[]{i6, i5, i7}, (float[]) null, Shader.TileMode.CLAMP) : new LinearGradient(0.0f, 0.0f, getMeasuredWidth(), 0.0f, new int[]{i6, i5}, (float[]) null, Shader.TileMode.CLAMP));
                    }
                    i7 = 0;
                    paintArr[i11].setShader(i7 == 0 ? new LinearGradient(0.0f, 0.0f, getMeasuredWidth(), 0.0f, new int[]{i6, i5, i7}, (float[]) null, Shader.TileMode.CLAMP) : new LinearGradient(0.0f, 0.0f, getMeasuredWidth(), 0.0f, new int[]{i6, i5}, (float[]) null, Shader.TileMode.CLAMP));
                }
                break;
            case 8:
                super.onSizeChanged(i, i2, i3, i4);
                pv5 pv5Var = (pv5) obj;
                pv5Var.h.setBounds(0, 0, i, i2);
                pv5Var.h.setCornerRadius(Math.min(i, i2) / 2.0f);
                ((gf1) obj2).f = i;
                break;
            case 10:
                boolean z = ((ct8) obj).H;
                Paint[] paintArr2 = (Paint[]) obj2;
                super.onSizeChanged(i, i2, i3, i4);
                for (int i12 = 0; i12 < paintArr2.length; i12++) {
                    if (i12 == 0) {
                        if (z) {
                            i8 = -11089922;
                            i9 = -8919716;
                            i10 = 0;
                            paintArr2[i12].setShader(i10 != 0 ? new LinearGradient(0.0f, 0.0f, getMeasuredWidth(), 0.0f, new int[]{i9, i8, i10}, (float[]) null, Shader.TileMode.CLAMP) : new LinearGradient(0.0f, 0.0f, getMeasuredWidth(), 0.0f, new int[]{i9, i8}, (float[]) null, Shader.TileMode.CLAMP));
                        }
                    } else if (i12 != 1 || !z) {
                        i8 = -1026983;
                        i9 = -9015575;
                        i10 = -1792170;
                        paintArr2[i12].setShader(i10 != 0 ? new LinearGradient(0.0f, 0.0f, getMeasuredWidth(), 0.0f, new int[]{i9, i8, i10}, (float[]) null, Shader.TileMode.CLAMP) : new LinearGradient(0.0f, 0.0f, getMeasuredWidth(), 0.0f, new int[]{i9, i8}, (float[]) null, Shader.TileMode.CLAMP));
                    }
                    i9 = -11033346;
                    i8 = -9015575;
                    i10 = 0;
                    paintArr2[i12].setShader(i10 != 0 ? new LinearGradient(0.0f, 0.0f, getMeasuredWidth(), 0.0f, new int[]{i9, i8, i10}, (float[]) null, Shader.TileMode.CLAMP) : new LinearGradient(0.0f, 0.0f, getMeasuredWidth(), 0.0f, new int[]{i9, i8}, (float[]) null, Shader.TileMode.CLAMP));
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
            case 12:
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
            case 12:
                super.setTextColor(ave.q1(0.2f, i));
                ((ge6) this.c).g(ave.q1(0.03f, i), ave.q1(0.175f, i), ave.q1(0.2f, i), ave.q1(0.45f, i));
                break;
            default:
                super.setTextColor(i);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w8(uc5 uc5Var, Context context) {
        super(context);
        this.c = uc5Var;
        this.b = new Paint[uc5Var.n1.length];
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
    public w8(ct8 ct8Var, Context context) {
        super(context);
        this.c = ct8Var;
        this.b = new Paint[ct8Var.f.length];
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
    public w8(cq9 cq9Var, Context context) {
        super(context);
        this.c = cq9Var;
        this.b = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w8(zy2 zy2Var, Context context) {
        super(context);
        this.c = zy2Var;
        this.b = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w8(go2 go2Var, Context context) {
        super(context);
        this.c = go2Var;
        this.b = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w8(pv5 pv5Var, Context context) {
        super(context);
        this.c = pv5Var;
        gf1 gf1Var = new gf1();
        this.b = gf1Var;
        gf1Var.k = false;
        gf1Var.m = 2.0f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w8(x8 x8Var, Context context) {
        super(context);
        this.c = x8Var;
        gf1 gf1Var = new gf1();
        this.b = gf1Var;
        gf1Var.k = false;
        gf1Var.m = 2.0f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w8(qs0 qs0Var, Context context) {
        super(context);
        this.c = qs0Var;
        this.b = new Paint(1);
    }

    public w8(Context context) {
        super(context);
        q96 q96Var = new q96(true);
        this.b = q96Var;
        ge6 ge6Var = new ge6();
        this.c = ge6Var;
        q96Var.c = true;
        ge6Var.l(q96Var);
        ge6Var.u = 0.65f;
        ge6Var.j(4.0f);
        setBackground(ge6Var);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w8(x76 x76Var, Context context) {
        super(context);
        this.c = x76Var;
        this.b = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w8(rd5 rd5Var, Context context) {
        super(context);
        this.c = rd5Var;
        this.b = new RectF();
    }

    public w8(LaunchActivity launchActivity) {
        super(launchActivity);
        this.b = new RectF();
        Paint paint = new Paint(1);
        this.c = paint;
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(-16711936);
    }
}
