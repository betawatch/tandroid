// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.text.StaticLayout;
import java.util.ArrayList;
import java.util.Stack;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ypa {
    public final hn1 a;
    public StaticLayout b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public boolean j;
    public ym k;
    public int n;
    public int o;
    public final ArrayList h = new ArrayList();
    public final Stack i = new Stack();
    private final Path l = new Path();
    public boolean m = true;
    public final ArrayList p = new ArrayList();
    public final ArrayList q = new ArrayList();
    public final RectF r = new RectF();

    public ypa(hn1 hn1Var) {
        this.a = hn1Var;
    }

    public final boolean a(int i, int i2) {
        RectF rectF;
        ArrayList arrayList;
        int i3;
        int i4;
        int i5;
        int i6;
        ArrayList arrayList2;
        float f;
        int i7;
        int i8;
        int i9;
        int i10;
        if (!this.m) {
            return false;
        }
        this.m = false;
        this.n = i;
        this.o = 0;
        int M = cm.M(4.0f);
        StaticLayout staticLayout = this.b;
        ArrayList arrayList3 = this.p;
        arrayList3.clear();
        int lineCount = staticLayout == null ? 0 : staticLayout.getLineCount();
        int M2 = cm.M(11.0f);
        int M3 = cm.M(8.0f);
        int i11 = 0;
        for (int i12 = 0; i12 < lineCount; i12 = ny6.e(i11, i12, 1, arrayList3)) {
            int ceil = (int) Math.ceil(staticLayout.getLineWidth(i12));
            if (i12 == 0 || (i10 = i11 - ceil) <= 0 || i10 > (M2 * 1.5f) + M3) {
                i11 = ceil;
            }
        }
        for (int i13 = lineCount - 2; i13 >= 0; i13--) {
            int intValue = ((Integer) arrayList3.get(i13)).intValue();
            int i14 = i11 - intValue;
            if (i14 <= 0 || i14 > (M2 * 1.5f) + M3) {
                i11 = intValue;
            }
            arrayList3.set(i13, Integer.valueOf(i11));
        }
        int M4 = cm.M(3.0f);
        int M5 = cm.M(6.0f);
        int i15 = M2 - M4;
        ArrayList arrayList4 = this.q;
        arrayList4.clear();
        this.l.reset();
        float f2 = i2;
        this.l.moveTo(f2, M);
        int i16 = 0;
        int i17 = 0;
        while (true) {
            rectF = this.r;
            if (i16 >= lineCount) {
                break;
            }
            float f3 = f2;
            int intValue2 = ((Integer) arrayList3.get(i16)).intValue();
            int lineBottom = staticLayout.getLineBottom(i16);
            StaticLayout staticLayout2 = staticLayout;
            int i18 = lineCount - 1;
            if (i16 < i18) {
                i5 = lineCount;
                i6 = ((Integer) arrayList3.get(i16 + 1)).intValue();
            } else {
                i5 = lineCount;
                i6 = 0;
            }
            int i19 = lineBottom - i17;
            if (i16 == 0 || intValue2 > i11) {
                i19 = cm.M(3.0f) + i19;
            }
            if (i16 == i18 || intValue2 > i6) {
                i19 = cm.M(3.0f) + i19;
            }
            int i20 = M3;
            float f4 = (intValue2 / 2.0f) + f3;
            int i21 = (i16 == i18 || intValue2 >= i6 || i16 == 0 || intValue2 >= i11) ? i20 : M5;
            if (i16 == 0 || intValue2 > i11) {
                arrayList2 = arrayList3;
                f = f4;
                i7 = M5;
                i8 = i19;
                rectF.set((f - M4) - M2, M, f + i15, (M2 << 1) + M);
                d();
                this.l.arcTo(rectF, -90.0f, 90.0f);
            } else if (intValue2 < i11) {
                f = f4;
                float f5 = f + i15;
                i7 = M5;
                i8 = i19;
                arrayList2 = arrayList3;
                rectF.set(f5, M, (i21 << 1) + f5, r15 + M);
                d();
                this.l.arcTo(rectF, -90.0f, -90.0f);
            } else {
                arrayList2 = arrayList3;
                f = f4;
                i7 = M5;
                i8 = i19;
            }
            M += i8;
            if (i16 == i18 || intValue2 >= i6) {
                i9 = i8;
            } else {
                M -= cm.M(3.0f);
                i9 = i8 - cm.M(3.0f);
            }
            if (i16 != 0 && intValue2 < i11) {
                M -= cm.M(3.0f);
                i9 -= cm.M(3.0f);
            }
            arrayList4.add(Integer.valueOf(i9));
            if (i16 == i18 || intValue2 > i6) {
                rectF.set((f - M4) - M2, M - (M2 << 1), f + i15, M);
                d();
                this.l.arcTo(rectF, 0.0f, 90.0f);
            } else if (intValue2 < i6) {
                float f6 = f + i15;
                rectF.set(f6, M - r4, (i21 << 1) + f6, M);
                d();
                this.l.arcTo(rectF, 180.0f, -90.0f);
            }
            i16++;
            i11 = intValue2;
            i17 = lineBottom;
            f2 = f3;
            staticLayout = staticLayout2;
            lineCount = i5;
            M3 = i20;
            M5 = i7;
            arrayList3 = arrayList2;
        }
        ArrayList arrayList5 = arrayList3;
        int i22 = M3;
        int i23 = M5;
        int i24 = lineCount - 1;
        int i25 = i24;
        while (i25 >= 0) {
            if (i25 != 0) {
                arrayList = arrayList5;
                i3 = ((Integer) arrayList.get(i25 - 1)).intValue();
            } else {
                arrayList = arrayList5;
                i3 = 0;
            }
            int intValue3 = ((Integer) arrayList.get(i25)).intValue();
            int intValue4 = i25 != i24 ? ((Integer) arrayList.get(i25 + 1)).intValue() : 0;
            float f7 = i2 - (intValue3 / 2);
            int i26 = (i25 == i24 || intValue3 >= intValue4 || i25 == 0 || intValue3 >= i3) ? i22 : i23;
            if (i25 == i24 || intValue3 > intValue4) {
                arrayList5 = arrayList;
                i4 = i24;
                rectF.set(f7 - i15, M - (M2 << 1), M4 + f7 + M2, M);
                d();
                this.l.arcTo(rectF, 90.0f, 90.0f);
            } else if (intValue3 < intValue4) {
                float f8 = f7 - i15;
                arrayList5 = arrayList;
                i4 = i24;
                rectF.set(f8 - (i26 << 1), M - r15, f8, M);
                d();
                this.l.arcTo(rectF, 90.0f, -90.0f);
            } else {
                arrayList5 = arrayList;
                i4 = i24;
            }
            M -= ((Integer) arrayList4.get(i25)).intValue();
            if (i25 == 0 || intValue3 > i3) {
                rectF.set(f7 - i15, M, f7 + M4 + M2, (M2 << 1) + M);
                d();
                this.l.arcTo(rectF, 180.0f, 90.0f);
            } else if (intValue3 < i3) {
                float f9 = f7 - i15;
                rectF.set(f9 - (i26 << 1), M, f9, r12 + M);
                d();
                this.l.arcTo(rectF, 0.0f, -90.0f);
            }
            i25--;
            i24 = i4;
        }
        this.l.close();
        return true;
    }

    public final void b(Canvas canvas, Paint paint, Paint paint2) {
        canvas.drawPath(this.l, paint);
        if (paint2 != null) {
            canvas.drawPath(this.l, paint2);
        }
    }

    public final void c(RectF rectF, float f) {
        this.l.rewind();
        this.l.addRoundRect(rectF, f, f, Path.Direction.CW);
        this.n = (int) rectF.left;
        this.o = (int) Math.ceil(rectF.right);
    }

    public final void d() {
        float f = this.n;
        RectF rectF = this.r;
        this.n = (int) Math.min(f, rectF.left);
        this.o = (int) Math.max(this.o, rectF.right);
    }
}
