// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Stack;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class yna {
    public static yna l;
    public final lp3 a = new lp3("SpoilerEffectBitmapFactory", 3);
    public final pe[] b = new pe[wna.C.length];
    public final lq8[] c = new lq8[2];
    public int d = 0;
    public Bitmap e;
    public Canvas f;
    public Paint g;
    public long h;
    public ArrayList i;
    public boolean j;
    public final int k;

    public yna() {
        boolean z = false;
        int M = pm.M(yda.o() == 2 ? 150.0f : 100.0f);
        Point point = pm.q;
        int min = (int) Math.min(Math.min(point.x, point.y) * 0.5f, M);
        this.k = min < pm.M(80.0f) ? pm.M(80.0f) : min;
        int i = 0;
        while (true) {
            pe[] peVarArr = this.b;
            if (i >= peVarArr.length) {
                return;
            }
            pe peVar = new pe((byte) 20, z);
            peVar.c = new float[64];
            peVar.b = 0;
            peVarArr[i] = peVar;
            i++;
        }
    }

    public final void a(Canvas canvas) {
        ArrayList arrayList;
        int i;
        int[] iArr;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        ocg ocgVar;
        int i7;
        int i8;
        yna ynaVar = this;
        pe[] peVarArr = ynaVar.b;
        int i9 = 0;
        for (pe peVar : peVarArr) {
            peVar.b = 0;
        }
        int i10 = 0;
        while (true) {
            arrayList = ynaVar.i;
            if (i10 >= 100) {
                break;
            }
            wna wnaVar = (wna) arrayList.get(i10);
            float[][] fArr = wna.D;
            int[] iArr2 = wnaVar.f;
            float[] fArr2 = wnaVar.e;
            int length = peVarArr.length;
            float[] fArr3 = wna.C;
            if (length != fArr3.length) {
                i = i10;
                i2 = i9;
            } else {
                long currentTimeMillis = System.currentTimeMillis();
                int min = (int) Math.min(currentTimeMillis - wnaVar.j, 34L);
                wnaVar.j = currentTimeMillis;
                ArrayList arrayList2 = wnaVar.h;
                Stack stack = wnaVar.c;
                int i11 = wnaVar.d;
                int length2 = fArr3.length;
                Rect bounds = wnaVar.getBounds();
                float f = bounds.left;
                float f2 = bounds.top;
                float width = bounds.width();
                float height = bounds.height();
                RectF rectF = wnaVar.z;
                i = i10;
                float f3 = rectF.left;
                float f4 = rectF.top;
                float f5 = rectF.right;
                float f6 = rectF.bottom;
                float f7 = min;
                float f8 = f7 / 500.0f;
                int size = arrayList2.size();
                int i12 = 0;
                while (i12 < size) {
                    int i13 = size;
                    sna snaVar = (sna) arrayList2.get(i12);
                    float f9 = width;
                    float[][] fArr4 = fArr;
                    float min2 = Math.min(snaVar.g + f7, snaVar.f);
                    snaVar.g = min2;
                    float f10 = snaVar.a;
                    float f11 = snaVar.b;
                    boolean z = f10 < f3 || f10 > f5 || f11 < f4 || f11 > f6;
                    if (min2 >= snaVar.f || z) {
                        if (stack.size() < i11) {
                            stack.push(snaVar);
                        }
                        int i14 = i13 - 1;
                        if (i12 != i14) {
                            arrayList2.set(i12, (sna) arrayList2.get(i14));
                        }
                        arrayList2.remove(i14);
                        size = i13 - 1;
                        i12--;
                    } else {
                        float f12 = snaVar.e * f8;
                        snaVar.a = (snaVar.c * f12) + f10;
                        snaVar.b = (snaVar.d * f12) + f11;
                        size = i13;
                    }
                    i12++;
                    width = f9;
                    fArr = fArr4;
                }
                float f13 = width;
                float[][] fArr5 = fArr;
                int size2 = arrayList2.size();
                if (size2 < i11) {
                    int i15 = i11 - size2;
                    int i16 = 14;
                    float f14 = -1.0f;
                    Arrays.fill(fArr2, 0, Math.min(i15, 14), -1.0f);
                    int i17 = 0;
                    int i18 = 0;
                    while (i17 < i15) {
                        float f15 = fArr2[i18];
                        if (f15 == f14) {
                            f15 = Utilities.c.nextFloat();
                            fArr2[i18] = f15;
                        }
                        int i19 = i18 + 1;
                        if (i19 == i16) {
                            i19 = 0;
                        }
                        sna snaVar2 = !stack.isEmpty() ? (sna) stack.pop() : new sna();
                        int i20 = 0;
                        while (true) {
                            ocgVar = Utilities.c;
                            i7 = i17;
                            snaVar2.a = (ocgVar.nextFloat() * f13) + f;
                            float nextFloat = (ocgVar.nextFloat() * height) + f2;
                            snaVar2.b = nextFloat;
                            int i21 = i20 + 1;
                            i8 = i19;
                            float f16 = snaVar2.a;
                            if ((f16 < f3 || f16 > f5 || nextFloat < f4 || nextFloat > f6) && i21 < 4) {
                                i19 = i8;
                                i20 = i21;
                                i17 = i7;
                            }
                        }
                        double d = ((f15 * 3.141592653589793d) * 2.0d) - 3.141592653589793d;
                        snaVar2.c = (float) Math.cos(d);
                        snaVar2.d = (float) Math.sin(d);
                        snaVar2.g = 0.0f;
                        snaVar2.f = ocgVar.nextInt(2000) + 1000;
                        snaVar2.e = (f15 * 6.0f) + 4.0f;
                        snaVar2.h = ocgVar.nextInt(length2);
                        arrayList2.add(snaVar2);
                        i17 = i7 + 1;
                        i18 = i8;
                        iArr2 = iArr2;
                        i16 = 14;
                        f14 = -1.0f;
                    }
                    iArr = iArr2;
                    size2 = arrayList2.size();
                } else {
                    iArr = iArr2;
                }
                for (int i22 = 0; i22 < length2; i22++) {
                    iArr[i22] = 0;
                }
                int i23 = wnaVar.x;
                int i24 = 0;
                while (i24 < size2) {
                    sna snaVar3 = (sna) arrayList2.get(i24);
                    float f17 = snaVar3.a;
                    float f18 = snaVar3.b;
                    int i25 = snaVar3.h;
                    float[] fArr6 = fArr5[i25];
                    int i26 = iArr[i25];
                    int i27 = i26 + 1;
                    if (i27 >= fArr6.length) {
                        i3 = size2;
                    } else {
                        fArr6[i26] = f17;
                        fArr6[i27] = f18;
                        int i28 = i26 + 2;
                        float f19 = wnaVar.b[i25];
                        if (f17 < f19 && (i6 = i26 + 3) < fArr6.length) {
                            fArr6[i28] = i23 + f17;
                            fArr6[i6] = f18;
                            i28 = i26 + 4;
                        }
                        float f20 = i23;
                        float f21 = f20 - f19;
                        if (f17 > f21) {
                            int i29 = i28 + 1;
                            i3 = size2;
                            if (i29 < fArr6.length) {
                                fArr6[i28] = f17 - f20;
                                fArr6[i29] = f18;
                                i28 += 2;
                            }
                        } else {
                            i3 = size2;
                        }
                        if (f18 < f19 && (i5 = i28 + 1) < fArr6.length) {
                            fArr6[i28] = f17;
                            fArr6[i5] = f18 + f20;
                            i28 += 2;
                        }
                        if (f18 > f21 && (i4 = i28 + 1) < fArr6.length) {
                            fArr6[i28] = f17;
                            fArr6[i4] = f18 - f20;
                            i28 += 2;
                        }
                        iArr[i25] = i28;
                    }
                    i24++;
                    size2 = i3;
                }
                for (int i30 = 0; i30 < length2; i30++) {
                    pe peVar2 = peVarArr[i30];
                    float[] fArr7 = fArr5[i30];
                    int i31 = iArr[i30];
                    int i32 = peVar2.b + i31;
                    float[] fArr8 = (float[]) peVar2.c;
                    if (i32 > fArr8.length) {
                        fArr8 = Arrays.copyOf((float[]) peVar2.c, Math.max(i32, fArr8.length << 1));
                        peVar2.c = fArr8;
                    }
                    System.arraycopy(fArr7, 0, fArr8, peVar2.b, i31);
                    peVar2.b += i31;
                }
                i2 = 0;
            }
            i10 = i + 1;
            ynaVar = this;
            i9 = i2;
        }
        wna wnaVar2 = (wna) arrayList.get(i9);
        wnaVar2.getClass();
        float[] fArr9 = wna.C;
        if (peVarArr.length == fArr9.length) {
            for (int i33 = 0; i33 < fArr9.length; i33++) {
                pe peVar3 = peVarArr[i33];
                Paint paint = wnaVar2.a[i33];
                int i34 = peVar3.b;
                if (i34 > 0) {
                    canvas.drawPoints((float[]) peVar3.c, 0, i34, paint);
                }
            }
        }
    }
}
