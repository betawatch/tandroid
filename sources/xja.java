// default package

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class xja {
    public eh9 a;
    public yg9 b;
    public Paint c;
    public Paint d;
    public Paint e;
    public Paint f;
    public Paint g;
    public oja h;
    public float i;
    public float j;
    public wja k;
    public tja l;
    public ArrayList m;
    public ArrayList n;
    public Matrix o;
    public float[] p;

    public static float a(float f, float f2, float f3, float f4, float f5, float f6) {
        float f7 = f5 - f3;
        float f8 = f6 - f4;
        float max = Math.max(Math.min((((f2 - f4) * f8) + ((f - f3) * f7)) / ((f8 * f8) + (f7 * f7)), 1.0f), 0.0f);
        float f9 = ((f7 * max) + f3) - f;
        float f10 = ((max * f8) + f4) - f2;
        return (float) Math.sqrt((f10 * f10) + (f9 * f9));
    }

    public final void b(Canvas canvas, sta staVar, wja wjaVar) {
        float width = (wjaVar.d / staVar.a) * canvas.getWidth();
        float height = (wjaVar.e / staVar.b) * canvas.getHeight();
        float M = pl.M(5.0f);
        boolean z = wjaVar.a;
        canvas.drawCircle(width, height, M, z ? this.d : this.f);
        canvas.drawCircle((wjaVar.d / staVar.a) * canvas.getWidth(), (wjaVar.e / staVar.b) * canvas.getHeight(), pl.M(5.0f), z ? this.e : this.g);
    }

    public final void c(float f, float f2, boolean z) {
        float[] fArr = this.p;
        fArr[0] = f;
        fArr[1] = f2;
        d(z);
    }

    public final void d(boolean z) {
        float[] fArr = this.p;
        oja ojaVar = this.h;
        if (ojaVar != null) {
            float f = ojaVar.h;
            if (f != 0.0f) {
                float f2 = fArr[0] - ojaVar.b;
                fArr[0] = f2;
                fArr[1] = fArr[1] - ojaVar.c;
                double d = f * (z ? -1 : 1);
                float cos = (float) ((Math.cos(d) * f2) - (Math.sin(d) * fArr[1]));
                float d2 = (float) xq8.d(d, fArr[1], Math.sin(d) * fArr[0]);
                oja ojaVar2 = this.h;
                fArr[0] = cos + ojaVar2.b;
                fArr[1] = d2 + ojaVar2.c;
            }
        }
    }

    public final void e() {
        oja ojaVar;
        eh9 eh9Var = this.a;
        if (eh9Var == null || eh9Var.getPainting() == null || (ojaVar = this.h) == null) {
            return;
        }
        ojaVar.f = eh9Var.getCurrentWeight();
        u38 painting = eh9Var.getPainting();
        oja ojaVar2 = this.h;
        int currentColor = eh9Var.getCurrentColor();
        if (ojaVar2 == null) {
            painting.getClass();
        } else if (painting.r != null) {
            painting.f.f(new na5((Object) painting, (Object) ojaVar2, currentColor, (byte) 22));
        }
        this.m.clear();
        this.n.clear();
        this.h = null;
        dh9 dh9Var = eh9Var.a;
        if (dh9Var != null) {
            dh9Var.v();
        }
        eh9Var.e.z = true;
    }
}
