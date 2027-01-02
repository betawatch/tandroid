// default package

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.camera.CameraView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public abstract class vk2 extends FrameLayout implements tv5 {
    public final sk2 A0;
    public final int H;
    public final LinearGradient I;
    public final Matrix J;
    public final kn0 K;
    public final sk2 L;
    public final un M;
    public final un[] N;
    public final un O;
    public final float[] P;
    public final float[] Q;
    public Object R;
    public Object S;
    public final RectF T;
    private final Path U;
    public Drawable V;
    public boolean W;
    public final FrameLayout a;
    public Runnable a0;
    public final e53 b;
    public boolean b0;
    public final d09 c;
    public float c0;
    public CameraView d;
    public float d0;
    public Object e;
    public float e0;
    public mk2 f;
    public float f0;
    public float g0;
    public final ArrayList h;
    public float h0;
    public boolean i0;
    public boolean j0;
    public uk2 k0;
    public uk2 l0;
    public sk2 m0;
    public final ArrayList n;
    public uk2 n0;
    public boolean o0;
    public Runnable p0;
    public Runnable q0;
    public uk2 r;
    public boolean r0;
    public uk2 s;
    public long s0;
    public boolean t0;
    public boolean u0;
    public sze v0;
    public final Paint w;
    public ro8 w0;
    private final Path x;
    public boolean x0;
    public final float[] y;
    public long y0;
    public boolean z0;

    public vk2(Activity activity, kn0 kn0Var, FrameLayout frameLayout, e53 e53Var) {
        super(activity);
        this.c = new d09(new sk2(this, (byte) 1));
        this.f = new mk2(".");
        ArrayList arrayList = new ArrayList();
        this.h = arrayList;
        this.n = new ArrayList();
        Paint paint = new Paint(1);
        this.w = paint;
        this.x = new Path();
        this.y = new float[8];
        this.L = new sk2(this, (byte) 2);
        q33 q33Var = q33.h;
        this.M = new un(this, 0L, 320L, q33Var);
        this.N = new un[]{new un(this, 0L, 320L, q33Var), new un(this, 0L, 320L, q33Var), new un(this, 0L, 320L, q33Var), new un(this, 0L, 320L, q33Var), new un(this, 0L, 320L, q33Var)};
        this.O = new un(this, 0L, 320L, q33Var);
        this.P = new float[5];
        this.Q = new float[5];
        this.T = new RectF();
        this.U = new Path();
        this.W = true;
        this.u0 = true;
        this.x0 = true;
        this.A0 = new sk2(this, (byte) 3);
        this.K = kn0Var;
        this.a = frameLayout;
        this.b = e53Var;
        setBackgroundColor(-14737633);
        uk2 uk2Var = new uk2(this);
        uk2Var.b((lk2) this.f.e.get(0), false);
        uk2Var.m = true;
        if (this.o0) {
            uk2Var.c.H();
        }
        arrayList.add(uk2Var);
        this.r = uk2Var;
        this.s = null;
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-1);
        paint.setStrokeWidth(pm.M(8.0f));
        int M = pm.M(300.0f);
        this.H = M;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, M, 0.0f, new int[]{0, -1, -1, 0}, new float[]{0.0f, 0.2f, 0.8f, 1.0f}, Shader.TileMode.CLAMP);
        this.I = linearGradient;
        this.J = new Matrix();
        paint.setShader(linearGradient);
        setWillNotDraw(false);
    }

    public static void e(Canvas canvas, Drawable drawable, RectF rectF, float f) {
        if (drawable == null) {
            return;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        float max = Math.max(rectF.width() / intrinsicWidth, rectF.height() / intrinsicHeight);
        canvas.save();
        canvas.translate(rectF.centerX(), rectF.centerY());
        canvas.clipRect((-rectF.width()) / 2.0f, (-rectF.height()) / 2.0f, rectF.width() / 2.0f, rectF.height() / 2.0f);
        canvas.scale(max, max);
        canvas.translate((-intrinsicWidth) / 2.0f, (-intrinsicHeight) / 2.0f);
        drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
        drawable.draw(canvas);
        if (f > 0.0f) {
            canvas.drawColor(eve.q1(drawable.getAlpha() * f, -16777216));
        }
        canvas.restore();
    }

    public final boolean a() {
        if (this.k0 == null) {
            return false;
        }
        this.k0 = null;
        this.i0 = false;
        invalidate();
        sk2 sk2Var = this.m0;
        if (sk2Var == null) {
            return true;
        }
        pm.r(sk2Var);
        this.m0 = null;
        return true;
    }

    public final void b() {
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((uk2) obj).a(null);
        }
        q();
    }

    @Override // tv5
    public final void c(RectF rectF) {
        uk2 uk2Var = this.n0;
        if (uk2Var == null) {
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            return;
        }
        lk2 lk2Var = uk2Var.h;
        mk2 mk2Var = lk2Var.a;
        int i = lk2Var.b;
        int i2 = lk2Var.c;
        float f = mk2Var.c;
        float f2 = this.N[i2].f(false, mk2Var.d[i2]);
        rectF.set((getMeasuredWidth() / f2) * i, (getMeasuredHeight() / f) * i2, (getMeasuredWidth() / f2) * (i + 1), (getMeasuredHeight() / f) * (i2 + 1));
    }

    @Override // tv5
    public final void d(Canvas canvas, float f) {
        uk2 uk2Var = this.n0;
        if (uk2Var != null) {
            lk2 lk2Var = uk2Var.h;
            mk2 mk2Var = lk2Var.a;
            int i = lk2Var.b;
            int i2 = lk2Var.c;
            float f2 = mk2Var.c;
            float f3 = this.N[i2].f(false, mk2Var.d[i2]);
            float measuredWidth = (getMeasuredWidth() / f3) * i;
            float measuredHeight = (getMeasuredHeight() / f2) * i2;
            float measuredWidth2 = (getMeasuredWidth() / f3) * (i + 1);
            float measuredHeight2 = (getMeasuredHeight() / f2) * (i2 + 1);
            RectF rectF = this.T;
            rectF.set(measuredWidth, measuredHeight, measuredWidth2, measuredHeight2);
            f(canvas, rectF, this.n0);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        double d;
        float[] fArr;
        float[] fArr2;
        float f;
        ArrayList arrayList;
        float f2;
        float f3;
        RectF rectF;
        float f4;
        kn0 kn0Var;
        uk2 uk2Var;
        int i;
        if (this.R == null || Build.VERSION.SDK_INT < 29 || !canvas.isHardwareAccelerated()) {
            canvas2 = canvas;
        } else {
            RenderNode h = gn0.h(this.R);
            h.setPosition(0, 0, getWidth(), getHeight());
            canvas2 = h.beginRecording();
        }
        super.dispatchDraw(canvas2);
        boolean i2 = i();
        un unVar = this.M;
        un[] unVarArr = this.N;
        float f5 = 0.0f;
        if (!i2 && !this.j0 && !this.i0) {
            float f6 = unVar.c;
            mk2 mk2Var = this.f;
            if (f6 == mk2Var.c && unVarArr[0].c == mk2Var.d[0]) {
                d09 d09Var = this.c;
                if (!d09Var.b && d09Var.d.c <= 0.0f) {
                    setCameraNeedsBlur(false);
                    h(canvas);
                    return;
                }
            }
        }
        if (this.r0) {
            setCameraNeedsBlur(false);
        }
        canvas2.drawColor(-14737633);
        float e = this.O.e(this.i0);
        float f7 = unVar.f(false, this.f.c);
        int i3 = 0;
        while (true) {
            double d2 = i3;
            d = f7;
            double ceil = Math.ceil(d);
            fArr = this.Q;
            fArr2 = this.P;
            if (d2 >= ceil) {
                break;
            }
            fArr2[i3] = getMeasuredWidth();
            fArr[i3] = 0.0f;
            i3++;
        }
        int i4 = this.f.c;
        while (true) {
            f = 1.0f;
            if (i4 >= unVarArr.length) {
                break;
            }
            unVarArr[i4].f(false, 1.0f);
            i4++;
        }
        int i5 = 0;
        boolean z = false;
        float f8 = 0.0f;
        while (true) {
            arrayList = this.h;
            f2 = f;
            int size = arrayList.size();
            f3 = f5;
            rectF = this.T;
            if (i5 >= size) {
                break;
            }
            uk2 uk2Var2 = (uk2) arrayList.get(i5);
            lk2 lk2Var = uk2Var2.h;
            int i6 = lk2Var.c;
            float f9 = e;
            int i7 = lk2Var.b;
            float f10 = f7;
            un[] unVarArr2 = unVarArr;
            float f11 = unVarArr[i6].f(false, lk2Var.a.d[i6]);
            if (this.j0 || this.i0) {
                i = i6;
                pm.Z1(uk2Var2.l, uk2Var2.j, uk2Var2.k, rectF);
            } else {
                i = i6;
                rectF.set((getMeasuredWidth() / f11) * i7, (getMeasuredHeight() / f10) * i6, (getMeasuredWidth() / f11) * (i7 + 1), (getMeasuredHeight() / f10) * (i + 1));
            }
            fArr2[i] = Math.min(fArr2[i], rectF.left);
            fArr[i] = Math.max(fArr[i], rectF.right);
            f8 = Math.max(f8, rectF.bottom);
            if (f9 <= f3 || uk2Var2 != this.l0) {
                if (this.r0 && uk2Var2.d != null) {
                    z = true;
                }
                f(canvas2, rectF, uk2Var2);
            }
            i5++;
            f = f2;
            f5 = f3;
            e = f9;
            f7 = f10;
            unVarArr = unVarArr2;
        }
        float f12 = e;
        float f13 = f7;
        un[] unVarArr3 = unVarArr;
        int i8 = 0;
        while (true) {
            ArrayList arrayList2 = this.n;
            if (i8 >= arrayList2.size()) {
                break;
            }
            uk2 uk2Var3 = (uk2) arrayList2.get(i8);
            lk2 lk2Var2 = uk2Var3.h;
            int i9 = lk2Var2.c;
            int i10 = lk2Var2.b;
            int i11 = i8;
            float f14 = unVarArr3[i9].f(false, i9 >= this.f.d.length ? f2 : r13[i9]);
            rectF.set((getMeasuredWidth() / f14) * i10, (getMeasuredHeight() / f13) * i9, (getMeasuredWidth() / f14) * (i10 + 1), (i9 + 1) * (getMeasuredHeight() / f13));
            fArr2[i9] = Math.min(fArr2[i9], rectF.left);
            fArr[i9] = Math.max(fArr[i9], rectF.right);
            f8 = Math.max(f8, rectF.bottom);
            if (this.r0 && uk2Var3.d != null) {
                z = true;
            }
            f(canvas2, rectF, uk2Var3);
            i8 = i11 + 1;
        }
        if (this.i0) {
            f4 = f3;
        } else {
            int i12 = 0;
            while (i12 < Math.ceil(d)) {
                if (fArr2[i12] >= f3) {
                    rectF.set(f3, (getMeasuredHeight() / f13) * i12, fArr2[i12], (getMeasuredHeight() / f13) * (i12 + 1));
                    f(canvas2, rectF, null);
                }
                if (fArr[i12] < getMeasuredWidth()) {
                    rectF.set(fArr[i12], (getMeasuredHeight() / f13) * i12, getMeasuredWidth(), (getMeasuredHeight() / f13) * (i12 + 1));
                    f(canvas2, rectF, null);
                }
                i12++;
                f3 = 0.0f;
            }
            if (f8 < getMeasuredHeight()) {
                f4 = 0.0f;
                rectF.set(0.0f, f8, getMeasuredWidth(), getMeasuredHeight());
                f(canvas2, rectF, null);
            } else {
                f4 = 0.0f;
            }
        }
        if (f12 > f4 && (uk2Var = this.l0) != null) {
            lk2 lk2Var3 = uk2Var.h;
            int i13 = lk2Var3.c;
            int i14 = lk2Var3.b;
            float f15 = unVarArr3[i13].f(false, this.f.d[i13]);
            if (this.i0) {
                pm.Z1(uk2Var.l, uk2Var.j, uk2Var.k, rectF);
            } else {
                rectF.set((getMeasuredWidth() / f15) * i14, (getMeasuredHeight() / f13) * i13, (getMeasuredWidth() / f15) * (i14 + 1), (getMeasuredHeight() / f13) * (i13 + 1));
            }
            canvas2.save();
            canvas2.translate(pm.V1(this.e0, this.g0, uk2Var.l) * f12, pm.V1(this.f0, this.h0, uk2Var.l) * f12);
            f(canvas2, rectF, uk2Var);
            canvas2.restore();
        }
        for (int i15 = 0; i15 < arrayList.size(); i15++) {
            uk2 uk2Var4 = (uk2) arrayList.get(i15);
            lk2 lk2Var4 = uk2Var4.h;
            float f16 = uk2Var4.b.f(false, 0.0f);
            if (f16 > 0.0f) {
                int i16 = lk2Var4.c;
                int i17 = lk2Var4.c;
                int i18 = lk2Var4.b;
                float f17 = unVarArr3[i16].f(false, lk2Var4.a.d[i16]);
                if (this.j0 || this.i0) {
                    pm.Z1(uk2Var4.l, uk2Var4.j, uk2Var4.k, rectF);
                } else {
                    rectF.set((getMeasuredWidth() / f17) * i18, (getMeasuredHeight() / f13) * i17, (getMeasuredWidth() / f17) * (i18 + 1), (getMeasuredHeight() / f13) * (i17 + 1));
                }
                RectF rectF2 = pm.P;
                rectF2.set(rectF);
                rectF2.inset(pm.M(4.0f), pm.M(4.0f));
                Matrix matrix = this.J;
                matrix.reset();
                float f18 = rectF.left;
                int i19 = this.H;
                matrix.postTranslate(pm.V1(((float) Math.sqrt((i19 * i19) << 1)) * (-1.4f), (float) Math.sqrt((rectF.height() * rectF.height()) + (rectF.width() * rectF.width())), f2 - f16) + f18, 0.0f);
                matrix.postRotate(-25.0f);
                this.I.setLocalMatrix(matrix);
                Paint paint = this.w;
                paint.setAlpha(jq7.d4);
                this.x.rewind();
                lk2 lk2Var5 = uk2Var4.h;
                float M = (lk2Var5.b == 0 && lk2Var5.c == 0) ? pm.M(8.0f) : 0.0f;
                float[] fArr3 = this.y;
                fArr3[1] = M;
                fArr3[0] = M;
                lk2 lk2Var6 = uk2Var4.h;
                float M2 = (lk2Var6.b == lk2Var6.a.b + (-1) && lk2Var6.c == 0) ? pm.M(8.0f) : 0.0f;
                fArr3[2] = M2;
                fArr3[1] = M2;
                lk2 lk2Var7 = uk2Var4.h;
                int i20 = lk2Var7.b;
                mk2 mk2Var2 = lk2Var7.a;
                float M3 = (i20 == mk2Var2.b + (-1) && lk2Var7.c == mk2Var2.c + (-1)) ? pm.M(8.0f) : 0.0f;
                fArr3[4] = M3;
                fArr3[3] = M3;
                lk2 lk2Var8 = uk2Var4.h;
                float M4 = (lk2Var8.b == 0 && lk2Var8.c == lk2Var8.a.c + (-1)) ? pm.M(8.0f) : 0.0f;
                fArr3[6] = M4;
                fArr3[5] = M4;
                this.x.addRoundRect(rectF2, fArr3, Path.Direction.CW);
                canvas2.drawPath(this.x, paint);
            }
        }
        if (z && (kn0Var = this.K) != null) {
            kn0Var.d();
        }
        h(canvas);
    }

    /* JADX WARN: Code restructure failed: missing block: B:85:0x0239, code lost:
    
        if (a() != false) goto L83;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ArrayList arrayList;
        un[] unVarArr;
        RectF rectF;
        boolean z;
        uk2 uk2Var;
        sk2 sk2Var;
        if (!i() || this.r0) {
            a();
            return false;
        }
        boolean z2 = true;
        if (motionEvent.getPointerCount() > 1) {
            a();
            return false;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        un unVar = this.M;
        float f = unVar.c;
        int i = 0;
        while (true) {
            arrayList = this.h;
            int size = arrayList.size();
            unVarArr = this.N;
            rectF = this.T;
            if (i >= size) {
                z = z2;
                uk2Var = null;
                break;
            }
            uk2Var = (uk2) arrayList.get(i);
            lk2 lk2Var = uk2Var.h;
            int i2 = lk2Var.c;
            int i3 = lk2Var.b;
            float f2 = unVarArr[i2].c;
            z = z2;
            rectF.set((getMeasuredWidth() / f2) * i3, (getMeasuredHeight() / f) * i2, (getMeasuredWidth() / f2) * (i3 + 1), (getMeasuredHeight() / f) * (i2 + 1));
            if (rectF.contains(x, y)) {
                break;
            }
            i++;
            z2 = z;
        }
        if (motionEvent.getAction() == 0) {
            this.c0 = motionEvent.getX();
            this.d0 = motionEvent.getY();
            byte b = 0;
            this.i0 = false;
            this.g0 = 0.0f;
            this.e0 = 0.0f;
            this.h0 = 0.0f;
            this.f0 = 0.0f;
            this.k0 = uk2Var;
            if (uk2Var != null) {
                sk2 sk2Var2 = new sk2(this, b);
                this.m0 = sk2Var2;
                pm.i3(sk2Var2, ViewConfiguration.getLongPressTimeout());
            }
        } else if (motionEvent.getAction() == 2) {
            if (o3i.a(motionEvent.getX(), motionEvent.getY(), this.c0, this.d0) > pm.e * 1.2f && (sk2Var = this.m0) != null) {
                pm.r(sk2Var);
                this.m0 = null;
            }
            if (!this.i0 && getFilledProgress() >= 1.0f && this.k0 != null && uk2Var != null && o3i.a(motionEvent.getX(), motionEvent.getY(), this.c0, this.d0) > pm.e * 1.2f) {
                this.i0 = z;
                this.l0 = this.k0;
                this.g0 = 0.0f;
                this.e0 = 0.0f;
                this.h0 = 0.0f;
                this.f0 = 0.0f;
                invalidate();
                sk2 sk2Var3 = this.m0;
                if (sk2Var3 != null) {
                    pm.r(sk2Var3);
                    this.m0 = null;
                }
            } else if (this.i0 && this.l0 != null) {
                float x2 = motionEvent.getX();
                float y2 = motionEvent.getY();
                float f3 = unVar.c;
                int i4 = 0;
                while (true) {
                    if (i4 >= arrayList.size()) {
                        i4 = -1;
                        break;
                    }
                    lk2 lk2Var2 = ((uk2) arrayList.get(i4)).h;
                    int i5 = lk2Var2.c;
                    int i6 = lk2Var2.b;
                    float f4 = unVarArr[i5].c;
                    rectF.set((getMeasuredWidth() / f4) * i6, (getMeasuredHeight() / f3) * i5, (getMeasuredWidth() / f4) * (i6 + 1), (getMeasuredHeight() / f3) * (i5 + 1));
                    if (rectF.contains(x2, y2)) {
                        break;
                    }
                    i4++;
                }
                int indexOf = arrayList.indexOf(this.l0);
                if (i4 >= 0 && indexOf >= 0 && i4 != indexOf) {
                    Collections.swap(arrayList, indexOf, i4);
                    o(this.f);
                    this.j0 = true;
                    invalidate();
                    float f5 = this.f.c;
                    lk2 lk2Var3 = this.l0.h;
                    int i7 = lk2Var3.c;
                    int i8 = lk2Var3.b;
                    float f6 = unVarArr[i7].c;
                    rectF.set((getMeasuredWidth() / f6) * i8, (getMeasuredHeight() / f5) * i7, (getMeasuredWidth() / f6) * (i8 + 1), (getMeasuredHeight() / f5) * (i7 + 1));
                    this.e0 = this.g0;
                    this.f0 = this.h0;
                    this.c0 = rectF.centerX();
                    this.d0 = rectF.centerY();
                }
                this.g0 = motionEvent.getX() - this.c0;
                this.h0 = motionEvent.getY() - this.d0;
                invalidate();
            } else if (this.k0 != uk2Var) {
                this.k0 = null;
                sk2 sk2Var4 = this.m0;
                if (sk2Var4 != null) {
                    pm.r(sk2Var4);
                    this.m0 = null;
                    return true;
                }
            }
        } else {
            boolean z3 = z;
            if (motionEvent.getAction() == z3) {
                if (this.k0 != null) {
                    this.k0 = null;
                    this.i0 = false;
                    invalidate();
                    sk2 sk2Var5 = this.m0;
                    if (sk2Var5 == null) {
                        return z3;
                    }
                    pm.r(sk2Var5);
                    this.m0 = null;
                    return z3;
                }
            } else if (motionEvent.getAction() == 3) {
            }
        }
        return this.k0 != null || super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.d && pm.n0) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0094, code lost:
    
        if (r10.m == false) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00bc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(Canvas canvas, RectF rectF, uk2 uk2Var) {
        boolean z;
        ImageView imageView;
        CameraView cameraView;
        if (pm.n0 && uk2Var == this.n0) {
            return;
        }
        if (uk2Var == this.l0) {
            un unVar = this.O;
            if (unVar.c > 0.0f) {
                canvas.save();
                this.U.rewind();
                RectF rectF2 = pm.P;
                rectF2.set(rectF);
                rectF2.inset(pm.M(10.0f) * unVar.c, pm.M(10.0f) * unVar.c);
                float M = pm.M(12.0f) * unVar.c;
                this.U.addRoundRect(rectF2, M, M, Path.Direction.CW);
                canvas.clipPath(this.U);
                z = true;
                if (uk2Var != null) {
                    ImageReceiver imageReceiver = uk2Var.c;
                    if (uk2Var.n != null) {
                        TextureView textureView = uk2Var.e;
                        if (textureView == null || !uk2Var.f) {
                            imageReceiver.g0(rectF.left, rectF.top, rectF.width(), rectF.height());
                            if (!imageReceiver.g(canvas)) {
                                CameraView cameraView2 = this.d;
                                if (cameraView2 == null && this.W) {
                                    e(canvas, this.V, rectF, 0.0f);
                                } else {
                                    g(0.0f, canvas, rectF, cameraView2);
                                }
                            }
                        } else {
                            g(0.0f, canvas, rectF, textureView);
                        }
                        if (z) {
                            return;
                        }
                        canvas.restore();
                        return;
                    }
                }
                if (!pm.n0) {
                    setCameraNeedsBlur(!this.r0);
                    if (this.e == null || Build.VERSION.SDK_INT < 29 || !canvas.isHardwareAccelerated()) {
                        g(0.75f, canvas, rectF, this.d);
                    } else {
                        RenderNode h = gn0.h(this.e);
                        float max = Math.max(rectF.width() / h.getWidth(), rectF.height() / h.getHeight());
                        canvas.save();
                        canvas.translate(rectF.left, rectF.top);
                        canvas.clipRect(0.0f, 0.0f, rectF.width(), rectF.height());
                        canvas.scale(max, max);
                        canvas.drawRenderNode(h);
                        canvas.drawColor(1677721600);
                        canvas.restore();
                    }
                    CameraView cameraView3 = this.d;
                    if (cameraView3 != null && (imageView = cameraView3.blurredStubView) != null && imageView.getVisibility() == 0 && this.d.blurredStubView.getAlpha() > 0.0f) {
                        g(0.4f, canvas, rectF, this.d.blurredStubView);
                    }
                    if (z) {
                    }
                }
                cameraView = this.d;
                if (cameraView == null || !this.W) {
                    g((uk2Var == null && uk2Var.m) ? 0.0f : 0.4f, canvas, rectF, cameraView);
                } else {
                    e(canvas, this.V, rectF, (uk2Var == null || !uk2Var.m) ? 0.4f : 0.0f);
                }
                if (z) {
                }
            }
        }
        z = false;
        if (uk2Var != null) {
        }
        if (!pm.n0) {
        }
        cameraView = this.d;
        if (cameraView == null) {
        }
        g((uk2Var == null && uk2Var.m) ? 0.0f : 0.4f, canvas, rectF, cameraView);
        if (z) {
        }
    }

    public final void g(float f, Canvas canvas, RectF rectF, View view) {
        d09 d09Var;
        Bitmap bitmap;
        if (view != null) {
            float max = Math.max(rectF.width() / view.getWidth(), rectF.height() / view.getHeight());
            canvas.save();
            canvas.translate(rectF.centerX(), rectF.centerY());
            canvas.clipRect((-rectF.width()) / 2.0f, (-rectF.height()) / 2.0f, rectF.width() / 2.0f, rectF.height() / 2.0f);
            canvas.scale(max, max);
            canvas.translate((-view.getWidth()) / 2.0f, (-view.getHeight()) / 2.0f);
            if (pm.n0) {
                TextureView textureView = view instanceof TextureView ? (TextureView) view : view instanceof CameraView ? ((CameraView) view).getTextureView() : null;
                if (textureView != null && (bitmap = textureView.getBitmap()) != null) {
                    canvas.scale(view.getWidth() / bitmap.getWidth(), view.getHeight() / bitmap.getHeight());
                    canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                }
            } else {
                view.draw(canvas);
            }
            if (f > 0.0f) {
                canvas.drawColor(eve.q1(view.getAlpha() * f, -16777216));
            }
            canvas.restore();
            if (view != this.d || (d09Var = this.c) == null) {
                return;
            }
            d09Var.a(canvas, rectF);
        }
    }

    public Object getBlurRenderNode() {
        Shader.TileMode tileMode;
        if (this.R == null && Build.VERSION.SDK_INT >= 31) {
            this.R = new RenderNode("CameraViewRenderNode");
            RenderNode renderNode = new RenderNode("CameraViewRenderNodeBlur");
            this.S = renderNode;
            float M = pm.M(32.0f);
            float M2 = pm.M(32.0f);
            tileMode = Shader.TileMode.DECAL;
            renderNode.setRenderEffect(RenderEffect.createBlurEffect(M, M2, tileMode));
        }
        return this.S;
    }

    public ArrayList<s5b> getContent() {
        ArrayList<s5b> arrayList = new ArrayList<>();
        ArrayList arrayList2 = this.h;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            s5b s5bVar = ((uk2) obj).n;
            if (s5bVar != null) {
                arrayList.add(s5bVar);
            }
        }
        return arrayList;
    }

    public uk2 getCurrent() {
        return this.r;
    }

    public long getDuration() {
        uk2 mainPart;
        s5b s5bVar;
        if (!this.r0 || (mainPart = getMainPart()) == null || (s5bVar = mainPart.n) == null) {
            return 1L;
        }
        return Math.max(Math.min((long) ((s5bVar.W - s5bVar.V) * s5bVar.h0), 59500L), 1L);
    }

    public int getFilledCount() {
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i >= arrayList.size()) {
                return i2;
            }
            if (((uk2) arrayList.get(i)).n != null) {
                i2++;
            }
            i++;
        }
    }

    public float getFilledProgress() {
        return getFilledCount() / getTotalCount();
    }

    public mk2 getLayout() {
        return this.f;
    }

    public uk2 getMainPart() {
        uk2 uk2Var = null;
        if (!this.r0) {
            return null;
        }
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        int i = 0;
        long j = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            uk2 uk2Var2 = (uk2) obj;
            s5b s5bVar = uk2Var2.n;
            if (s5bVar != null && s5bVar.K) {
                long j2 = s5bVar.h0;
                bx bxVar = uk2Var2.d;
                if (bxVar != null && bxVar.getDuration() > 0) {
                    j2 = uk2Var2.d.getDuration();
                }
                if (j2 > j) {
                    uk2Var = uk2Var2;
                    j = j2;
                }
            }
        }
        return uk2Var;
    }

    public uk2 getNext() {
        return this.s;
    }

    public ArrayList<Integer> getOrder() {
        ArrayList<Integer> arrayList = new ArrayList<>();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.h;
            if (i >= arrayList2.size()) {
                return arrayList;
            }
            i = tm6.i(((uk2) arrayList2.get(i)).a, i, 1, arrayList);
        }
    }

    public long getPosition() {
        if (!this.r0) {
            return 0L;
        }
        if (!this.u0) {
            return this.y0;
        }
        long currentTimeMillis = System.currentTimeMillis();
        long j = currentTimeMillis - this.s0;
        if (j > getDuration()) {
            this.s0 = currentTimeMillis - (j % getDuration());
        }
        return j;
    }

    public long getPositionWithOffset() {
        long j = 0;
        if (!this.r0) {
            return 0L;
        }
        getPosition();
        uk2 mainPart = getMainPart();
        if (mainPart != null) {
            s5b s5bVar = mainPart.n;
            j = s5bVar.X + ((long) (s5bVar.V * s5bVar.h0));
        }
        return getPosition() + j;
    }

    public int getTotalCount() {
        return this.h.size();
    }

    public final void h(Canvas canvas) {
        if (this.R == null || Build.VERSION.SDK_INT < 29 || !canvas.isHardwareAccelerated()) {
            return;
        }
        RenderNode h = gn0.h(this.R);
        h.endRecording();
        canvas.drawRenderNode(h);
        Object obj = this.S;
        if (obj != null) {
            RenderNode h2 = gn0.h(obj);
            h2.setPosition(0, 0, getWidth(), getHeight());
            h2.beginRecording().drawRenderNode(h);
            h2.endRecording();
        }
    }

    public final boolean i() {
        return this.f.e.size() > 1;
    }

    public final void j(RectF rectF, lk2 lk2Var) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (measuredWidth <= 0 || measuredHeight <= 0) {
            Point point = pm.q;
            measuredWidth = point.x;
            measuredHeight = point.y;
        }
        int[] iArr = lk2Var.a.d;
        int i = lk2Var.c;
        float f = measuredWidth / iArr[i];
        float f2 = measuredHeight / r1.c;
        rectF.set(lk2Var.b * f, i * f2, f * (r6 + 1), f2 * (i + 1));
    }

    public final void k(RectF rectF, lk2 lk2Var) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (measuredWidth <= 0 || measuredHeight <= 0) {
            Point point = pm.q;
            int i = point.x;
            measuredHeight = point.y;
            measuredWidth = i;
        }
        j(rectF, lk2Var);
        float f = rectF.left;
        boolean z = f <= 0.0f;
        float f2 = rectF.top;
        boolean z2 = f2 <= 0.0f;
        float f3 = measuredWidth;
        boolean z3 = rectF.right >= f3;
        float f4 = measuredHeight;
        boolean z4 = rectF.bottom >= f4;
        if (z && z3 && !z2 && !z4) {
            rectF.offset(0.0f, f4 - f2);
            return;
        }
        if (z2 && z4 && !z && !z3) {
            rectF.offset(0.0f, f3 - f);
            return;
        }
        if (z3 && !z) {
            rectF.offset(rectF.width(), 0.0f);
        }
        if (!z4 || z2) {
            return;
        }
        rectF.offset(0.0f, rectF.height());
    }

    public final boolean l(s5b s5bVar) {
        if (s5bVar.K) {
            ArrayList arrayList = this.h;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                Object obj = arrayList.get(i);
                i++;
                s5b s5bVar2 = ((uk2) obj).n;
                if (s5bVar2 != null && s5bVar2.K && s5bVar2.P > 0.0f) {
                    s5bVar.P = 0.0f;
                    break;
                }
            }
        }
        uk2 uk2Var = this.r;
        if (uk2Var != null) {
            uk2Var.a(s5bVar);
        }
        q();
        requestLayout();
        return this.r == null;
    }

    public final void m(long j, boolean z) {
        if (this.r0) {
            long k = Utilities.k(j, getDuration(), 0L);
            if (!this.u0) {
                this.y0 = k;
            }
            this.s0 = System.currentTimeMillis() - k;
            this.t0 = z;
            if (this.r0) {
                sk2 sk2Var = this.A0;
                pm.r(sk2Var);
                sk2Var.run();
            }
        }
    }

    public final void n(s5b s5bVar) {
        if (s5bVar == null || s5bVar.T == null) {
            b();
            return;
        }
        o(s5bVar.S);
        int i = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i >= arrayList.size()) {
                return;
            }
            ((uk2) arrayList.get(i)).a((s5b) s5bVar.T.get(i));
            i++;
        }
    }

    public final void o(mk2 mk2Var) {
        if (mk2Var == null) {
            mk2Var = new mk2(".");
        }
        ArrayList arrayList = mk2Var.e;
        this.f = mk2Var;
        sk2 sk2Var = this.L;
        pm.r(sk2Var);
        int i = 0;
        while (true) {
            int size = arrayList.size();
            ArrayList arrayList2 = this.h;
            if (i >= Math.max(size, arrayList2.size())) {
                q();
                invalidate();
                pm.i3(sk2Var, 360L);
                return;
            }
            lk2 lk2Var = i < arrayList.size() ? (lk2) arrayList.get(i) : null;
            uk2 uk2Var = i < arrayList2.size() ? (uk2) arrayList2.get(i) : null;
            if (uk2Var == null && lk2Var != null) {
                uk2 uk2Var2 = new uk2(this);
                if (this.o0) {
                    uk2Var2.c.H();
                }
                uk2Var2.b(lk2Var, true);
                arrayList2.add(uk2Var2);
            } else if (lk2Var != null) {
                uk2Var.b(lk2Var, true);
            } else if (uk2Var != null) {
                this.n.add(uk2Var);
                arrayList2.remove(uk2Var);
                uk2Var.b(null, true);
                i--;
            }
            i++;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i >= arrayList.size()) {
                this.o0 = true;
                return;
            } else {
                ((uk2) arrayList.get(i)).c.H();
                i++;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i >= arrayList.size()) {
                this.o0 = false;
                pm.r(this.A0);
                return;
            } else {
                ((uk2) arrayList.get(i)).c.J();
                i++;
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        uk2 uk2Var;
        s5b s5bVar;
        int i3;
        int i4;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            View childAt = getChildAt(i5);
            if (childAt == this.d) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
            } else {
                int i6 = 0;
                while (true) {
                    ArrayList arrayList = this.h;
                    if (i6 >= arrayList.size()) {
                        uk2Var = null;
                        break;
                    } else {
                        if (childAt == ((uk2) arrayList.get(i6)).e) {
                            uk2Var = (uk2) arrayList.get(i6);
                            break;
                        }
                        i6++;
                    }
                }
                if (uk2Var == null || (s5bVar = uk2Var.n) == null || (i3 = s5bVar.k0) <= 0 || (i4 = s5bVar.l0) <= 0) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                } else {
                    if (s5bVar.Q % 90 == 1) {
                        i4 = i3;
                        i3 = i4;
                    }
                    float f = i3;
                    float f2 = i4;
                    float min = Math.min(1.0f, Math.max(f / size, f2 / size2));
                    childAt.measure(View.MeasureSpec.makeMeasureSpec((int) (f * min), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) (f2 * min), TLObject.FLAG_30));
                }
            }
        }
    }

    public final void p() {
        CameraView cameraView = this.d;
        boolean z = cameraView != null && this.b0;
        if (z == (this.e != null)) {
            return;
        }
        if (z) {
            this.e = cameraView.getBlurRenderNode();
        } else {
            this.e = null;
        }
    }

    public final void q() {
        ArrayList arrayList;
        this.r = null;
        this.s = null;
        int i = 0;
        while (true) {
            arrayList = this.h;
            if (i >= arrayList.size()) {
                break;
            }
            uk2 uk2Var = (uk2) arrayList.get(i);
            if (uk2Var.n == null) {
                if (this.r != null) {
                    this.s = uk2Var;
                    break;
                }
                this.r = uk2Var;
            }
            i++;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            uk2 uk2Var2 = (uk2) arrayList.get(i2);
            uk2Var2.m = uk2Var2 == this.r;
        }
    }

    public void setCameraNeedsBlur(boolean z) {
        if (this.b0 == z) {
            return;
        }
        this.b0 = z;
        p();
    }

    public void setCameraThumb(Drawable drawable) {
        this.V = drawable;
        invalidate();
    }

    public void setCameraThumbVisible(boolean z) {
        this.W = z;
        invalidate();
    }

    public void setCameraView(CameraView cameraView) {
        CameraView cameraView2 = this.d;
        byte b = 1;
        if (cameraView2 != cameraView && cameraView2 != null) {
            cameraView2.unlistenDraw(new sk2(this, b));
            pm.F2(this.d);
            this.d = null;
            p();
        }
        this.d = cameraView;
        if (cameraView != null) {
            addView(cameraView, f2i.e(-1, -1, jq7.D1));
        }
        CameraView cameraView3 = this.d;
        if (cameraView3 != null) {
            cameraView3.unlistenDraw(new sk2(this, b));
        }
        this.d = cameraView;
        if (cameraView != null) {
            cameraView.listenDraw(new sk2(this, b));
        }
        p();
        invalidate();
    }

    public void setCancelGestures(Runnable runnable) {
        this.p0 = runnable;
    }

    public void setMuted(boolean z) {
        if (this.z0 == z) {
            return;
        }
        this.z0 = z;
    }

    public void setOnCameraThumbClick(Runnable runnable) {
        this.a0 = runnable;
    }

    public void setPlaying(boolean z) {
        boolean z2 = this.x0;
        this.x0 = true;
        if (this.u0 != z) {
            this.u0 = z;
            if (!z) {
                this.y0 = getPosition();
            } else if (z2) {
                m(this.y0, false);
            } else {
                this.t0 = false;
            }
            if (this.r0) {
                sk2 sk2Var = this.A0;
                pm.r(sk2Var);
                sk2Var.run();
            }
        }
    }

    public void setPreview(boolean z) {
        if (this.r0 != z) {
            this.r0 = z;
            ArrayList arrayList = this.h;
            int i = 0;
            if (z) {
                kn0 kn0Var = this.K;
                if (kn0Var != null) {
                    kn0Var.d();
                }
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ((uk2) arrayList.get(i2)).a = i2;
                }
            }
            this.t0 = false;
            this.y0 = 0L;
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                uk2 uk2Var = (uk2) obj;
                bx bxVar = uk2Var.d;
                if (bxVar != null) {
                    bxVar.setAudioEnabled(z, true);
                    if (!z || this.u0) {
                        uk2Var.d.play();
                    } else {
                        uk2Var.d.pause();
                    }
                }
            }
            sk2 sk2Var = this.A0;
            pm.r(sk2Var);
            if (z) {
                this.s0 = System.currentTimeMillis();
                pm.i3(sk2Var, (long) (1000.0f / pm.r));
            }
        }
    }

    public void setPreviewView(ro8 ro8Var) {
        this.w0 = ro8Var;
    }

    public void setResetState(Runnable runnable) {
        this.q0 = runnable;
    }

    @Override // tv5
    public /* bridge */ /* synthetic */ void setScrimHidden(boolean z) {
        vd4.a(this, z);
    }

    public void setTimelineView(sze szeVar) {
        this.v0 = szeVar;
    }
}
