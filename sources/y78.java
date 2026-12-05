// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class y78 {
    private Path a = new Path();
    public float b = -1.0f;
    public final ArrayList c = new ArrayList();

    public final void a(String str, float f) {
        try {
            v78 v78Var = new v78();
            v78Var.a = new ArrayList();
            v78Var.b = f * 1.0f;
            String[] split = str.split(" ");
            int i = 0;
            while (i < split.length) {
                char charAt = split[i].charAt(0);
                if (charAt == 'C') {
                    u78 u78Var = new u78();
                    u78Var.c = (Float.parseFloat(split[i + 1]) - 26.0f) * 0.293f;
                    u78Var.d = (Float.parseFloat(split[i + 2]) - 28.0f) * 0.293f;
                    u78Var.e = (Float.parseFloat(split[i + 3]) - 26.0f) * 0.293f;
                    u78Var.f = (Float.parseFloat(split[i + 4]) - 28.0f) * 0.293f;
                    u78Var.a = (Float.parseFloat(split[i + 5]) - 26.0f) * 0.293f;
                    i += 6;
                    u78Var.b = (Float.parseFloat(split[i]) - 28.0f) * 0.293f;
                    v78Var.a.add(u78Var);
                } else if (charAt == 'L') {
                    w78 w78Var = new w78();
                    w78Var.a = (Float.parseFloat(split[i + 1]) - 26.0f) * 0.293f;
                    i += 2;
                    w78Var.b = (Float.parseFloat(split[i]) - 28.0f) * 0.293f;
                    v78Var.a.add(w78Var);
                } else if (charAt == 'M') {
                    x78 x78Var = new x78();
                    x78Var.a = (Float.parseFloat(split[i + 1]) - 26.0f) * 0.293f;
                    i += 2;
                    x78Var.b = (Float.parseFloat(split[i]) - 28.0f) * 0.293f;
                    v78Var.a.add(x78Var);
                }
                i++;
            }
            this.c.add(v78Var);
        } catch (Exception e) {
            ef4.g(e, true);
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
            v78 v78Var = null;
            v78 v78Var2 = null;
            for (int i = 0; i < size; i++) {
                v78 v78Var3 = (v78) arrayList.get(i);
                if (v78Var2 != null) {
                    float f4 = v78Var2.b;
                    f3 = v78Var3.b;
                }
                f3 = v78Var3.b;
                if (f3 <= f) {
                    v78Var2 = v78Var3;
                }
                if ((v78Var == null || v78Var.b > f3) && f3 >= f) {
                    v78Var = v78Var3;
                }
            }
            if (v78Var == v78Var2) {
                v78Var2 = null;
            }
            if (v78Var2 != null && v78Var == null) {
                v78Var = v78Var2;
                v78Var2 = null;
            }
            if (v78Var == null) {
                return;
            }
            ArrayList arrayList2 = v78Var.a;
            if (v78Var2 != null && v78Var2.a.size() != arrayList2.size()) {
                return;
            }
            this.a.reset();
            int size2 = arrayList2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                Object obj = v78Var2 != null ? v78Var2.a.get(i2) : null;
                Object obj2 = arrayList2.get(i2);
                if (obj != null && obj.getClass() != obj2.getClass()) {
                    return;
                }
                if (v78Var2 != null) {
                    float f5 = v78Var2.b;
                    f2 = (f - f5) / (v78Var.b - f5);
                } else {
                    f2 = 1.0f;
                }
                if (obj2 instanceof x78) {
                    x78 x78Var = (x78) obj2;
                    x78 x78Var2 = (x78) obj;
                    Path path = this.a;
                    if (x78Var2 != null) {
                        float f6 = x78Var2.a;
                        float O = pl.O(((x78Var.a - f6) * f2) + f6);
                        float f7 = x78Var2.b;
                        path.moveTo(O, pl.O(((x78Var.b - f7) * f2) + f7));
                    } else {
                        path.moveTo(pl.O(x78Var.a), pl.O(x78Var.b));
                    }
                } else if (obj2 instanceof w78) {
                    w78 w78Var = (w78) obj2;
                    w78 w78Var2 = (w78) obj;
                    Path path2 = this.a;
                    if (w78Var2 != null) {
                        float f8 = w78Var2.a;
                        float O2 = pl.O(((w78Var.a - f8) * f2) + f8);
                        float f9 = w78Var2.b;
                        path2.lineTo(O2, pl.O(((w78Var.b - f9) * f2) + f9));
                    } else {
                        path2.lineTo(pl.O(w78Var.a), pl.O(w78Var.b));
                    }
                } else if (obj2 instanceof u78) {
                    u78 u78Var = (u78) obj2;
                    u78 u78Var2 = (u78) obj;
                    Path path3 = this.a;
                    if (u78Var2 != null) {
                        float f10 = u78Var2.c;
                        float O3 = pl.O(((u78Var.c - f10) * f2) + f10);
                        float f11 = u78Var2.d;
                        float O4 = pl.O(((u78Var.d - f11) * f2) + f11);
                        float f12 = u78Var2.e;
                        float O5 = pl.O(((u78Var.e - f12) * f2) + f12);
                        float f13 = u78Var2.f;
                        float O6 = pl.O(((u78Var.f - f13) * f2) + f13);
                        float f14 = u78Var2.a;
                        float O7 = pl.O(((u78Var.a - f14) * f2) + f14);
                        float f15 = u78Var2.b;
                        path3.cubicTo(O3, O4, O5, O6, O7, pl.O(((u78Var.b - f15) * f2) + f15));
                    } else {
                        path3.cubicTo(pl.O(u78Var.c), pl.O(u78Var.d), pl.O(u78Var.e), pl.O(u78Var.f), pl.O(u78Var.a), pl.O(u78Var.b));
                    }
                }
            }
            this.a.close();
        }
        canvas.drawPath(this.a, paint);
    }
}
