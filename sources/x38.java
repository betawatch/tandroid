// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class x38 {
    private Path a = new Path();
    public float b = -1.0f;
    public final ArrayList c = new ArrayList();

    public final void a(String str, float f) {
        try {
            u38 u38Var = new u38();
            u38Var.a = new ArrayList();
            u38Var.b = f * 1.0f;
            String[] split = str.split(" ");
            int i = 0;
            while (i < split.length) {
                char charAt = split[i].charAt(0);
                if (charAt == 'C') {
                    t38 t38Var = new t38();
                    t38Var.c = (Float.parseFloat(split[i + 1]) - 26.0f) * 0.293f;
                    t38Var.d = (Float.parseFloat(split[i + 2]) - 28.0f) * 0.293f;
                    t38Var.e = (Float.parseFloat(split[i + 3]) - 26.0f) * 0.293f;
                    t38Var.f = (Float.parseFloat(split[i + 4]) - 28.0f) * 0.293f;
                    t38Var.a = (Float.parseFloat(split[i + 5]) - 26.0f) * 0.293f;
                    i += 6;
                    t38Var.b = (Float.parseFloat(split[i]) - 28.0f) * 0.293f;
                    u38Var.a.add(t38Var);
                } else if (charAt == 'L') {
                    v38 v38Var = new v38();
                    v38Var.a = (Float.parseFloat(split[i + 1]) - 26.0f) * 0.293f;
                    i += 2;
                    v38Var.b = (Float.parseFloat(split[i]) - 28.0f) * 0.293f;
                    u38Var.a.add(v38Var);
                } else if (charAt == 'M') {
                    w38 w38Var = new w38();
                    w38Var.a = (Float.parseFloat(split[i + 1]) - 26.0f) * 0.293f;
                    i += 2;
                    w38Var.b = (Float.parseFloat(split[i]) - 28.0f) * 0.293f;
                    u38Var.a.add(w38Var);
                }
                i++;
            }
            this.c.add(u38Var);
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0026, code lost:
    
        if (r10 < r11) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Canvas canvas, Paint paint, float f) {
        float f2;
        float f3;
        if (this.b != f) {
            this.b = f;
            ArrayList arrayList = this.c;
            int size = arrayList.size();
            u38 u38Var = null;
            u38 u38Var2 = null;
            for (int i = 0; i < size; i++) {
                u38 u38Var3 = (u38) arrayList.get(i);
                if (u38Var2 != null) {
                    float f4 = u38Var2.b;
                    f3 = u38Var3.b;
                }
                f3 = u38Var3.b;
                if (f3 <= f) {
                    u38Var2 = u38Var3;
                }
                if ((u38Var == null || u38Var.b > f3) && f3 >= f) {
                    u38Var = u38Var3;
                }
            }
            if (u38Var == u38Var2) {
                u38Var2 = null;
            }
            if (u38Var2 != null && u38Var == null) {
                u38Var = u38Var2;
                u38Var2 = null;
            }
            if (u38Var == null) {
                return;
            }
            ArrayList arrayList2 = u38Var.a;
            if (u38Var2 != null && u38Var2.a.size() != arrayList2.size()) {
                return;
            }
            this.a.reset();
            int size2 = arrayList2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                Object obj = u38Var2 != null ? u38Var2.a.get(i2) : null;
                Object obj2 = arrayList2.get(i2);
                if (obj != null && obj.getClass() != obj2.getClass()) {
                    return;
                }
                if (u38Var2 != null) {
                    float f5 = u38Var2.b;
                    f2 = (f - f5) / (u38Var.b - f5);
                } else {
                    f2 = 1.0f;
                }
                if (obj2 instanceof w38) {
                    w38 w38Var = (w38) obj2;
                    w38 w38Var2 = (w38) obj;
                    Path path = this.a;
                    if (w38Var2 != null) {
                        float f6 = w38Var2.a;
                        float N = hm.N(((w38Var.a - f6) * f2) + f6);
                        float f7 = w38Var2.b;
                        path.moveTo(N, hm.N(((w38Var.b - f7) * f2) + f7));
                    } else {
                        path.moveTo(hm.N(w38Var.a), hm.N(w38Var.b));
                    }
                } else if (obj2 instanceof v38) {
                    v38 v38Var = (v38) obj2;
                    v38 v38Var2 = (v38) obj;
                    Path path2 = this.a;
                    if (v38Var2 != null) {
                        float f8 = v38Var2.a;
                        float N2 = hm.N(((v38Var.a - f8) * f2) + f8);
                        float f9 = v38Var2.b;
                        path2.lineTo(N2, hm.N(((v38Var.b - f9) * f2) + f9));
                    } else {
                        path2.lineTo(hm.N(v38Var.a), hm.N(v38Var.b));
                    }
                } else if (obj2 instanceof t38) {
                    t38 t38Var = (t38) obj2;
                    t38 t38Var2 = (t38) obj;
                    Path path3 = this.a;
                    if (t38Var2 != null) {
                        float f10 = t38Var2.c;
                        float N3 = hm.N(((t38Var.c - f10) * f2) + f10);
                        float f11 = t38Var2.d;
                        float N4 = hm.N(((t38Var.d - f11) * f2) + f11);
                        float f12 = t38Var2.e;
                        float N5 = hm.N(((t38Var.e - f12) * f2) + f12);
                        float f13 = t38Var2.f;
                        float N6 = hm.N(((t38Var.f - f13) * f2) + f13);
                        float f14 = t38Var2.a;
                        float N7 = hm.N(((t38Var.a - f14) * f2) + f14);
                        float f15 = t38Var2.b;
                        path3.cubicTo(N3, N4, N5, N6, N7, hm.N(((t38Var.b - f15) * f2) + f15));
                    } else {
                        path3.cubicTo(hm.N(t38Var.c), hm.N(t38Var.d), hm.N(t38Var.e), hm.N(t38Var.f), hm.N(t38Var.a), hm.N(t38Var.b));
                    }
                }
            }
            this.a.close();
        }
        canvas.drawPath(this.a, paint);
    }
}
