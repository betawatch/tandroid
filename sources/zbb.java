// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.opengl.Matrix;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class zbb {
    public final acb a;
    public nab d;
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

    public zbb(acb acbVar) {
        this.a = acbVar;
    }

    public final void a(int i) {
        this.b.add(new ybb(3, 0.0f, 0.0f, i, -1, 0.0f, null, null));
    }

    public final void b() {
        nab nabVar;
        boolean z = this.e;
        acb acbVar = this.a;
        if (!z) {
            int i = this.c;
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                ybb ybbVar = (ybb) arrayList.get(this.c);
                this.c++;
                int i2 = ybbVar.a;
                int i3 = ybbVar.e;
                float f = ybbVar.b;
                byte b = ybbVar.d;
                int F = g09.F(i2);
                if (F == 0) {
                    q79 q79Var = ybbVar.h;
                    if (q79Var != null) {
                        q79Var.run();
                    }
                    b();
                    return;
                }
                if (F == 1) {
                    acbVar.d = (ybbVar.c * 0.01f) + acbVar.d;
                    acbVar.e = (f * 0.01f) + acbVar.e;
                    this.f = 1;
                    this.g = (byte) 1;
                    return;
                }
                if (F == 2) {
                    this.f = b;
                    this.g = b;
                    return;
                }
                byte b2 = 0;
                if (F == 3) {
                    System.arraycopy(acbVar.c, 0, this.h, 0, 16);
                    float f2 = ybbVar.f;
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
                    this.j = acbVar.d;
                    this.k = acbVar.e;
                    return;
                }
                if (F != 4) {
                    if (F == 5) {
                        acbVar.f = f > 0.0f;
                        b();
                        return;
                    }
                    return;
                }
                this.l = true;
                ecb ecbVar = ybbVar.g;
                int i4 = acb.N;
                ValueAnimator valueAnimator = acbVar.K;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    acbVar.K = null;
                }
                RectF rectF = new RectF();
                rectF.left = ecbVar.getX() - acbVar.getX();
                rectF.top = ecbVar.getY() - acbVar.getY();
                rectF.right = rectF.left + ecbVar.getWidth();
                rectF.bottom = rectF.top + ecbVar.getHeight();
                an.F2(ecbVar);
                int childCount = acbVar.getChildCount();
                acbVar.addView(ecbVar, hyg.e(64, 64, 17));
                acbVar.w.add(Integer.valueOf(i3));
                acbVar.x.put(Integer.valueOf(childCount), Integer.valueOf(i3));
                acbVar.y.put(Integer.valueOf(childCount), rectF);
                acbVar.J = childCount;
                acbVar.I = 0.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                acbVar.K = ofFloat;
                ofFloat.addUpdateListener(new gfa(acbVar, (byte) 18));
                acbVar.K.addListener(new xbb(acbVar, b2));
                acbVar.K.setDuration(b << 4);
                acbVar.K.setInterpolator(c93.h);
                acbVar.K.start();
                return;
            }
        }
        acbVar.L = null;
        if (this.e || (nabVar = this.d) == null) {
            return;
        }
        nabVar.run();
    }

    public final void c(float f, float f2) {
        this.b.add(new ybb(2, f, f2, 0, -1, 0.0f, null, null));
    }

    public final void d(boolean z) {
        this.b.add(new ybb(6, z ? 1.0f : -1.0f, 0.0f, 0, -1, 0.0f, null, null));
    }

    public final void e(ecb ecbVar, int i, float f) {
        this.b.add(new ybb(5, 0.0f, 0.0f, 32, i, f, ecbVar, null));
    }
}
