// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.opengl.Matrix;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class wra {
    public final xra a;
    public fqa d;
    public int f;
    public byte g;
    public float j;
    public float k;
    public final ArrayList b = new ArrayList();
    public int c = 0;
    public boolean e = false;
    public final float[] h = new float[16];
    public float[] i = new float[16];
    public boolean l = false;

    public wra(xra xraVar) {
        this.a = xraVar;
    }

    public final void a(int i) {
        this.b.add(new vra(3, 0.0f, 0.0f, i, -1, 0.0f, null, null));
    }

    public final void b() {
        fqa fqaVar;
        boolean z = this.e;
        xra xraVar = this.a;
        if (!z) {
            int i = this.c;
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                vra vraVar = (vra) arrayList.get(this.c);
                char c = 1;
                this.c++;
                int i2 = vraVar.a;
                int i3 = vraVar.e;
                float f = vraVar.b;
                byte b = vraVar.d;
                int F = qm8.F(i2);
                if (F == 0) {
                    ft8 ft8Var = vraVar.h;
                    if (ft8Var != null) {
                        ft8Var.run();
                    }
                    b();
                    return;
                }
                if (F == 1) {
                    xraVar.d = (vraVar.c * 0.01f) + xraVar.d;
                    xraVar.e = (f * 0.01f) + xraVar.e;
                    this.f = 1;
                    this.g = (byte) 1;
                    return;
                }
                if (F == 2) {
                    this.f = b;
                    this.g = b;
                    return;
                }
                if (F == 3) {
                    System.arraycopy(xraVar.c, 0, this.h, 0, 16);
                    float f2 = vraVar.f;
                    float[] fArr = new float[16];
                    Matrix.setIdentityM(fArr, 0);
                    if (f2 != 0.0f) {
                        Matrix.rotateM(fArr, 0, -f2, 0.0f, 0.0f, 1.0f);
                    }
                    if (i3 == 0) {
                        Matrix.rotateM(fArr, 0, 90.0f, 0.0f, 1.0f, 0.0f);
                    } else if (i3 == 1) {
                        Matrix.rotateM(fArr, 0, -90.0f, 0.0f, 1.0f, 0.0f);
                    } else if (i3 == 2) {
                        Matrix.rotateM(fArr, 0, 90.0f, 1.0f, 0.0f, 0.0f);
                    } else if (i3 == 3) {
                        Matrix.rotateM(fArr, 0, -90.0f, 1.0f, 0.0f, 0.0f);
                    } else if (i3 == 4) {
                        Matrix.rotateM(fArr, 0, 180.0f, 0.0f, 1.0f, 0.0f);
                    }
                    this.i = fArr;
                    this.g = b;
                    this.f = b;
                    this.j = xraVar.d;
                    this.k = xraVar.e;
                    return;
                }
                if (F != 4) {
                    if (F == 5) {
                        xraVar.f = f > 0.0f;
                        b();
                        return;
                    }
                    return;
                }
                this.l = true;
                bsa bsaVar = vraVar.g;
                int i4 = xra.N;
                ValueAnimator valueAnimator = xraVar.K;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    xraVar.K = null;
                }
                RectF rectF = new RectF();
                rectF.left = bsaVar.getX() - xraVar.getX();
                rectF.top = bsaVar.getY() - xraVar.getY();
                rectF.right = rectF.left + bsaVar.getWidth();
                rectF.bottom = rectF.top + bsaVar.getHeight();
                pm.F2(bsaVar);
                int childCount = xraVar.getChildCount();
                xraVar.addView(bsaVar, f2i.e(64, 64, 17));
                xraVar.w.add(Integer.valueOf(i3));
                xraVar.x.put(Integer.valueOf(childCount), Integer.valueOf(i3));
                xraVar.y.put(Integer.valueOf(childCount), rectF);
                xraVar.J = childCount;
                xraVar.I = 0.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                xraVar.K = ofFloat;
                ofFloat.addUpdateListener(new vx9(xraVar, (byte) 18));
                xraVar.K.addListener(new qna(xraVar, c == true ? 1 : 0));
                xraVar.K.setDuration(b << 4);
                xraVar.K.setInterpolator(q33.h);
                xraVar.K.start();
                return;
            }
        }
        xraVar.L = null;
        if (this.e || (fqaVar = this.d) == null) {
            return;
        }
        fqaVar.run();
    }

    public final void c(float f, float f2) {
        this.b.add(new vra(2, f, f2, 0, -1, 0.0f, null, null));
    }

    public final void d(boolean z) {
        this.b.add(new vra(6, z ? 1.0f : -1.0f, 0.0f, 0, -1, 0.0f, null, null));
    }

    public final void e(bsa bsaVar, int i, float f) {
        this.b.add(new vra(5, 0.0f, 0.0f, 32, i, f, bsaVar, null));
    }
}
