// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Trace;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.Iterator;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class yo4 extends View {
    public final /* synthetic */ byte a = 2;
    public final Object b;
    public Object c;
    public Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yo4(ap4 ap4Var, Activity activity) {
        super(activity);
        this.d = ap4Var;
        Paint paint = new Paint(1);
        this.b = paint;
        Paint paint2 = new Paint(1);
        this.c = paint2;
        paint.setColor(-1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        paint.setStrokeWidth(ul.M(2.0f));
        paint2.setColor(paint.getColor());
        paint2.setAlpha((int) (paint.getAlpha() * 0.3f));
        paint2.setStyle(style);
        paint2.setStrokeCap(cap);
        paint2.setStrokeWidth(ul.M(2.0f));
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        a aVar;
        int textColor;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                int[] iArr = (int[]) obj;
                vb vbVar = (vb) this.c;
                gd5 gd5Var = (gd5) this.d;
                Matrix matrix = gd5Var.f;
                if (gd5Var.h <= 0.0f || gd5Var.d == null) {
                    canvas2 = canvas;
                } else {
                    matrix.reset();
                    float width = getWidth() / gd5Var.c.getWidth();
                    matrix.postScale(width, width);
                    gd5Var.e.setLocalMatrix(matrix);
                    gd5Var.d.setAlpha((int) (gd5Var.h * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), gd5Var.d);
                }
                if (!vbVar.isAttachedToWindow() || vbVar.getAlpha() <= 0.5f) {
                    gd5Var.dismiss();
                } else {
                    vbVar.getLocationInWindow(iArr);
                }
                canvas2.save();
                canvas2.translate(iArr[0] - ((1.0f - vbVar.getScaleX()) * vbVar.getMeasuredWidth()), iArr[1] - ((1.0f - vbVar.getScaleY()) * vbVar.getMeasuredHeight()));
                if (((hd5) vbVar.b).a(canvas2, vbVar.getMeasuredWidth(), gd5Var.h)) {
                    invalidate();
                }
                canvas2.restore();
                break;
            case 2:
                super.dispatchDraw(canvas);
                int M = ul.M(48.0f);
                ah5 ah5Var = (ah5) this.d;
                int i = M + ((int) ah5Var.b.f);
                Paint paint = (Paint) obj;
                paint.setColor(ah5Var.getThemedColor(svb.s8));
                RectF rectF = (RectF) this.c;
                float measuredWidth = getMeasuredWidth();
                aVar = ((e) ah5Var).actionBar;
                rectF.set(0.0f, 0.0f, measuredWidth, aVar.getMeasuredHeight() + i);
                ah5Var.n0(canvas, rectF, paint);
                break;
            case 3:
            default:
                super.dispatchDraw(canvas);
                break;
            case 4:
                y8c y8cVar = (y8c) this.d;
                zn znVar = y8cVar.e;
                float i2 = znVar.i();
                if (i2 > 0.0f) {
                    float T1 = ul.T1(0.6f, 1.0f, i2);
                    float max = Math.max(ul.M(16.66f), znVar.c() + ul.M(10.0f));
                    RectF rectF2 = ul.P;
                    rectF2.set(0.0f, 0.0f, max, getHeight());
                    canvas.save();
                    canvas.scale(T1, T1, rectF2.centerX(), rectF2.centerY());
                    float M2 = ul.M(8.33f);
                    float M3 = ul.M(8.33f);
                    kn knVar = (kn) obj;
                    knVar.setColor(knVar.b.a(svb.w0(y8cVar.J, knVar.a), false));
                    textColor = y8cVar.getTextColor();
                    knVar.setColor(qo2.f(y8cVar.G, knVar.getColor(), textColor));
                    knVar.setAlpha((int) (knVar.getAlpha() * i2));
                    canvas.drawRoundRect(rectF2, M2, M3, knVar);
                    znVar.p(rectF2);
                    znVar.C = (int) (i2 * 255.0f);
                    znVar.u(svb.w0(svb.W8, (nvb) this.c));
                    znVar.draw(canvas);
                    canvas.restore();
                }
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        switch (this.a) {
            case 5:
                super.onAttachedToWindow();
                ViewTreeObserver viewTreeObserver = getViewTreeObserver();
                this.d = viewTreeObserver;
                viewTreeObserver.addOnDrawListener((pu4) this.c);
                break;
            case 6:
                super.onAttachedToWindow();
                if (((t59) this.c) != null) {
                    postDelayed((unc) this.d, 200L);
                    break;
                }
                break;
            default:
                super.onAttachedToWindow();
                break;
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        switch (this.a) {
            case 5:
                super.onDetachedFromWindow();
                ViewTreeObserver viewTreeObserver = (ViewTreeObserver) this.d;
                if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
                    ((ViewTreeObserver) this.d).removeOnDrawListener((pu4) this.c);
                }
                this.d = null;
                break;
            case 6:
                super.onDetachedFromWindow();
                unc uncVar = (unc) this.d;
                removeCallbacks(uncVar);
                uncVar.run();
                break;
            default:
                super.onDetachedFromWindow();
                break;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                int width = getWidth();
                float M = ul.M(10.0f);
                float M2 = (width - M) - ul.M(10.0f);
                float height = getHeight() - ul.M(8.0f);
                ap4 ap4Var = (ap4) this.d;
                float f = ap4Var.M;
                if (f != 0.0f) {
                    canvas2 = canvas;
                    canvas2.drawLine(M, height, (f * M2) + M, height, (Paint) this.c);
                } else {
                    canvas2 = canvas;
                }
                canvas2.drawLine(M, height, (M2 * ap4Var.L) + M, height, (Paint) obj);
                return;
            case 1:
            case 2:
            case 4:
            default:
                super.onDraw(canvas);
                return;
            case 3:
                super.onDraw(canvas);
                float f2 = ((in0) obj).e;
                it3.b(canvas, (Drawable) this.c, 1.0f - f2);
                it3.b(canvas, (Drawable) this.d, f2);
                return;
            case 5:
                Trace.beginSection("OnPostDraw");
                try {
                    Iterator it = ((qf9) obj).iterator();
                    while (it.hasNext()) {
                        ((k25) it.next()).b();
                    }
                    return;
                } finally {
                    Trace.endSection();
                }
            case 6:
                u59 u59Var = (u59) obj;
                u59Var.e(canvas, 0.0f, 0.0f, getWidth());
                if (u59Var.o < 1.0f || u59Var.l > 0) {
                    invalidate();
                    return;
                }
                return;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 4:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) Math.max(ul.M(16.66f), ((y8c) this.d).e.d + ul.M(10.0f)), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(16.66f), TLObject.FLAG_30));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 3:
                super.onSizeChanged(i, i2, i3, i4);
                float f = i / 2.0f;
                float f2 = i2 / 2.0f;
                it3.d((Drawable) this.c, f, f2, 17);
                it3.d((Drawable) this.d, f, f2, 17);
                break;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                break;
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        switch (this.a) {
            case 4:
                return ((y8c) this.d).e == drawable || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }

    public yo4(Activity activity) {
        super(activity);
        this.b = new in0(320L, this, n63.h);
        this.c = activity.getResources().getDrawable(R.drawable.outline_poll_emoji_24).mutate();
        this.d = activity.getResources().getDrawable(R.drawable.input_keyboard).mutate();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yo4(ah5 ah5Var, Context context) {
        super(context);
        this.d = ah5Var;
        this.c = new RectF();
        this.b = new Paint(1);
    }

    public yo4(Context context) {
        super(context);
        this.b = new qf9(0, false);
        this.c = new pu4(this, (byte) 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yo4(y8c y8cVar, Context context, nvb nvbVar) {
        super(context);
        this.d = y8cVar;
        this.c = nvbVar;
        this.b = new kn(this, nvbVar);
        y8cVar.e.setCallback(this);
    }

    public yo4(Context context, t59 t59Var) {
        super(context);
        u59 u59Var = new u59();
        this.b = u59Var;
        this.d = new unc(this, (byte) 20);
        if (u59Var.y != -16777216 || u59Var.z == null) {
            u59Var.y = -16777216;
            u59Var.z = new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_IN);
        }
        this.c = t59Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yo4(gd5 gd5Var, LaunchActivity launchActivity, vb vbVar) {
        super(launchActivity);
        this.d = gd5Var;
        this.c = vbVar;
        this.b = new int[2];
    }
}
