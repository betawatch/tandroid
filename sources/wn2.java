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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public abstract class wn2 extends FrameLayout implements p06 {
    public final int E;
    public final LinearGradient F;
    public final Matrix G;
    public final cn0 H;
    public final sn2 I;
    public final gn J;
    public final gn[] K;
    public final gn L;
    public final float[] M;
    public final float[] N;
    public Object O;
    public Object P;
    public final RectF Q;
    private final Path R;
    public Drawable S;
    public boolean T;
    public Runnable U;
    public boolean V;
    public float W;
    public final FrameLayout a;
    public float a0;
    public final s83 b;
    public float b0;
    public final o79 c;
    public float c0;
    public CameraView d;
    public float d0;
    public Object e;
    public float e0;
    public mn2 f;
    public boolean f0;
    public boolean g0;
    public final ArrayList h;
    public vn2 h0;
    public vn2 i0;
    public sn2 j0;
    public vn2 k0;
    public boolean l0;
    public Runnable m0;
    public final ArrayList n;
    public Runnable n0;
    public boolean o0;
    public long p0;
    public boolean q0;
    public vn2 r;
    public boolean r0;
    public vn2 s;
    public k2c s0;
    public gv8 t0;
    public boolean u0;
    public long v0;
    public final Paint w;
    public boolean w0;
    private final Path x;
    public final sn2 x0;
    public final float[] y;

    public wn2(Activity activity, cn0 cn0Var, FrameLayout frameLayout, s83 s83Var) {
        super(activity);
        this.c = new o79(new sn2(this, (byte) 1));
        this.f = new mn2(".");
        ArrayList arrayList = new ArrayList();
        this.h = arrayList;
        this.n = new ArrayList();
        Paint paint = new Paint(1);
        this.w = paint;
        this.x = new Path();
        this.y = new float[8];
        this.I = new sn2(this, (byte) 2);
        f73 f73Var = f73.h;
        this.J = new gn(this, 0L, 320L, f73Var);
        this.K = new gn[]{new gn(this, 0L, 320L, f73Var), new gn(this, 0L, 320L, f73Var), new gn(this, 0L, 320L, f73Var), new gn(this, 0L, 320L, f73Var), new gn(this, 0L, 320L, f73Var)};
        this.L = new gn(this, 0L, 320L, f73Var);
        this.M = new float[5];
        this.N = new float[5];
        this.Q = new RectF();
        this.R = new Path();
        this.T = true;
        this.r0 = true;
        this.u0 = true;
        this.x0 = new sn2(this, (byte) 3);
        this.H = cn0Var;
        this.a = frameLayout;
        this.b = s83Var;
        setBackgroundColor(-14737633);
        vn2 vn2Var = new vn2(this);
        vn2Var.b((ln2) this.f.e.get(0), false);
        vn2Var.m = true;
        if (this.l0) {
            vn2Var.c.I();
        }
        arrayList.add(vn2Var);
        this.r = vn2Var;
        this.s = null;
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-1);
        paint.setStrokeWidth(bm.M(8.0f));
        int M = bm.M(300.0f);
        this.E = M;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, M, 0.0f, new int[]{0, -1, -1, 0}, new float[]{0.0f, 0.2f, 0.8f, 1.0f}, Shader.TileMode.CLAMP);
        this.F = linearGradient;
        this.G = new Matrix();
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
            canvas.drawColor(vxb.p1(drawable.getAlpha() * f, -16777216));
        }
        canvas.restore();
    }

    public final boolean a() {
        if (this.h0 == null) {
            return false;
        }
        this.h0 = null;
        this.f0 = false;
        invalidate();
        sn2 sn2Var = this.j0;
        if (sn2Var == null) {
            return true;
        }
        bm.r(sn2Var);
        this.j0 = null;
        return true;
    }

    public final void b() {
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((vn2) obj).a(null);
        }
        q();
    }

    @Override // p06
    public final void d(RectF rectF) {
        vn2 vn2Var = this.k0;
        if (vn2Var == null) {
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            return;
        }
        ln2 ln2Var = vn2Var.h;
        mn2 mn2Var = ln2Var.a;
        int i = ln2Var.b;
        int i2 = ln2Var.c;
        float f = mn2Var.c;
        float e = this.K[i2].e(false, mn2Var.d[i2]);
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
        cn0 cn0Var;
        vn2 vn2Var;
        int i;
        if (this.O == null || Build.VERSION.SDK_INT < 29 || !canvas.isHardwareAccelerated()) {
            canvas2 = canvas;
        } else {
            RenderNode f5 = ao0.f(this.O);
            f5.setPosition(0, 0, getWidth(), getHeight());
            canvas2 = f5.beginRecording();
        }
        super.dispatchDraw(canvas2);
        boolean i2 = i();
        gn gnVar = this.J;
        gn[] gnVarArr = this.K;
        float f6 = 0.0f;
        if (!i2 && !this.g0 && !this.f0) {
            float f7 = gnVar.c;
            mn2 mn2Var = this.f;
            if (f7 == mn2Var.c && gnVarArr[0].c == mn2Var.d[0]) {
                o79 o79Var = this.c;
                if (!o79Var.b && o79Var.d.c <= 0.0f) {
                    setCameraNeedsBlur(false);
                    h(canvas);
                    return;
                }
            }
        }
        if (this.o0) {
            setCameraNeedsBlur(false);
        }
        canvas2.drawColor(-14737633);
        float d2 = this.L.d(this.f0);
        float e = gnVar.e(false, this.f.c);
        int i3 = 0;
        while (true) {
            double d3 = i3;
            d = e;
            double ceil = Math.ceil(d);
            fArr = this.N;
            fArr2 = this.M;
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
            if (i4 >= gnVarArr.length) {
                break;
            }
            gnVarArr[i4].e(false, 1.0f);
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
            rectF = this.Q;
            if (i5 >= size) {
                break;
            }
            vn2 vn2Var2 = (vn2) arrayList.get(i5);
            ln2 ln2Var = vn2Var2.h;
            int i6 = ln2Var.c;
            float f9 = d2;
            int i7 = ln2Var.b;
            float f10 = e;
            gn[] gnVarArr2 = gnVarArr;
            float e2 = gnVarArr[i6].e(false, ln2Var.a.d[i6]);
            if (this.g0 || this.f0) {
                i = i6;
                bm.Y1(vn2Var2.l, vn2Var2.j, vn2Var2.k, rectF);
            } else {
                i = i6;
                rectF.set((getMeasuredWidth() / e2) * i7, (getMeasuredHeight() / f10) * i6, (getMeasuredWidth() / e2) * (i7 + 1), (getMeasuredHeight() / f10) * (i + 1));
            }
            fArr2[i] = Math.min(fArr2[i], rectF.left);
            fArr[i] = Math.max(fArr[i], rectF.right);
            f8 = Math.max(f8, rectF.bottom);
            if (f9 <= f3 || vn2Var2 != this.i0) {
                if (this.o0 && vn2Var2.d != null) {
                    z = true;
                }
                f(canvas2, rectF, vn2Var2);
            }
            i5++;
            f = f2;
            f6 = f3;
            d2 = f9;
            e = f10;
            gnVarArr = gnVarArr2;
        }
        float f11 = d2;
        float f12 = e;
        gn[] gnVarArr3 = gnVarArr;
        int i8 = 0;
        while (true) {
            ArrayList arrayList2 = this.n;
            if (i8 >= arrayList2.size()) {
                break;
            }
            vn2 vn2Var3 = (vn2) arrayList2.get(i8);
            ln2 ln2Var2 = vn2Var3.h;
            int i9 = ln2Var2.c;
            int i10 = ln2Var2.b;
            int i11 = i8;
            float e3 = gnVarArr3[i9].e(false, i9 >= this.f.d.length ? f2 : r13[i9]);
            rectF.set((getMeasuredWidth() / e3) * i10, (getMeasuredHeight() / f12) * i9, (getMeasuredWidth() / e3) * (i10 + 1), (i9 + 1) * (getMeasuredHeight() / f12));
            fArr2[i9] = Math.min(fArr2[i9], rectF.left);
            fArr[i9] = Math.max(fArr[i9], rectF.right);
            f8 = Math.max(f8, rectF.bottom);
            if (this.o0 && vn2Var3.d != null) {
                z = true;
            }
            f(canvas2, rectF, vn2Var3);
            i8 = i11 + 1;
        }
        if (this.f0) {
            f4 = f3;
        } else {
            int i12 = 0;
            while (i12 < Math.ceil(d)) {
                if (fArr2[i12] >= f3) {
                    rectF.set(f3, (getMeasuredHeight() / f12) * i12, fArr2[i12], (getMeasuredHeight() / f12) * (i12 + 1));
                    f(canvas2, rectF, null);
                }
                if (fArr[i12] < getMeasuredWidth()) {
                    rectF.set(fArr[i12], (getMeasuredHeight() / f12) * i12, getMeasuredWidth(), (getMeasuredHeight() / f12) * (i12 + 1));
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
        if (f11 > f4 && (vn2Var = this.i0) != null) {
            ln2 ln2Var3 = vn2Var.h;
            int i13 = ln2Var3.c;
            int i14 = ln2Var3.b;
            float e4 = gnVarArr3[i13].e(false, this.f.d[i13]);
            if (this.f0) {
                bm.Y1(vn2Var.l, vn2Var.j, vn2Var.k, rectF);
            } else {
                rectF.set((getMeasuredWidth() / e4) * i14, (getMeasuredHeight() / f12) * i13, (getMeasuredWidth() / e4) * (i14 + 1), (getMeasuredHeight() / f12) * (i13 + 1));
            }
            canvas2.save();
            canvas2.translate(bm.U1(this.b0, this.d0, vn2Var.l) * f11, bm.U1(this.c0, this.e0, vn2Var.l) * f11);
            f(canvas2, rectF, vn2Var);
            canvas2.restore();
        }
        for (int i15 = 0; i15 < arrayList.size(); i15++) {
            vn2 vn2Var4 = (vn2) arrayList.get(i15);
            ln2 ln2Var4 = vn2Var4.h;
            float e5 = vn2Var4.b.e(false, 0.0f);
            if (e5 > 0.0f) {
                int i16 = ln2Var4.c;
                int i17 = ln2Var4.c;
                int i18 = ln2Var4.b;
                float e6 = gnVarArr3[i16].e(false, ln2Var4.a.d[i16]);
                if (this.g0 || this.f0) {
                    bm.Y1(vn2Var4.l, vn2Var4.j, vn2Var4.k, rectF);
                } else {
                    rectF.set((getMeasuredWidth() / e6) * i18, (getMeasuredHeight() / f12) * i17, (getMeasuredWidth() / e6) * (i18 + 1), (getMeasuredHeight() / f12) * (i17 + 1));
                }
                RectF rectF2 = bm.P;
                rectF2.set(rectF);
                rectF2.inset(bm.M(4.0f), bm.M(4.0f));
                Matrix matrix = this.G;
                matrix.reset();
                float f13 = rectF.left;
                int i19 = this.E;
                matrix.postTranslate(bm.U1(((float) Math.sqrt((i19 * i19) << 1)) * (-1.4f), (float) Math.sqrt((rectF.height() * rectF.height()) + (rectF.width() * rectF.width())), f2 - e5) + f13, 0.0f);
                matrix.postRotate(-25.0f);
                this.F.setLocalMatrix(matrix);
                Paint paint = this.w;
                paint.setAlpha(ov7.d4);
                this.x.rewind();
                ln2 ln2Var5 = vn2Var4.h;
                float M = (ln2Var5.b == 0 && ln2Var5.c == 0) ? bm.M(8.0f) : 0.0f;
                float[] fArr3 = this.y;
                fArr3[1] = M;
                fArr3[0] = M;
                ln2 ln2Var6 = vn2Var4.h;
                float M2 = (ln2Var6.b == ln2Var6.a.b + (-1) && ln2Var6.c == 0) ? bm.M(8.0f) : 0.0f;
                fArr3[2] = M2;
                fArr3[1] = M2;
                ln2 ln2Var7 = vn2Var4.h;
                int i20 = ln2Var7.b;
                mn2 mn2Var2 = ln2Var7.a;
                float M3 = (i20 == mn2Var2.b + (-1) && ln2Var7.c == mn2Var2.c + (-1)) ? bm.M(8.0f) : 0.0f;
                fArr3[4] = M3;
                fArr3[3] = M3;
                ln2 ln2Var8 = vn2Var4.h;
                float M4 = (ln2Var8.b == 0 && ln2Var8.c == ln2Var8.a.c + (-1)) ? bm.M(8.0f) : 0.0f;
                fArr3[6] = M4;
                fArr3[5] = M4;
                this.x.addRoundRect(rectF2, fArr3, Path.Direction.CW);
                canvas2.drawPath(this.x, paint);
            }
        }
        if (z && (cn0Var = this.H) != null) {
            cn0Var.d();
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
        gn[] gnVarArr;
        RectF rectF;
        boolean z;
        vn2 vn2Var;
        sn2 sn2Var;
        if (!i() || this.o0) {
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
        gn gnVar = this.J;
        float f = gnVar.c;
        int i = 0;
        while (true) {
            arrayList = this.h;
            int size = arrayList.size();
            gnVarArr = this.K;
            rectF = this.Q;
            if (i >= size) {
                z = z2;
                vn2Var = null;
                break;
            }
            vn2Var = (vn2) arrayList.get(i);
            ln2 ln2Var = vn2Var.h;
            int i2 = ln2Var.c;
            int i3 = ln2Var.b;
            float f2 = gnVarArr[i2].c;
            z = z2;
            rectF.set((getMeasuredWidth() / f2) * i3, (getMeasuredHeight() / f) * i2, (getMeasuredWidth() / f2) * (i3 + 1), (getMeasuredHeight() / f) * (i2 + 1));
            if (rectF.contains(x, y)) {
                break;
            }
            i++;
            z2 = z;
        }
        if (motionEvent.getAction() == 0) {
            this.W = motionEvent.getX();
            this.a0 = motionEvent.getY();
            byte b = 0;
            this.f0 = false;
            this.d0 = 0.0f;
            this.b0 = 0.0f;
            this.e0 = 0.0f;
            this.c0 = 0.0f;
            this.h0 = vn2Var;
            if (vn2Var != null) {
                sn2 sn2Var2 = new sn2(this, b);
                this.j0 = sn2Var2;
                bm.g3(sn2Var2, ViewConfiguration.getLongPressTimeout());
            }
        } else if (motionEvent.getAction() == 2) {
            if (b4f.a(motionEvent.getX(), motionEvent.getY(), this.W, this.a0) > bm.e * 1.2f && (sn2Var = this.j0) != null) {
                bm.r(sn2Var);
                this.j0 = null;
            }
            if (!this.f0 && getFilledProgress() >= 1.0f && this.h0 != null && vn2Var != null && b4f.a(motionEvent.getX(), motionEvent.getY(), this.W, this.a0) > bm.e * 1.2f) {
                this.f0 = z;
                this.i0 = this.h0;
                this.d0 = 0.0f;
                this.b0 = 0.0f;
                this.e0 = 0.0f;
                this.c0 = 0.0f;
                invalidate();
                sn2 sn2Var3 = this.j0;
                if (sn2Var3 != null) {
                    bm.r(sn2Var3);
                    this.j0 = null;
                }
            } else if (this.f0 && this.i0 != null) {
                float x2 = motionEvent.getX();
                float y2 = motionEvent.getY();
                float f3 = gnVar.c;
                int i4 = 0;
                while (true) {
                    if (i4 >= arrayList.size()) {
                        i4 = -1;
                        break;
                    }
                    ln2 ln2Var2 = ((vn2) arrayList.get(i4)).h;
                    int i5 = ln2Var2.c;
                    int i6 = ln2Var2.b;
                    float f4 = gnVarArr[i5].c;
                    rectF.set((getMeasuredWidth() / f4) * i6, (getMeasuredHeight() / f3) * i5, (getMeasuredWidth() / f4) * (i6 + 1), (getMeasuredHeight() / f3) * (i5 + 1));
                    if (rectF.contains(x2, y2)) {
                        break;
                    }
                    i4++;
                }
                int indexOf = arrayList.indexOf(this.i0);
                if (i4 >= 0 && indexOf >= 0 && i4 != indexOf) {
                    Collections.swap(arrayList, indexOf, i4);
                    o(this.f);
                    this.g0 = true;
                    invalidate();
                    float f5 = this.f.c;
                    ln2 ln2Var3 = this.i0.h;
                    int i7 = ln2Var3.c;
                    int i8 = ln2Var3.b;
                    float f6 = gnVarArr[i7].c;
                    rectF.set((getMeasuredWidth() / f6) * i8, (getMeasuredHeight() / f5) * i7, (getMeasuredWidth() / f6) * (i8 + 1), (getMeasuredHeight() / f5) * (i7 + 1));
                    this.b0 = this.d0;
                    this.c0 = this.e0;
                    this.W = rectF.centerX();
                    this.a0 = rectF.centerY();
                }
                this.d0 = motionEvent.getX() - this.W;
                this.e0 = motionEvent.getY() - this.a0;
                invalidate();
            } else if (this.h0 != vn2Var) {
                this.h0 = null;
                sn2 sn2Var4 = this.j0;
                if (sn2Var4 != null) {
                    bm.r(sn2Var4);
                    this.j0 = null;
                    return true;
                }
            }
        } else {
            boolean z3 = z;
            if (motionEvent.getAction() == z3) {
                if (this.h0 != null) {
                    this.h0 = null;
                    this.f0 = false;
                    invalidate();
                    sn2 sn2Var5 = this.j0;
                    if (sn2Var5 == null) {
                        return z3;
                    }
                    bm.r(sn2Var5);
                    this.j0 = null;
                    return z3;
                }
            } else if (motionEvent.getAction() == 3) {
            }
        }
        return this.h0 != null || super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.d && bm.n0) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // p06
    public final void e(Canvas canvas, float f) {
        vn2 vn2Var = this.k0;
        if (vn2Var != null) {
            ln2 ln2Var = vn2Var.h;
            mn2 mn2Var = ln2Var.a;
            int i = ln2Var.b;
            int i2 = ln2Var.c;
            float f2 = mn2Var.c;
            float e = this.K[i2].e(false, mn2Var.d[i2]);
            float measuredWidth = (getMeasuredWidth() / e) * i;
            float measuredHeight = (getMeasuredHeight() / f2) * i2;
            float measuredWidth2 = (getMeasuredWidth() / e) * (i + 1);
            float measuredHeight2 = (getMeasuredHeight() / f2) * (i2 + 1);
            RectF rectF = this.Q;
            rectF.set(measuredWidth, measuredHeight, measuredWidth2, measuredHeight2);
            f(canvas, rectF, this.k0);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0095, code lost:
    
        if (r10.m == false) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(Canvas canvas, RectF rectF, vn2 vn2Var) {
        boolean z;
        ImageView imageView;
        CameraView cameraView;
        if (bm.n0 && vn2Var == this.k0) {
            return;
        }
        if (vn2Var == this.i0) {
            gn gnVar = this.L;
            if (gnVar.c > 0.0f) {
                canvas.save();
                this.R.rewind();
                RectF rectF2 = bm.P;
                rectF2.set(rectF);
                rectF2.inset(bm.M(10.0f) * gnVar.c, bm.M(10.0f) * gnVar.c);
                float M = bm.M(12.0f) * gnVar.c;
                this.R.addRoundRect(rectF2, M, M, Path.Direction.CW);
                canvas.clipPath(this.R);
                z = true;
                if (vn2Var != null) {
                    ImageReceiver imageReceiver = vn2Var.c;
                    if (vn2Var.n != null) {
                        TextureView textureView = vn2Var.e;
                        if (textureView == null || !vn2Var.f) {
                            imageReceiver.i0(rectF.left, rectF.top, rectF.width(), rectF.height());
                            if (!imageReceiver.h(canvas, null)) {
                                CameraView cameraView2 = this.d;
                                if (cameraView2 == null && this.T) {
                                    c(canvas, this.S, rectF, 0.0f);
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
                if (!bm.n0) {
                    setCameraNeedsBlur(!this.o0);
                    if (this.e == null || Build.VERSION.SDK_INT < 29 || !canvas.isHardwareAccelerated()) {
                        g(0.75f, canvas, rectF, this.d);
                    } else {
                        RenderNode f = ao0.f(this.e);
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
                if (cameraView == null || !this.T) {
                    g((vn2Var == null && vn2Var.m) ? 0.0f : 0.4f, canvas, rectF, cameraView);
                } else {
                    c(canvas, this.S, rectF, (vn2Var == null || !vn2Var.m) ? 0.4f : 0.0f);
                }
                if (z) {
                }
            }
        }
        z = false;
        if (vn2Var != null) {
        }
        if (!bm.n0) {
        }
        cameraView = this.d;
        if (cameraView == null) {
        }
        g((vn2Var == null && vn2Var.m) ? 0.0f : 0.4f, canvas, rectF, cameraView);
        if (z) {
        }
    }

    public final void g(float f, Canvas canvas, RectF rectF, View view) {
        o79 o79Var;
        Bitmap bitmap;
        if (view != null) {
            float max = Math.max(rectF.width() / view.getWidth(), rectF.height() / view.getHeight());
            canvas.save();
            canvas.translate(rectF.centerX(), rectF.centerY());
            canvas.clipRect((-rectF.width()) / 2.0f, (-rectF.height()) / 2.0f, rectF.width() / 2.0f, rectF.height() / 2.0f);
            canvas.scale(max, max);
            canvas.translate((-view.getWidth()) / 2.0f, (-view.getHeight()) / 2.0f);
            if (bm.n0) {
                TextureView textureView = view instanceof TextureView ? (TextureView) view : view instanceof CameraView ? ((CameraView) view).getTextureView() : null;
                if (textureView != null && (bitmap = textureView.getBitmap()) != null) {
                    canvas.scale(view.getWidth() / bitmap.getWidth(), view.getHeight() / bitmap.getHeight());
                    canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                }
            } else {
                view.draw(canvas);
            }
            if (f > 0.0f) {
                canvas.drawColor(vxb.p1(view.getAlpha() * f, -16777216));
            }
            canvas.restore();
            if (view != this.d || (o79Var = this.c) == null) {
                return;
            }
            o79Var.a(canvas, rectF);
        }
    }

    public Object getBlurRenderNode() {
        Shader.TileMode tileMode;
        if (this.O == null && Build.VERSION.SDK_INT >= 31) {
            this.O = new RenderNode("CameraViewRenderNode");
            RenderNode renderNode = new RenderNode("CameraViewRenderNodeBlur");
            this.P = renderNode;
            float M = bm.M(32.0f);
            float M2 = bm.M(32.0f);
            tileMode = Shader.TileMode.DECAL;
            renderNode.setRenderEffect(RenderEffect.createBlurEffect(M, M2, tileMode));
        }
        return this.P;
    }

    public ArrayList<whb> getContent() {
        ArrayList<whb> arrayList = new ArrayList<>();
        ArrayList arrayList2 = this.h;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            whb whbVar = ((vn2) obj).n;
            if (whbVar != null) {
                arrayList.add(whbVar);
            }
        }
        return arrayList;
    }

    public vn2 getCurrent() {
        return this.r;
    }

    public long getDuration() {
        vn2 mainPart;
        whb whbVar;
        if (!this.o0 || (mainPart = getMainPart()) == null || (whbVar = mainPart.n) == null) {
            return 1L;
        }
        return Math.max(Math.min((long) ((whbVar.W - whbVar.V) * whbVar.h0), 59500L), 1L);
    }

    public int getFilledCount() {
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i >= arrayList.size()) {
                return i2;
            }
            if (((vn2) arrayList.get(i)).n != null) {
                i2++;
            }
            i++;
        }
    }

    public float getFilledProgress() {
        return getFilledCount() / getTotalCount();
    }

    public mn2 getLayout() {
        return this.f;
    }

    public vn2 getMainPart() {
        vn2 vn2Var = null;
        if (!this.o0) {
            return null;
        }
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        int i = 0;
        long j = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            vn2 vn2Var2 = (vn2) obj;
            whb whbVar = vn2Var2.n;
            if (whbVar != null && whbVar.K) {
                long j2 = whbVar.h0;
                un2 un2Var = vn2Var2.d;
                if (un2Var != null && un2Var.getDuration() > 0) {
                    j2 = vn2Var2.d.getDuration();
                }
                if (j2 > j) {
                    vn2Var = vn2Var2;
                    j = j2;
                }
            }
        }
        return vn2Var;
    }

    public vn2 getNext() {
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
            i = go4.g(((vn2) arrayList2.get(i)).a, i, 1, arrayList);
        }
    }

    public long getPosition() {
        if (!this.o0) {
            return 0L;
        }
        if (!this.r0) {
            return this.v0;
        }
        long currentTimeMillis = System.currentTimeMillis();
        long j = currentTimeMillis - this.p0;
        if (j > getDuration()) {
            this.p0 = currentTimeMillis - (j % getDuration());
        }
        return j;
    }

    public long getPositionWithOffset() {
        long j = 0;
        if (!this.o0) {
            return 0L;
        }
        getPosition();
        vn2 mainPart = getMainPart();
        if (mainPart != null) {
            whb whbVar = mainPart.n;
            j = whbVar.X + ((long) (whbVar.V * whbVar.h0));
        }
        return getPosition() + j;
    }

    public int getTotalCount() {
        return this.h.size();
    }

    public final void h(Canvas canvas) {
        if (this.O == null || Build.VERSION.SDK_INT < 29 || !canvas.isHardwareAccelerated()) {
            return;
        }
        RenderNode f = ao0.f(this.O);
        f.endRecording();
        canvas.drawRenderNode(f);
        Object obj = this.P;
        if (obj != null) {
            RenderNode f2 = ao0.f(obj);
            f2.setPosition(0, 0, getWidth(), getHeight());
            f2.beginRecording().drawRenderNode(f);
            f2.endRecording();
        }
    }

    public final boolean i() {
        return this.f.e.size() > 1;
    }

    public final void j(RectF rectF, ln2 ln2Var) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (measuredWidth <= 0 || measuredHeight <= 0) {
            Point point = bm.q;
            measuredWidth = point.x;
            measuredHeight = point.y;
        }
        int[] iArr = ln2Var.a.d;
        int i = ln2Var.c;
        float f = measuredWidth / iArr[i];
        float f2 = measuredHeight / r1.c;
        rectF.set(ln2Var.b * f, i * f2, f * (r6 + 1), f2 * (i + 1));
    }

    public final void k(RectF rectF, ln2 ln2Var) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (measuredWidth <= 0 || measuredHeight <= 0) {
            Point point = bm.q;
            int i = point.x;
            measuredHeight = point.y;
            measuredWidth = i;
        }
        j(rectF, ln2Var);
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

    public final boolean l(whb whbVar) {
        if (whbVar.K) {
            ArrayList arrayList = this.h;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                Object obj = arrayList.get(i);
                i++;
                whb whbVar2 = ((vn2) obj).n;
                if (whbVar2 != null && whbVar2.K && whbVar2.P > 0.0f) {
                    whbVar.P = 0.0f;
                    break;
                }
            }
        }
        vn2 vn2Var = this.r;
        if (vn2Var != null) {
            vn2Var.a(whbVar);
        }
        q();
        requestLayout();
        return this.r == null;
    }

    public final void m(long j, boolean z) {
        if (this.o0) {
            long k = Utilities.k(j, getDuration(), 0L);
            if (!this.r0) {
                this.v0 = k;
            }
            this.p0 = System.currentTimeMillis() - k;
            this.q0 = z;
            if (this.o0) {
                sn2 sn2Var = this.x0;
                bm.r(sn2Var);
                sn2Var.run();
            }
        }
    }

    public final void n(whb whbVar) {
        if (whbVar == null || whbVar.T == null) {
            b();
            return;
        }
        o(whbVar.S);
        int i = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i >= arrayList.size()) {
                return;
            }
            ((vn2) arrayList.get(i)).a((whb) whbVar.T.get(i));
            i++;
        }
    }

    public final void o(mn2 mn2Var) {
        if (mn2Var == null) {
            mn2Var = new mn2(".");
        }
        ArrayList arrayList = mn2Var.e;
        this.f = mn2Var;
        sn2 sn2Var = this.I;
        bm.r(sn2Var);
        int i = 0;
        while (true) {
            int size = arrayList.size();
            ArrayList arrayList2 = this.h;
            if (i >= Math.max(size, arrayList2.size())) {
                q();
                invalidate();
                bm.g3(sn2Var, 360L);
                return;
            }
            ln2 ln2Var = i < arrayList.size() ? (ln2) arrayList.get(i) : null;
            vn2 vn2Var = i < arrayList2.size() ? (vn2) arrayList2.get(i) : null;
            if (vn2Var == null && ln2Var != null) {
                vn2 vn2Var2 = new vn2(this);
                if (this.l0) {
                    vn2Var2.c.I();
                }
                vn2Var2.b(ln2Var, true);
                arrayList2.add(vn2Var2);
            } else if (ln2Var != null) {
                vn2Var.b(ln2Var, true);
            } else if (vn2Var != null) {
                this.n.add(vn2Var);
                arrayList2.remove(vn2Var);
                vn2Var.b(null, true);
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
                this.l0 = true;
                return;
            } else {
                ((vn2) arrayList.get(i)).c.I();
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
                this.l0 = false;
                bm.r(this.x0);
                return;
            } else {
                ((vn2) arrayList.get(i)).c.K();
                i++;
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        vn2 vn2Var;
        whb whbVar;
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
                        vn2Var = null;
                        break;
                    } else {
                        if (childAt == ((vn2) arrayList.get(i6)).e) {
                            vn2Var = (vn2) arrayList.get(i6);
                            break;
                        }
                        i6++;
                    }
                }
                if (vn2Var == null || (whbVar = vn2Var.n) == null || (i3 = whbVar.k0) <= 0 || (i4 = whbVar.l0) <= 0) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                } else {
                    if (whbVar.Q % 90 == 1) {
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
        boolean z = cameraView != null && this.V;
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
            vn2 vn2Var = (vn2) arrayList.get(i);
            if (vn2Var.n == null) {
                if (this.r != null) {
                    this.s = vn2Var;
                    break;
                }
                this.r = vn2Var;
            }
            i++;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            vn2 vn2Var2 = (vn2) arrayList.get(i2);
            vn2Var2.m = vn2Var2 == this.r;
        }
    }

    public void setCameraNeedsBlur(boolean z) {
        if (this.V == z) {
            return;
        }
        this.V = z;
        p();
    }

    public void setCameraThumb(Drawable drawable) {
        this.S = drawable;
        invalidate();
    }

    public void setCameraThumbVisible(boolean z) {
        this.T = z;
        invalidate();
    }

    public void setCameraView(CameraView cameraView) {
        CameraView cameraView2 = this.d;
        byte b = 1;
        if (cameraView2 != cameraView && cameraView2 != null) {
            cameraView2.unlistenDraw(new sn2(this, b));
            bm.E2(this.d);
            this.d = null;
            p();
        }
        this.d = cameraView;
        if (cameraView != null) {
            addView(cameraView, x2f.e(-1, -1, ov7.D1));
        }
        CameraView cameraView3 = this.d;
        if (cameraView3 != null) {
            cameraView3.unlistenDraw(new sn2(this, b));
        }
        this.d = cameraView;
        if (cameraView != null) {
            cameraView.listenDraw(new sn2(this, b));
        }
        p();
        invalidate();
    }

    public void setCancelGestures(Runnable runnable) {
        this.m0 = runnable;
    }

    public void setMuted(boolean z) {
        if (this.w0 == z) {
            return;
        }
        this.w0 = z;
    }

    public void setOnCameraThumbClick(Runnable runnable) {
        this.U = runnable;
    }

    public void setPlaying(boolean z) {
        boolean z2 = this.u0;
        this.u0 = true;
        if (this.r0 != z) {
            this.r0 = z;
            if (!z) {
                this.v0 = getPosition();
            } else if (z2) {
                m(this.v0, false);
            } else {
                this.q0 = false;
            }
            if (this.o0) {
                sn2 sn2Var = this.x0;
                bm.r(sn2Var);
                sn2Var.run();
            }
        }
    }

    public void setPreview(boolean z) {
        if (this.o0 != z) {
            this.o0 = z;
            ArrayList arrayList = this.h;
            int i = 0;
            if (z) {
                cn0 cn0Var = this.H;
                if (cn0Var != null) {
                    cn0Var.d();
                }
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ((vn2) arrayList.get(i2)).a = i2;
                }
            }
            this.q0 = false;
            this.v0 = 0L;
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                vn2 vn2Var = (vn2) obj;
                un2 un2Var = vn2Var.d;
                if (un2Var != null) {
                    un2Var.setAudioEnabled(z, true);
                    if (!z || this.r0) {
                        vn2Var.d.play();
                    } else {
                        vn2Var.d.pause();
                    }
                }
            }
            sn2 sn2Var = this.x0;
            bm.r(sn2Var);
            if (z) {
                this.p0 = System.currentTimeMillis();
                bm.g3(sn2Var, (long) (1000.0f / bm.r));
            }
        }
    }

    public void setPreviewView(gv8 gv8Var) {
        this.t0 = gv8Var;
    }

    public void setResetState(Runnable runnable) {
        this.n0 = runnable;
    }

    @Override // p06
    public /* bridge */ /* synthetic */ void setScrimHidden(boolean z) {
        go4.a(this, z);
    }

    public void setTimelineView(k2c k2cVar) {
        this.s0 = k2cVar;
    }
}
