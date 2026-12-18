// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class zg8 {
    private Path a = new Path();
    public float b = -1.0f;
    public final ArrayList c = new ArrayList();

    public final void a(String str, float f) {
        try {
            wg8 wg8Var = new wg8();
            wg8Var.a = new ArrayList();
            wg8Var.b = f * 1.0f;
            String[] split = str.split(" ");
            int i = 0;
            while (i < split.length) {
                char charAt = split[i].charAt(0);
                if (charAt == 'C') {
                    vg8 vg8Var = new vg8();
                    vg8Var.c = (Float.parseFloat(split[i + 1]) - 26.0f) * 0.293f;
                    vg8Var.d = (Float.parseFloat(split[i + 2]) - 28.0f) * 0.293f;
                    vg8Var.e = (Float.parseFloat(split[i + 3]) - 26.0f) * 0.293f;
                    vg8Var.f = (Float.parseFloat(split[i + 4]) - 28.0f) * 0.293f;
                    vg8Var.a = (Float.parseFloat(split[i + 5]) - 26.0f) * 0.293f;
                    i += 6;
                    vg8Var.b = (Float.parseFloat(split[i]) - 28.0f) * 0.293f;
                    wg8Var.a.add(vg8Var);
                } else if (charAt == 'L') {
                    xg8 xg8Var = new xg8();
                    xg8Var.a = (Float.parseFloat(split[i + 1]) - 26.0f) * 0.293f;
                    i += 2;
                    xg8Var.b = (Float.parseFloat(split[i]) - 28.0f) * 0.293f;
                    wg8Var.a.add(xg8Var);
                } else if (charAt == 'M') {
                    yg8 yg8Var = new yg8();
                    yg8Var.a = (Float.parseFloat(split[i + 1]) - 26.0f) * 0.293f;
                    i += 2;
                    yg8Var.b = (Float.parseFloat(split[i]) - 28.0f) * 0.293f;
                    wg8Var.a.add(yg8Var);
                }
                i++;
            }
            this.c.add(wg8Var);
        } catch (Exception e) {
            pj4.g(e, true);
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
            wg8 wg8Var = null;
            wg8 wg8Var2 = null;
            for (int i = 0; i < size; i++) {
                wg8 wg8Var3 = (wg8) arrayList.get(i);
                if (wg8Var2 != null) {
                    float f4 = wg8Var2.b;
                    f3 = wg8Var3.b;
                }
                f3 = wg8Var3.b;
                if (f3 <= f) {
                    wg8Var2 = wg8Var3;
                }
                if ((wg8Var == null || wg8Var.b > f3) && f3 >= f) {
                    wg8Var = wg8Var3;
                }
            }
            if (wg8Var == wg8Var2) {
                wg8Var2 = null;
            }
            if (wg8Var2 != null && wg8Var == null) {
                wg8Var = wg8Var2;
                wg8Var2 = null;
            }
            if (wg8Var == null) {
                return;
            }
            ArrayList arrayList2 = wg8Var.a;
            if (wg8Var2 != null && wg8Var2.a.size() != arrayList2.size()) {
                return;
            }
            this.a.reset();
            int size2 = arrayList2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                Object obj = wg8Var2 != null ? wg8Var2.a.get(i2) : null;
                Object obj2 = arrayList2.get(i2);
                if (obj != null && obj.getClass() != obj2.getClass()) {
                    return;
                }
                if (wg8Var2 != null) {
                    float f5 = wg8Var2.b;
                    f2 = (f - f5) / (wg8Var.b - f5);
                } else {
                    f2 = 1.0f;
                }
                if (obj2 instanceof yg8) {
                    yg8 yg8Var = (yg8) obj2;
                    yg8 yg8Var2 = (yg8) obj;
                    Path path = this.a;
                    if (yg8Var2 != null) {
                        float f6 = yg8Var2.a;
                        float O = cm.O(((yg8Var.a - f6) * f2) + f6);
                        float f7 = yg8Var2.b;
                        path.moveTo(O, cm.O(((yg8Var.b - f7) * f2) + f7));
                    } else {
                        path.moveTo(cm.O(yg8Var.a), cm.O(yg8Var.b));
                    }
                } else if (obj2 instanceof xg8) {
                    xg8 xg8Var = (xg8) obj2;
                    xg8 xg8Var2 = (xg8) obj;
                    Path path2 = this.a;
                    if (xg8Var2 != null) {
                        float f8 = xg8Var2.a;
                        float O2 = cm.O(((xg8Var.a - f8) * f2) + f8);
                        float f9 = xg8Var2.b;
                        path2.lineTo(O2, cm.O(((xg8Var.b - f9) * f2) + f9));
                    } else {
                        path2.lineTo(cm.O(xg8Var.a), cm.O(xg8Var.b));
                    }
                } else if (obj2 instanceof vg8) {
                    vg8 vg8Var = (vg8) obj2;
                    vg8 vg8Var2 = (vg8) obj;
                    Path path3 = this.a;
                    if (vg8Var2 != null) {
                        float f10 = vg8Var2.c;
                        float O3 = cm.O(((vg8Var.c - f10) * f2) + f10);
                        float f11 = vg8Var2.d;
                        float O4 = cm.O(((vg8Var.d - f11) * f2) + f11);
                        float f12 = vg8Var2.e;
                        float O5 = cm.O(((vg8Var.e - f12) * f2) + f12);
                        float f13 = vg8Var2.f;
                        float O6 = cm.O(((vg8Var.f - f13) * f2) + f13);
                        float f14 = vg8Var2.a;
                        float O7 = cm.O(((vg8Var.a - f14) * f2) + f14);
                        float f15 = vg8Var2.b;
                        path3.cubicTo(O3, O4, O5, O6, O7, cm.O(((vg8Var.b - f15) * f2) + f15));
                    } else {
                        path3.cubicTo(cm.O(vg8Var.c), cm.O(vg8Var.d), cm.O(vg8Var.e), cm.O(vg8Var.f), cm.O(vg8Var.a), cm.O(vg8Var.b));
                    }
                }
            }
            this.a.close();
        }
        canvas.drawPath(this.a, paint);
    }
}
