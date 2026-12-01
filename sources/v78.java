// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public class v78 extends View {
    public final Paint E;
    public boolean F;
    public boolean G;
    public int a;
    public final atb b;
    public float c;
    public boolean d;
    public int e;
    public int f;
    public final kl h;
    public final kl n;
    public int r;
    public int s;
    public int w;
    public int x;
    public RadialGradient y;

    public v78(Context context, atb atbVar) {
        super(context);
        this.c = 0.0f;
        q53 q53Var = q53.h;
        this.h = new kl(this, 350L, q53Var);
        this.n = new kl(this, 350L, q53Var);
        this.E = new Paint(1);
        this.b = atbVar;
        this.a = etb.v0(etb.s8, atbVar);
        b(-1, -1, false);
    }

    public final void b(int i, int i2, boolean z) {
        wf7 wf7Var;
        vf7 vf7Var = null;
        if (i2 >= 0 && i >= 0 && (wf7Var = fg7.s1(i).G3) != null) {
            vf7Var = wf7Var.d(i2);
        }
        c(vf7Var, z);
    }

    public final void c(vf7 vf7Var, boolean z) {
        this.d = false;
        atb atbVar = this.b;
        if (vf7Var == null) {
            this.d = true;
            int v0 = etb.v0(etb.s8, atbVar);
            this.f = v0;
            this.e = v0;
        } else {
            boolean b = atbVar != null ? atbVar.b() : etb.I.o();
            this.e = vf7Var.c(b);
            this.f = vf7Var.d(b);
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
        int v0;
        boolean z = this.d;
        kl klVar = this.n;
        kl klVar2 = this.h;
        if (z && (this.e != (v0 = etb.v0(etb.s8, this.b)) || this.f != v0)) {
            this.f = v0;
            this.e = v0;
            klVar2.a(v0, true);
            klVar.a(v0, true);
        }
        int a = klVar2.a(this.e, false);
        int a2 = klVar.a(this.f, false);
        RadialGradient radialGradient = this.y;
        Paint paint = this.E;
        if (radialGradient == null || this.r != a || this.s != a2 || this.w != getWidth() || this.x != getHeight()) {
            this.w = getWidth();
            this.x = getHeight();
            float f = this.w;
            float f2 = f / 2.0f;
            float f3 = this.x;
            float f4 = f3 * 0.4f;
            Typeface typeface = gl.a;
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
        paint.setAlpha(this.F ? or7.d4 : (int) (this.c * 255.0f));
        canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
    }

    public int getActionBarButtonColor() {
        int i = etb.v8;
        atb atbVar = this.b;
        return yn2.f(this.c, etb.v0(i, atbVar), this.d ? etb.v0(i, atbVar) : -1);
    }

    public int getColor() {
        return yn2.f(this.c, etb.v0(etb.s8, this.b), yn2.f(0.75f, this.h.c, this.n.c));
    }

    public int getTabsViewBackgroundColor() {
        int i = etb.s8;
        atb atbVar = this.b;
        int v0 = gl.B(etb.v0(i, atbVar)) > 0.721f ? etb.v0(etb.v8, atbVar) : etb.a(0.08f, -0.08f, etb.v0(i, atbVar));
        kl klVar = this.h;
        int i2 = klVar.c;
        kl klVar2 = this.n;
        return yn2.f(this.c, v0, gl.B(yn2.f(0.75f, i2, klVar2.c)) > 0.721f ? etb.v0(etb.v6, atbVar) : etb.a(0.08f, -0.08f, yn2.f(0.75f, klVar.c, klVar2.c)));
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        if (!this.G) {
            i2 = zo8.E(230.0f, gl.m, TLObject.FLAG_30);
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
