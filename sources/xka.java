// default package

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class xka {
    public ji9 a;
    public di9 b;
    public Paint c;
    public Paint d;
    public Paint e;
    public Paint f;
    public Paint g;
    public oka h;
    public float i;
    public float j;
    public wka k;
    public tka l;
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

    public final void b(Canvas canvas, wua wuaVar, wka wkaVar) {
        float width = (wkaVar.d / wuaVar.a) * canvas.getWidth();
        float height = (wkaVar.e / wuaVar.b) * canvas.getHeight();
        float M = am.M(5.0f);
        boolean z = wkaVar.a;
        canvas.drawCircle(width, height, M, z ? this.d : this.f);
        canvas.drawCircle((wkaVar.d / wuaVar.a) * canvas.getWidth(), (wkaVar.e / wuaVar.b) * canvas.getHeight(), am.M(5.0f), z ? this.e : this.g);
    }

    public final void c(float f, float f2, boolean z) {
        float[] fArr = this.p;
        fArr[0] = f;
        fArr[1] = f2;
        d(z);
    }

    public final void d(boolean z) {
        float[] fArr = this.p;
        oka okaVar = this.h;
        if (okaVar != null) {
            float f = okaVar.h;
            if (f != 0.0f) {
                float f2 = fArr[0] - okaVar.b;
                fArr[0] = f2;
                fArr[1] = fArr[1] - okaVar.c;
                double d = f * (z ? -1 : 1);
                float cos = (float) ((Math.cos(d) * f2) - (Math.sin(d) * fArr[1]));
                float d2 = (float) zr8.d(d, fArr[1], Math.sin(d) * fArr[0]);
                oka okaVar2 = this.h;
                fArr[0] = cos + okaVar2.b;
                fArr[1] = d2 + okaVar2.c;
            }
        }
    }

    public final void e() {
        oka okaVar;
        ji9 ji9Var = this.a;
        if (ji9Var == null || ji9Var.getPainting() == null || (okaVar = this.h) == null) {
            return;
        }
        okaVar.f = ji9Var.getCurrentWeight();
        x48 painting = ji9Var.getPainting();
        oka okaVar2 = this.h;
        int currentColor = ji9Var.getCurrentColor();
        if (okaVar2 == null) {
            painting.getClass();
        } else if (painting.r != null) {
            painting.f.f(new yb5((Object) painting, (Object) okaVar2, currentColor, (byte) 24));
        }
        this.m.clear();
        this.n.clear();
        this.h = null;
        ii9 ii9Var = ji9Var.a;
        if (ii9Var != null) {
            ii9Var.v();
        }
        ji9Var.e.z = true;
    }
}
