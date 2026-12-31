// default package

import android.graphics.Bitmap;
import android.util.SparseBooleanArray;
import java.util.ArrayList;
import java.util.concurrent.TimeoutException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class x38 {
    public final /* synthetic */ byte a = 1;
    public byte b;
    public final Object c;
    public final Object d;
    public final Object e;

    public x38(Bitmap bitmap) {
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        this.b = (byte) 16;
        ArrayList arrayList2 = new ArrayList();
        this.e = arrayList2;
        if (bitmap.isRecycled()) {
            qf6.j("Bitmap is not valid");
            throw null;
        }
        arrayList2.add(r7g.f);
        this.c = bitmap;
        arrayList.add(uqe.d);
        arrayList.add(uqe.e);
        arrayList.add(uqe.f);
        arrayList.add(uqe.g);
        arrayList.add(uqe.h);
        arrayList.add(uqe.i);
    }

    public final r7g a() {
        ArrayList arrayList;
        r7g r7gVar;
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
        hm2 hm2Var = new hm2(iArr, this.b, arrayList2.isEmpty() ? null : (w38[]) arrayList2.toArray(new w38[arrayList2.size()]));
        if (createScaledBitmap != bitmap) {
            createScaledBitmap.recycle();
        }
        ArrayList arrayList3 = (ArrayList) hm2Var.d;
        ArrayList arrayList4 = (ArrayList) this.d;
        r7g r7gVar2 = new r7g();
        r7gVar2.a = arrayList3;
        r7gVar2.c = new SparseBooleanArray();
        r7gVar2.b = new cu(0);
        int size = arrayList3.size();
        int i2 = TLObject.FLAG_31;
        y38 y38Var = null;
        for (int i3 = 0; i3 < size; i3++) {
            y38 y38Var2 = (y38) arrayList3.get(i3);
            int i4 = y38Var2.e;
            if (i4 > i2) {
                y38Var = y38Var2;
                i2 = i4;
            }
        }
        r7gVar2.d = y38Var;
        SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) r7gVar2.c;
        int size2 = arrayList4.size();
        int i5 = 0;
        while (i5 < size2) {
            uqe uqeVar = (uqe) arrayList4.get(i5);
            float[] fArr = uqeVar.c;
            float[] fArr2 = uqeVar.a;
            int length = fArr.length;
            float f = 0.0f;
            float f2 = 0.0f;
            for (int i6 = i; i6 < length; i6++) {
                float f3 = fArr[i6];
                if (f3 > 0.0f) {
                    f2 += f3;
                }
            }
            if (f2 != 0.0f) {
                int length2 = fArr.length;
                for (int i7 = i; i7 < length2; i7++) {
                    float f4 = fArr[i7];
                    if (f4 > 0.0f) {
                        fArr[i7] = f4 / f2;
                    }
                }
            }
            cu cuVar = (cu) r7gVar2.b;
            ArrayList arrayList5 = (ArrayList) r7gVar2.a;
            int size3 = arrayList5.size();
            int i8 = i;
            float f5 = 0.0f;
            y38 y38Var3 = null;
            while (i8 < size3) {
                y38 y38Var4 = (y38) arrayList5.get(i8);
                float[] b = y38Var4.b();
                float f6 = b[1];
                float f7 = f;
                float[] fArr3 = uqeVar.b;
                if (f6 >= fArr2[i8] && f6 <= fArr2[2]) {
                    float f8 = b[2];
                    if (f8 >= fArr3[i8] && f8 <= fArr3[2] && !sparseBooleanArray.get(y38Var4.d)) {
                        float[] b2 = y38Var4.b();
                        arrayList = arrayList4;
                        y38 y38Var5 = (y38) r7gVar2.d;
                        int i9 = y38Var5 != null ? y38Var5.e : 1;
                        r7gVar = r7gVar2;
                        float[] fArr4 = uqeVar.c;
                        float f9 = fArr4[i8];
                        float abs = f9 > f7 ? (1.0f - Math.abs(b2[1] - fArr2[1])) * f9 : f7;
                        float f10 = fArr4[1];
                        float abs2 = f10 > f7 ? (1.0f - Math.abs(b2[2] - fArr3[1])) * f10 : f7;
                        float f11 = fArr4[2];
                        float f12 = abs + abs2 + (f11 > f7 ? (y38Var4.e / i9) * f11 : f7);
                        if (y38Var3 == null || f12 > f5) {
                            y38Var3 = y38Var4;
                            f5 = f12;
                        }
                        i8++;
                        f = f7;
                        arrayList4 = arrayList;
                        r7gVar2 = r7gVar;
                    }
                }
                arrayList = arrayList4;
                r7gVar = r7gVar2;
                i8++;
                f = f7;
                arrayList4 = arrayList;
                r7gVar2 = r7gVar;
            }
            ArrayList arrayList6 = arrayList4;
            r7g r7gVar3 = r7gVar2;
            if (y38Var3 != null) {
                sparseBooleanArray.append(y38Var3.d, true);
            }
            cuVar.put(uqeVar, y38Var3);
            i5++;
            i = i8;
            arrayList4 = arrayList6;
            r7gVar2 = r7gVar3;
        }
        r7g r7gVar4 = r7gVar2;
        sparseBooleanArray.clear();
        return r7gVar4;
    }

    public final boolean b(int i) {
        for (int i2 : (int[]) this.c) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    public final void c(Throwable th) {
        boolean z = th instanceof TimeoutException;
        awg awgVar = (awg) this.e;
        if (z) {
            awgVar.E(ws7.m1, 28, exg.p);
            mug.i("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", th);
        } else {
            awgVar.E(95, 28, exg.p);
            mug.i("BillingClientTesting", "An error occurred while retrieving billing override.", th);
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
    public x38(int i, int[] iArr, String[] strArr, String str) {
        this.b = i;
        this.c = iArr;
        this.d = strArr;
        this.e = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public x38(awg awgVar, int i, au2 au2Var, Runnable runnable) {
        this.b = i;
        this.c = au2Var;
        this.d = runnable;
        this.e = awgVar;
    }
}
