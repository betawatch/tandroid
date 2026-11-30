// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class yz4 extends hz4 {
    public zz4 E;
    public zz4 F;
    public zz4 G;
    public l05 H;
    public int I;
    public short J;
    public int K;
    public short L;
    public final RectF M;
    public final j05 f;
    public final tz4 h;
    public final oqe n;
    public final oqe r;
    public oqe s;
    public boolean w = true;
    public boolean x = true;
    public int y = 1;

    public yz4(j05 j05Var) {
        zz4 zz4Var = zz4.b;
        this.E = zz4Var;
        this.F = zz4Var;
        this.G = zz4Var;
        this.J = (short) 255;
        this.L = (short) 255;
        this.M = new RectF();
        this.f = j05Var;
        this.h = j05Var instanceof tz4 ? (tz4) j05Var : null;
        char c = j05Var instanceof n05 ? (char) 2 : (char) 1;
        int i = Build.VERSION.SDK_INT;
        if (c == 2) {
            oqe vz4Var = i >= 29 ? new vz4(this) : new uz4(this, false);
            this.n = vz4Var;
            this.r = vz4Var;
        } else if (i >= 33) {
            this.n = new xz4(this);
            this.r = new vz4(this);
        } else if (i >= 31) {
            this.n = new wz4(this);
            this.r = new vz4(this);
        } else {
            this.n = new uz4(this, true);
            this.r = new uz4(this, false);
        }
        g(this.b);
    }

    public static float k(float f, int i, int i2) {
        return (((float) Math.floor((f - r3) / r4)) * i2) + i;
    }

    @Override // hz4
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
    
        if ((r0 instanceof uz4) != false) goto L10;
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
            oqe oqeVar = this.s;
            oqeVar.getClass();
        }
        this.s.c(canvas);
        canvas.restore();
    }

    @Override // hz4
    public final boolean e() {
        return this.s.d();
    }

    @Override // hz4
    public final void f(int i) {
        this.s.e(i / 255.0f);
        invalidateSelf();
    }

    @Override // hz4
    public final void g(i05 i05Var) {
        boolean z = i05Var.a;
        oqe oqeVar = this.r;
        oqe oqeVar2 = z ? this.n : oqeVar;
        oqe oqeVar3 = this.s;
        if (oqeVar3 != oqeVar2) {
            if (oqeVar3 != null) {
                oqeVar3.b();
            }
            this.s = oqeVar2;
            oqeVar2.e(this.c / 255.0f);
            if (this.s == oqeVar) {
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

    @Override // hz4
    public final boolean j() {
        this.s.getClass();
        return !(r0 instanceof uz4);
    }

    public final LinearGradient l(zz4 zz4Var, float f, float f2, int i, int i2) {
        int i3 = zz4Var == null ? -1 : zz4Var.a;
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
        k25.a(k25.i, i, iArr);
        int i5 = this.y;
        return (i5 == 1 || i5 == 4) ? new LinearGradient(0.0f, max2, 0.0f, f6, iArr, (float[]) null, Shader.TileMode.CLAMP) : new LinearGradient(max2, 0.0f, f6, 0.0f, iArr, (float[]) null, Shader.TileMode.CLAMP);
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.w = true;
        this.x = true;
    }

    @Override // hz4, hqb
    public final void updateColors() {
        l05 l05Var = this.H;
        if (l05Var != null) {
            this.I = pqb.p1(this.J / 255.0f, l05Var.b);
            this.K = pqb.p1(this.L / 255.0f, this.H.b);
        }
        this.w = true;
        this.x = true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
