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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class yy3 extends FrameLayout {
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
    public yy3(yna ynaVar, Activity activity, rxb rxbVar) {
        super(activity);
        this.w = ynaVar;
        LinearLayout linearLayout = new LinearLayout(activity);
        this.b = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setBackground(vxb.X(vxb.u0(vxb.c6, rxbVar), 20, 20, 6, 6));
        h9f.b(linearLayout, 0.02f, 1.2f);
        addView(linearLayout, x2f.d(-1, -1.0f, ov7.D1, 4.0f, 4.0f, 4.0f, 4.0f));
        ImageView imageView = new ImageView(activity);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        xyb.s(imageView, vxb.ef, rxbVar, PorterDuff.Mode.MULTIPLY);
        linearLayout.addView(imageView, x2f.r(40, 38, 51));
        FrameLayout frameLayout = new FrameLayout(activity);
        this.h = frameLayout;
        linearLayout.addView(frameLayout, x2f.t(-2, -1, ov7.z1, 6, 0, 0, 0));
        this.n = new mf0[3];
        for (int i = 2; i >= 0; i--) {
            ((mf0[]) this.n)[i] = new mf0(activity);
            ((mf0[]) this.n)[i].setRoundRadius(bm.M(6.0f));
            ((mf0[]) this.n)[i].setVisibility(8);
            int i2 = 32 - (i << 2);
            ((FrameLayout) this.h).addView(((mf0[]) this.n)[i], x2f.d(i2, i2, 19, i * 12, 0.0f, 0.0f, 0.0f));
        }
        mf0 mf0Var = new mf0(activity);
        this.r = mf0Var;
        mf0Var.setRoundRadius(bm.M(4.0f));
        mf0Var.setVisibility(8);
        ((LinearLayout) this.b).addView(mf0Var, x2f.t(34, 34, 19, 6, 0, 0, 0));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        ((LinearLayout) this.b).addView(frameLayout2, x2f.p(0, -1, 1.0f, ov7.D1));
        sva svaVar = new sva(activity);
        this.d = svaVar;
        svaVar.setTextSize(14);
        svaVar.setTypeface(bm.o());
        xyb.W(svaVar, vxb.gf, rxbVar);
        frameLayout2.addView(svaVar, x2f.d(-1, 18.0f, 51, 8.0f, 2.0f, 8.0f, 0.0f));
        sva svaVar2 = new sva(activity);
        this.e = svaVar2;
        svaVar2.setTextSize(14);
        int i3 = vxb.Gl;
        xyb.W(svaVar2, i3, rxbVar);
        frameLayout2.addView(svaVar2, x2f.d(-1, 18.0f, 51, 8.0f, 20.0f, 8.0f, 0.0f));
        sva svaVar3 = new sva(activity);
        this.f = svaVar3;
        svaVar3.setTextSize(14);
        xyb.W(svaVar3, i3, rxbVar);
        svaVar3.setAlpha(0.0f);
        frameLayout2.addView(svaVar3, x2f.d(-1, 18.0f, 51, 8.0f, 20.0f, 8.0f, 0.0f));
        ImageView imageView2 = new ImageView(activity);
        this.s = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageResource(R.drawable.input_clear);
        xyb.s(imageView2, vxb.Fl, rxbVar, PorterDuff.Mode.MULTIPLY);
        imageView2.setBackground(vxb.c0(vxb.u0(vxb.c6, rxbVar), 1, bm.M(18.0f)));
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new mu8(this, (byte) 28));
        ((LinearLayout) this.b).addView(imageView2, x2f.t(36, 36, 21, 0, 0, 4, 0));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                RectF rectF = (RectF) this.r;
                Paint paint = (Paint) this.d;
                Paint paint2 = (Paint) this.b;
                int i = vxb.b5;
                yz3 yz3Var = (yz3) this.w;
                rs1 rs1Var = yz3Var.l1;
                paint2.setColor(vxb.u0(i, yz3Var.H0));
                paint2.setAlpha((int) ((((Bitmap) this.e) == null ? 1.0f : 0.85f) * 255.0f));
                View[] viewPages = rs1Var.getViewPages();
                yz3Var.t1 = 0.0f;
                for (View view : viewPages) {
                    if (view instanceof iz3) {
                        iz3 iz3Var = (iz3) view;
                        yz3Var.t1 = (Utilities.i(1.0f - Math.abs(iz3Var.getTranslationX() / iz3Var.getMeasuredWidth()), 1.0f, 0.0f) * iz3Var.b()) + yz3Var.t1;
                        if (iz3Var.getVisibility() == 0) {
                            iz3Var.c();
                        }
                    }
                }
                boolean z = false;
                float e = ((gn) this.n).e(false, yz3Var.t1 <= 0.0f ? 1.0f : 0.0f);
                float paddingTop = (yz3Var.t1 + rs1Var.getPaddingTop()) - bm.X1(e, bm.M(8.0f), rs1Var.getPaddingTop());
                RectF rectF2 = bm.P;
                rectF2.set(yz3Var.s0, paddingTop, getWidth() - yz3Var.s0, bm.M(8.0f) + getHeight());
                if (((Bitmap) this.e) != null) {
                    ((Matrix) this.h).reset();
                    ((Matrix) this.h).postScale(16.0f, 16.0f);
                    ((Matrix) this.h).postTranslate(0.0f, -getY());
                    ((BitmapShader) this.f).setLocalMatrix((Matrix) this.h);
                    canvas.drawRoundRect(rectF2, bm.M(14.0f), bm.M(14.0f), (Paint) this.c);
                }
                boolean z2 = rectF2.top < ((float) bm.m);
                Boolean bool = (Boolean) this.s;
                if (bool == null || bool.booleanValue() != z2) {
                    this.s = Boolean.valueOf(z2);
                    Window window = yz3Var.getWindow();
                    if (z2 && bm.B(paint2.getColor()) >= 0.721f) {
                        z = true;
                    }
                    bm.q3(window, z);
                }
                float f = 1.0f - e;
                canvas.drawRoundRect(rectF2, bm.M(14.0f) * f, bm.M(14.0f) * f, paint2);
                rectF.set((getWidth() - bm.M(36.0f)) / 2.0f, bm.M(9.66f) + paddingTop, (bm.M(36.0f) + getWidth()) / 2.0f, paddingTop + bm.M(13.66f));
                paint.setColor(1367573379);
                paint.setAlpha((int) (f * 81.0f));
                canvas.drawRoundRect(rectF, bm.M(4.0f), bm.M(4.0f), paint);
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
                    yz3 yz3Var = (yz3) this.w;
                    if (y < yz3Var.t1) {
                        yz3Var.dismiss();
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
                yz3 yz3Var = (yz3) this.w;
                if (((Bitmap) this.e) == null) {
                    rxb rxbVar = yz3Var.H0;
                    if (rxbVar == null) {
                        if (!vxb.I.o()) {
                        }
                    } else if (!rxbVar.a()) {
                    }
                    if (yz3Var.s1 != null && doa.o() > 0 && !we6.f()) {
                        Point point = bm.q;
                        Bitmap createBitmap = Bitmap.createBitmap(point.x / 16, point.y / 16, Bitmap.Config.ARGB_8888);
                        ((mlb) yz3Var.s1.b).R(16.0f, createBitmap);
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
                float min = Math.min(size2 * 0.45f, (bm.M(350.0f) / 0.55f) * 0.45f);
                yz3 yz3Var = (yz3) this.w;
                yz3Var.n1 = min;
                rs1 rs1Var = yz3Var.l1;
                rs1Var.setPadding(0, bm.m, 0, 0);
                rs1Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                xz3 xz3Var = yz3Var.m1;
                if (xz3Var != null) {
                    xz3Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), 0);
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
    public yy3(yz3 yz3Var, Context context) {
        super(context);
        this.w = yz3Var;
        this.b = new Paint(1);
        this.c = new Paint(3);
        this.d = new Paint(1);
        this.n = new gn(this, 0L, 250L, f73.h);
        this.r = new RectF();
    }
}
