// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class x58 {
    private Path a = new Path();
    public float b = -1.0f;
    public final ArrayList c = new ArrayList();

    public final void a(String str, float f) {
        try {
            u58 u58Var = new u58();
            u58Var.a = new ArrayList();
            u58Var.b = f * 1.0f;
            String[] split = str.split(" ");
            int i = 0;
            while (i < split.length) {
                char charAt = split[i].charAt(0);
                if (charAt == 'C') {
                    t58 t58Var = new t58();
                    t58Var.c = (Float.parseFloat(split[i + 1]) - 26.0f) * 0.293f;
                    t58Var.d = (Float.parseFloat(split[i + 2]) - 28.0f) * 0.293f;
                    t58Var.e = (Float.parseFloat(split[i + 3]) - 26.0f) * 0.293f;
                    t58Var.f = (Float.parseFloat(split[i + 4]) - 28.0f) * 0.293f;
                    t58Var.a = (Float.parseFloat(split[i + 5]) - 26.0f) * 0.293f;
                    i += 6;
                    t58Var.b = (Float.parseFloat(split[i]) - 28.0f) * 0.293f;
                    u58Var.a.add(t58Var);
                } else if (charAt == 'L') {
                    v58 v58Var = new v58();
                    v58Var.a = (Float.parseFloat(split[i + 1]) - 26.0f) * 0.293f;
                    i += 2;
                    v58Var.b = (Float.parseFloat(split[i]) - 28.0f) * 0.293f;
                    u58Var.a.add(v58Var);
                } else if (charAt == 'M') {
                    w58 w58Var = new w58();
                    w58Var.a = (Float.parseFloat(split[i + 1]) - 26.0f) * 0.293f;
                    i += 2;
                    w58Var.b = (Float.parseFloat(split[i]) - 28.0f) * 0.293f;
                    u58Var.a.add(w58Var);
                }
                i++;
            }
            this.c.add(u58Var);
        } catch (Exception e) {
            ae4.g(e, true);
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
            u58 u58Var = null;
            u58 u58Var2 = null;
            for (int i = 0; i < size; i++) {
                u58 u58Var3 = (u58) arrayList.get(i);
                if (u58Var2 != null) {
                    float f4 = u58Var2.b;
                    f3 = u58Var3.b;
                }
                f3 = u58Var3.b;
                if (f3 <= f) {
                    u58Var2 = u58Var3;
                }
                if ((u58Var == null || u58Var.b > f3) && f3 >= f) {
                    u58Var = u58Var3;
                }
            }
            if (u58Var == u58Var2) {
                u58Var2 = null;
            }
            if (u58Var2 != null && u58Var == null) {
                u58Var = u58Var2;
                u58Var2 = null;
            }
            if (u58Var == null) {
                return;
            }
            ArrayList arrayList2 = u58Var.a;
            if (u58Var2 != null && u58Var2.a.size() != arrayList2.size()) {
                return;
            }
            this.a.reset();
            int size2 = arrayList2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                Object obj = u58Var2 != null ? u58Var2.a.get(i2) : null;
                Object obj2 = arrayList2.get(i2);
                if (obj != null && obj.getClass() != obj2.getClass()) {
                    return;
                }
                if (u58Var2 != null) {
                    float f5 = u58Var2.b;
                    f2 = (f - f5) / (u58Var.b - f5);
                } else {
                    f2 = 1.0f;
                }
                if (obj2 instanceof w58) {
                    w58 w58Var = (w58) obj2;
                    w58 w58Var2 = (w58) obj;
                    Path path = this.a;
                    if (w58Var2 != null) {
                        float f6 = w58Var2.a;
                        float O = gl.O(((w58Var.a - f6) * f2) + f6);
                        float f7 = w58Var2.b;
                        path.moveTo(O, gl.O(((w58Var.b - f7) * f2) + f7));
                    } else {
                        path.moveTo(gl.O(w58Var.a), gl.O(w58Var.b));
                    }
                } else if (obj2 instanceof v58) {
                    v58 v58Var = (v58) obj2;
                    v58 v58Var2 = (v58) obj;
                    Path path2 = this.a;
                    if (v58Var2 != null) {
                        float f8 = v58Var2.a;
                        float O2 = gl.O(((v58Var.a - f8) * f2) + f8);
                        float f9 = v58Var2.b;
                        path2.lineTo(O2, gl.O(((v58Var.b - f9) * f2) + f9));
                    } else {
                        path2.lineTo(gl.O(v58Var.a), gl.O(v58Var.b));
                    }
                } else if (obj2 instanceof t58) {
                    t58 t58Var = (t58) obj2;
                    t58 t58Var2 = (t58) obj;
                    Path path3 = this.a;
                    if (t58Var2 != null) {
                        float f10 = t58Var2.c;
                        float O3 = gl.O(((t58Var.c - f10) * f2) + f10);
                        float f11 = t58Var2.d;
                        float O4 = gl.O(((t58Var.d - f11) * f2) + f11);
                        float f12 = t58Var2.e;
                        float O5 = gl.O(((t58Var.e - f12) * f2) + f12);
                        float f13 = t58Var2.f;
                        float O6 = gl.O(((t58Var.f - f13) * f2) + f13);
                        float f14 = t58Var2.a;
                        float O7 = gl.O(((t58Var.a - f14) * f2) + f14);
                        float f15 = t58Var2.b;
                        path3.cubicTo(O3, O4, O5, O6, O7, gl.O(((t58Var.b - f15) * f2) + f15));
                    } else {
                        path3.cubicTo(gl.O(t58Var.c), gl.O(t58Var.d), gl.O(t58Var.e), gl.O(t58Var.f), gl.O(t58Var.a), gl.O(t58Var.b));
                    }
                }
            }
            this.a.close();
        }
        canvas.drawPath(this.a, paint);
    }
}
