// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public class yb8 extends View {
    public final Paint E;
    public boolean F;
    public boolean G;
    public int a;
    public final rxb b;
    public float c;
    public boolean d;
    public int e;
    public int f;
    public final fm h;
    public final fm n;
    public int r;
    public int s;
    public int w;
    public int x;
    public RadialGradient y;

    public yb8(Context context, rxb rxbVar) {
        super(context);
        this.c = 0.0f;
        f73 f73Var = f73.h;
        this.h = new fm(this, 350L, f73Var);
        this.n = new fm(this, 350L, f73Var);
        this.E = new Paint(1);
        this.b = rxbVar;
        this.a = vxb.u0(vxb.m8, rxbVar);
        b(-1, -1, false);
    }

    public final void b(int i, int i2, boolean z) {
        yi7 yi7Var;
        xi7 xi7Var = null;
        if (i2 >= 0 && i >= 0 && (yi7Var = ij7.s1(i).I3) != null) {
            xi7Var = yi7Var.d(i2);
        }
        c(xi7Var, z);
    }

    public final void c(xi7 xi7Var, boolean z) {
        this.d = false;
        rxb rxbVar = this.b;
        if (xi7Var == null) {
            this.d = true;
            int u0 = vxb.u0(vxb.m8, rxbVar);
            this.f = u0;
            this.e = u0;
        } else {
            boolean a = rxbVar != null ? rxbVar.a() : vxb.I.o();
            this.e = xi7Var.c(a);
            this.f = xi7Var.d(a);
        }
        if (!z) {
            this.h.a(this.e, true);
            this.n.a(this.f, true);
        }
        invalidate();
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        int u0;
        boolean z = this.d;
        fm fmVar = this.n;
        fm fmVar2 = this.h;
        if (z && (this.e != (u0 = vxb.u0(vxb.m8, this.b)) || this.f != u0)) {
            this.f = u0;
            this.e = u0;
            fmVar2.a(u0, true);
            fmVar.a(u0, true);
        }
        int a = fmVar2.a(this.e, false);
        int a2 = fmVar.a(this.f, false);
        RadialGradient radialGradient = this.y;
        Paint paint = this.E;
        if (radialGradient == null || this.r != a || this.s != a2 || this.w != getWidth() || this.x != getHeight()) {
            this.w = getWidth();
            this.x = getHeight();
            float f = this.w;
            float f2 = f / 2.0f;
            float f3 = this.x;
            float f4 = f3 * 0.4f;
            Typeface typeface = bm.a;
            float f5 = f - 0.0f;
            float f6 = f3 - 0.0f;
            float sqrt = ((float) Math.sqrt((f6 * f6) + (f5 * f5))) * 0.75f;
            this.s = a2;
            this.r = a;
            RadialGradient radialGradient2 = new RadialGradient(f2, f4, sqrt, new int[]{a2, a}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
            this.y = radialGradient2;
            paint.setShader(radialGradient2);
            a();
        }
        if (this.c >= 1.0f || this.F) {
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.drawColor(this.a);
        }
        paint.setAlpha(this.F ? ov7.d4 : (int) (this.c * 255.0f));
        canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
    }

    public int getActionBarButtonColor() {
        int i = vxb.p8;
        rxb rxbVar = this.b;
        return hp2.f(this.c, vxb.u0(i, rxbVar), this.d ? vxb.u0(i, rxbVar) : -1);
    }

    public int getColor() {
        return hp2.f(this.c, vxb.u0(vxb.m8, this.b), hp2.f(0.75f, this.h.c, this.n.c));
    }

    public int getTabsViewBackgroundColor() {
        int i = vxb.m8;
        rxb rxbVar = this.b;
        int u0 = bm.B(vxb.u0(i, rxbVar)) > 0.721f ? vxb.u0(vxb.p8, rxbVar) : vxb.a(0.08f, -0.08f, vxb.u0(i, rxbVar));
        fm fmVar = this.h;
        int i2 = fmVar.c;
        fm fmVar2 = this.n;
        return hp2.f(this.c, u0, bm.B(hp2.f(0.75f, i2, fmVar2.c)) > 0.721f ? vxb.u0(vxb.p6, rxbVar) : vxb.a(0.08f, -0.08f, hp2.f(0.75f, fmVar.c, fmVar2.c)));
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        if (!this.G) {
            i2 = View.MeasureSpec.makeMeasureSpec(bm.M(230.0f) + bm.m, TLObject.FLAG_30);
        }
        super.onMeasure(i, i2);
    }

    public void setProgressToGradient(float f) {
        if (Math.abs(this.c - f) > 0.001f) {
            this.c = f;
            a();
            invalidate();
        }
    }

    public void a() {
    }
}
