// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ya1 extends FrameLayout implements zf4 {
    public final /* synthetic */ byte a = 6;
    public Object b;
    public Object c;
    public Object d;

    public ya1(bqd bqdVar, Context context, boolean z) {
        super(context);
        vg0 vg0Var = new vg0(context);
        this.b = vg0Var;
        vg0Var.setRoundRadius(an.M(23.0f));
        addView(vg0Var, hyg.d(46, 46.0f, 19, 21.0f, 6.0f, 0.0f, 6.0f));
        if (z) {
            addView(new ur2(context, bqdVar), hyg.b(22.66f, 22.66f, 83, 48.66f, 0.0f, 0.0f, 3.6599998f));
        }
        TextView textView = new TextView(context);
        this.c = textView;
        g09.w(textView, 1, 16.0f);
        hrd.X(textView, fqd.d5, bqdVar);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        addView(textView, hyg.d(-1, -2.0f, 51, 80.0f, 7.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 14.0f);
        hrd.X(textView2, fqd.t6, bqdVar);
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        addView(textView2, hyg.d(-1, -2.0f, 51, 80.0f, 30.33f, 0.0f, 0.0f));
    }

    @Override // zf4
    public final void P(int i, float f, float f2, ag4 ag4Var) {
        invalidate();
    }

    public final void a(TextView textView, boolean z) {
        ag4 ag4Var = (ag4) this.c;
        CharSequence text = textView.getText();
        float measureText = (text != null ? textView.getPaint().measureText(text, 0, text.length()) : 0.0f) + an.M(32.0f);
        if (z && ag4Var.f > 0.0f) {
            ag4Var.a(measureText);
        } else {
            ag4Var.c(measureText);
            invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        int i;
        Canvas canvas2;
        float f4;
        float f5;
        switch (this.a) {
            case 3:
                Paint paint = (Paint) this.b;
                to5 to5Var = (to5) this.c;
                paint.setColor(to5Var.getThemedColor(fqd.X5));
                canvas.save();
                canvas.translate(0.0f, -getTop());
                RectF rectF = (RectF) this.d;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                rectF.offset(0.0f, getTop());
                to5Var.v0(canvas, rectF, paint);
                canvas.restore();
                super.dispatchDraw(canvas);
                break;
            case 5:
                RectF rectF2 = (RectF) this.d;
                super.dispatchDraw(canvas);
                Paint paint2 = (Paint) this.b;
                paint2.setColor(-1);
                float width = getWidth() - (an.O(5.0f) * 2.0f);
                k29 k29Var = (k29) this.c;
                float O = (width - an.O((k29Var.b - 1) << 1)) / k29Var.b;
                int i2 = 0;
                float O2 = an.O(5.0f);
                while (i2 < k29Var.b) {
                    rectF2.set(O2, an.O(8.0f), O2 + O, an.O(10.0f));
                    paint2.setAlpha(i2 < k29Var.b - 1 ? q28.d4 : q28.Q1);
                    canvas.drawRoundRect(rectF2, an.O(1.0f), an.O(1.0f), paint2);
                    O2 += an.O(2.0f) + O;
                    i2++;
                }
                break;
            case 11:
                y3e y3eVar = (y3e) this.d;
                hp hpVar = y3eVar.f;
                float i3 = hpVar.i();
                int i4 = (i3 > 0.0f ? 1 : (i3 == 0.0f ? 0 : -1));
                boolean z = i4 > 0;
                float V1 = an.V1(0.5f, 1.0f, i3) * y3eVar.P;
                float M = an.M(10.0f);
                float M2 = an.M(8.33f);
                float width2 = (getWidth() / 2.0f) + an.M(12.0f);
                float M3 = an.M(12.0f);
                float max = Math.max(M2 + M2, hpVar.c() + an.M(10.0f));
                if (z) {
                    f3 = 2.0f;
                    f4 = M2;
                    i = i4;
                    f5 = M3;
                    f2 = width2;
                    f = M;
                    canvas2 = canvas;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), q28.d4, 31);
                } else {
                    f = M;
                    f2 = width2;
                    f3 = 2.0f;
                    i = i4;
                    canvas2 = canvas;
                    f4 = M2;
                    f5 = M3;
                }
                super.dispatchDraw(canvas);
                if (z) {
                    RectF rectF3 = an.P;
                    float f6 = max / f3;
                    rectF3.set((f2 - f6) - an.M(1.33f), f5 - f, f6 + f2 + an.M(1.33f), f5 + f);
                    an.j3(rectF3, i3, rectF3.centerX(), rectF3.centerY());
                    float f7 = f * i3;
                    canvas2.drawRoundRect(rectF3, f7, f7, (Paint) this.b);
                    canvas2.restore();
                }
                if (i > 0) {
                    canvas2.save();
                    canvas2.scale(V1, V1, f2, f5);
                    RectF rectF4 = an.P;
                    float f8 = max / f3;
                    rectF4.set(f2 - f8, f5 - f4, f2 + f8, f5 + f4);
                    ro roVar = (ro) this.c;
                    roVar.setColor(fqd.q1(i3, roVar.b.a(fqd.u0(y3eVar.J, roVar.a), false)));
                    canvas2.drawRoundRect(rectF4, f4, f4, roVar);
                    hpVar.p(rectF4);
                    hpVar.C = (int) (i3 * 255.0f);
                    hpVar.draw(canvas2);
                    canvas2.restore();
                    break;
                }
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                if (motionEvent.getAction() != 0 || ((RectF) this.d).contains(motionEvent.getX(), motionEvent.getY())) {
                    return super.dispatchTouchEvent(motionEvent);
                }
                return false;
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.a) {
            case 2:
                bd5 bd5Var = (bd5) this.b;
                bd5 bd5Var2 = (bd5) this.c;
                boolean drawChild = super.drawChild(canvas, view, j);
                hs2 hs2Var = (hs2) this.d;
                if (view == hs2Var.e) {
                    int i = fqd.U6;
                    bd5Var.b(hs2Var.getThemedColor(i));
                    bd5Var.setBounds(0, 0, getWidth(), an.m);
                    bd5Var.draw(canvas);
                    float T0 = an.T0(an.n);
                    if (T0 > 0.0f) {
                        bd5Var2.setAlpha((int) (T0 * 255.0f));
                        bd5Var2.b(hs2Var.getThemedColor(i));
                        bd5Var2.setBounds(0, getHeight() - an.n, getWidth(), getHeight());
                        bd5Var2.draw(canvas);
                    }
                }
                return drawChild;
            case 7:
                Paint paint = (Paint) this.b;
                if (((rhb) this.d).e > 1) {
                    paint.setColor(fqd.u0(fqd.X5, (bqd) this.c));
                    RectF rectF = an.P;
                    rectF.set(view.getX(), view.getY(), view.getX() + view.getWidth(), view.getY() + view.getHeight());
                    rectF.inset(-an.M(1.66f), -an.M(1.66f));
                    canvas.drawRoundRect(rectF, an.M(13.0f), an.M(13.0f), paint);
                }
                return super.drawChild(canvas, view, j);
            case 9:
                drb drbVar = ((frb) this.d).f;
                if (view != drbVar) {
                    return super.drawChild(canvas, view, j);
                }
                canvas.save();
                canvas.translate(((go) this.b).f(false, view.getX()), ((go) this.c).f(false, view.getY()));
                drbVar.a(canvas);
                canvas.restore();
                return true;
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                float min = Math.min(((ag4) this.c).f, getWidth() - an.M(24.0f));
                float width = getWidth() / 2.0f;
                float height = getHeight() / 2.0f;
                RectF rectF = (RectF) this.d;
                float f = min / 2.0f;
                rectF.set(width - f, height - (an.M(38.0f) / 2.0f), width + f, (an.M(38.0f) / 2.0f) + height);
                int M = an.M(6.0f);
                eo0 eo0Var = (eo0) this.b;
                eo0Var.setBounds(((int) rectF.left) - M, ((int) rectF.top) - M, ((int) rectF.right) + M, ((int) rectF.bottom) + M);
                eo0Var.draw(canvas);
                break;
            case 10:
                super.onDraw(canvas);
                Paint paint = (Paint) this.b;
                paint.setColor(fqd.v0(null, fqd.j7, false));
                canvas.save();
                float measuredWidth = getMeasuredWidth();
                TextPaint textPaint = (TextPaint) this.c;
                canvas.translate((measuredWidth - textPaint.measureText("500")) - an.M(8.0f), an.O(7.0f));
                RectF rectF2 = (RectF) this.d;
                rectF2.set(0.0f, 0.0f, textPaint.measureText("500"), textPaint.getTextSize());
                rectF2.inset(-an.M(6.0f), -an.M(3.0f));
                float textSize = (textPaint.getTextSize() / 2.0f) + an.M(3.0f);
                canvas.drawRoundRect(rectF2, textSize, textSize, paint);
                canvas.drawText("500", 0.0f, textPaint.getTextSize() - an.O(2.0f), textPaint);
                canvas.restore();
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        switch (this.a) {
            case 11:
                return ((y3e) this.d).f == drawable || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }

    @Override // zf4
    public final void e0(float f, int i) {
    }

    public /* synthetic */ ya1(Context context) {
        super(context);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ya1(k29 k29Var, Context context) {
        super(context);
        this.c = k29Var;
        this.d = new RectF();
        this.b = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ya1(Context context, Paint paint, TextPaint textPaint) {
        super(context);
        this.b = paint;
        this.c = textPaint;
        this.d = new RectF();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ya1(frb frbVar, Context context) {
        super(context);
        this.d = frbVar;
        c93 c93Var = c93.h;
        this.b = new go(this, 0L, 350L, c93Var);
        this.c = new go(this, 0L, 350L, c93Var);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ya1(hs2 hs2Var, Context context) {
        super(context);
        this.d = hs2Var;
        this.b = new bd5(2);
        this.c = new bd5(8);
    }

    public ya1(pkb pkbVar, Context context) {
        super(context);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        hrd.s(imageView, fqd.xi, null, PorterDuff.Mode.MULTIPLY);
        addView(imageView, hyg.d(28, 28.0f, 0, 25.0f, 12.0f, 16.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTypeface(an.o());
        hrd.X(textView, fqd.A6, pkbVar.K0);
        textView.setTextSize(1, 14.0f);
        addView(textView, hyg.d(-1, -2.0f, 0, 68.0f, 8.0f, 16.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        hrd.X(textView2, fqd.s6, pkbVar.K0);
        textView2.setTextSize(1, 14.0f);
        addView(textView2, hyg.d(-1, -2.0f, 0, 68.0f, 28.0f, 16.0f, 8.0f));
    }

    public ya1(hb1 hb1Var, Context context) {
        super(context);
        bqd bqdVar;
        this.c = new ag4(0, this, c93.h, 350L, 0.0f);
        this.d = new RectF();
        setWillNotDraw(false);
        eo0 c = hb1Var.getBaseSimpleGlass().c.c(this, null, false);
        bqdVar = ((e) hb1Var).resourceProvider;
        c.q(d0g.m(bqdVar));
        c.r(an.M(6.0f));
        c.s(an.M(19.0f));
        this.b = c;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ya1(hi6 hi6Var, Context context) {
        super(context);
        this.d = hi6Var;
        fi6 fi6Var = new fi6(this, context);
        this.c = fi6Var;
        LinearLayout j = dd9.j(context, 0);
        addView(j, hyg.e(-2, -1, 1));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(an.o());
        j.addView(fi6Var, hyg.o(-2, -1));
        j.addView(textView, hyg.r(-2, -2, 16));
        setPadding(0, an.M(8.0f), 0, an.M(8.0f));
        fi6Var.a(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ya1(to5 to5Var, Context context) {
        super(context);
        this.c = to5Var;
        this.d = new RectF();
        this.b = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ya1(y3e y3eVar, Context context, bqd bqdVar) {
        super(context);
        this.d = y3eVar;
        Paint paint = new Paint(1);
        this.b = paint;
        this.c = new ro(this, bqdVar);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        y3eVar.f.setCallback(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ya1(rhb rhbVar, Context context, bqd bqdVar) {
        super(context);
        this.d = rhbVar;
        this.c = bqdVar;
        this.b = new Paint(1);
    }
}
