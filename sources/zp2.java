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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public abstract class zp2 extends FrameLayout implements c76 {
    public final vp2 A0;
    public final int H;
    public final LinearGradient I;
    public final Matrix J;
    public final so0 K;
    public final vp2 L;
    public final io M;
    public final io[] N;
    public final io O;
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
    public final ab3 b;
    public boolean b0;
    public final hf9 c;
    public float c0;
    public CameraView d;
    public float d0;
    public Object e;
    public float e0;
    public pp2 f;
    public float f0;
    public float g0;
    public final ArrayList h;
    public float h0;
    public boolean i0;
    public boolean j0;
    public yp2 k0;
    public yp2 l0;
    public vp2 m0;
    public final ArrayList n;
    public yp2 n0;
    public boolean o0;
    public Runnable p0;
    public Runnable q0;
    public yp2 r;
    public boolean r0;
    public yp2 s;
    public long s0;
    public boolean t0;
    public boolean u0;
    public acc v0;
    public final Paint w;
    public s29 w0;
    private final Path x;
    public boolean x0;
    public final float[] y;
    public long y0;
    public boolean z0;

    public zp2(Activity activity, so0 so0Var, FrameLayout frameLayout, ab3 ab3Var) {
        super(activity);
        this.c = new hf9(new vp2(this, (byte) 1));
        this.f = new pp2(".");
        ArrayList arrayList = new ArrayList();
        this.h = arrayList;
        this.n = new ArrayList();
        Paint paint = new Paint(1);
        this.w = paint;
        this.x = new Path();
        this.y = new float[8];
        this.L = new vp2(this, (byte) 2);
        k93 k93Var = k93.h;
        this.M = new io(this, 0L, 320L, k93Var);
        this.N = new io[]{new io(this, 0L, 320L, k93Var), new io(this, 0L, 320L, k93Var), new io(this, 0L, 320L, k93Var), new io(this, 0L, 320L, k93Var), new io(this, 0L, 320L, k93Var)};
        this.O = new io(this, 0L, 320L, k93Var);
        this.P = new float[5];
        this.Q = new float[5];
        this.T = new RectF();
        this.U = new Path();
        this.W = true;
        this.u0 = true;
        this.x0 = true;
        this.A0 = new vp2(this, (byte) 3);
        this.K = so0Var;
        this.a = frameLayout;
        this.b = ab3Var;
        setBackgroundColor(-14737633);
        yp2 yp2Var = new yp2(this);
        yp2Var.b((op2) this.f.e.get(0), false);
        yp2Var.m = true;
        if (this.o0) {
            yp2Var.c.H();
        }
        arrayList.add(yp2Var);
        this.r = yp2Var;
        this.s = null;
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-1);
        paint.setStrokeWidth(cn.M(8.0f));
        int M = cn.M(300.0f);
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
            canvas.drawColor(d7c.q1(drawable.getAlpha() * f, -16777216));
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
        vp2 vp2Var = this.m0;
        if (vp2Var == null) {
            return true;
        }
        cn.r(vp2Var);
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
            ((yp2) obj).a(null);
        }
        q();
    }

    @Override // c76
    public final void d(RectF rectF) {
        yp2 yp2Var = this.n0;
        if (yp2Var == null) {
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            return;
        }
        op2 op2Var = yp2Var.h;
        pp2 pp2Var = op2Var.a;
        int i = op2Var.b;
        int i2 = op2Var.c;
        float f = pp2Var.c;
        float f2 = this.N[i2].f(false, pp2Var.d[i2]);
        rectF.set((getMeasuredWidth() / f2) * i, (getMeasuredHeight() / f) * i2, (getMeasuredWidth() / f2) * (i + 1), (getMeasuredHeight() / f) * (i2 + 1));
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
        so0 so0Var;
        yp2 yp2Var;
        int i;
        if (this.R == null || Build.VERSION.SDK_INT < 29 || !canvas.isHardwareAccelerated()) {
            canvas2 = canvas;
        } else {
            RenderNode f5 = oo0.f(this.R);
            f5.setPosition(0, 0, getWidth(), getHeight());
            canvas2 = f5.beginRecording();
        }
        super.dispatchDraw(canvas2);
        boolean i2 = i();
        io ioVar = this.M;
        io[] ioVarArr = this.N;
        float f6 = 0.0f;
        if (!i2 && !this.j0 && !this.i0) {
            float f7 = ioVar.c;
            pp2 pp2Var = this.f;
            if (f7 == pp2Var.c && ioVarArr[0].c == pp2Var.d[0]) {
                hf9 hf9Var = this.c;
                if (!hf9Var.b && hf9Var.d.c <= 0.0f) {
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
        float f8 = ioVar.f(false, this.f.c);
        int i3 = 0;
        while (true) {
            double d2 = i3;
            d = f8;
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
            if (i4 >= ioVarArr.length) {
                break;
            }
            ioVarArr[i4].f(false, 1.0f);
            i4++;
        }
        int i5 = 0;
        boolean z = false;
        float f9 = 0.0f;
        while (true) {
            arrayList = this.h;
            f2 = f;
            int size = arrayList.size();
            f3 = f6;
            rectF = this.T;
            if (i5 >= size) {
                break;
            }
            yp2 yp2Var2 = (yp2) arrayList.get(i5);
            op2 op2Var = yp2Var2.h;
            int i6 = op2Var.c;
            float f10 = e;
            int i7 = op2Var.b;
            float f11 = f8;
            io[] ioVarArr2 = ioVarArr;
            float f12 = ioVarArr[i6].f(false, op2Var.a.d[i6]);
            if (this.j0 || this.i0) {
                i = i6;
                cn.Z1(yp2Var2.l, yp2Var2.j, yp2Var2.k, rectF);
            } else {
                i = i6;
                rectF.set((getMeasuredWidth() / f12) * i7, (getMeasuredHeight() / f11) * i6, (getMeasuredWidth() / f12) * (i7 + 1), (getMeasuredHeight() / f11) * (i + 1));
            }
            fArr2[i] = Math.min(fArr2[i], rectF.left);
            fArr[i] = Math.max(fArr[i], rectF.right);
            f9 = Math.max(f9, rectF.bottom);
            if (f10 <= f3 || yp2Var2 != this.l0) {
                if (this.r0 && yp2Var2.d != null) {
                    z = true;
                }
                f(canvas2, rectF, yp2Var2);
            }
            i5++;
            f = f2;
            f6 = f3;
            e = f10;
            f8 = f11;
            ioVarArr = ioVarArr2;
        }
        float f13 = e;
        float f14 = f8;
        io[] ioVarArr3 = ioVarArr;
        int i8 = 0;
        while (true) {
            ArrayList arrayList2 = this.n;
            if (i8 >= arrayList2.size()) {
                break;
            }
            yp2 yp2Var3 = (yp2) arrayList2.get(i8);
            op2 op2Var2 = yp2Var3.h;
            int i9 = op2Var2.c;
            int i10 = op2Var2.b;
            int i11 = i8;
            float f15 = ioVarArr3[i9].f(false, i9 >= this.f.d.length ? f2 : r13[i9]);
            rectF.set((getMeasuredWidth() / f15) * i10, (getMeasuredHeight() / f14) * i9, (getMeasuredWidth() / f15) * (i10 + 1), (i9 + 1) * (getMeasuredHeight() / f14));
            fArr2[i9] = Math.min(fArr2[i9], rectF.left);
            fArr[i9] = Math.max(fArr[i9], rectF.right);
            f9 = Math.max(f9, rectF.bottom);
            if (this.r0 && yp2Var3.d != null) {
                z = true;
            }
            f(canvas2, rectF, yp2Var3);
            i8 = i11 + 1;
        }
        if (this.i0) {
            f4 = f3;
        } else {
            int i12 = 0;
            while (i12 < Math.ceil(d)) {
                if (fArr2[i12] >= f3) {
                    rectF.set(f3, (getMeasuredHeight() / f14) * i12, fArr2[i12], (getMeasuredHeight() / f14) * (i12 + 1));
                    f(canvas2, rectF, null);
                }
                if (fArr[i12] < getMeasuredWidth()) {
                    rectF.set(fArr[i12], (getMeasuredHeight() / f14) * i12, getMeasuredWidth(), (getMeasuredHeight() / f14) * (i12 + 1));
                    f(canvas2, rectF, null);
                }
                i12++;
                f3 = 0.0f;
            }
            if (f9 < getMeasuredHeight()) {
                f4 = 0.0f;
                rectF.set(0.0f, f9, getMeasuredWidth(), getMeasuredHeight());
                f(canvas2, rectF, null);
            } else {
                f4 = 0.0f;
            }
        }
        if (f13 > f4 && (yp2Var = this.l0) != null) {
            op2 op2Var3 = yp2Var.h;
            int i13 = op2Var3.c;
            int i14 = op2Var3.b;
            float f16 = ioVarArr3[i13].f(false, this.f.d[i13]);
            if (this.i0) {
                cn.Z1(yp2Var.l, yp2Var.j, yp2Var.k, rectF);
            } else {
                rectF.set((getMeasuredWidth() / f16) * i14, (getMeasuredHeight() / f14) * i13, (getMeasuredWidth() / f16) * (i14 + 1), (getMeasuredHeight() / f14) * (i13 + 1));
            }
            canvas2.save();
            canvas2.translate(cn.V1(this.e0, this.g0, yp2Var.l) * f13, cn.V1(this.f0, this.h0, yp2Var.l) * f13);
            f(canvas2, rectF, yp2Var);
            canvas2.restore();
        }
        for (int i15 = 0; i15 < arrayList.size(); i15++) {
            yp2 yp2Var4 = (yp2) arrayList.get(i15);
            op2 op2Var4 = yp2Var4.h;
            float f17 = yp2Var4.b.f(false, 0.0f);
            if (f17 > 0.0f) {
                int i16 = op2Var4.c;
                int i17 = op2Var4.c;
                int i18 = op2Var4.b;
                float f18 = ioVarArr3[i16].f(false, op2Var4.a.d[i16]);
                if (this.j0 || this.i0) {
                    cn.Z1(yp2Var4.l, yp2Var4.j, yp2Var4.k, rectF);
                } else {
                    rectF.set((getMeasuredWidth() / f18) * i18, (getMeasuredHeight() / f14) * i17, (getMeasuredWidth() / f18) * (i18 + 1), (getMeasuredHeight() / f14) * (i17 + 1));
                }
                RectF rectF2 = cn.P;
                rectF2.set(rectF);
                rectF2.inset(cn.M(4.0f), cn.M(4.0f));
                Matrix matrix = this.J;
                matrix.reset();
                float f19 = rectF.left;
                int i19 = this.H;
                matrix.postTranslate(cn.V1(((float) Math.sqrt((i19 * i19) << 1)) * (-1.4f), (float) Math.sqrt((rectF.height() * rectF.height()) + (rectF.width() * rectF.width())), f2 - f17) + f19, 0.0f);
                matrix.postRotate(-25.0f);
                this.I.setLocalMatrix(matrix);
                Paint paint = this.w;
                paint.setAlpha(v28.d4);
                this.x.rewind();
                op2 op2Var5 = yp2Var4.h;
                float M = (op2Var5.b == 0 && op2Var5.c == 0) ? cn.M(8.0f) : 0.0f;
                float[] fArr3 = this.y;
                fArr3[1] = M;
                fArr3[0] = M;
                op2 op2Var6 = yp2Var4.h;
                float M2 = (op2Var6.b == op2Var6.a.b + (-1) && op2Var6.c == 0) ? cn.M(8.0f) : 0.0f;
                fArr3[2] = M2;
                fArr3[1] = M2;
                op2 op2Var7 = yp2Var4.h;
                int i20 = op2Var7.b;
                pp2 pp2Var2 = op2Var7.a;
                float M3 = (i20 == pp2Var2.b + (-1) && op2Var7.c == pp2Var2.c + (-1)) ? cn.M(8.0f) : 0.0f;
                fArr3[4] = M3;
                fArr3[3] = M3;
                op2 op2Var8 = yp2Var4.h;
                float M4 = (op2Var8.b == 0 && op2Var8.c == op2Var8.a.c + (-1)) ? cn.M(8.0f) : 0.0f;
                fArr3[6] = M4;
                fArr3[5] = M4;
                this.x.addRoundRect(rectF2, fArr3, Path.Direction.CW);
                canvas2.drawPath(this.x, paint);
            }
        }
        if (z && (so0Var = this.K) != null) {
            so0Var.d();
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
        io[] ioVarArr;
        RectF rectF;
        boolean z;
        yp2 yp2Var;
        vp2 vp2Var;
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
        io ioVar = this.M;
        float f = ioVar.c;
        int i = 0;
        while (true) {
            arrayList = this.h;
            int size = arrayList.size();
            ioVarArr = this.N;
            rectF = this.T;
            if (i >= size) {
                z = z2;
                yp2Var = null;
                break;
            }
            yp2Var = (yp2) arrayList.get(i);
            op2 op2Var = yp2Var.h;
            int i2 = op2Var.c;
            int i3 = op2Var.b;
            float f2 = ioVarArr[i2].c;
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
            this.k0 = yp2Var;
            if (yp2Var != null) {
                vp2 vp2Var2 = new vp2(this, b);
                this.m0 = vp2Var2;
                cn.h3(vp2Var2, ViewConfiguration.getLongPressTimeout());
            }
        } else if (motionEvent.getAction() == 2) {
            if (hgf.a(motionEvent.getX(), motionEvent.getY(), this.c0, this.d0) > cn.e * 1.2f && (vp2Var = this.m0) != null) {
                cn.r(vp2Var);
                this.m0 = null;
            }
            if (!this.i0 && getFilledProgress() >= 1.0f && this.k0 != null && yp2Var != null && hgf.a(motionEvent.getX(), motionEvent.getY(), this.c0, this.d0) > cn.e * 1.2f) {
                this.i0 = z;
                this.l0 = this.k0;
                this.g0 = 0.0f;
                this.e0 = 0.0f;
                this.h0 = 0.0f;
                this.f0 = 0.0f;
                invalidate();
                vp2 vp2Var3 = this.m0;
                if (vp2Var3 != null) {
                    cn.r(vp2Var3);
                    this.m0 = null;
                }
            } else if (this.i0 && this.l0 != null) {
                float x2 = motionEvent.getX();
                float y2 = motionEvent.getY();
                float f3 = ioVar.c;
                int i4 = 0;
                while (true) {
                    if (i4 >= arrayList.size()) {
                        i4 = -1;
                        break;
                    }
                    op2 op2Var2 = ((yp2) arrayList.get(i4)).h;
                    int i5 = op2Var2.c;
                    int i6 = op2Var2.b;
                    float f4 = ioVarArr[i5].c;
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
                    op2 op2Var3 = this.l0.h;
                    int i7 = op2Var3.c;
                    int i8 = op2Var3.b;
                    float f6 = ioVarArr[i7].c;
                    rectF.set((getMeasuredWidth() / f6) * i8, (getMeasuredHeight() / f5) * i7, (getMeasuredWidth() / f6) * (i8 + 1), (getMeasuredHeight() / f5) * (i7 + 1));
                    this.e0 = this.g0;
                    this.f0 = this.h0;
                    this.c0 = rectF.centerX();
                    this.d0 = rectF.centerY();
                }
                this.g0 = motionEvent.getX() - this.c0;
                this.h0 = motionEvent.getY() - this.d0;
                invalidate();
            } else if (this.k0 != yp2Var) {
                this.k0 = null;
                vp2 vp2Var4 = this.m0;
                if (vp2Var4 != null) {
                    cn.r(vp2Var4);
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
                    vp2 vp2Var5 = this.m0;
                    if (vp2Var5 == null) {
                        return z3;
                    }
                    cn.r(vp2Var5);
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
        if (view == this.d && cn.n0) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // c76
    public final void e(Canvas canvas, float f) {
        yp2 yp2Var = this.n0;
        if (yp2Var != null) {
            op2 op2Var = yp2Var.h;
            pp2 pp2Var = op2Var.a;
            int i = op2Var.b;
            int i2 = op2Var.c;
            float f2 = pp2Var.c;
            float f3 = this.N[i2].f(false, pp2Var.d[i2]);
            float measuredWidth = (getMeasuredWidth() / f3) * i;
            float measuredHeight = (getMeasuredHeight() / f2) * i2;
            float measuredWidth2 = (getMeasuredWidth() / f3) * (i + 1);
            float measuredHeight2 = (getMeasuredHeight() / f2) * (i2 + 1);
            RectF rectF = this.T;
            rectF.set(measuredWidth, measuredHeight, measuredWidth2, measuredHeight2);
            f(canvas, rectF, this.n0);
        }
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
    public final void f(Canvas canvas, RectF rectF, yp2 yp2Var) {
        boolean z;
        ImageView imageView;
        CameraView cameraView;
        if (cn.n0 && yp2Var == this.n0) {
            return;
        }
        if (yp2Var == this.l0) {
            io ioVar = this.O;
            if (ioVar.c > 0.0f) {
                canvas.save();
                this.U.rewind();
                RectF rectF2 = cn.P;
                rectF2.set(rectF);
                rectF2.inset(cn.M(10.0f) * ioVar.c, cn.M(10.0f) * ioVar.c);
                float M = cn.M(12.0f) * ioVar.c;
                this.U.addRoundRect(rectF2, M, M, Path.Direction.CW);
                canvas.clipPath(this.U);
                z = true;
                if (yp2Var != null) {
                    ImageReceiver imageReceiver = yp2Var.c;
                    if (yp2Var.n != null) {
                        TextureView textureView = yp2Var.e;
                        if (textureView == null || !yp2Var.f) {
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
                if (!cn.n0) {
                    setCameraNeedsBlur(!this.r0);
                    if (this.e == null || Build.VERSION.SDK_INT < 29 || !canvas.isHardwareAccelerated()) {
                        g(0.75f, canvas, rectF, this.d);
                    } else {
                        RenderNode f = oo0.f(this.e);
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
                    g((yp2Var == null && yp2Var.m) ? 0.0f : 0.4f, canvas, rectF, cameraView);
                } else {
                    c(canvas, this.V, rectF, (yp2Var == null || !yp2Var.m) ? 0.4f : 0.0f);
                }
                if (z) {
                }
            }
        }
        z = false;
        if (yp2Var != null) {
        }
        if (!cn.n0) {
        }
        cameraView = this.d;
        if (cameraView == null) {
        }
        g((yp2Var == null && yp2Var.m) ? 0.0f : 0.4f, canvas, rectF, cameraView);
        if (z) {
        }
    }

    public final void g(float f, Canvas canvas, RectF rectF, View view) {
        hf9 hf9Var;
        Bitmap bitmap;
        if (view != null) {
            float max = Math.max(rectF.width() / view.getWidth(), rectF.height() / view.getHeight());
            canvas.save();
            canvas.translate(rectF.centerX(), rectF.centerY());
            canvas.clipRect((-rectF.width()) / 2.0f, (-rectF.height()) / 2.0f, rectF.width() / 2.0f, rectF.height() / 2.0f);
            canvas.scale(max, max);
            canvas.translate((-view.getWidth()) / 2.0f, (-view.getHeight()) / 2.0f);
            if (cn.n0) {
                TextureView textureView = view instanceof TextureView ? (TextureView) view : view instanceof CameraView ? ((CameraView) view).getTextureView() : null;
                if (textureView != null && (bitmap = textureView.getBitmap()) != null) {
                    canvas.scale(view.getWidth() / bitmap.getWidth(), view.getHeight() / bitmap.getHeight());
                    canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                }
            } else {
                view.draw(canvas);
            }
            if (f > 0.0f) {
                canvas.drawColor(d7c.q1(view.getAlpha() * f, -16777216));
            }
            canvas.restore();
            if (view != this.d || (hf9Var = this.c) == null) {
                return;
            }
            hf9Var.a(canvas, rectF);
        }
    }

    public Object getBlurRenderNode() {
        Shader.TileMode tileMode;
        if (this.R == null && Build.VERSION.SDK_INT >= 31) {
            this.R = new RenderNode("CameraViewRenderNode");
            RenderNode renderNode = new RenderNode("CameraViewRenderNodeBlur");
            this.S = renderNode;
            float M = cn.M(32.0f);
            float M2 = cn.M(32.0f);
            tileMode = Shader.TileMode.DECAL;
            renderNode.setRenderEffect(RenderEffect.createBlurEffect(M, M2, tileMode));
        }
        return this.S;
    }

    public ArrayList<crb> getContent() {
        ArrayList<crb> arrayList = new ArrayList<>();
        ArrayList arrayList2 = this.h;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            crb crbVar = ((yp2) obj).n;
            if (crbVar != null) {
                arrayList.add(crbVar);
            }
        }
        return arrayList;
    }

    public yp2 getCurrent() {
        return this.r;
    }

    public long getDuration() {
        yp2 mainPart;
        crb crbVar;
        if (!this.r0 || (mainPart = getMainPart()) == null || (crbVar = mainPart.n) == null) {
            return 1L;
        }
        return Math.max(Math.min((long) ((crbVar.W - crbVar.V) * crbVar.h0), 59500L), 1L);
    }

    public int getFilledCount() {
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i >= arrayList.size()) {
                return i2;
            }
            if (((yp2) arrayList.get(i)).n != null) {
                i2++;
            }
            i++;
        }
    }

    public float getFilledProgress() {
        return getFilledCount() / getTotalCount();
    }

    public pp2 getLayout() {
        return this.f;
    }

    public yp2 getMainPart() {
        yp2 yp2Var = null;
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
            yp2 yp2Var2 = (yp2) obj;
            crb crbVar = yp2Var2.n;
            if (crbVar != null && crbVar.K) {
                long j2 = crbVar.h0;
                xp2 xp2Var = yp2Var2.d;
                if (xp2Var != null && xp2Var.getDuration() > 0) {
                    j2 = yp2Var2.d.getDuration();
                }
                if (j2 > j) {
                    yp2Var = yp2Var2;
                    j = j2;
                }
            }
        }
        return yp2Var;
    }

    public yp2 getNext() {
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
            i = jz6.f(((yp2) arrayList2.get(i)).a, i, 1, arrayList);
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
        yp2 mainPart = getMainPart();
        if (mainPart != null) {
            crb crbVar = mainPart.n;
            j = crbVar.X + ((long) (crbVar.V * crbVar.h0));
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
        RenderNode f = oo0.f(this.R);
        f.endRecording();
        canvas.drawRenderNode(f);
        Object obj = this.S;
        if (obj != null) {
            RenderNode f2 = oo0.f(obj);
            f2.setPosition(0, 0, getWidth(), getHeight());
            f2.beginRecording().drawRenderNode(f);
            f2.endRecording();
        }
    }

    public final boolean i() {
        return this.f.e.size() > 1;
    }

    public final void j(RectF rectF, op2 op2Var) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (measuredWidth <= 0 || measuredHeight <= 0) {
            Point point = cn.q;
            measuredWidth = point.x;
            measuredHeight = point.y;
        }
        int[] iArr = op2Var.a.d;
        int i = op2Var.c;
        float f = measuredWidth / iArr[i];
        float f2 = measuredHeight / r1.c;
        rectF.set(op2Var.b * f, i * f2, f * (r6 + 1), f2 * (i + 1));
    }

    public final void k(RectF rectF, op2 op2Var) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (measuredWidth <= 0 || measuredHeight <= 0) {
            Point point = cn.q;
            int i = point.x;
            measuredHeight = point.y;
            measuredWidth = i;
        }
        j(rectF, op2Var);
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

    public final boolean l(crb crbVar) {
        if (crbVar.K) {
            ArrayList arrayList = this.h;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                Object obj = arrayList.get(i);
                i++;
                crb crbVar2 = ((yp2) obj).n;
                if (crbVar2 != null && crbVar2.K && crbVar2.P > 0.0f) {
                    crbVar.P = 0.0f;
                    break;
                }
            }
        }
        yp2 yp2Var = this.r;
        if (yp2Var != null) {
            yp2Var.a(crbVar);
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
                vp2 vp2Var = this.A0;
                cn.r(vp2Var);
                vp2Var.run();
            }
        }
    }

    public final void n(crb crbVar) {
        if (crbVar == null || crbVar.T == null) {
            b();
            return;
        }
        o(crbVar.S);
        int i = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i >= arrayList.size()) {
                return;
            }
            ((yp2) arrayList.get(i)).a((crb) crbVar.T.get(i));
            i++;
        }
    }

    public final void o(pp2 pp2Var) {
        if (pp2Var == null) {
            pp2Var = new pp2(".");
        }
        ArrayList arrayList = pp2Var.e;
        this.f = pp2Var;
        vp2 vp2Var = this.L;
        cn.r(vp2Var);
        int i = 0;
        while (true) {
            int size = arrayList.size();
            ArrayList arrayList2 = this.h;
            if (i >= Math.max(size, arrayList2.size())) {
                q();
                invalidate();
                cn.h3(vp2Var, 360L);
                return;
            }
            op2 op2Var = i < arrayList.size() ? (op2) arrayList.get(i) : null;
            yp2 yp2Var = i < arrayList2.size() ? (yp2) arrayList2.get(i) : null;
            if (yp2Var == null && op2Var != null) {
                yp2 yp2Var2 = new yp2(this);
                if (this.o0) {
                    yp2Var2.c.H();
                }
                yp2Var2.b(op2Var, true);
                arrayList2.add(yp2Var2);
            } else if (op2Var != null) {
                yp2Var.b(op2Var, true);
            } else if (yp2Var != null) {
                this.n.add(yp2Var);
                arrayList2.remove(yp2Var);
                yp2Var.b(null, true);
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
                ((yp2) arrayList.get(i)).c.H();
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
                cn.r(this.A0);
                return;
            } else {
                ((yp2) arrayList.get(i)).c.J();
                i++;
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        yp2 yp2Var;
        crb crbVar;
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
                        yp2Var = null;
                        break;
                    } else {
                        if (childAt == ((yp2) arrayList.get(i6)).e) {
                            yp2Var = (yp2) arrayList.get(i6);
                            break;
                        }
                        i6++;
                    }
                }
                if (yp2Var == null || (crbVar = yp2Var.n) == null || (i3 = crbVar.k0) <= 0 || (i4 = crbVar.l0) <= 0) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                } else {
                    if (crbVar.Q % 90 == 1) {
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
            yp2 yp2Var = (yp2) arrayList.get(i);
            if (yp2Var.n == null) {
                if (this.r != null) {
                    this.s = yp2Var;
                    break;
                }
                this.r = yp2Var;
            }
            i++;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            yp2 yp2Var2 = (yp2) arrayList.get(i2);
            yp2Var2.m = yp2Var2 == this.r;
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
            cameraView2.unlistenDraw(new vp2(this, b));
            cn.F2(this.d);
            this.d = null;
            p();
        }
        this.d = cameraView;
        if (cameraView != null) {
            addView(cameraView, eff.e(-1, -1, v28.D1));
        }
        CameraView cameraView3 = this.d;
        if (cameraView3 != null) {
            cameraView3.unlistenDraw(new vp2(this, b));
        }
        this.d = cameraView;
        if (cameraView != null) {
            cameraView.listenDraw(new vp2(this, b));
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
                vp2 vp2Var = this.A0;
                cn.r(vp2Var);
                vp2Var.run();
            }
        }
    }

    public void setPreview(boolean z) {
        if (this.r0 != z) {
            this.r0 = z;
            ArrayList arrayList = this.h;
            int i = 0;
            if (z) {
                so0 so0Var = this.K;
                if (so0Var != null) {
                    so0Var.d();
                }
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ((yp2) arrayList.get(i2)).a = i2;
                }
            }
            this.t0 = false;
            this.y0 = 0L;
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                yp2 yp2Var = (yp2) obj;
                xp2 xp2Var = yp2Var.d;
                if (xp2Var != null) {
                    xp2Var.setAudioEnabled(z, true);
                    if (!z || this.u0) {
                        yp2Var.d.play();
                    } else {
                        yp2Var.d.pause();
                    }
                }
            }
            vp2 vp2Var = this.A0;
            cn.r(vp2Var);
            if (z) {
                this.s0 = System.currentTimeMillis();
                cn.h3(vp2Var, (long) (1000.0f / cn.r));
            }
        }
    }

    public void setPreviewView(s29 s29Var) {
        this.w0 = s29Var;
    }

    public void setResetState(Runnable runnable) {
        this.q0 = runnable;
    }

    @Override // c76
    public /* bridge */ /* synthetic */ void setScrimHidden(boolean z) {
        pl4.b(this, z);
    }

    public void setTimelineView(acc accVar) {
        this.v0 = accVar;
    }
}
