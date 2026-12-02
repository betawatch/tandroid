// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import java.util.ArrayList;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class z58 {
    private Path a = new Path();
    public float b = -1.0f;
    public final ArrayList c = new ArrayList();

    public final void a(String str, float f) {
        try {
            w58 w58Var = new w58();
            w58Var.a = new ArrayList();
            w58Var.b = f * 1.0f;
            String[] split = str.split(" ");
            int i = 0;
            while (i < split.length) {
                char charAt = split[i].charAt(0);
                if (charAt == 'C') {
                    v58 v58Var = new v58();
                    v58Var.c = (Float.parseFloat(split[i + 1]) - 26.0f) * 0.293f;
                    v58Var.d = (Float.parseFloat(split[i + 2]) - 28.0f) * 0.293f;
                    v58Var.e = (Float.parseFloat(split[i + 3]) - 26.0f) * 0.293f;
                    v58Var.f = (Float.parseFloat(split[i + 4]) - 28.0f) * 0.293f;
                    v58Var.a = (Float.parseFloat(split[i + 5]) - 26.0f) * 0.293f;
                    i += 6;
                    v58Var.b = (Float.parseFloat(split[i]) - 28.0f) * 0.293f;
                    w58Var.a.add(v58Var);
                } else if (charAt == 'L') {
                    x58 x58Var = new x58();
                    x58Var.a = (Float.parseFloat(split[i + 1]) - 26.0f) * 0.293f;
                    i += 2;
                    x58Var.b = (Float.parseFloat(split[i]) - 28.0f) * 0.293f;
                    w58Var.a.add(x58Var);
                } else if (charAt == 'M') {
                    y58 y58Var = new y58();
                    y58Var.a = (Float.parseFloat(split[i + 1]) - 26.0f) * 0.293f;
                    i += 2;
                    y58Var.b = (Float.parseFloat(split[i]) - 28.0f) * 0.293f;
                    w58Var.a.add(y58Var);
                }
                i++;
            }
            this.c.add(w58Var);
        } catch (Exception e) {
            zd4.g(e, true);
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
            w58 w58Var = null;
            w58 w58Var2 = null;
            for (int i = 0; i < size; i++) {
                w58 w58Var3 = (w58) arrayList.get(i);
                if (w58Var2 != null) {
                    float f4 = w58Var2.b;
                    f3 = w58Var3.b;
                }
                f3 = w58Var3.b;
                if (f3 <= f) {
                    w58Var2 = w58Var3;
                }
                if ((w58Var == null || w58Var.b > f3) && f3 >= f) {
                    w58Var = w58Var3;
                }
            }
            if (w58Var == w58Var2) {
                w58Var2 = null;
            }
            if (w58Var2 != null && w58Var == null) {
                w58Var = w58Var2;
                w58Var2 = null;
            }
            if (w58Var == null) {
                return;
            }
            ArrayList arrayList2 = w58Var.a;
            if (w58Var2 != null && w58Var2.a.size() != arrayList2.size()) {
                return;
            }
            this.a.reset();
            int size2 = arrayList2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                Object obj = w58Var2 != null ? w58Var2.a.get(i2) : null;
                Object obj2 = arrayList2.get(i2);
                if (obj != null && obj.getClass() != obj2.getClass()) {
                    return;
                }
                if (w58Var2 != null) {
                    float f5 = w58Var2.b;
                    f2 = (f - f5) / (w58Var.b - f5);
                } else {
                    f2 = 1.0f;
                }
                if (obj2 instanceof y58) {
                    y58 y58Var = (y58) obj2;
                    y58 y58Var2 = (y58) obj;
                    Path path = this.a;
                    if (y58Var2 != null) {
                        float f6 = y58Var2.a;
                        float O = gl.O(((y58Var.a - f6) * f2) + f6);
                        float f7 = y58Var2.b;
                        path.moveTo(O, gl.O(((y58Var.b - f7) * f2) + f7));
                    } else {
                        path.moveTo(gl.O(y58Var.a), gl.O(y58Var.b));
                    }
                } else if (obj2 instanceof x58) {
                    x58 x58Var = (x58) obj2;
                    x58 x58Var2 = (x58) obj;
                    Path path2 = this.a;
                    if (x58Var2 != null) {
                        float f8 = x58Var2.a;
                        float O2 = gl.O(((x58Var.a - f8) * f2) + f8);
                        float f9 = x58Var2.b;
                        path2.lineTo(O2, gl.O(((x58Var.b - f9) * f2) + f9));
                    } else {
                        path2.lineTo(gl.O(x58Var.a), gl.O(x58Var.b));
                    }
                } else if (obj2 instanceof v58) {
                    v58 v58Var = (v58) obj2;
                    v58 v58Var2 = (v58) obj;
                    Path path3 = this.a;
                    if (v58Var2 != null) {
                        float f10 = v58Var2.c;
                        float O3 = gl.O(((v58Var.c - f10) * f2) + f10);
                        float f11 = v58Var2.d;
                        float O4 = gl.O(((v58Var.d - f11) * f2) + f11);
                        float f12 = v58Var2.e;
                        float O5 = gl.O(((v58Var.e - f12) * f2) + f12);
                        float f13 = v58Var2.f;
                        float O6 = gl.O(((v58Var.f - f13) * f2) + f13);
                        float f14 = v58Var2.a;
                        float O7 = gl.O(((v58Var.a - f14) * f2) + f14);
                        float f15 = v58Var2.b;
                        path3.cubicTo(O3, O4, O5, O6, O7, gl.O(((v58Var.b - f15) * f2) + f15));
                    } else {
                        path3.cubicTo(gl.O(v58Var.c), gl.O(v58Var.d), gl.O(v58Var.e), gl.O(v58Var.f), gl.O(v58Var.a), gl.O(v58Var.b));
                    }
                }
            }
            this.a.close();
        }
        canvas.drawPath(this.a, paint);
    }
}
