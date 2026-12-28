// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.os.Trace;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.Iterator;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.l;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class zc extends View {
    public final /* synthetic */ byte a;
    public Object b;
    public final Object c;
    public Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zc(Activity activity, byte b) {
        super(activity);
        this.a = b;
        switch (b) {
            case 10:
                super(activity);
                Paint paint = new Paint(1);
                this.c = paint;
                paint.setColor(-14538189);
                he0 he0Var = new he0(this, false);
                this.b = he0Var;
                he0Var.p = nm.M(100.0f);
                he0Var.o = nm.M(30.0f);
                he0Var.x = false;
                he0Var.s = nm.M(24.0f);
                he0Var.h(nm.M(18.0f));
                he0Var.t = 0.58f;
                break;
            default:
                this.c = new fo0(320L, this, h63.h);
                this.b = activity.getResources().getDrawable(R.drawable.outline_poll_emoji_24).mutate();
                this.d = activity.getResources().getDrawable(R.drawable.input_keyboard).mutate();
                break;
        }
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        a aVar;
        int textColor;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 1:
                RectF rectF = (RectF) this.b;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                dha dhaVar = (dha) obj;
                aje.H1(this, ((yv1) this.d).q1, dhaVar);
                canvas.drawRoundRect(rectF, nm.M(18.0f), nm.M(18.0f), dhaVar.b(1.0f, 1));
                super.dispatchDraw(canvas);
                break;
            case 5:
                int[] iArr = (int[]) obj;
                ub ubVar = (ub) this.b;
                zf5 zf5Var = (zf5) this.d;
                Matrix matrix = zf5Var.f;
                if (zf5Var.h <= 0.0f || zf5Var.d == null) {
                    canvas2 = canvas;
                } else {
                    matrix.reset();
                    float width = getWidth() / zf5Var.c.getWidth();
                    matrix.postScale(width, width);
                    zf5Var.e.setLocalMatrix(matrix);
                    zf5Var.d.setAlpha((int) (zf5Var.h * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), zf5Var.d);
                }
                if (!ubVar.isAttachedToWindow() || ubVar.getAlpha() <= 0.5f) {
                    zf5Var.dismiss();
                } else {
                    ubVar.getLocationInWindow(iArr);
                }
                canvas2.save();
                canvas2.translate(iArr[0] - ((1.0f - ubVar.getScaleX()) * ubVar.getMeasuredWidth()), iArr[1] - ((1.0f - ubVar.getScaleY()) * ubVar.getMeasuredHeight()));
                if (((ag5) ubVar.b).a(canvas2, ubVar.getMeasuredWidth(), zf5Var.h)) {
                    invalidate();
                }
                canvas2.restore();
                break;
            case 6:
                super.dispatchDraw(canvas);
                int M = nm.M(48.0f);
                jj5 jj5Var = (jj5) this.d;
                int i = M + ((int) jj5Var.b.f);
                Paint paint = (Paint) obj;
                paint.setColor(jj5Var.getThemedColor(aje.m8));
                RectF rectF2 = (RectF) this.b;
                float measuredWidth = getMeasuredWidth();
                aVar = ((e) jj5Var).actionBar;
                rectF2.set(0.0f, 0.0f, measuredWidth, aVar.getMeasuredHeight() + i);
                jj5Var.v0(canvas, rectF2, paint);
                break;
            case 8:
                iwe iweVar = (iwe) this.d;
                uo uoVar = iweVar.e;
                float i2 = uoVar.i();
                if (i2 > 0.0f) {
                    float V1 = nm.V1(0.6f, 1.0f, i2);
                    float max = Math.max(nm.M(16.66f), uoVar.c() + nm.M(10.0f));
                    RectF rectF3 = nm.P;
                    rectF3.set(0.0f, 0.0f, max, getHeight());
                    canvas.save();
                    canvas.scale(V1, V1, rectF3.centerX(), rectF3.centerY());
                    float M2 = nm.M(8.33f);
                    float M3 = nm.M(8.33f);
                    eo eoVar = (eo) obj;
                    eoVar.setColor(eoVar.b.a(aje.u0(iweVar.M, eoVar.a), false));
                    textColor = iweVar.getTextColor();
                    eoVar.setColor(ro2.f(iweVar.J, eoVar.getColor(), textColor));
                    eoVar.setAlpha((int) (eoVar.getAlpha() * i2));
                    canvas.drawRoundRect(rectF3, M2, M3, eoVar);
                    uoVar.p(rectF3);
                    uoVar.C = (int) (i2 * 255.0f);
                    uoVar.u(aje.u0(aje.Q8, (wie) this.b));
                    uoVar.draw(canvas);
                    canvas.restore();
                }
                super.dispatchDraw(canvas);
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        switch (this.a) {
            case 9:
                super.onAttachedToWindow();
                ViewTreeObserver viewTreeObserver = getViewTreeObserver();
                this.d = viewTreeObserver;
                viewTreeObserver.addOnDrawListener((lw4) this.b);
                break;
            case 10:
            default:
                super.onAttachedToWindow();
                break;
            case 11:
                super.onAttachedToWindow();
                if (((f79) this.b) != null) {
                    postDelayed((ehf) this.d, 200L);
                    break;
                }
                break;
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        switch (this.a) {
            case 9:
                super.onDetachedFromWindow();
                ViewTreeObserver viewTreeObserver = (ViewTreeObserver) this.d;
                if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
                    ((ViewTreeObserver) this.d).removeOnDrawListener((lw4) this.b);
                }
                this.d = null;
                break;
            case 10:
            default:
                super.onDetachedFromWindow();
                break;
            case 11:
                super.onDetachedFromWindow();
                ehf ehfVar = (ehf) this.d;
                removeCallbacks(ehfVar);
                ehfVar.run();
                break;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                RectF rectF = (RectF) this.b;
                Paint paint = (Paint) obj;
                paint.setColor(aje.q1((((((float) Math.sin(SystemClock.elapsedRealtime() / 220.0d)) * 0.5f) + 0.5f) * 0.05f) + 0.06f, aje.u0(aje.y8, ((bd) this.d).d)));
                float width = ki6.a0 ? getWidth() - nm.M(16.0f) : nm.M(16.0f);
                float f2 = ki6.a0 ? -1.0f : 1.0f;
                rectF.set(Math.min(width, (nm.M(110.0f) * f2) + width), nm.M(11.0f), Math.max(width, (nm.M(110.0f) * f2) + width), nm.M(23.0f));
                canvas.drawRoundRect(rectF, nm.M(6.0f), nm.M(6.0f), paint);
                rectF.set(Math.min(width, (nm.M(170.0f) * f2) + width), nm.M(32.0f), Math.max(width, (f2 * nm.M(170.0f)) + width), nm.M(42.0f));
                canvas.drawRoundRect(rectF, nm.M(5.0f), nm.M(5.0f), paint);
                invalidate();
                return;
            case 1:
            case 5:
            case 6:
            case 8:
            default:
                super.onDraw(canvas);
                return;
            case 2:
                int[] iArr = (int[]) this.b;
                int[] iArr2 = (int[]) obj;
                l lVar = (l) this.d;
                if (lVar.P == null || lVar.getVisibility() != 0) {
                    return;
                }
                lVar.getLocationInWindow(iArr2);
                getLocationInWindow(iArr);
                lVar.P.d(canvas, iArr2[0] - iArr[0], iArr2[1] - iArr[1]);
                return;
            case 3:
                int width2 = getWidth();
                float M = nm.M(10.0f);
                float M2 = (width2 - M) - nm.M(10.0f);
                float height = getHeight() - nm.M(8.0f);
                oq4 oq4Var = (oq4) this.d;
                float f3 = oq4Var.N;
                if (f3 != 0.0f) {
                    f = M;
                    canvas.drawLine(f, height, (f3 * M2) + M, height, (Paint) this.b);
                } else {
                    f = M;
                }
                canvas.drawLine(f, height, (M2 * oq4Var.M) + f, height, (Paint) obj);
                return;
            case 4:
                RectF rectF2 = (RectF) this.b;
                Paint paint2 = (Paint) obj;
                if (((rpc) this.d) != null) {
                    if (paint2.getShader() == null && getWidth() > 0) {
                        rpc rpcVar = (rpc) this.d;
                        paint2.setShader(new RadialGradient(getWidth() / 2.0f, getHeight() / 2.0f, getWidth() * 0.7f, new int[]{rpcVar.center_color | (-16777216), rpcVar.edge_color | (-16777216)}, (float[]) null, Shader.TileMode.CLAMP));
                    }
                    rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                    canvas.drawRoundRect(rectF2, nm.M(6.0f), nm.M(6.0f), paint2);
                    return;
                }
                return;
            case 7:
                super.onDraw(canvas);
                float f4 = ((fo0) obj).e;
                ru3.b(canvas, (Drawable) this.b, 1.0f - f4);
                ru3.b(canvas, (Drawable) this.d, f4);
                return;
            case 9:
                Trace.beginSection("OnPostDraw");
                try {
                    Iterator it = ((wg9) obj).iterator();
                    while (it.hasNext()) {
                        ((u55) it.next()).b();
                    }
                    return;
                } finally {
                    Trace.endSection();
                }
            case 10:
                he0 he0Var = (he0) this.b;
                if (((qfe) this.d) != null) {
                    float c = he0Var.c() + nm.M(4.0f) + nm.M(7.0f) + ((qfe) this.d).c + nm.M(13.0f);
                    float M3 = nm.M(30.0f);
                    RectF rectF3 = nm.P;
                    rectF3.set((getWidth() - c) / 2.0f, 0.0f, (getWidth() + c) / 2.0f, getHeight());
                    float f5 = M3 / 2.0f;
                    canvas.drawRoundRect(rectF3, f5, f5, (Paint) obj);
                    canvas.save();
                    canvas.translate(rectF3.left + nm.M(4.0f), 0.0f);
                    he0Var.g(canvas);
                    canvas.translate(he0Var.A + nm.M(7.0f), 0.0f);
                    ((qfe) this.d).c(0.0f, f5, 1.0f, -1, canvas);
                    canvas.restore();
                    return;
                }
                return;
            case 11:
                g79 g79Var = (g79) obj;
                g79Var.e(canvas, 0.0f, 0.0f, getWidth());
                if (g79Var.o < 1.0f || g79Var.l > 0) {
                    invalidate();
                    return;
                }
                return;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 8:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) Math.max(nm.M(16.66f), ((iwe) this.d).e.d + nm.M(10.0f)), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(16.66f), TLObject.FLAG_30));
                break;
            case 9:
            default:
                super.onMeasure(i, i2);
                break;
            case 10:
                setMeasuredDimension(View.MeasureSpec.getSize(i), nm.M(30.0f));
                break;
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 7:
                super.onSizeChanged(i, i2, i3, i4);
                float f = i / 2.0f;
                float f2 = i2 / 2.0f;
                ru3.d((Drawable) this.b, f, f2, 17);
                ru3.d((Drawable) this.d, f, f2, 17);
                break;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                break;
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        switch (this.a) {
            case 8:
                return ((iwe) this.d).e == drawable || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zc(bd bdVar, Context context) {
        super(context);
        this.a = (byte) 0;
        this.d = bdVar;
        this.c = new Paint(1);
        this.b = new RectF();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zc(jj5 jj5Var, Context context) {
        super(context);
        this.a = (byte) 6;
        this.d = jj5Var;
        this.b = new RectF();
        this.c = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zc(Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 9:
                super(context);
                this.c = new wg9(0, false);
                this.b = new lw4(this, (byte) 1);
                break;
            default:
                this.c = new Paint(1);
                this.b = new RectF();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zc(oq4 oq4Var, Activity activity) {
        super(activity);
        this.a = (byte) 3;
        this.d = oq4Var;
        Paint paint = new Paint(1);
        this.c = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        paint.setColor(-1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        paint.setStrokeWidth(nm.M(2.0f));
        paint2.setColor(paint.getColor());
        paint2.setAlpha((int) (paint.getAlpha() * 0.3f));
        paint2.setStyle(style);
        paint2.setStrokeCap(cap);
        paint2.setStrokeWidth(nm.M(2.0f));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zc(iwe iweVar, Context context, wie wieVar) {
        super(context);
        this.a = (byte) 8;
        this.d = iweVar;
        this.b = wieVar;
        this.c = new eo(this, wieVar);
        iweVar.e.setCallback(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zc(l lVar, Context context) {
        super(context);
        this.a = (byte) 2;
        this.d = lVar;
        this.c = new int[2];
        this.b = new int[2];
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zc(Context context, f79 f79Var) {
        super(context);
        this.a = (byte) 11;
        g79 g79Var = new g79();
        this.c = g79Var;
        this.d = new ehf(this, (byte) 15);
        if (g79Var.y != -16777216 || g79Var.z == null) {
            g79Var.y = -16777216;
            g79Var.z = new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_IN);
        }
        this.b = f79Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zc(yv1 yv1Var, Context context) {
        super(context);
        this.a = (byte) 1;
        this.d = yv1Var;
        this.b = new RectF();
        this.c = new dha(yv1Var.Na);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zc(zf5 zf5Var, LaunchActivity launchActivity, ub ubVar) {
        super(launchActivity);
        this.a = (byte) 5;
        this.d = zf5Var;
        this.b = ubVar;
        this.c = new int[2];
    }
}
