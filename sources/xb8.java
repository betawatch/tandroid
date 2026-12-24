// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import java.util.ArrayList;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class xb8 {
    private Path a = new Path();
    public float b = -1.0f;
    public final ArrayList c = new ArrayList();

    public final void a(String str, float f) {
        try {
            ub8 ub8Var = new ub8();
            ub8Var.a = new ArrayList();
            ub8Var.b = f * 1.0f;
            String[] split = str.split(" ");
            int i = 0;
            while (i < split.length) {
                char charAt = split[i].charAt(0);
                if (charAt == 'C') {
                    tb8 tb8Var = new tb8();
                    tb8Var.c = (Float.parseFloat(split[i + 1]) - 26.0f) * 0.293f;
                    tb8Var.d = (Float.parseFloat(split[i + 2]) - 28.0f) * 0.293f;
                    tb8Var.e = (Float.parseFloat(split[i + 3]) - 26.0f) * 0.293f;
                    tb8Var.f = (Float.parseFloat(split[i + 4]) - 28.0f) * 0.293f;
                    tb8Var.a = (Float.parseFloat(split[i + 5]) - 26.0f) * 0.293f;
                    i += 6;
                    tb8Var.b = (Float.parseFloat(split[i]) - 28.0f) * 0.293f;
                    ub8Var.a.add(tb8Var);
                } else if (charAt == 'L') {
                    vb8 vb8Var = new vb8();
                    vb8Var.a = (Float.parseFloat(split[i + 1]) - 26.0f) * 0.293f;
                    i += 2;
                    vb8Var.b = (Float.parseFloat(split[i]) - 28.0f) * 0.293f;
                    ub8Var.a.add(vb8Var);
                } else if (charAt == 'M') {
                    wb8 wb8Var = new wb8();
                    wb8Var.a = (Float.parseFloat(split[i + 1]) - 26.0f) * 0.293f;
                    i += 2;
                    wb8Var.b = (Float.parseFloat(split[i]) - 28.0f) * 0.293f;
                    ub8Var.a.add(wb8Var);
                }
                i++;
            }
            this.c.add(ub8Var);
        } catch (Exception e) {
            zf4.g(e, true);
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
            ub8 ub8Var = null;
            ub8 ub8Var2 = null;
            for (int i = 0; i < size; i++) {
                ub8 ub8Var3 = (ub8) arrayList.get(i);
                if (ub8Var2 != null) {
                    float f4 = ub8Var2.b;
                    f3 = ub8Var3.b;
                }
                f3 = ub8Var3.b;
                if (f3 <= f) {
                    ub8Var2 = ub8Var3;
                }
                if ((ub8Var == null || ub8Var.b > f3) && f3 >= f) {
                    ub8Var = ub8Var3;
                }
            }
            if (ub8Var == ub8Var2) {
                ub8Var2 = null;
            }
            if (ub8Var2 != null && ub8Var == null) {
                ub8Var = ub8Var2;
                ub8Var2 = null;
            }
            if (ub8Var == null) {
                return;
            }
            ArrayList arrayList2 = ub8Var.a;
            if (ub8Var2 != null && ub8Var2.a.size() != arrayList2.size()) {
                return;
            }
            this.a.reset();
            int size2 = arrayList2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                Object obj = ub8Var2 != null ? ub8Var2.a.get(i2) : null;
                Object obj2 = arrayList2.get(i2);
                if (obj != null && obj.getClass() != obj2.getClass()) {
                    return;
                }
                if (ub8Var2 != null) {
                    float f5 = ub8Var2.b;
                    f2 = (f - f5) / (ub8Var.b - f5);
                } else {
                    f2 = 1.0f;
                }
                if (obj2 instanceof wb8) {
                    wb8 wb8Var = (wb8) obj2;
                    wb8 wb8Var2 = (wb8) obj;
                    Path path = this.a;
                    if (wb8Var2 != null) {
                        float f6 = wb8Var2.a;
                        float O = bm.O(((wb8Var.a - f6) * f2) + f6);
                        float f7 = wb8Var2.b;
                        path.moveTo(O, bm.O(((wb8Var.b - f7) * f2) + f7));
                    } else {
                        path.moveTo(bm.O(wb8Var.a), bm.O(wb8Var.b));
                    }
                } else if (obj2 instanceof vb8) {
                    vb8 vb8Var = (vb8) obj2;
                    vb8 vb8Var2 = (vb8) obj;
                    Path path2 = this.a;
                    if (vb8Var2 != null) {
                        float f8 = vb8Var2.a;
                        float O2 = bm.O(((vb8Var.a - f8) * f2) + f8);
                        float f9 = vb8Var2.b;
                        path2.lineTo(O2, bm.O(((vb8Var.b - f9) * f2) + f9));
                    } else {
                        path2.lineTo(bm.O(vb8Var.a), bm.O(vb8Var.b));
                    }
                } else if (obj2 instanceof tb8) {
                    tb8 tb8Var = (tb8) obj2;
                    tb8 tb8Var2 = (tb8) obj;
                    Path path3 = this.a;
                    if (tb8Var2 != null) {
                        float f10 = tb8Var2.c;
                        float O3 = bm.O(((tb8Var.c - f10) * f2) + f10);
                        float f11 = tb8Var2.d;
                        float O4 = bm.O(((tb8Var.d - f11) * f2) + f11);
                        float f12 = tb8Var2.e;
                        float O5 = bm.O(((tb8Var.e - f12) * f2) + f12);
                        float f13 = tb8Var2.f;
                        float O6 = bm.O(((tb8Var.f - f13) * f2) + f13);
                        float f14 = tb8Var2.a;
                        float O7 = bm.O(((tb8Var.a - f14) * f2) + f14);
                        float f15 = tb8Var2.b;
                        path3.cubicTo(O3, O4, O5, O6, O7, bm.O(((tb8Var.b - f15) * f2) + f15));
                    } else {
                        path3.cubicTo(bm.O(tb8Var.c), bm.O(tb8Var.d), bm.O(tb8Var.e), bm.O(tb8Var.f), bm.O(tb8Var.a), bm.O(tb8Var.b));
                    }
                }
            }
            this.a.close();
        }
        canvas.drawPath(this.a, paint);
    }
}
