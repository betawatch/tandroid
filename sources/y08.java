// default package

import android.graphics.Bitmap;
import android.util.SparseBooleanArray;
import java.util.ArrayList;
import java.util.concurrent.TimeoutException;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class y08 {
    public byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public y08(Bitmap bitmap) {
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        this.a = (byte) 16;
        ArrayList arrayList2 = new ArrayList();
        this.d = arrayList2;
        if (bitmap.isRecycled()) {
            wd6.i("Bitmap is not valid");
            throw null;
        }
        arrayList2.add(a3d.h);
        this.b = bitmap;
        arrayList.add(rnb.d);
        arrayList.add(rnb.e);
        arrayList.add(rnb.f);
        arrayList.add(rnb.g);
        arrayList.add(rnb.h);
        arrayList.add(rnb.i);
    }

    public final a3d a() {
        ArrayList arrayList;
        a3d a3dVar;
        ArrayList arrayList2 = (ArrayList) this.d;
        Bitmap bitmap = (Bitmap) this.b;
        int height = bitmap.getHeight() * bitmap.getWidth();
        double sqrt = height > 12544 ? Math.sqrt(12544.0d / height) : -1.0d;
        int i = 0;
        Bitmap createScaledBitmap = sqrt <= 0.0d ? bitmap : Bitmap.createScaledBitmap(bitmap, (int) Math.ceil(bitmap.getWidth() * sqrt), (int) Math.ceil(bitmap.getHeight() * sqrt), false);
        int width = createScaledBitmap.getWidth();
        int height2 = createScaledBitmap.getHeight();
        int[] iArr = new int[width * height2];
        createScaledBitmap.getPixels(iArr, 0, width, 0, 0, width, height2);
        km2 km2Var = new km2(iArr, this.a, arrayList2.isEmpty() ? null : (x08[]) arrayList2.toArray(new x08[arrayList2.size()]));
        if (createScaledBitmap != bitmap) {
            createScaledBitmap.recycle();
        }
        ArrayList arrayList3 = (ArrayList) km2Var.d;
        ArrayList arrayList4 = (ArrayList) this.c;
        a3d a3dVar2 = new a3d(arrayList3, arrayList4);
        SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) a3dVar2.d;
        int size = arrayList4.size();
        int i2 = 0;
        while (i2 < size) {
            rnb rnbVar = (rnb) arrayList4.get(i2);
            float[] fArr = rnbVar.c;
            float[] fArr2 = rnbVar.a;
            int length = fArr.length;
            float f = 0.0f;
            float f2 = 0.0f;
            for (int i3 = i; i3 < length; i3++) {
                float f3 = fArr[i3];
                if (f3 > 0.0f) {
                    f2 += f3;
                }
            }
            if (f2 != 0.0f) {
                int length2 = fArr.length;
                for (int i4 = i; i4 < length2; i4++) {
                    float f4 = fArr[i4];
                    if (f4 > 0.0f) {
                        fArr[i4] = f4 / f2;
                    }
                }
            }
            ps psVar = (ps) a3dVar2.c;
            ArrayList arrayList5 = (ArrayList) a3dVar2.b;
            int size2 = arrayList5.size();
            int i5 = i;
            float f5 = 0.0f;
            z08 z08Var = null;
            while (i5 < size2) {
                z08 z08Var2 = (z08) arrayList5.get(i5);
                float[] b = z08Var2.b();
                float f6 = b[1];
                float f7 = f;
                float[] fArr3 = rnbVar.b;
                if (f6 >= fArr2[i5] && f6 <= fArr2[2]) {
                    float f8 = b[2];
                    if (f8 >= fArr3[i5] && f8 <= fArr3[2] && !sparseBooleanArray.get(z08Var2.d)) {
                        float[] b2 = z08Var2.b();
                        arrayList = arrayList4;
                        z08 z08Var3 = (z08) a3dVar2.e;
                        int i6 = z08Var3 != null ? z08Var3.e : 1;
                        a3dVar = a3dVar2;
                        float[] fArr4 = rnbVar.c;
                        float f9 = fArr4[i5];
                        float abs = f9 > f7 ? (1.0f - Math.abs(b2[1] - fArr2[1])) * f9 : f7;
                        float f10 = fArr4[1];
                        float abs2 = f10 > f7 ? (1.0f - Math.abs(b2[2] - fArr3[1])) * f10 : f7;
                        float f11 = fArr4[2];
                        float f12 = abs + abs2 + (f11 > f7 ? (z08Var2.e / i6) * f11 : f7);
                        if (z08Var == null || f12 > f5) {
                            z08Var = z08Var2;
                            f5 = f12;
                        }
                        i5++;
                        f = f7;
                        arrayList4 = arrayList;
                        a3dVar2 = a3dVar;
                    }
                }
                arrayList = arrayList4;
                a3dVar = a3dVar2;
                i5++;
                f = f7;
                arrayList4 = arrayList;
                a3dVar2 = a3dVar;
            }
            ArrayList arrayList6 = arrayList4;
            a3d a3dVar3 = a3dVar2;
            if (z08Var != null) {
                sparseBooleanArray.append(z08Var.d, true);
            }
            psVar.put(rnbVar, z08Var);
            i2++;
            i = i5;
            arrayList4 = arrayList6;
            a3dVar2 = a3dVar3;
        }
        a3d a3dVar4 = a3dVar2;
        sparseBooleanArray.clear();
        return a3dVar4;
    }

    public final void b(Throwable th) {
        boolean z = th instanceof TimeoutException;
        rrd rrdVar = (rrd) this.d;
        if (z) {
            rrdVar.E(lq7.m1, 28, wsd.p);
            dqd.i("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", th);
        } else {
            rrdVar.E(95, 28, wsd.p);
            dqd.i("BillingClientTesting", "An error occurred while retrieving billing override.", th);
        }
        ((Runnable) this.c).run();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public y08(rrd rrdVar, int i, yt2 yt2Var, Runnable runnable) {
        this.a = i;
        this.b = yt2Var;
        this.c = runnable;
        this.d = rrdVar;
    }
}
