// default package

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class vfa {
    public hd9 a;
    public bd9 b;
    public Paint c;
    public Paint d;
    public Paint e;
    public Paint f;
    public Paint g;
    public mfa h;
    public float i;
    public float j;
    public ufa k;
    public rfa l;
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

    public final void b(Canvas canvas, kpa kpaVar, ufa ufaVar) {
        float width = (ufaVar.d / kpaVar.a) * canvas.getWidth();
        float height = (ufaVar.e / kpaVar.b) * canvas.getHeight();
        float L = hm.L(5.0f);
        boolean z = ufaVar.a;
        canvas.drawCircle(width, height, L, z ? this.d : this.f);
        canvas.drawCircle((ufaVar.d / kpaVar.a) * canvas.getWidth(), (ufaVar.e / kpaVar.b) * canvas.getHeight(), hm.L(5.0f), z ? this.e : this.g);
    }

    public final void c(float f, float f2, boolean z) {
        float[] fArr = this.p;
        fArr[0] = f;
        fArr[1] = f2;
        d(z);
    }

    public final void d(boolean z) {
        float[] fArr = this.p;
        mfa mfaVar = this.h;
        if (mfaVar != null) {
            float f = mfaVar.h;
            if (f != 0.0f) {
                float f2 = fArr[0] - mfaVar.b;
                fArr[0] = f2;
                fArr[1] = fArr[1] - mfaVar.c;
                double d = f * (z ? -1 : 1);
                float cos = (float) ((Math.cos(d) * f2) - (Math.sin(d) * fArr[1]));
                float d2 = (float) um8.d(d, fArr[1], Math.sin(d) * fArr[0]);
                mfa mfaVar2 = this.h;
                fArr[0] = cos + mfaVar2.b;
                fArr[1] = d2 + mfaVar2.c;
            }
        }
    }

    public final void e() {
        mfa mfaVar;
        hd9 hd9Var = this.a;
        if (hd9Var == null || hd9Var.getPainting() == null || (mfaVar = this.h) == null) {
            return;
        }
        mfaVar.f = hd9Var.getCurrentWeight();
        wz7 painting = hd9Var.getPainting();
        mfa mfaVar2 = this.h;
        int currentColor = hd9Var.getCurrentColor();
        if (mfaVar2 == null) {
            painting.getClass();
        } else if (painting.r != null) {
            painting.f.f(new d85((Object) painting, (Object) mfaVar2, currentColor, (byte) 21));
        }
        this.m.clear();
        this.n.clear();
        this.h = null;
        gd9 gd9Var = hd9Var.a;
        if (gd9Var != null) {
            gd9Var.t();
        }
        hd9Var.e.z = true;
    }
}
