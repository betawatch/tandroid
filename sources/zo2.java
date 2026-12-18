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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public abstract class zo2 extends FrameLayout implements x56 {
    public final vo2 A0;
    public final int H;
    public final LinearGradient I;
    public final Matrix J;
    public final tn0 K;
    public final vo2 L;
    public final hn M;
    public final hn[] N;
    public final hn O;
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
    public final y93 b;
    public boolean b0;
    public final oe9 c;
    public float c0;
    public CameraView d;
    public float d0;
    public Object e;
    public float e0;
    public po2 f;
    public float f0;
    public float g0;
    public final ArrayList h;
    public float h0;
    public boolean i0;
    public boolean j0;
    public yo2 k0;
    public yo2 l0;
    public vo2 m0;
    public final ArrayList n;
    public yo2 n0;
    public boolean o0;
    public Runnable p0;
    public Runnable q0;
    public yo2 r;
    public boolean r0;
    public yo2 s;
    public long s0;
    public boolean t0;
    public boolean u0;
    public fbc v0;
    public final Paint w;
    public f29 w0;
    private final Path x;
    public boolean x0;
    public final float[] y;
    public long y0;
    public boolean z0;

    public zo2(Activity activity, tn0 tn0Var, FrameLayout frameLayout, y93 y93Var) {
        super(activity);
        this.c = new oe9(new vo2(this, (byte) 1));
        this.f = new po2(".");
        ArrayList arrayList = new ArrayList();
        this.h = arrayList;
        this.n = new ArrayList();
        Paint paint = new Paint(1);
        this.w = paint;
        this.x = new Path();
        this.y = new float[8];
        this.L = new vo2(this, (byte) 2);
        i83 i83Var = i83.h;
        this.M = new hn(this, 0L, 320L, i83Var);
        this.N = new hn[]{new hn(this, 0L, 320L, i83Var), new hn(this, 0L, 320L, i83Var), new hn(this, 0L, 320L, i83Var), new hn(this, 0L, 320L, i83Var), new hn(this, 0L, 320L, i83Var)};
        this.O = new hn(this, 0L, 320L, i83Var);
        this.P = new float[5];
        this.Q = new float[5];
        this.T = new RectF();
        this.U = new Path();
        this.W = true;
        this.u0 = true;
        this.x0 = true;
        this.A0 = new vo2(this, (byte) 3);
        this.K = tn0Var;
        this.a = frameLayout;
        this.b = y93Var;
        setBackgroundColor(-14737633);
        yo2 yo2Var = new yo2(this);
        yo2Var.b((oo2) this.f.e.get(0), false);
        yo2Var.m = true;
        if (this.o0) {
            yo2Var.c.H();
        }
        arrayList.add(yo2Var);
        this.r = yo2Var;
        this.s = null;
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-1);
        paint.setStrokeWidth(cm.M(8.0f));
        int M = cm.M(300.0f);
        this.H = M;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, M, 0.0f, new int[]{0, -1, -1, 0}, new float[]{0.0f, 0.2f, 0.8f, 1.0f}, Shader.TileMode.CLAMP);
        this.I = linearGradient;
        this.J = new Matrix();
        paint.setShader(linearGradient);
        setWillNotDraw(false);
    }

    public static void c(Canvas canvas, Drawable drawable, RectF rectF, float f) {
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
            canvas.drawColor(j6c.p1(drawable.getAlpha() * f, -16777216));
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
        vo2 vo2Var = this.m0;
        if (vo2Var == null) {
            return true;
        }
        cm.r(vo2Var);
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
            ((yo2) obj).a(null);
        }
        q();
    }

    @Override // x56
    public final void d(RectF rectF) {
        yo2 yo2Var = this.n0;
        if (yo2Var == null) {
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            return;
        }
        oo2 oo2Var = yo2Var.h;
        po2 po2Var = oo2Var.a;
        int i = oo2Var.b;
        int i2 = oo2Var.c;
        float f = po2Var.c;
        float e = this.N[i2].e(false, po2Var.d[i2]);
        rectF.set((getMeasuredWidth() / e) * i, (getMeasuredHeight() / f) * i2, (getMeasuredWidth() / e) * (i + 1), (getMeasuredHeight() / f) * (i2 + 1));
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
        tn0 tn0Var;
        yo2 yo2Var;
        int i;
        if (this.R == null || Build.VERSION.SDK_INT < 29 || !canvas.isHardwareAccelerated()) {
            canvas2 = canvas;
        } else {
            RenderNode f5 = pn0.f(this.R);
            f5.setPosition(0, 0, getWidth(), getHeight());
            canvas2 = f5.beginRecording();
        }
        super.dispatchDraw(canvas2);
        boolean i2 = i();
        hn hnVar = this.M;
        hn[] hnVarArr = this.N;
        float f6 = 0.0f;
        if (!i2 && !this.j0 && !this.i0) {
            float f7 = hnVar.c;
            po2 po2Var = this.f;
            if (f7 == po2Var.c && hnVarArr[0].c == po2Var.d[0]) {
                oe9 oe9Var = this.c;
                if (!oe9Var.b && oe9Var.d.c <= 0.0f) {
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
        float d2 = this.O.d(this.i0);
        float e = hnVar.e(false, this.f.c);
        int i3 = 0;
        while (true) {
            double d3 = i3;
            d = e;
            double ceil = Math.ceil(d);
            fArr = this.Q;
            fArr2 = this.P;
            if (d3 >= ceil) {
                break;
            }
            fArr2[i3] = getMeasuredWidth();
            fArr[i3] = 0.0f;
            i3++;
        }
        int i4 = this.f.c;
        while (true) {
            f = 1.0f;
            if (i4 >= hnVarArr.length) {
                break;
            }
            hnVarArr[i4].e(false, 1.0f);
            i4++;
        }
        int i5 = 0;
        boolean z = false;
        float f8 = 0.0f;
        while (true) {
            arrayList = this.h;
            f2 = f;
            int size = arrayList.size();
            f3 = f6;
            rectF = this.T;
            if (i5 >= size) {
                break;
            }
            yo2 yo2Var2 = (yo2) arrayList.get(i5);
            oo2 oo2Var = yo2Var2.h;
            int i6 = oo2Var.c;
            float f9 = d2;
            int i7 = oo2Var.b;
            float f10 = e;
            hn[] hnVarArr2 = hnVarArr;
            float e2 = hnVarArr[i6].e(false, oo2Var.a.d[i6]);
            if (this.j0 || this.i0) {
                i = i6;
                cm.Y1(yo2Var2.l, yo2Var2.j, yo2Var2.k, rectF);
            } else {
                i = i6;
                rectF.set((getMeasuredWidth() / e2) * i7, (getMeasuredHeight() / f10) * i6, (getMeasuredWidth() / e2) * (i7 + 1), (getMeasuredHeight() / f10) * (i + 1));
            }
            fArr2[i] = Math.min(fArr2[i], rectF.left);
            fArr[i] = Math.max(fArr[i], rectF.right);
            f8 = Math.max(f8, rectF.bottom);
            if (f9 <= f3 || yo2Var2 != this.l0) {
                if (this.r0 && yo2Var2.d != null) {
                    z = true;
                }
                e(canvas2, rectF, yo2Var2);
            }
            i5++;
            f = f2;
            f6 = f3;
            d2 = f9;
            e = f10;
            hnVarArr = hnVarArr2;
        }
        float f11 = d2;
        float f12 = e;
        hn[] hnVarArr3 = hnVarArr;
        int i8 = 0;
        while (true) {
            ArrayList arrayList2 = this.n;
            if (i8 >= arrayList2.size()) {
                break;
            }
            yo2 yo2Var3 = (yo2) arrayList2.get(i8);
            oo2 oo2Var2 = yo2Var3.h;
            int i9 = oo2Var2.c;
            int i10 = oo2Var2.b;
            int i11 = i8;
            float e3 = hnVarArr3[i9].e(false, i9 >= this.f.d.length ? f2 : r13[i9]);
            rectF.set((getMeasuredWidth() / e3) * i10, (getMeasuredHeight() / f12) * i9, (getMeasuredWidth() / e3) * (i10 + 1), (i9 + 1) * (getMeasuredHeight() / f12));
            fArr2[i9] = Math.min(fArr2[i9], rectF.left);
            fArr[i9] = Math.max(fArr[i9], rectF.right);
            f8 = Math.max(f8, rectF.bottom);
            if (this.r0 && yo2Var3.d != null) {
                z = true;
            }
            e(canvas2, rectF, yo2Var3);
            i8 = i11 + 1;
        }
        if (this.i0) {
            f4 = f3;
        } else {
            int i12 = 0;
            while (i12 < Math.ceil(d)) {
                if (fArr2[i12] >= f3) {
                    rectF.set(f3, (getMeasuredHeight() / f12) * i12, fArr2[i12], (getMeasuredHeight() / f12) * (i12 + 1));
                    e(canvas2, rectF, null);
                }
                if (fArr[i12] < getMeasuredWidth()) {
                    rectF.set(fArr[i12], (getMeasuredHeight() / f12) * i12, getMeasuredWidth(), (getMeasuredHeight() / f12) * (i12 + 1));
                    e(canvas2, rectF, null);
                }
                i12++;
                f3 = 0.0f;
            }
            if (f8 < getMeasuredHeight()) {
                f4 = 0.0f;
                rectF.set(0.0f, f8, getMeasuredWidth(), getMeasuredHeight());
                e(canvas2, rectF, null);
            } else {
                f4 = 0.0f;
            }
        }
        if (f11 > f4 && (yo2Var = this.l0) != null) {
            oo2 oo2Var3 = yo2Var.h;
            int i13 = oo2Var3.c;
            int i14 = oo2Var3.b;
            float e4 = hnVarArr3[i13].e(false, this.f.d[i13]);
            if (this.i0) {
                cm.Y1(yo2Var.l, yo2Var.j, yo2Var.k, rectF);
            } else {
                rectF.set((getMeasuredWidth() / e4) * i14, (getMeasuredHeight() / f12) * i13, (getMeasuredWidth() / e4) * (i14 + 1), (getMeasuredHeight() / f12) * (i13 + 1));
            }
            canvas2.save();
            canvas2.translate(cm.U1(this.e0, this.g0, yo2Var.l) * f11, cm.U1(this.f0, this.h0, yo2Var.l) * f11);
            e(canvas2, rectF, yo2Var);
            canvas2.restore();
        }
        for (int i15 = 0; i15 < arrayList.size(); i15++) {
            yo2 yo2Var4 = (yo2) arrayList.get(i15);
            oo2 oo2Var4 = yo2Var4.h;
            float e5 = yo2Var4.b.e(false, 0.0f);
            if (e5 > 0.0f) {
                int i16 = oo2Var4.c;
                int i17 = oo2Var4.c;
                int i18 = oo2Var4.b;
                float e6 = hnVarArr3[i16].e(false, oo2Var4.a.d[i16]);
                if (this.j0 || this.i0) {
                    cm.Y1(yo2Var4.l, yo2Var4.j, yo2Var4.k, rectF);
                } else {
                    rectF.set((getMeasuredWidth() / e6) * i18, (getMeasuredHeight() / f12) * i17, (getMeasuredWidth() / e6) * (i18 + 1), (getMeasuredHeight() / f12) * (i17 + 1));
                }
                RectF rectF2 = cm.P;
                rectF2.set(rectF);
                rectF2.inset(cm.M(4.0f), cm.M(4.0f));
                Matrix matrix = this.J;
                matrix.reset();
                float f13 = rectF.left;
                int i19 = this.H;
                matrix.postTranslate(cm.U1(((float) Math.sqrt((i19 * i19) << 1)) * (-1.4f), (float) Math.sqrt((rectF.height() * rectF.height()) + (rectF.width() * rectF.width())), f2 - e5) + f13, 0.0f);
                matrix.postRotate(-25.0f);
                this.I.setLocalMatrix(matrix);
                Paint paint = this.w;
                paint.setAlpha(v18.d4);
                this.x.rewind();
                oo2 oo2Var5 = yo2Var4.h;
                float M = (oo2Var5.b == 0 && oo2Var5.c == 0) ? cm.M(8.0f) : 0.0f;
                float[] fArr3 = this.y;
                fArr3[1] = M;
                fArr3[0] = M;
                oo2 oo2Var6 = yo2Var4.h;
                float M2 = (oo2Var6.b == oo2Var6.a.b + (-1) && oo2Var6.c == 0) ? cm.M(8.0f) : 0.0f;
                fArr3[2] = M2;
                fArr3[1] = M2;
                oo2 oo2Var7 = yo2Var4.h;
                int i20 = oo2Var7.b;
                po2 po2Var2 = oo2Var7.a;
                float M3 = (i20 == po2Var2.b + (-1) && oo2Var7.c == po2Var2.c + (-1)) ? cm.M(8.0f) : 0.0f;
                fArr3[4] = M3;
                fArr3[3] = M3;
                oo2 oo2Var8 = yo2Var4.h;
                float M4 = (oo2Var8.b == 0 && oo2Var8.c == oo2Var8.a.c + (-1)) ? cm.M(8.0f) : 0.0f;
                fArr3[6] = M4;
                fArr3[5] = M4;
                this.x.addRoundRect(rectF2, fArr3, Path.Direction.CW);
                canvas2.drawPath(this.x, paint);
            }
        }
        if (z && (tn0Var = this.K) != null) {
            tn0Var.d();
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
        hn[] hnVarArr;
        RectF rectF;
        boolean z;
        yo2 yo2Var;
        vo2 vo2Var;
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
        hn hnVar = this.M;
        float f = hnVar.c;
        int i = 0;
        while (true) {
            arrayList = this.h;
            int size = arrayList.size();
            hnVarArr = this.N;
            rectF = this.T;
            if (i >= size) {
                z = z2;
                yo2Var = null;
                break;
            }
            yo2Var = (yo2) arrayList.get(i);
            oo2 oo2Var = yo2Var.h;
            int i2 = oo2Var.c;
            int i3 = oo2Var.b;
            float f2 = hnVarArr[i2].c;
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
            this.k0 = yo2Var;
            if (yo2Var != null) {
                vo2 vo2Var2 = new vo2(this, b);
                this.m0 = vo2Var2;
                cm.g3(vo2Var2, ViewConfiguration.getLongPressTimeout());
            }
        } else if (motionEvent.getAction() == 2) {
            if (cff.a(motionEvent.getX(), motionEvent.getY(), this.c0, this.d0) > cm.e * 1.2f && (vo2Var = this.m0) != null) {
                cm.r(vo2Var);
                this.m0 = null;
            }
            if (!this.i0 && getFilledProgress() >= 1.0f && this.k0 != null && yo2Var != null && cff.a(motionEvent.getX(), motionEvent.getY(), this.c0, this.d0) > cm.e * 1.2f) {
                this.i0 = z;
                this.l0 = this.k0;
                this.g0 = 0.0f;
                this.e0 = 0.0f;
                this.h0 = 0.0f;
                this.f0 = 0.0f;
                invalidate();
                vo2 vo2Var3 = this.m0;
                if (vo2Var3 != null) {
                    cm.r(vo2Var3);
                    this.m0 = null;
                }
            } else if (this.i0 && this.l0 != null) {
                float x2 = motionEvent.getX();
                float y2 = motionEvent.getY();
                float f3 = hnVar.c;
                int i4 = 0;
                while (true) {
                    if (i4 >= arrayList.size()) {
                        i4 = -1;
                        break;
                    }
                    oo2 oo2Var2 = ((yo2) arrayList.get(i4)).h;
                    int i5 = oo2Var2.c;
                    int i6 = oo2Var2.b;
                    float f4 = hnVarArr[i5].c;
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
                    oo2 oo2Var3 = this.l0.h;
                    int i7 = oo2Var3.c;
                    int i8 = oo2Var3.b;
                    float f6 = hnVarArr[i7].c;
                    rectF.set((getMeasuredWidth() / f6) * i8, (getMeasuredHeight() / f5) * i7, (getMeasuredWidth() / f6) * (i8 + 1), (getMeasuredHeight() / f5) * (i7 + 1));
                    this.e0 = this.g0;
                    this.f0 = this.h0;
                    this.c0 = rectF.centerX();
                    this.d0 = rectF.centerY();
                }
                this.g0 = motionEvent.getX() - this.c0;
                this.h0 = motionEvent.getY() - this.d0;
                invalidate();
            } else if (this.k0 != yo2Var) {
                this.k0 = null;
                vo2 vo2Var4 = this.m0;
                if (vo2Var4 != null) {
                    cm.r(vo2Var4);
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
                    vo2 vo2Var5 = this.m0;
                    if (vo2Var5 == null) {
                        return z3;
                    }
                    cm.r(vo2Var5);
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
        if (view == this.d && cm.n0) {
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
    public final void e(Canvas canvas, RectF rectF, yo2 yo2Var) {
        boolean z;
        ImageView imageView;
        CameraView cameraView;
        if (cm.n0 && yo2Var == this.n0) {
            return;
        }
        if (yo2Var == this.l0) {
            hn hnVar = this.O;
            if (hnVar.c > 0.0f) {
                canvas.save();
                this.U.rewind();
                RectF rectF2 = cm.P;
                rectF2.set(rectF);
                rectF2.inset(cm.M(10.0f) * hnVar.c, cm.M(10.0f) * hnVar.c);
                float M = cm.M(12.0f) * hnVar.c;
                this.U.addRoundRect(rectF2, M, M, Path.Direction.CW);
                canvas.clipPath(this.U);
                z = true;
                if (yo2Var != null) {
                    ImageReceiver imageReceiver = yo2Var.c;
                    if (yo2Var.n != null) {
                        TextureView textureView = yo2Var.e;
                        if (textureView == null || !yo2Var.f) {
                            imageReceiver.h0(rectF.left, rectF.top, rectF.width(), rectF.height());
                            if (!imageReceiver.g(canvas)) {
                                CameraView cameraView2 = this.d;
                                if (cameraView2 == null && this.W) {
                                    c(canvas, this.V, rectF, 0.0f);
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
                if (!cm.n0) {
                    setCameraNeedsBlur(!this.r0);
                    if (this.e == null || Build.VERSION.SDK_INT < 29 || !canvas.isHardwareAccelerated()) {
                        g(0.75f, canvas, rectF, this.d);
                    } else {
                        RenderNode f = pn0.f(this.e);
                        float max = Math.max(rectF.width() / f.getWidth(), rectF.height() / f.getHeight());
                        canvas.save();
                        canvas.translate(rectF.left, rectF.top);
                        canvas.clipRect(0.0f, 0.0f, rectF.width(), rectF.height());
                        canvas.scale(max, max);
                        canvas.drawRenderNode(f);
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
                    g((yo2Var == null && yo2Var.m) ? 0.0f : 0.4f, canvas, rectF, cameraView);
                } else {
                    c(canvas, this.V, rectF, (yo2Var == null || !yo2Var.m) ? 0.4f : 0.0f);
                }
                if (z) {
                }
            }
        }
        z = false;
        if (yo2Var != null) {
        }
        if (!cm.n0) {
        }
        cameraView = this.d;
        if (cameraView == null) {
        }
        g((yo2Var == null && yo2Var.m) ? 0.0f : 0.4f, canvas, rectF, cameraView);
        if (z) {
        }
    }

    @Override // x56
    public final void f(Canvas canvas, float f) {
        yo2 yo2Var = this.n0;
        if (yo2Var != null) {
            oo2 oo2Var = yo2Var.h;
            po2 po2Var = oo2Var.a;
            int i = oo2Var.b;
            int i2 = oo2Var.c;
            float f2 = po2Var.c;
            float e = this.N[i2].e(false, po2Var.d[i2]);
            float measuredWidth = (getMeasuredWidth() / e) * i;
            float measuredHeight = (getMeasuredHeight() / f2) * i2;
            float measuredWidth2 = (getMeasuredWidth() / e) * (i + 1);
            float measuredHeight2 = (getMeasuredHeight() / f2) * (i2 + 1);
            RectF rectF = this.T;
            rectF.set(measuredWidth, measuredHeight, measuredWidth2, measuredHeight2);
            e(canvas, rectF, this.n0);
        }
    }

    public final void g(float f, Canvas canvas, RectF rectF, View view) {
        oe9 oe9Var;
        Bitmap bitmap;
        if (view != null) {
            float max = Math.max(rectF.width() / view.getWidth(), rectF.height() / view.getHeight());
            canvas.save();
            canvas.translate(rectF.centerX(), rectF.centerY());
            canvas.clipRect((-rectF.width()) / 2.0f, (-rectF.height()) / 2.0f, rectF.width() / 2.0f, rectF.height() / 2.0f);
            canvas.scale(max, max);
            canvas.translate((-view.getWidth()) / 2.0f, (-view.getHeight()) / 2.0f);
            if (cm.n0) {
                TextureView textureView = view instanceof TextureView ? (TextureView) view : view instanceof CameraView ? ((CameraView) view).getTextureView() : null;
                if (textureView != null && (bitmap = textureView.getBitmap()) != null) {
                    canvas.scale(view.getWidth() / bitmap.getWidth(), view.getHeight() / bitmap.getHeight());
                    canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                }
            } else {
                view.draw(canvas);
            }
            if (f > 0.0f) {
                canvas.drawColor(j6c.p1(view.getAlpha() * f, -16777216));
            }
            canvas.restore();
            if (view != this.d || (oe9Var = this.c) == null) {
                return;
            }
            oe9Var.a(canvas, rectF);
        }
    }

    public Object getBlurRenderNode() {
        Shader.TileMode tileMode;
        if (this.R == null && Build.VERSION.SDK_INT >= 31) {
            this.R = new RenderNode("CameraViewRenderNode");
            RenderNode renderNode = new RenderNode("CameraViewRenderNodeBlur");
            this.S = renderNode;
            float M = cm.M(32.0f);
            float M2 = cm.M(32.0f);
            tileMode = Shader.TileMode.DECAL;
            renderNode.setRenderEffect(RenderEffect.createBlurEffect(M, M2, tileMode));
        }
        return this.S;
    }

    public ArrayList<aqb> getContent() {
        ArrayList<aqb> arrayList = new ArrayList<>();
        ArrayList arrayList2 = this.h;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            aqb aqbVar = ((yo2) obj).n;
            if (aqbVar != null) {
                arrayList.add(aqbVar);
            }
        }
        return arrayList;
    }

    public yo2 getCurrent() {
        return this.r;
    }

    public long getDuration() {
        yo2 mainPart;
        aqb aqbVar;
        if (!this.r0 || (mainPart = getMainPart()) == null || (aqbVar = mainPart.n) == null) {
            return 1L;
        }
        return Math.max(Math.min((long) ((aqbVar.W - aqbVar.V) * aqbVar.h0), 59500L), 1L);
    }

    public int getFilledCount() {
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i >= arrayList.size()) {
                return i2;
            }
            if (((yo2) arrayList.get(i)).n != null) {
                i2++;
            }
            i++;
        }
    }

    public float getFilledProgress() {
        return getFilledCount() / getTotalCount();
    }

    public po2 getLayout() {
        return this.f;
    }

    public yo2 getMainPart() {
        yo2 yo2Var = null;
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
            yo2 yo2Var2 = (yo2) obj;
            aqb aqbVar = yo2Var2.n;
            if (aqbVar != null && aqbVar.K) {
                long j2 = aqbVar.h0;
                xo2 xo2Var = yo2Var2.d;
                if (xo2Var != null && xo2Var.getDuration() > 0) {
                    j2 = yo2Var2.d.getDuration();
                }
                if (j2 > j) {
                    yo2Var = yo2Var2;
                    j = j2;
                }
            }
        }
        return yo2Var;
    }

    public yo2 getNext() {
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
            i = ny6.e(((yo2) arrayList2.get(i)).a, i, 1, arrayList);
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
        yo2 mainPart = getMainPart();
        if (mainPart != null) {
            aqb aqbVar = mainPart.n;
            j = aqbVar.X + ((long) (aqbVar.V * aqbVar.h0));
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
        RenderNode f = pn0.f(this.R);
        f.endRecording();
        canvas.drawRenderNode(f);
        Object obj = this.S;
        if (obj != null) {
            RenderNode f2 = pn0.f(obj);
            f2.setPosition(0, 0, getWidth(), getHeight());
            f2.beginRecording().drawRenderNode(f);
            f2.endRecording();
        }
    }

    public final boolean i() {
        return this.f.e.size() > 1;
    }

    public final void j(RectF rectF, oo2 oo2Var) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (measuredWidth <= 0 || measuredHeight <= 0) {
            Point point = cm.q;
            measuredWidth = point.x;
            measuredHeight = point.y;
        }
        int[] iArr = oo2Var.a.d;
        int i = oo2Var.c;
        float f = measuredWidth / iArr[i];
        float f2 = measuredHeight / r1.c;
        rectF.set(oo2Var.b * f, i * f2, f * (r6 + 1), f2 * (i + 1));
    }

    public final void k(RectF rectF, oo2 oo2Var) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (measuredWidth <= 0 || measuredHeight <= 0) {
            Point point = cm.q;
            int i = point.x;
            measuredHeight = point.y;
            measuredWidth = i;
        }
        j(rectF, oo2Var);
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

    public final boolean l(aqb aqbVar) {
        if (aqbVar.K) {
            ArrayList arrayList = this.h;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                Object obj = arrayList.get(i);
                i++;
                aqb aqbVar2 = ((yo2) obj).n;
                if (aqbVar2 != null && aqbVar2.K && aqbVar2.P > 0.0f) {
                    aqbVar.P = 0.0f;
                    break;
                }
            }
        }
        yo2 yo2Var = this.r;
        if (yo2Var != null) {
            yo2Var.a(aqbVar);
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
                vo2 vo2Var = this.A0;
                cm.r(vo2Var);
                vo2Var.run();
            }
        }
    }

    public final void n(aqb aqbVar) {
        if (aqbVar == null || aqbVar.T == null) {
            b();
            return;
        }
        o(aqbVar.S);
        int i = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i >= arrayList.size()) {
                return;
            }
            ((yo2) arrayList.get(i)).a((aqb) aqbVar.T.get(i));
            i++;
        }
    }

    public final void o(po2 po2Var) {
        if (po2Var == null) {
            po2Var = new po2(".");
        }
        ArrayList arrayList = po2Var.e;
        this.f = po2Var;
        vo2 vo2Var = this.L;
        cm.r(vo2Var);
        int i = 0;
        while (true) {
            int size = arrayList.size();
            ArrayList arrayList2 = this.h;
            if (i >= Math.max(size, arrayList2.size())) {
                q();
                invalidate();
                cm.g3(vo2Var, 360L);
                return;
            }
            oo2 oo2Var = i < arrayList.size() ? (oo2) arrayList.get(i) : null;
            yo2 yo2Var = i < arrayList2.size() ? (yo2) arrayList2.get(i) : null;
            if (yo2Var == null && oo2Var != null) {
                yo2 yo2Var2 = new yo2(this);
                if (this.o0) {
                    yo2Var2.c.H();
                }
                yo2Var2.b(oo2Var, true);
                arrayList2.add(yo2Var2);
            } else if (oo2Var != null) {
                yo2Var.b(oo2Var, true);
            } else if (yo2Var != null) {
                this.n.add(yo2Var);
                arrayList2.remove(yo2Var);
                yo2Var.b(null, true);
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
                ((yo2) arrayList.get(i)).c.H();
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
                cm.r(this.A0);
                return;
            } else {
                ((yo2) arrayList.get(i)).c.J();
                i++;
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        yo2 yo2Var;
        aqb aqbVar;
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
                        yo2Var = null;
                        break;
                    } else {
                        if (childAt == ((yo2) arrayList.get(i6)).e) {
                            yo2Var = (yo2) arrayList.get(i6);
                            break;
                        }
                        i6++;
                    }
                }
                if (yo2Var == null || (aqbVar = yo2Var.n) == null || (i3 = aqbVar.k0) <= 0 || (i4 = aqbVar.l0) <= 0) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                } else {
                    if (aqbVar.Q % 90 == 1) {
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
            yo2 yo2Var = (yo2) arrayList.get(i);
            if (yo2Var.n == null) {
                if (this.r != null) {
                    this.s = yo2Var;
                    break;
                }
                this.r = yo2Var;
            }
            i++;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            yo2 yo2Var2 = (yo2) arrayList.get(i2);
            yo2Var2.m = yo2Var2 == this.r;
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
            cameraView2.unlistenDraw(new vo2(this, b));
            cm.E2(this.d);
            this.d = null;
            p();
        }
        this.d = cameraView;
        if (cameraView != null) {
            addView(cameraView, zdf.e(-1, -1, v18.D1));
        }
        CameraView cameraView3 = this.d;
        if (cameraView3 != null) {
            cameraView3.unlistenDraw(new vo2(this, b));
        }
        this.d = cameraView;
        if (cameraView != null) {
            cameraView.listenDraw(new vo2(this, b));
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
                vo2 vo2Var = this.A0;
                cm.r(vo2Var);
                vo2Var.run();
            }
        }
    }

    public void setPreview(boolean z) {
        if (this.r0 != z) {
            this.r0 = z;
            ArrayList arrayList = this.h;
            int i = 0;
            if (z) {
                tn0 tn0Var = this.K;
                if (tn0Var != null) {
                    tn0Var.d();
                }
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ((yo2) arrayList.get(i2)).a = i2;
                }
            }
            this.t0 = false;
            this.y0 = 0L;
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                yo2 yo2Var = (yo2) obj;
                xo2 xo2Var = yo2Var.d;
                if (xo2Var != null) {
                    xo2Var.setAudioEnabled(z, true);
                    if (!z || this.u0) {
                        yo2Var.d.play();
                    } else {
                        yo2Var.d.pause();
                    }
                }
            }
            vo2 vo2Var = this.A0;
            cm.r(vo2Var);
            if (z) {
                this.s0 = System.currentTimeMillis();
                cm.g3(vo2Var, (long) (1000.0f / cm.r));
            }
        }
    }

    public void setPreviewView(f29 f29Var) {
        this.w0 = f29Var;
    }

    public void setResetState(Runnable runnable) {
        this.q0 = runnable;
    }

    @Override // x56
    public /* bridge */ /* synthetic */ void setScrimHidden(boolean z) {
        nk4.b(this, z);
    }

    public void setTimelineView(fbc fbcVar) {
        this.v0 = fbcVar;
    }
}
