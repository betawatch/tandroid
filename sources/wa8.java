// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public class wa8 extends View {
    public final Paint E;
    public boolean F;
    public boolean G;
    public int a;
    public final ewb b;
    public float c;
    public boolean d;
    public int e;
    public int f;
    public final em h;
    public final em n;
    public int r;
    public int s;
    public int w;
    public int x;
    public RadialGradient y;

    public wa8(Context context, ewb ewbVar) {
        super(context);
        this.c = 0.0f;
        r63 r63Var = r63.h;
        this.h = new em(this, 350L, r63Var);
        this.n = new em(this, 350L, r63Var);
        this.E = new Paint(1);
        this.b = ewbVar;
        this.a = jwb.w0(jwb.s8, ewbVar);
        b(-1, -1, false);
    }

    public final void b(int i, int i2, boolean z) {
        bi7 bi7Var;
        ai7 ai7Var = null;
        if (i2 >= 0 && i >= 0 && (bi7Var = li7.s1(i).I3) != null) {
            ai7Var = bi7Var.d(i2);
        }
        c(ai7Var, z);
    }

    public final void c(ai7 ai7Var, boolean z) {
        this.d = false;
        ewb ewbVar = this.b;
        if (ai7Var == null) {
            this.d = true;
            int w0 = jwb.w0(jwb.s8, ewbVar);
            this.f = w0;
            this.e = w0;
        } else {
            boolean b = ewbVar != null ? ewbVar.b() : jwb.I.o();
            this.e = ai7Var.c(b);
            this.f = ai7Var.d(b);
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
        int w0;
        boolean z = this.d;
        em emVar = this.n;
        em emVar2 = this.h;
        if (z && (this.e != (w0 = jwb.w0(jwb.s8, this.b)) || this.f != w0)) {
            this.f = w0;
            this.e = w0;
            emVar2.a(w0, true);
            emVar.a(w0, true);
        }
        int a = emVar2.a(this.e, false);
        int a2 = emVar.a(this.f, false);
        RadialGradient radialGradient = this.y;
        Paint paint = this.E;
        if (radialGradient == null || this.r != a || this.s != a2 || this.w != getWidth() || this.x != getHeight()) {
            this.w = getWidth();
            this.x = getHeight();
            float f = this.w;
            float f2 = f / 2.0f;
            float f3 = this.x;
            float f4 = f3 * 0.4f;
            Typeface typeface = am.a;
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
        paint.setAlpha(this.F ? ru7.d4 : (int) (this.c * 255.0f));
        canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
    }

    public int getActionBarButtonColor() {
        int i = jwb.v8;
        ewb ewbVar = this.b;
        return vo2.f(this.c, jwb.w0(i, ewbVar), this.d ? jwb.w0(i, ewbVar) : -1);
    }

    public int getColor() {
        return vo2.f(this.c, jwb.w0(jwb.s8, this.b), vo2.f(0.75f, this.h.c, this.n.c));
    }

    public int getTabsViewBackgroundColor() {
        int i = jwb.s8;
        ewb ewbVar = this.b;
        int w0 = am.B(jwb.w0(i, ewbVar)) > 0.721f ? jwb.w0(jwb.v8, ewbVar) : jwb.a(0.08f, -0.08f, jwb.w0(i, ewbVar));
        em emVar = this.h;
        int i2 = emVar.c;
        em emVar2 = this.n;
        return vo2.f(this.c, w0, am.B(vo2.f(0.75f, i2, emVar2.c)) > 0.721f ? jwb.w0(jwb.v6, ewbVar) : jwb.a(0.08f, -0.08f, vo2.f(0.75f, emVar.c, emVar2.c)));
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        if (!this.G) {
            i2 = zr8.B(230.0f, am.m, TLObject.FLAG_30);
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
