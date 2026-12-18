// default package

import android.graphics.Bitmap;
import android.util.SparseBooleanArray;
import java.util.ArrayList;
import java.util.concurrent.TimeoutException;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class zc8 {
    public final /* synthetic */ byte a = 1;
    public byte b;
    public final Object c;
    public final Object d;
    public final Object e;

    public zc8(Bitmap bitmap) {
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        this.b = (byte) 16;
        ArrayList arrayList2 = new ArrayList();
        this.e = arrayList2;
        if (bitmap.isRecycled()) {
            nn6.k("Bitmap is not valid");
            throw null;
        }
        arrayList2.add(zjd.h);
        this.c = bitmap;
        arrayList.add(c2c.d);
        arrayList.add(c2c.e);
        arrayList.add(c2c.f);
        arrayList.add(c2c.g);
        arrayList.add(c2c.h);
        arrayList.add(c2c.i);
    }

    public final zjd a() {
        ArrayList arrayList;
        zjd zjdVar;
        ArrayList arrayList2 = (ArrayList) this.e;
        Bitmap bitmap = (Bitmap) this.c;
        int height = bitmap.getHeight() * bitmap.getWidth();
        double sqrt = height > 12544 ? Math.sqrt(12544.0d / height) : -1.0d;
        int i = 0;
        Bitmap createScaledBitmap = sqrt <= 0.0d ? bitmap : Bitmap.createScaledBitmap(bitmap, (int) Math.ceil(bitmap.getWidth() * sqrt), (int) Math.ceil(bitmap.getHeight() * sqrt), false);
        int width = createScaledBitmap.getWidth();
        int height2 = createScaledBitmap.getHeight();
        int[] iArr = new int[width * height2];
        createScaledBitmap.getPixels(iArr, 0, width, 0, 0, width, height2);
        pp2 pp2Var = new pp2(iArr, this.b, arrayList2.isEmpty() ? null : (yc8[]) arrayList2.toArray(new yc8[arrayList2.size()]));
        if (createScaledBitmap != bitmap) {
            createScaledBitmap.recycle();
        }
        ArrayList arrayList3 = (ArrayList) pp2Var.d;
        ArrayList arrayList4 = (ArrayList) this.d;
        zjd zjdVar2 = new zjd(arrayList3, arrayList4);
        SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) zjdVar2.d;
        int size = arrayList4.size();
        int i2 = 0;
        while (i2 < size) {
            c2c c2cVar = (c2c) arrayList4.get(i2);
            float[] fArr = c2cVar.c;
            float[] fArr2 = c2cVar.a;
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
            rt rtVar = (rt) zjdVar2.c;
            ArrayList arrayList5 = (ArrayList) zjdVar2.b;
            int size2 = arrayList5.size();
            int i5 = i;
            float f5 = 0.0f;
            ad8 ad8Var = null;
            while (i5 < size2) {
                ad8 ad8Var2 = (ad8) arrayList5.get(i5);
                float[] b = ad8Var2.b();
                float f6 = b[1];
                float f7 = f;
                float[] fArr3 = c2cVar.b;
                if (f6 >= fArr2[i5] && f6 <= fArr2[2]) {
                    float f8 = b[2];
                    if (f8 >= fArr3[i5] && f8 <= fArr3[2] && !sparseBooleanArray.get(ad8Var2.d)) {
                        float[] b2 = ad8Var2.b();
                        arrayList = arrayList4;
                        ad8 ad8Var3 = (ad8) zjdVar2.e;
                        int i6 = ad8Var3 != null ? ad8Var3.e : 1;
                        zjdVar = zjdVar2;
                        float[] fArr4 = c2cVar.c;
                        float f9 = fArr4[i5];
                        float abs = f9 > f7 ? (1.0f - Math.abs(b2[1] - fArr2[1])) * f9 : f7;
                        float f10 = fArr4[1];
                        float abs2 = f10 > f7 ? (1.0f - Math.abs(b2[2] - fArr3[1])) * f10 : f7;
                        float f11 = fArr4[2];
                        float f12 = abs + abs2 + (f11 > f7 ? (ad8Var2.e / i6) * f11 : f7);
                        if (ad8Var == null || f12 > f5) {
                            ad8Var = ad8Var2;
                            f5 = f12;
                        }
                        i5++;
                        f = f7;
                        arrayList4 = arrayList;
                        zjdVar2 = zjdVar;
                    }
                }
                arrayList = arrayList4;
                zjdVar = zjdVar2;
                i5++;
                f = f7;
                arrayList4 = arrayList;
                zjdVar2 = zjdVar;
            }
            ArrayList arrayList6 = arrayList4;
            zjd zjdVar3 = zjdVar2;
            if (ad8Var != null) {
                sparseBooleanArray.append(ad8Var.d, true);
            }
            rtVar.put(c2cVar, ad8Var);
            i2++;
            i = i5;
            arrayList4 = arrayList6;
            zjdVar2 = zjdVar3;
        }
        zjd zjdVar4 = zjdVar2;
        sparseBooleanArray.clear();
        return zjdVar4;
    }

    public final void b(Throwable th) {
        boolean z = th instanceof TimeoutException;
        n8e n8eVar = (n8e) this.e;
        if (z) {
            n8eVar.E(v18.m1, 28, s9e.p);
            z6e.i("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", th);
        } else {
            n8eVar.E(95, 28, s9e.p);
            z6e.i("BillingClientTesting", "An error occurred while retrieving billing override.", th);
        }
        ((Runnable) this.d).run();
    }

    public final String toString() {
        switch (this.a) {
            case 1:
                int[] iArr = (int[]) this.c;
                StringBuilder sb = new StringBuilder("sim{status=");
                sb.append((int) this.b);
                sb.append(", subs=[");
                for (int i = 0; i < iArr.length; i++) {
                    if (i > 0) {
                        sb.append(',');
                    }
                    sb.append(iArr[i]);
                    sb.append(':');
                    sb.append(((String[]) this.d)[i]);
                }
                sb.append("], carrier=");
                sb.append((String) this.e);
                sb.append('}');
                return sb.toString();
            default:
                return super.toString();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public zc8(int i, String str, int[] iArr, String[] strArr) {
        this.b = i;
        this.c = iArr;
        this.d = strArr;
        this.e = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public zc8(n8e n8eVar, int i, lx2 lx2Var, Runnable runnable) {
        this.b = i;
        this.c = lx2Var;
        this.d = runnable;
        this.e = n8eVar;
    }
}
