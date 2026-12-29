// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class xz3 extends FrameLayout {
    public final /* synthetic */ byte a = 1;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;
    public Object f;
    public Object h;
    public final Object n;
    public final Object r;
    public Object s;
    public final /* synthetic */ Object w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xz3(voa voaVar, Activity activity, ule uleVar) {
        super(activity);
        byte b = 1;
        this.w = voaVar;
        LinearLayout linearLayout = new LinearLayout(activity);
        this.b = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setBackground(yle.Y(yle.u0(yle.c6, uleVar), 20, 20, 6, 6));
        u0i.b(linearLayout, 0.02f, 1.2f);
        addView(linearLayout, euh.d(-1, -1.0f, ex7.D1, 4.0f, 4.0f, 4.0f, 4.0f));
        ImageView imageView = new ImageView(activity);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ane.s(imageView, yle.ef, uleVar, PorterDuff.Mode.MULTIPLY);
        linearLayout.addView(imageView, euh.r(40, 38, 51));
        FrameLayout frameLayout = new FrameLayout(activity);
        this.h = frameLayout;
        linearLayout.addView(frameLayout, euh.t(-2, -1, ex7.z1, 6, 0, 0, 0));
        this.n = new cg0[3];
        for (int i = 2; i >= 0; i--) {
            ((cg0[]) this.n)[i] = new cg0(activity);
            ((cg0[]) this.n)[i].setRoundRadius(nm.M(6.0f));
            ((cg0[]) this.n)[i].setVisibility(8);
            int i2 = 32 - (i << 2);
            ((FrameLayout) this.h).addView(((cg0[]) this.n)[i], euh.d(i2, i2, 19, i * 12, 0.0f, 0.0f, 0.0f));
        }
        cg0 cg0Var = new cg0(activity);
        this.r = cg0Var;
        cg0Var.setRoundRadius(nm.M(4.0f));
        cg0Var.setVisibility(8);
        ((LinearLayout) this.b).addView(cg0Var, euh.t(34, 34, 19, 6, 0, 0, 0));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        ((LinearLayout) this.b).addView(frameLayout2, euh.p(0, -1, 1.0f, ex7.D1));
        bwa bwaVar = new bwa(activity);
        this.d = bwaVar;
        bwaVar.setTextSize(14);
        bwaVar.setTypeface(nm.o());
        ane.W(bwaVar, yle.gf, uleVar);
        frameLayout2.addView(bwaVar, euh.d(-1, 18.0f, 51, 8.0f, 2.0f, 8.0f, 0.0f));
        bwa bwaVar2 = new bwa(activity);
        this.e = bwaVar2;
        bwaVar2.setTextSize(14);
        int i3 = yle.Gl;
        ane.W(bwaVar2, i3, uleVar);
        frameLayout2.addView(bwaVar2, euh.d(-1, 18.0f, 51, 8.0f, 20.0f, 8.0f, 0.0f));
        bwa bwaVar3 = new bwa(activity);
        this.f = bwaVar3;
        bwaVar3.setTextSize(14);
        ane.W(bwaVar3, i3, uleVar);
        bwaVar3.setAlpha(0.0f);
        frameLayout2.addView(bwaVar3, euh.d(-1, 18.0f, 51, 8.0f, 20.0f, 8.0f, 0.0f));
        ImageView imageView2 = new ImageView(activity);
        this.s = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageResource(R.drawable.input_clear);
        ane.s(imageView2, yle.Fl, uleVar, PorterDuff.Mode.MULTIPLY);
        imageView2.setBackground(yle.d0(yle.u0(yle.c6, uleVar), 1, nm.M(18.0f)));
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new yka(this, b));
        ((LinearLayout) this.b).addView(imageView2, euh.t(36, 36, 21, 0, 0, 4, 0));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                RectF rectF = (RectF) this.r;
                Paint paint = (Paint) this.d;
                Paint paint2 = (Paint) this.b;
                int i = yle.b5;
                w04 w04Var = (w04) this.w;
                os1 os1Var = w04Var.o1;
                paint2.setColor(yle.u0(i, w04Var.K0));
                paint2.setAlpha((int) ((((Bitmap) this.e) == null ? 1.0f : 0.85f) * 255.0f));
                View[] viewPages = os1Var.getViewPages();
                w04Var.w1 = 0.0f;
                for (View view : viewPages) {
                    if (view instanceof g04) {
                        g04 g04Var = (g04) view;
                        w04Var.w1 = (Utilities.i(1.0f - Math.abs(g04Var.getTranslationX() / g04Var.getMeasuredWidth()), 1.0f, 0.0f) * g04Var.b()) + w04Var.w1;
                        if (g04Var.getVisibility() == 0) {
                            g04Var.c();
                        }
                    }
                }
                boolean z = false;
                float f = ((sn) this.n).f(false, w04Var.w1 <= 0.0f ? 1.0f : 0.0f);
                float paddingTop = (w04Var.w1 + os1Var.getPaddingTop()) - nm.Y1(f, nm.M(8.0f), os1Var.getPaddingTop());
                RectF rectF2 = nm.P;
                rectF2.set(w04Var.v0, paddingTop, getWidth() - w04Var.v0, nm.M(8.0f) + getHeight());
                if (((Bitmap) this.e) != null) {
                    ((Matrix) this.h).reset();
                    ((Matrix) this.h).postScale(16.0f, 16.0f);
                    ((Matrix) this.h).postTranslate(0.0f, -getY());
                    ((BitmapShader) this.f).setLocalMatrix((Matrix) this.h);
                    canvas.drawRoundRect(rectF2, nm.M(14.0f), nm.M(14.0f), (Paint) this.c);
                }
                boolean z2 = rectF2.top < ((float) nm.m);
                Boolean bool = (Boolean) this.s;
                if (bool == null || bool.booleanValue() != z2) {
                    this.s = Boolean.valueOf(z2);
                    Window window = w04Var.getWindow();
                    if (z2 && nm.B(paint2.getColor()) >= 0.721f) {
                        z = true;
                    }
                    nm.s3(window, z);
                }
                float f2 = 1.0f - f;
                canvas.drawRoundRect(rectF2, nm.M(14.0f) * f2, nm.M(14.0f) * f2, paint2);
                rectF.set((getWidth() - nm.M(36.0f)) / 2.0f, nm.M(9.66f) + paddingTop, (nm.M(36.0f) + getWidth()) / 2.0f, paddingTop + nm.M(13.66f));
                paint.setColor(1367573379);
                paint.setAlpha((int) (f2 * 81.0f));
                canvas.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), paint);
                canvas.save();
                canvas.clipRect(rectF2);
                super.dispatchDraw(canvas);
                canvas.restore();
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
                if (motionEvent.getAction() == 0) {
                    float y = motionEvent.getY();
                    w04 w04Var = (w04) this.w;
                    if (y < w04Var.w1) {
                        w04Var.dismiss();
                        return true;
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        switch (this.a) {
            case 0:
                super.onDetachedFromWindow();
                Bitmap bitmap = (Bitmap) this.e;
                if (bitmap != null) {
                    bitmap.recycle();
                }
                ((Paint) this.c).setShader(null);
                break;
            default:
                super.onDetachedFromWindow();
                break;
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                w04 w04Var = (w04) this.w;
                if (((Bitmap) this.e) == null) {
                    ule uleVar = w04Var.K0;
                    if (uleVar == null) {
                        if (!yle.I.o()) {
                        }
                    } else if (!uleVar.a()) {
                    }
                    if (w04Var.v1 != null && apa.o() > 0 && !tuh.f()) {
                        Point point = nm.q;
                        Bitmap createBitmap = Bitmap.createBitmap(point.x / 16, point.y / 16, Bitmap.Config.ARGB_8888);
                        ((qlb) w04Var.v1.b).Q(16.0f, createBitmap);
                        Utilities.stackBlurBitmap(createBitmap, 8);
                        this.e = createBitmap;
                        Paint paint = (Paint) this.c;
                        Bitmap bitmap = (Bitmap) this.e;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                        this.f = bitmapShader;
                        paint.setShader(bitmapShader);
                        Matrix matrix = (Matrix) this.h;
                        if (matrix == null) {
                            matrix = new Matrix();
                            this.h = matrix;
                        }
                        matrix.postScale(16.0f, 16.0f);
                        ((BitmapShader) this.f).setLocalMatrix((Matrix) this.h);
                        invalidate();
                        break;
                    }
                }
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 0:
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                float min = Math.min(size2 * 0.45f, (nm.M(350.0f) / 0.55f) * 0.45f);
                w04 w04Var = (w04) this.w;
                w04Var.q1 = min;
                os1 os1Var = w04Var.o1;
                os1Var.setPadding(0, nm.m, 0, 0);
                os1Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                v04 v04Var = w04Var.p1;
                if (v04Var != null) {
                    v04Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), 0);
                }
                setMeasuredDimension(size, size2);
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        switch (this.a) {
            case 0:
                super.setTranslationY(f);
                invalidate();
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xz3(w04 w04Var, Context context) {
        super(context);
        this.w = w04Var;
        this.b = new Paint(1);
        this.c = new Paint(3);
        this.d = new Paint(1);
        this.n = new sn(this, 0L, 250L, i63.h);
        this.r = new RectF();
    }
}
