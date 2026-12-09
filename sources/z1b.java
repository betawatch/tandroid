// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.opengl.Matrix;
import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class z1b {
    public final a2b a;
    public x0b d;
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

    public z1b(a2b a2bVar) {
        this.a = a2bVar;
    }

    public final void a(int i) {
        this.b.add(new y1b(3, 0.0f, 0.0f, i, -1, 0.0f, null, null));
    }

    public final void b() {
        x0b x0bVar;
        boolean z = this.e;
        a2b a2bVar = this.a;
        if (!z) {
            int i = this.c;
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                y1b y1bVar = (y1b) arrayList.get(this.c);
                this.c++;
                int i2 = y1bVar.a;
                int i3 = y1bVar.e;
                float f = y1bVar.b;
                byte b = y1bVar.d;
                int F = js8.F(i2);
                if (F == 0) {
                    qz8 qz8Var = y1bVar.h;
                    if (qz8Var != null) {
                        qz8Var.run();
                    }
                    b();
                    return;
                }
                if (F == 1) {
                    a2bVar.d = (y1bVar.c * 0.01f) + a2bVar.d;
                    a2bVar.e = (f * 0.01f) + a2bVar.e;
                    this.f = 1;
                    this.g = (byte) 1;
                    return;
                }
                if (F == 2) {
                    this.f = b;
                    this.g = b;
                    return;
                }
                byte b2 = 16;
                if (F == 3) {
                    System.arraycopy(a2bVar.c, 0, this.h, 0, 16);
                    float f2 = y1bVar.f;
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
                    this.j = a2bVar.d;
                    this.k = a2bVar.e;
                    return;
                }
                if (F != 4) {
                    if (F == 5) {
                        a2bVar.f = f > 0.0f;
                        b();
                        return;
                    }
                    return;
                }
                this.l = true;
                e2b e2bVar = y1bVar.g;
                int i4 = a2b.K;
                ValueAnimator valueAnimator = a2bVar.H;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    a2bVar.H = null;
                }
                RectF rectF = new RectF();
                rectF.left = e2bVar.getX() - a2bVar.getX();
                rectF.top = e2bVar.getY() - a2bVar.getY();
                rectF.right = rectF.left + e2bVar.getWidth();
                rectF.bottom = rectF.top + e2bVar.getHeight();
                bm.E2(e2bVar);
                int childCount = a2bVar.getChildCount();
                a2bVar.addView(e2bVar, k1f.e(64, 64, 17));
                a2bVar.w.add(Integer.valueOf(i3));
                a2bVar.x.put(Integer.valueOf(childCount), Integer.valueOf(i3));
                a2bVar.y.put(Integer.valueOf(childCount), rectF);
                a2bVar.G = childCount;
                a2bVar.F = 0.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                a2bVar.H = ofFloat;
                ofFloat.addUpdateListener(new y8a(a2bVar, b2));
                a2bVar.H.addListener(new h39(a2bVar, (byte) 26));
                a2bVar.H.setDuration(b << 4);
                a2bVar.H.setInterpolator(t63.h);
                a2bVar.H.start();
                return;
            }
        }
        a2bVar.I = null;
        if (this.e || (x0bVar = this.d) == null) {
            return;
        }
        x0bVar.run();
    }

    public final void c(float f, float f2) {
        this.b.add(new y1b(2, f, f2, 0, -1, 0.0f, null, null));
    }

    public final void d(boolean z) {
        this.b.add(new y1b(6, z ? 1.0f : -1.0f, 0.0f, 0, -1, 0.0f, null, null));
    }

    public final void e(e2b e2bVar, int i, float f) {
        this.b.add(new y1b(5, 0.0f, 0.0f, 32, i, f, e2bVar, null));
    }
}
