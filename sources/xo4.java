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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class xo4 extends View {
    public final /* synthetic */ byte a = 1;
    public final Object b;
    public Object c;
    public Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xo4(zo4 zo4Var, Activity activity) {
        super(activity);
        this.d = zo4Var;
        Paint paint = new Paint(1);
        this.b = paint;
        Paint paint2 = new Paint(1);
        this.c = paint2;
        paint.setColor(-1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        paint.setStrokeWidth(pl.M(2.0f));
        paint2.setColor(paint.getColor());
        paint2.setAlpha((int) (paint.getAlpha() * 0.3f));
        paint2.setStyle(style);
        paint2.setStrokeCap(cap);
        paint2.setStrokeWidth(pl.M(2.0f));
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
                tb tbVar = (tb) this.c;
                ad5 ad5Var = (ad5) this.d;
                Matrix matrix = ad5Var.f;
                if (ad5Var.h <= 0.0f || ad5Var.d == null) {
                    canvas2 = canvas;
                } else {
                    matrix.reset();
                    float width = getWidth() / ad5Var.c.getWidth();
                    matrix.postScale(width, width);
                    ad5Var.e.setLocalMatrix(matrix);
                    ad5Var.d.setAlpha((int) (ad5Var.h * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), ad5Var.d);
                }
                if (!tbVar.isAttachedToWindow() || tbVar.getAlpha() <= 0.5f) {
                    ad5Var.dismiss();
                } else {
                    tbVar.getLocationInWindow(iArr);
                }
                canvas2.save();
                canvas2.translate(iArr[0] - ((1.0f - tbVar.getScaleX()) * tbVar.getMeasuredWidth()), iArr[1] - ((1.0f - tbVar.getScaleY()) * tbVar.getMeasuredHeight()));
                if (((bd5) tbVar.b).a(canvas2, tbVar.getMeasuredWidth(), ad5Var.h)) {
                    invalidate();
                }
                canvas2.restore();
                break;
            case 2:
                super.dispatchDraw(canvas);
                int M = pl.M(48.0f);
                ug5 ug5Var = (ug5) this.d;
                int i = M + ((int) ug5Var.b.f);
                Paint paint = (Paint) obj;
                paint.setColor(ug5Var.getThemedColor(lvb.s8));
                RectF rectF = (RectF) this.c;
                float measuredWidth = getMeasuredWidth();
                aVar = ((e) ug5Var).actionBar;
                rectF.set(0.0f, 0.0f, measuredWidth, aVar.getMeasuredHeight() + i);
                ug5Var.n0(canvas, rectF, paint);
                break;
            case 3:
            default:
                super.dispatchDraw(canvas);
                break;
            case 4:
                s8c s8cVar = (s8c) this.d;
                un unVar = s8cVar.e;
                float i2 = unVar.i();
                if (i2 > 0.0f) {
                    float T1 = pl.T1(0.6f, 1.0f, i2);
                    float max = Math.max(pl.M(16.66f), unVar.c() + pl.M(10.0f));
                    RectF rectF2 = pl.P;
                    rectF2.set(0.0f, 0.0f, max, getHeight());
                    canvas.save();
                    canvas.scale(T1, T1, rectF2.centerX(), rectF2.centerY());
                    float M2 = pl.M(8.33f);
                    float M3 = pl.M(8.33f);
                    fn fnVar = (fn) obj;
                    fnVar.setColor(fnVar.b.a(lvb.v0(s8cVar.J, fnVar.a), false));
                    textColor = s8cVar.getTextColor();
                    fnVar.setColor(mo2.f(s8cVar.G, fnVar.getColor(), textColor));
                    fnVar.setAlpha((int) (fnVar.getAlpha() * i2));
                    canvas.drawRoundRect(rectF2, M2, M3, fnVar);
                    unVar.p(rectF2);
                    unVar.C = (int) (i2 * 255.0f);
                    unVar.u(lvb.v0(lvb.W8, (hvb) this.c));
                    unVar.draw(canvas);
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
                viewTreeObserver.addOnDrawListener((lu4) this.c);
                break;
            case 6:
                super.onAttachedToWindow();
                if (((k59) this.c) != null) {
                    postDelayed((nnc) this.d, 200L);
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
                    ((ViewTreeObserver) this.d).removeOnDrawListener((lu4) this.c);
                }
                this.d = null;
                break;
            case 6:
                super.onDetachedFromWindow();
                nnc nncVar = (nnc) this.d;
                removeCallbacks(nncVar);
                nncVar.run();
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
                float M = pl.M(10.0f);
                float M2 = (width - M) - pl.M(10.0f);
                float height = getHeight() - pl.M(8.0f);
                zo4 zo4Var = (zo4) this.d;
                float f = zo4Var.M;
                if (f != 0.0f) {
                    canvas2 = canvas;
                    canvas2.drawLine(M, height, (f * M2) + M, height, (Paint) this.c);
                } else {
                    canvas2 = canvas;
                }
                canvas2.drawLine(M, height, (M2 * zo4Var.L) + M, height, (Paint) obj);
                return;
            case 1:
            case 2:
            case 4:
            default:
                super.onDraw(canvas);
                return;
            case 3:
                super.onDraw(canvas);
                float f2 = ((dn0) obj).e;
                et3.b(canvas, (Drawable) this.c, 1.0f - f2);
                et3.b(canvas, (Drawable) this.d, f2);
                return;
            case 5:
                Trace.beginSection("OnPostDraw");
                try {
                    Iterator it = ((gf9) obj).iterator();
                    while (it.hasNext()) {
                        ((e25) it.next()).b();
                    }
                    return;
                } finally {
                    Trace.endSection();
                }
            case 6:
                l59 l59Var = (l59) obj;
                l59Var.e(canvas, 0.0f, 0.0f, getWidth());
                if (l59Var.o < 1.0f || l59Var.l > 0) {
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
                super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) Math.max(pl.M(16.66f), ((s8c) this.d).e.d + pl.M(10.0f)), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(16.66f), TLObject.FLAG_30));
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
                et3.d((Drawable) this.c, f, f2, 17);
                et3.d((Drawable) this.d, f, f2, 17);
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
                return ((s8c) this.d).e == drawable || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }

    public xo4(Activity activity) {
        super(activity);
        this.b = new dn0(320L, this, j63.h);
        this.c = activity.getResources().getDrawable(R.drawable.outline_poll_emoji_24).mutate();
        this.d = activity.getResources().getDrawable(R.drawable.input_keyboard).mutate();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xo4(ug5 ug5Var, Context context) {
        super(context);
        this.d = ug5Var;
        this.c = new RectF();
        this.b = new Paint(1);
    }

    public xo4(Context context) {
        super(context);
        this.b = new gf9(0, false);
        this.c = new lu4(this, (byte) 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xo4(s8c s8cVar, Context context, hvb hvbVar) {
        super(context);
        this.d = s8cVar;
        this.c = hvbVar;
        this.b = new fn(this, hvbVar);
        s8cVar.e.setCallback(this);
    }

    public xo4(Context context, k59 k59Var) {
        super(context);
        l59 l59Var = new l59();
        this.b = l59Var;
        this.d = new nnc(this, (byte) 20);
        if (l59Var.y != -16777216 || l59Var.z == null) {
            l59Var.y = -16777216;
            l59Var.z = new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_IN);
        }
        this.c = k59Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xo4(ad5 ad5Var, LaunchActivity launchActivity, tb tbVar) {
        super(launchActivity);
        this.d = ad5Var;
        this.c = tbVar;
        this.b = new int[2];
    }
}
