// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.ComposeShader;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RecordingCanvas;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.os.Build;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class yz8 extends View {
    public int E;
    public int F;
    public boolean G;
    public boolean H;
    public boolean I;
    public RenderNode J;
    public final rp5[] K;
    public final zm L;
    public final dw M;
    public boolean a;
    public final Object b;
    public final s19[] c;
    public final s19[] d;
    public volatile boolean e;
    public final Paint[] f;
    public g09 h;
    public int n;
    public int r;
    public final xz8 s;
    public final xz8 w;
    public int x;
    public int y;

    public yz8(Context context) {
        super(context);
        this.a = Build.VERSION.SDK_INT >= 31;
        this.b = new Object();
        this.c = new s19[3];
        this.d = new s19[3];
        this.e = false;
        Paint[] paintArr = {new Paint(), new Paint()};
        this.f = paintArr;
        this.s = new xz8(this, (byte) 0);
        this.w = new xz8(this, (byte) 1);
        this.x = -1;
        this.G = false;
        this.H = false;
        this.I = false;
        this.K = new rp5[3];
        zm zmVar = new zm(this, 0L, 350L, n63.f);
        this.L = zmVar;
        this.M = new dw(this, (byte) 3);
        zmVar.e(true, 1.0f);
        if (this.a) {
            setLayerType(2, null);
        } else {
            setLayerType(1, paintArr[0]);
            setLayerType(1, paintArr[1]);
        }
    }

    public static void e(ImageReceiver imageReceiver, Canvas canvas, float f, float f2) {
        if (imageReceiver == null) {
            return;
        }
        int i = imageReceiver.X0[0];
        imageReceiver.q0(0);
        canvas.save();
        canvas.translate(0.0f, f - f2);
        imageReceiver.h(canvas, null);
        canvas.restore();
        canvas.save();
        canvas.scale(1.0f, -1.0f);
        canvas.translate(0.0f, (-f2) - f);
        canvas.scale(1.0f, 2.0f, 0.0f, f2);
        imageReceiver.h(canvas, null);
        canvas.restore();
        imageReceiver.q0(i);
    }

    private float getBlurRadius() {
        int o = fma.o();
        if (o != 1) {
            return o != 2 ? 8.0f : 20.0f;
        }
        return 12.0f;
    }

    private float getRenderNodeScale() {
        return ul.M(1.0f);
    }

    public final void a(int i, Bitmap bitmap) {
        if (i >= 2 || bitmap == null || bitmap.isRecycled()) {
            return;
        }
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, this.r / 6.0f, new int[]{0, -1}, new float[]{0.0f, ul.O(56.0f) / this.r}, Shader.TileMode.CLAMP);
        Shader.TileMode tileMode = Shader.TileMode.MIRROR;
        this.f[i].setShader(new ComposeShader(new BitmapShader(bitmap, tileMode, tileMode), linearGradient, PorterDuff.Mode.DST_IN));
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0056, code lost:
    
        if (r8.getHeight() == r2) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b() {
        xk8 xk8Var;
        rp5[] rp5VarArr;
        g09 g09Var = this.h;
        boolean z = false;
        if (g09Var != null && ((xk8Var = g09Var.i1) == null || !xk8Var.n)) {
            int measuredWidth = (int) (g09Var.getMeasuredWidth() / 6.0f);
            int i = (int) (this.r / 6.0f);
            if (measuredWidth > 0 && i > 0) {
                this.E = measuredWidth;
                this.F = i;
                boolean z2 = this.H;
                s19[] s19VarArr = this.c;
                int length = (!z2 || this.I) ? s19VarArr.length : 1;
                this.H = false;
                this.I = false;
                int i2 = 0;
                while (true) {
                    rp5VarArr = this.K;
                    if (i2 >= length) {
                        break;
                    }
                    rp5 rp5Var = rp5VarArr[i2];
                    if (rp5Var != null) {
                        rp5Var.a(null);
                    }
                    s19 s19Var = s19VarArr[i2];
                    if (s19Var != null) {
                        Bitmap bitmap = s19Var.b;
                        if (!s19Var.d) {
                            if (bitmap.getWidth() == measuredWidth) {
                            }
                        }
                    }
                    if (s19Var != null) {
                        s19Var.a();
                    }
                    s19 s19Var2 = new s19();
                    Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, i, Bitmap.Config.ARGB_8888);
                    s19Var2.b = createBitmap;
                    s19Var2.a = new Canvas(createBitmap);
                    s19VarArr[i2] = s19Var2;
                    if (s19VarArr[i2].e) {
                        if (length == 1) {
                            this.H = true;
                        } else {
                            this.I = true;
                        }
                    }
                    i2++;
                }
                View E = this.h.E(this.x);
                f(0, E);
                xz8 xz8Var = this.w;
                if (length == 1) {
                    rp5 rp5Var2 = rp5VarArr[0];
                    if (rp5Var2 != null) {
                        rp5Var2.a(xz8Var);
                    }
                    return !this.H;
                }
                View E2 = this.h.E(this.x + 1);
                f(1, E2);
                if (this.y == 0) {
                    f(2, this.h.E(this.x - 1));
                }
                for (rp5 rp5Var3 : rp5VarArr) {
                    if (rp5Var3 != null) {
                        rp5Var3.a(xz8Var);
                    }
                }
                if ((E != null && rp5VarArr[0] == null) || (this.y != 0 && E2 != null && rp5VarArr[1] == null)) {
                    z = true;
                }
                this.G = z;
                return true;
            }
        }
        return false;
    }

    public final void c() {
        RenderNode renderNode;
        g09 g09Var = this.h;
        if (g09Var != null) {
            dw dwVar = this.M;
            ArrayList arrayList = g09Var.l0;
            if (arrayList != null) {
                arrayList.remove(dwVar);
            }
            this.h = null;
        }
        this.e = false;
        t19.a.cancelRunnable(this.s);
        if (Build.VERSION.SDK_INT >= 29 && (renderNode = this.J) != null) {
            renderNode.discardDisplayList();
            this.J = null;
        }
        synchronized (this.b) {
            for (int i = 0; i < 3; i++) {
                s19 s19Var = this.c[i];
                if (s19Var != null) {
                    s19Var.a();
                    this.c[i] = null;
                }
                s19 s19Var2 = this.d[i];
                if (s19Var2 != null) {
                    s19Var2.a();
                    this.d[i] = null;
                }
                rp5 rp5Var = this.K[i];
                if (rp5Var != null) {
                    rp5Var.a(null);
                    this.K[i] = null;
                }
            }
            this.f[0].setShader(null);
            this.f[1].setShader(null);
        }
    }

    public final void d(Canvas canvas, fy8 fy8Var, float f, float f2, boolean z, float f3, float f4) {
        float f5;
        Canvas canvas2 = canvas;
        g09 g09Var = this.h;
        if (g09Var == null || !g09Var.isAttachedToWindow() || this.h.getVisibility() == 8) {
            return;
        }
        if (this.a && Build.VERSION.SDK_INT >= 31) {
            if (canvas2.isHardwareAccelerated()) {
                if (fy8Var != null || getVisibility() != 0 || getAlpha() <= 0.0f) {
                    if (fy8Var != null) {
                        float measuredWidth = f / this.h.getMeasuredWidth();
                        float f6 = this.r * (1.0f - f3) * measuredWidth;
                        float renderNodeScale = getRenderNodeScale() * measuredWidth;
                        h();
                        this.J.setPosition(0, 0, (int) Math.ceil(f / renderNodeScale), (int) Math.ceil((r6 + this.n) / renderNodeScale));
                        RecordingCanvas beginRecording = this.J.beginRecording();
                        float f7 = 1.0f / renderNodeScale;
                        beginRecording.scale(f7, f7);
                        jm jmVar = fy8Var.e;
                        e(jmVar != null ? jmVar.k : fy8Var.a, beginRecording, f6, f2);
                        if (fy8Var.b0 && fy8Var.W > 0.0f) {
                            e(fy8Var.V, beginRecording, f6, f2);
                        }
                        this.J.endRecording();
                        this.J.setAlpha(f4);
                        canvas2.translate(0.0f, -f6);
                        canvas2.scale(renderNodeScale, renderNodeScale);
                        canvas2.drawRenderNode(this.J);
                        return;
                    }
                    return;
                }
                h();
                rp5[] rp5VarArr = this.K;
                rp5 rp5Var = rp5VarArr[0];
                if (rp5Var != null) {
                    rp5Var.a(null);
                }
                rp5 rp5Var2 = rp5VarArr[1];
                if (rp5Var2 != null) {
                    rp5Var2.a(null);
                }
                float renderNodeScale2 = getRenderNodeScale();
                this.J.setPosition(0, 0, (int) Math.ceil(f / renderNodeScale2), (int) Math.ceil((this.r + this.n) / renderNodeScale2));
                RecordingCanvas beginRecording2 = this.J.beginRecording();
                float f8 = 1.0f / renderNodeScale2;
                beginRecording2.scale(f8, f8);
                beginRecording2.save();
                beginRecording2.translate(-this.y, 0.0f);
                g(beginRecording2, 0);
                beginRecording2.restore();
                if (this.y != 0) {
                    beginRecording2.save();
                    beginRecording2.translate((-this.y) + f, 0.0f);
                    g(beginRecording2, 1);
                    beginRecording2.restore();
                }
                this.J.endRecording();
                this.J.setAlpha(this.L.e(false, 1.0f));
                canvas2.save();
                canvas2.scale(renderNodeScale2, renderNodeScale2);
                canvas2.drawRenderNode(this.J);
                canvas2.restore();
                return;
            }
            if (fy8Var != null || ul.n0) {
                return;
            }
            this.a = false;
            setLayerType(1, this.f[0]);
            setLayerType(1, this.f[1]);
        }
        if (this.I || this.H || this.G || (this.f[0].getShader() == null && this.f[1].getShader() == null && !this.e)) {
            boolean b = b();
            if (!this.e && b) {
                this.e = true;
                br3 br3Var = t19.a;
                br3Var.cancelRunnable(this.s);
                br3Var.postRunnable(this.s);
            }
        }
        if (this.f[0].getShader() == null && this.f[1].getShader() == null) {
            return;
        }
        synchronized (this.b) {
            float f9 = f / this.E;
            if (z) {
                canvas2.translate(0.0f, (-f9) * this.F);
            }
            canvas2.scale(f9, f9);
            float f10 = this.n / f9;
            if (this.f[0].getShader() != null) {
                canvas2.save();
                canvas2.translate((-this.y) / f9, 0.0f);
                canvas2.save();
                canvas2.scale(1.0f, 2.0f, 0.0f, this.F);
                float f11 = this.F;
                f5 = 2.0f;
                canvas2.drawRect(0.0f, f11, this.E, f11 + f10, this.f[0]);
                canvas.restore();
                this.f[0].setAlpha((int) (f4 * 255.0f));
                float f12 = this.F;
                canvas2 = canvas;
                canvas2.drawRect(0.0f, f12 * f3, this.E, f12, this.f[0]);
                this.f[0].setAlpha(yt7.d4);
                canvas2.restore();
            } else {
                f5 = 2.0f;
            }
            if (this.y != 0 && this.f[1].getShader() != null) {
                canvas2.save();
                canvas2.translate(((-this.y) + f) / f9, 0.0f);
                canvas2.save();
                canvas2.scale(1.0f, f5, 0.0f, this.F);
                float f13 = this.F;
                canvas2.drawRect(0.0f, f13, this.E, f13 + f10, this.f[1]);
                canvas.restore();
                this.f[1].setAlpha((int) (f4 * 255.0f));
                float f14 = this.F;
                canvas.drawRect(0.0f, f14 * f3, this.E, f14, this.f[1]);
                this.f[1].setAlpha(yt7.d4);
                canvas.restore();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f(int i, View view) {
        s19 s19Var = this.c[i];
        if (view != 0 && !s19Var.e) {
            Canvas canvas = s19Var.a;
            canvas.save();
            canvas.scale(0.16666667f, 0.16666667f);
            canvas.translate(0.0f, this.r - view.getMeasuredHeight());
            view.draw(canvas);
            canvas.restore();
            s19Var.f = true;
        }
        if (i == 0 || (this.y != 0 && i == 1)) {
            boolean z = view instanceof rp5;
            rp5[] rp5VarArr = this.K;
            if (z) {
                rp5VarArr[i] = (rp5) view;
            } else {
                rp5VarArr[i] = null;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g(Canvas canvas, int i) {
        View E = this.h.E(this.x + i);
        if (E != 0) {
            int measuredHeight = E.getMeasuredHeight();
            canvas.save();
            canvas.translate(0.0f, this.r - measuredHeight);
            E.draw(canvas);
            canvas.restore();
            canvas.save();
            canvas.scale(1.0f, -1.0f);
            canvas.translate(0.0f, (-measuredHeight) - this.r);
            canvas.scale(1.0f, 2.0f, 0.0f, measuredHeight);
            E.draw(canvas);
            canvas.restore();
        }
        boolean z = E instanceof rp5;
        rp5[] rp5VarArr = this.K;
        if (!z) {
            rp5VarArr[i] = null;
            return;
        }
        rp5 rp5Var = (rp5) E;
        rp5VarArr[i] = rp5Var;
        rp5Var.a(this.w);
    }

    public final void h() {
        BlendMode blendMode;
        if (this.J == null) {
            float renderNodeScale = getRenderNodeScale();
            this.J = new RenderNode("profileBlurNode");
            float[] fArr = {0.0f, ul.O(56.0f) / this.r};
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, this.r / renderNodeScale, new int[]{0, -1}, fArr, tileMode);
            float blurRadius = getBlurRadius();
            RenderNode renderNode = this.J;
            RenderEffect createBlurEffect = RenderEffect.createBlurEffect(blurRadius, blurRadius, tileMode);
            RenderEffect createShaderEffect = RenderEffect.createShaderEffect(linearGradient);
            blendMode = BlendMode.DST_IN;
            renderNode.setRenderEffect(RenderEffect.createBlendModeEffect(createBlurEffect, createShaderEffect, blendMode));
        }
    }

    public final void i(int i, int i2, int i3) {
        synchronized (this.b) {
            s19[] s19VarArr = this.c;
            s19 s19Var = s19VarArr[i];
            s19VarArr[i] = s19VarArr[i2];
            s19VarArr[i2] = s19Var;
            s19[] s19VarArr2 = this.d;
            s19 s19Var2 = s19VarArr2[i];
            s19VarArr2[i] = s19VarArr2[i2];
            s19VarArr2[i2] = s19Var2;
            if (i != 2) {
                Paint[] paintArr = this.f;
                Paint paint = paintArr[i];
                paintArr[i] = paintArr[i2];
                paintArr[i2] = paint;
            } else if (s19Var2.f) {
                a(i2, s19Var2.b);
            }
            if (i3 != -1) {
                this.f[i3].setShader(null);
                s19 s19Var3 = this.c[i3];
                if (s19Var3 != null && !s19Var3.e && !s19Var3.d) {
                    s19Var3.f = false;
                    s19Var3.b.eraseColor(0);
                }
            }
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        d(canvas, null, this.h.getMeasuredWidth(), this.h.getMeasuredHeight(), false, 0.0f, 1.0f);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), this.r + this.n);
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        super.setAlpha(f);
        if (f == 0.0f || !this.a) {
            return;
        }
        invalidate();
    }

    public void setSize(int i) {
        if (this.n != i) {
            invalidate();
        }
        this.n = i;
        this.r = (int) (ul.M(64.0f) * 1.5f);
    }

    public void setView(g09 g09Var) {
        c();
        this.h = g09Var;
        this.x = g09Var.getCurrentItem();
        this.y = 0;
        g09Var.b(this.M);
    }
}
