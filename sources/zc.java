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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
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
                this.c = new fo0(320L, this, i63.h);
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
                xia xiaVar = (xia) obj;
                yle.H1(this, ((yv1) this.d).q1, xiaVar);
                canvas.drawRoundRect(rectF, nm.M(18.0f), nm.M(18.0f), xiaVar.b(1.0f, 1));
                super.dispatchDraw(canvas);
                break;
            case 5:
                int[] iArr = (int[]) obj;
                ub ubVar = (ub) this.b;
                bg5 bg5Var = (bg5) this.d;
                Matrix matrix = bg5Var.f;
                if (bg5Var.h <= 0.0f || bg5Var.d == null) {
                    canvas2 = canvas;
                } else {
                    matrix.reset();
                    float width = getWidth() / bg5Var.c.getWidth();
                    matrix.postScale(width, width);
                    bg5Var.e.setLocalMatrix(matrix);
                    bg5Var.d.setAlpha((int) (bg5Var.h * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), bg5Var.d);
                }
                if (!ubVar.isAttachedToWindow() || ubVar.getAlpha() <= 0.5f) {
                    bg5Var.dismiss();
                } else {
                    ubVar.getLocationInWindow(iArr);
                }
                canvas2.save();
                canvas2.translate(iArr[0] - ((1.0f - ubVar.getScaleX()) * ubVar.getMeasuredWidth()), iArr[1] - ((1.0f - ubVar.getScaleY()) * ubVar.getMeasuredHeight()));
                if (((cg5) ubVar.b).a(canvas2, ubVar.getMeasuredWidth(), bg5Var.h)) {
                    invalidate();
                }
                canvas2.restore();
                break;
            case 6:
                super.dispatchDraw(canvas);
                int M = nm.M(48.0f);
                lj5 lj5Var = (lj5) this.d;
                int i = M + ((int) lj5Var.b.f);
                Paint paint = (Paint) obj;
                paint.setColor(lj5Var.getThemedColor(yle.m8));
                RectF rectF2 = (RectF) this.b;
                float measuredWidth = getMeasuredWidth();
                aVar = ((e) lj5Var).actionBar;
                rectF2.set(0.0f, 0.0f, measuredWidth, aVar.getMeasuredHeight() + i);
                lj5Var.v0(canvas, rectF2, paint);
                break;
            case 8:
                mze mzeVar = (mze) this.d;
                uo uoVar = mzeVar.e;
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
                    eoVar.setColor(eoVar.b.a(yle.u0(mzeVar.M, eoVar.a), false));
                    textColor = mzeVar.getTextColor();
                    eoVar.setColor(so2.f(mzeVar.J, eoVar.getColor(), textColor));
                    eoVar.setAlpha((int) (eoVar.getAlpha() * i2));
                    canvas.drawRoundRect(rectF3, M2, M3, eoVar);
                    uoVar.p(rectF3);
                    uoVar.C = (int) (i2 * 255.0f);
                    uoVar.u(yle.u0(yle.Q8, (ule) this.b));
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
                viewTreeObserver.addOnDrawListener((mw4) this.b);
                break;
            case 10:
            default:
                super.onAttachedToWindow();
                break;
            case 11:
                super.onAttachedToWindow();
                if (((z89) this.b) != null) {
                    postDelayed((zff) this.d, 200L);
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
                    ((ViewTreeObserver) this.d).removeOnDrawListener((mw4) this.b);
                }
                this.d = null;
                break;
            case 10:
            default:
                super.onDetachedFromWindow();
                break;
            case 11:
                super.onDetachedFromWindow();
                zff zffVar = (zff) this.d;
                removeCallbacks(zffVar);
                zffVar.run();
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
                paint.setColor(yle.q1((((((float) Math.sin(SystemClock.elapsedRealtime() / 220.0d)) * 0.5f) + 0.5f) * 0.05f) + 0.06f, yle.u0(yle.y8, ((bd) this.d).d)));
                float width = fj6.a0 ? getWidth() - nm.M(16.0f) : nm.M(16.0f);
                float f2 = fj6.a0 ? -1.0f : 1.0f;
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
                pq4 pq4Var = (pq4) this.d;
                float f3 = pq4Var.N;
                if (f3 != 0.0f) {
                    f = M;
                    canvas.drawLine(f, height, (f3 * M2) + M, height, (Paint) this.b);
                } else {
                    f = M;
                }
                canvas.drawLine(f, height, (M2 * pq4Var.M) + f, height, (Paint) obj);
                return;
            case 4:
                RectF rectF2 = (RectF) this.b;
                Paint paint2 = (Paint) obj;
                if (((jsc) this.d) != null) {
                    if (paint2.getShader() == null && getWidth() > 0) {
                        jsc jscVar = (jsc) this.d;
                        paint2.setShader(new RadialGradient(getWidth() / 2.0f, getHeight() / 2.0f, getWidth() * 0.7f, new int[]{jscVar.center_color | (-16777216), jscVar.edge_color | (-16777216)}, (float[]) null, Shader.TileMode.CLAMP));
                    }
                    rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                    canvas.drawRoundRect(rectF2, nm.M(6.0f), nm.M(6.0f), paint2);
                    return;
                }
                return;
            case 7:
                super.onDraw(canvas);
                float f4 = ((fo0) obj).e;
                su3.b(canvas, (Drawable) this.b, 1.0f - f4);
                su3.b(canvas, (Drawable) this.d, f4);
                return;
            case 9:
                Trace.beginSection("OnPostDraw");
                try {
                    Iterator it = ((oi9) obj).iterator();
                    while (it.hasNext()) {
                        ((v55) it.next()).b();
                    }
                    return;
                } finally {
                    Trace.endSection();
                }
            case 10:
                he0 he0Var = (he0) this.b;
                if (((mie) this.d) != null) {
                    float c = he0Var.c() + nm.M(4.0f) + nm.M(7.0f) + ((mie) this.d).c + nm.M(13.0f);
                    float M3 = nm.M(30.0f);
                    RectF rectF3 = nm.P;
                    rectF3.set((getWidth() - c) / 2.0f, 0.0f, (getWidth() + c) / 2.0f, getHeight());
                    float f5 = M3 / 2.0f;
                    canvas.drawRoundRect(rectF3, f5, f5, (Paint) obj);
                    canvas.save();
                    canvas.translate(rectF3.left + nm.M(4.0f), 0.0f);
                    he0Var.g(canvas);
                    canvas.translate(he0Var.A + nm.M(7.0f), 0.0f);
                    ((mie) this.d).c(0.0f, f5, 1.0f, -1, canvas);
                    canvas.restore();
                    return;
                }
                return;
            case 11:
                a99 a99Var = (a99) obj;
                a99Var.e(canvas, 0.0f, 0.0f, getWidth());
                if (a99Var.o < 1.0f || a99Var.l > 0) {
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
                super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) Math.max(nm.M(16.66f), ((mze) this.d).e.d + nm.M(10.0f)), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(16.66f), TLObject.FLAG_30));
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
                su3.d((Drawable) this.b, f, f2, 17);
                su3.d((Drawable) this.d, f, f2, 17);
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
                return ((mze) this.d).e == drawable || super.verifyDrawable(drawable);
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
    public zc(lj5 lj5Var, Context context) {
        super(context);
        this.a = (byte) 6;
        this.d = lj5Var;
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
                this.c = new oi9(0, false);
                this.b = new mw4(this, (byte) 1);
                break;
            default:
                this.c = new Paint(1);
                this.b = new RectF();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zc(pq4 pq4Var, Activity activity) {
        super(activity);
        this.a = (byte) 3;
        this.d = pq4Var;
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
    public zc(mze mzeVar, Context context, ule uleVar) {
        super(context);
        this.a = (byte) 8;
        this.d = mzeVar;
        this.b = uleVar;
        this.c = new eo(this, uleVar);
        mzeVar.e.setCallback(this);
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
    public zc(Context context, z89 z89Var) {
        super(context);
        this.a = (byte) 11;
        a99 a99Var = new a99();
        this.c = a99Var;
        this.d = new zff(this, (byte) 23);
        if (a99Var.y != -16777216 || a99Var.z == null) {
            a99Var.y = -16777216;
            a99Var.z = new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_IN);
        }
        this.b = z89Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zc(yv1 yv1Var, Context context) {
        super(context);
        this.a = (byte) 1;
        this.d = yv1Var;
        this.b = new RectF();
        this.c = new xia(yv1Var.Na);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zc(bg5 bg5Var, LaunchActivity launchActivity, ub ubVar) {
        super(launchActivity);
        this.a = (byte) 5;
        this.d = bg5Var;
        this.b = ubVar;
        this.c = new int[2];
    }
}
