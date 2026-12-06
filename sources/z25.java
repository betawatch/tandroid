// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class z25 extends i25 {
    public a35 E;
    public a35 F;
    public a35 G;
    public n35 H;
    public int I;
    public short J;
    public int K;
    public short L;
    public final RectF M;
    public final l35 f;
    public final u25 h;
    public final jwe n;
    public final jwe r;
    public jwe s;
    public boolean w = true;
    public boolean x = true;
    public int y = 1;

    public z25(l35 l35Var) {
        a35 a35Var = a35.b;
        this.E = a35Var;
        this.F = a35Var;
        this.G = a35Var;
        this.J = (short) 255;
        this.L = (short) 255;
        this.M = new RectF();
        this.f = l35Var;
        this.h = l35Var instanceof u25 ? (u25) l35Var : null;
        char c = l35Var instanceof p35 ? (char) 2 : (char) 1;
        int i = Build.VERSION.SDK_INT;
        if (c == 2) {
            jwe w25Var = i >= 29 ? new w25(this) : new v25(this, false);
            this.n = w25Var;
            this.r = w25Var;
        } else if (i >= 33) {
            this.n = new y25(this);
            this.r = new w25(this);
        } else if (i >= 31) {
            this.n = new x25(this);
            this.r = new w25(this);
        } else {
            this.n = new v25(this, true);
            this.r = new v25(this, false);
        }
        g(this.b);
    }

    public static float k(float f, int i, int i2) {
        return (((float) Math.floor((f - r3) / r4)) * i2) + i;
    }

    @Override // i25
    public final void a() {
        Rect bounds = getBounds();
        if (bounds.isEmpty()) {
            this.s.b();
            return;
        }
        RectF rectF = this.M;
        rectF.set(bounds);
        rectF.offset(this.d, this.e);
        this.s.a(bounds, rectF);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x002a, code lost:
    
        if ((r0 instanceof v25) != false) goto L10;
     */
    @Override // android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        if (bounds.isEmpty() || this.c <= 0) {
            return;
        }
        canvas.save();
        canvas.clipRect(bounds);
        canvas.translate(bounds.left, bounds.top);
        if (!canvas.isHardwareAccelerated()) {
            jwe jweVar = this.s;
            jweVar.getClass();
        }
        this.s.c(canvas);
        canvas.restore();
    }

    @Override // i25
    public final boolean e() {
        return this.s.d();
    }

    @Override // i25
    public final void f(int i) {
        this.s.e(i / 255.0f);
        invalidateSelf();
    }

    @Override // i25
    public final void g(k35 k35Var) {
        boolean z = k35Var.a;
        jwe jweVar = this.r;
        jwe jweVar2 = z ? this.n : jweVar;
        jwe jweVar3 = this.s;
        if (jweVar3 != jweVar2) {
            if (jweVar3 != null) {
                jweVar3.b();
            }
            this.s = jweVar2;
            jweVar2.e(this.c / 255.0f);
            if (this.s == jweVar) {
                this.x = true;
            } else {
                this.w = true;
            }
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // i25
    public final boolean j() {
        this.s.getClass();
        return !(r0 instanceof v25);
    }

    public final LinearGradient l(a35 a35Var, float f, float f2, int i, int i2) {
        int i3 = a35Var == null ? -1 : a35Var.a;
        float f3 = 0.0f;
        float f4 = f - 0.0f;
        float max = Math.max(0.0f, f4 - f2);
        if (i3 != -1) {
            max = Math.min(i3, max);
        }
        float f5 = 1.0f / i2;
        int i4 = this.y;
        boolean z = i4 == 1 || i4 == 2;
        if (z) {
            f3 = -0.0f;
        } else {
            f4 = 0.0f;
        }
        float f6 = (f4 + f3) * f5;
        float max2 = (Math.max(max * f5, 0.001f) * (z ? -1.0f : 1.0f)) + f6;
        int[] iArr = new int[8];
        m55.a(m55.i, i, iArr);
        int i5 = this.y;
        return (i5 == 1 || i5 == 4) ? new LinearGradient(0.0f, max2, 0.0f, f6, iArr, (float[]) null, Shader.TileMode.CLAMP) : new LinearGradient(max2, 0.0f, f6, 0.0f, iArr, (float[]) null, Shader.TileMode.CLAMP);
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.w = true;
        this.x = true;
    }

    @Override // i25, kvb
    public final void updateColors() {
        n35 n35Var = this.H;
        if (n35Var != null) {
            this.I = svb.r1(this.J / 255.0f, n35Var.b);
            this.K = svb.r1(this.L / 255.0f, this.H.b);
        }
        this.w = true;
        this.x = true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
