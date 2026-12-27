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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class x24 extends FrameLayout {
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
    public x24(kwa kwaVar, Activity activity, bqd bqdVar) {
        super(activity);
        byte b = 1;
        this.w = kwaVar;
        LinearLayout linearLayout = new LinearLayout(activity);
        this.b = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setBackground(fqd.Y(fqd.u0(fqd.c6, bqdVar), 20, 20, 6, 6));
        y4h.b(linearLayout, 0.02f, 1.2f);
        addView(linearLayout, hyg.d(-1, -1.0f, q28.D1, 4.0f, 4.0f, 4.0f, 4.0f));
        ImageView imageView = new ImageView(activity);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        hrd.s(imageView, fqd.ef, bqdVar, PorterDuff.Mode.MULTIPLY);
        linearLayout.addView(imageView, hyg.r(40, 38, 51));
        FrameLayout frameLayout = new FrameLayout(activity);
        this.h = frameLayout;
        linearLayout.addView(frameLayout, hyg.t(-2, -1, q28.z1, 6, 0, 0, 0));
        this.n = new vg0[3];
        for (int i = 2; i >= 0; i--) {
            ((vg0[]) this.n)[i] = new vg0(activity);
            ((vg0[]) this.n)[i].setRoundRadius(an.M(6.0f));
            ((vg0[]) this.n)[i].setVisibility(8);
            int i2 = 32 - (i << 2);
            ((FrameLayout) this.h).addView(((vg0[]) this.n)[i], hyg.d(i2, i2, 19, i * 12, 0.0f, 0.0f, 0.0f));
        }
        vg0 vg0Var = new vg0(activity);
        this.r = vg0Var;
        vg0Var.setRoundRadius(an.M(4.0f));
        vg0Var.setVisibility(8);
        ((LinearLayout) this.b).addView(vg0Var, hyg.t(34, 34, 19, 6, 0, 0, 0));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        ((LinearLayout) this.b).addView(frameLayout2, hyg.p(0, -1, 1.0f, q28.D1));
        j4b j4bVar = new j4b(activity);
        this.d = j4bVar;
        j4bVar.setTextSize(14);
        j4bVar.setTypeface(an.o());
        hrd.W(j4bVar, fqd.gf, bqdVar);
        frameLayout2.addView(j4bVar, hyg.d(-1, 18.0f, 51, 8.0f, 2.0f, 8.0f, 0.0f));
        j4b j4bVar2 = new j4b(activity);
        this.e = j4bVar2;
        j4bVar2.setTextSize(14);
        int i3 = fqd.Gl;
        hrd.W(j4bVar2, i3, bqdVar);
        frameLayout2.addView(j4bVar2, hyg.d(-1, 18.0f, 51, 8.0f, 20.0f, 8.0f, 0.0f));
        j4b j4bVar3 = new j4b(activity);
        this.f = j4bVar3;
        j4bVar3.setTextSize(14);
        hrd.W(j4bVar3, i3, bqdVar);
        j4bVar3.setAlpha(0.0f);
        frameLayout2.addView(j4bVar3, hyg.d(-1, 18.0f, 51, 8.0f, 20.0f, 8.0f, 0.0f));
        ImageView imageView2 = new ImageView(activity);
        this.s = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageResource(R.drawable.input_clear);
        hrd.s(imageView2, fqd.Fl, bqdVar, PorterDuff.Mode.MULTIPLY);
        imageView2.setBackground(fqd.d0(fqd.u0(fqd.c6, bqdVar), 1, an.M(18.0f)));
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new nsa(this, b));
        ((LinearLayout) this.b).addView(imageView2, hyg.t(36, 36, 21, 0, 0, 4, 0));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                RectF rectF = (RectF) this.r;
                Paint paint = (Paint) this.d;
                Paint paint2 = (Paint) this.b;
                int i = fqd.b5;
                x34 x34Var = (x34) this.w;
                yt1 yt1Var = x34Var.o1;
                paint2.setColor(fqd.u0(i, x34Var.K0));
                paint2.setAlpha((int) ((((Bitmap) this.e) == null ? 1.0f : 0.85f) * 255.0f));
                View[] viewPages = yt1Var.getViewPages();
                x34Var.w1 = 0.0f;
                for (View view : viewPages) {
                    if (view instanceof h34) {
                        h34 h34Var = (h34) view;
                        x34Var.w1 = (Utilities.i(1.0f - Math.abs(h34Var.getTranslationX() / h34Var.getMeasuredWidth()), 1.0f, 0.0f) * h34Var.b()) + x34Var.w1;
                        if (h34Var.getVisibility() == 0) {
                            h34Var.c();
                        }
                    }
                }
                boolean z = false;
                float f = ((go) this.n).f(false, x34Var.w1 <= 0.0f ? 1.0f : 0.0f);
                float paddingTop = (x34Var.w1 + yt1Var.getPaddingTop()) - an.Y1(f, an.M(8.0f), yt1Var.getPaddingTop());
                RectF rectF2 = an.P;
                rectF2.set(x34Var.v0, paddingTop, getWidth() - x34Var.v0, an.M(8.0f) + getHeight());
                if (((Bitmap) this.e) != null) {
                    ((Matrix) this.h).reset();
                    ((Matrix) this.h).postScale(16.0f, 16.0f);
                    ((Matrix) this.h).postTranslate(0.0f, -getY());
                    ((BitmapShader) this.f).setLocalMatrix((Matrix) this.h);
                    canvas.drawRoundRect(rectF2, an.M(14.0f), an.M(14.0f), (Paint) this.c);
                }
                boolean z2 = rectF2.top < ((float) an.m);
                Boolean bool = (Boolean) this.s;
                if (bool == null || bool.booleanValue() != z2) {
                    this.s = Boolean.valueOf(z2);
                    Window window = x34Var.getWindow();
                    if (z2 && an.B(paint2.getColor()) >= 0.721f) {
                        z = true;
                    }
                    an.s3(window, z);
                }
                float f2 = 1.0f - f;
                canvas.drawRoundRect(rectF2, an.M(14.0f) * f2, an.M(14.0f) * f2, paint2);
                rectF.set((getWidth() - an.M(36.0f)) / 2.0f, an.M(9.66f) + paddingTop, (an.M(36.0f) + getWidth()) / 2.0f, paddingTop + an.M(13.66f));
                paint.setColor(1367573379);
                paint.setAlpha((int) (f2 * 81.0f));
                canvas.drawRoundRect(rectF, an.M(4.0f), an.M(4.0f), paint);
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
                    x34 x34Var = (x34) this.w;
                    if (y < x34Var.w1) {
                        x34Var.dismiss();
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
                x34 x34Var = (x34) this.w;
                if (((Bitmap) this.e) == null) {
                    bqd bqdVar = x34Var.K0;
                    if (bqdVar == null) {
                        if (!fqd.I.o()) {
                        }
                    } else if (!bqdVar.a()) {
                    }
                    if (x34Var.v1 != null && pwa.o() > 0 && !gl6.f()) {
                        Point point = an.q;
                        Bitmap createBitmap = Bitmap.createBitmap(point.x / 16, point.y / 16, Bitmap.Config.ARGB_8888);
                        ((mub) x34Var.v1.b).R(16.0f, createBitmap);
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
                float min = Math.min(size2 * 0.45f, (an.M(350.0f) / 0.55f) * 0.45f);
                x34 x34Var = (x34) this.w;
                x34Var.q1 = min;
                yt1 yt1Var = x34Var.o1;
                yt1Var.setPadding(0, an.m, 0, 0);
                yt1Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                w34 w34Var = x34Var.p1;
                if (w34Var != null) {
                    w34Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), 0);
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
    public x24(x34 x34Var, Context context) {
        super(context);
        this.w = x34Var;
        this.b = new Paint(1);
        this.c = new Paint(3);
        this.d = new Paint(1);
        this.n = new go(this, 0L, 250L, c93.h);
        this.r = new RectF();
    }
}
