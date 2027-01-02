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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class w8 extends TextView {
    public final /* synthetic */ byte a = 7;
    public final Object b;
    public final Object c;

    public w8(Activity activity, isf isfVar) {
        super(activity);
        this.b = new RectF();
        this.c = isfVar;
        isfVar.a(this);
        setText(md6.M0(2131742649, null));
        setContentDescription(md6.M0(2131742649, null));
        setTextColor(-1);
        setTypeface(pm.o());
        setPadding(pm.M(14.0f), pm.M(4.0f), pm.M(14.0f), pm.M(4.0f));
    }

    public final void a() {
        ec6 ec6Var = (ec6) this.c;
        n76 n76Var = (n76) this.b;
        if (n76Var == null || ec6Var == null) {
            return;
        }
        n76Var.rewind();
        if (getLayout() != null && getLayout().getText() != null) {
            n76Var.e(getLayout(), 0, getPaddingLeft(), getPaddingTop());
            getLayout().getSelectionPath(0, getLayout().getText().length(), n76Var);
            n76Var.a();
        }
        ec6Var.k();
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
                    paint.setColor(eve.q1(0.45f, eve.u0(eve.s6, ((ns0) obj).J.c)));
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
                int i = eve.t6;
                u56 u56Var = ((s56) obj).e;
                int i2 = u56.Q2;
                paint2.setColor(eve.q1(0.8f, eve.u0(i, u56Var.K0)));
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
                ((qt5) obj).h.draw(canvas);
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
                ((ec6) this.c).b = -1L;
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
                    ((af1) obj2).a(getMeasuredHeight() / 2.0f, canvas, rectF, null);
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
                paint.setColor(((kn2) obj).getThemedColor(eve.xi));
                canvas.drawRoundRect(0.0f, (getHeight() / 2.0f) - pm.M(14.0f), getWidth(), pm.M(14.0f) + (getHeight() / 2.0f), pm.M(14.0f), pm.M(14.0f), paint);
                super.onDraw(canvas);
                break;
            case 3:
                Paint paint2 = (Paint) obj2;
                paint2.setColor(eve.u0(eve.xi, ((zx2) obj).K0));
                canvas.drawRoundRect(0.0f, (getHeight() / 2.0f) - pm.M(14.0f), getWidth(), (getHeight() / 2.0f) + pm.M(14.0f), pm.M(14.0f), pm.M(14.0f), paint2);
                super.onDraw(canvas);
                break;
            case 4:
                RectF rectF2 = (RectF) obj2;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                canvas.drawRoundRect(rectF2, pm.M(12.0f), pm.M(12.0f), ((vb5) obj).Y2);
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
                ya5 ya5Var = (ya5) obj;
                paintArr[ya5Var.p1].setAlpha(jq7.d4);
                canvas.drawRoundRect(rectF4, pm.M(6.0f), pm.M(6.0f), paintArr[ya5Var.p1]);
                float f = ya5Var.o1;
                if (f > 0.0f && (i = ya5Var.p1 + 1) < paintArr.length) {
                    paintArr[i].setAlpha((int) (f * 255.0f));
                    canvas.drawRoundRect(rectF4, pm.M(6.0f), pm.M(6.0f), paintArr[ya5Var.p1 + 1]);
                }
                super.onDraw(canvas);
                break;
            case 7:
                RectF rectF5 = (RectF) obj2;
                rectF5.set(0.0f, 0.0f, getWidth(), getHeight());
                isf isfVar = (isf) obj;
                isfVar.d(((View) getParent()).getX() + getX(), ((View) getParent()).getY() + getY());
                canvas.drawRoundRect(rectF5, pm.M(16.0f), pm.M(16.0f), isfVar.b());
                super.onDraw(canvas);
                break;
            case 8:
                super.onDraw(canvas);
                RectF rectF6 = pm.P;
                rectF6.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                ((af1) obj2).a(getMeasuredHeight() / 2.0f, canvas, rectF6, null);
                invalidate();
                break;
            case 10:
                RectF rectF7 = pm.P;
                rectF7.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                Paint[] paintArr2 = (Paint[]) obj2;
                zp8 zp8Var = (zp8) obj;
                paintArr2[zp8Var.y].setAlpha(jq7.d4);
                canvas.drawRoundRect(rectF7, pm.M(6.0f), pm.M(6.0f), paintArr2[zp8Var.y]);
                float f2 = zp8Var.x;
                if (f2 > 0.0f && (i2 = zp8Var.y + 1) < paintArr2.length) {
                    paintArr2[i2].setAlpha((int) (f2 * 255.0f));
                    canvas.drawRoundRect(rectF7, pm.M(6.0f), pm.M(6.0f), paintArr2[zp8Var.y + 1]);
                }
                super.onDraw(canvas);
                break;
            case 11:
                Paint paint4 = (Paint) obj2;
                em0 em0Var = ((wl9) obj).y;
                if (em0Var != null && em0Var.c > 0 && em0Var.d == 0 && !em0Var.e) {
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
                ((af1) obj2).f = i;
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
                qt5 qt5Var = (qt5) obj;
                qt5Var.h.setBounds(0, 0, i, i2);
                qt5Var.h.setCornerRadius(Math.min(i, i2) / 2.0f);
                ((af1) obj2).f = i;
                break;
            case 10:
                boolean z = ((zp8) obj).H;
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
                super.setTextColor(eve.q1(0.2f, i));
                ((ec6) this.c).g(eve.q1(0.03f, i), eve.q1(0.175f, i), eve.q1(0.2f, i), eve.q1(0.45f, i));
                break;
            default:
                super.setTextColor(i);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w8(ya5 ya5Var, Context context) {
        super(context);
        this.c = ya5Var;
        this.b = new Paint[ya5Var.n1.length];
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
    public w8(zp8 zp8Var, Context context) {
        super(context);
        this.c = zp8Var;
        this.b = new Paint[zp8Var.f.length];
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
    public w8(wl9 wl9Var, Context context) {
        super(context);
        this.c = wl9Var;
        this.b = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w8(zx2 zx2Var, Context context) {
        super(context);
        this.c = zx2Var;
        this.b = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w8(kn2 kn2Var, Context context) {
        super(context);
        this.c = kn2Var;
        this.b = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w8(qt5 qt5Var, Context context) {
        super(context);
        this.c = qt5Var;
        af1 af1Var = new af1();
        this.b = af1Var;
        af1Var.k = false;
        af1Var.m = 2.0f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w8(x8 x8Var, Context context) {
        super(context);
        this.c = x8Var;
        af1 af1Var = new af1();
        this.b = af1Var;
        af1Var.k = false;
        af1Var.m = 2.0f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w8(ns0 ns0Var, Context context) {
        super(context);
        this.c = ns0Var;
        this.b = new Paint(1);
    }

    public w8(Context context) {
        super(context);
        n76 n76Var = new n76(true);
        this.b = n76Var;
        ec6 ec6Var = new ec6();
        this.c = ec6Var;
        n76Var.c = true;
        ec6Var.l(n76Var);
        ec6Var.u = 0.65f;
        ec6Var.j(4.0f);
        setBackground(ec6Var);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w8(s56 s56Var, Context context) {
        super(context);
        this.c = s56Var;
        this.b = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w8(vb5 vb5Var, Context context) {
        super(context);
        this.c = vb5Var;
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
