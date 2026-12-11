// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.util.Log;
import android.util.SparseArray;
import com.google.firebase.components.ComponentRegistrar;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ws2 implements ps2, bnb {
    public static final us2 n = new us2(0);
    public static final byte[] r = {0, 7, 8, 15};
    public static final byte[] s = {0, 119, -120, -1};
    public static final byte[] w = {0, 17, 34, 51, 68, 85, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1};
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object h;

    /* JADX WARN: Multi-variable type inference failed */
    public ws2(Executor executor, ArrayList arrayList, ArrayList arrayList2, ts2 ts2Var) {
        this.a = new HashMap();
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashSet();
        this.f = new AtomicReference();
        f74 f74Var = new f74(executor);
        this.e = f74Var;
        this.h = ts2Var;
        ArrayList arrayList3 = new ArrayList();
        int i = 0;
        Object[] objArr = 0;
        arrayList3.add(es2.c(f74Var, f74.class, omb.class, d69.class));
        arrayList3.add(es2.c(this, ws2.class, new Class[0]));
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            es2 es2Var = (es2) obj;
            if (es2Var != null) {
                arrayList3.add(es2Var);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        int size2 = arrayList.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList.get(i3);
            i3++;
            arrayList4.add(obj2);
        }
        ArrayList arrayList5 = new ArrayList();
        synchronized (this) {
            Iterator it = arrayList4.iterator();
            while (it.hasNext()) {
                try {
                    ComponentRegistrar componentRegistrar = (ComponentRegistrar) ((v49) it.next()).get();
                    if (componentRegistrar != null) {
                        arrayList3.addAll(((ts2) this.h).e(componentRegistrar));
                        it.remove();
                    }
                } catch (ox5 e) {
                    it.remove();
                    Log.w("ComponentDiscovery", "Invalid component registrar.", e);
                }
            }
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                Object[] array = ((es2) it2.next()).b.toArray();
                int length = array.length;
                int i4 = 0;
                while (true) {
                    if (i4 < length) {
                        Object obj3 = array[i4];
                        if (obj3.toString().contains("kotlinx.coroutines.CoroutineDispatcher")) {
                            if (((HashSet) this.d).contains(obj3.toString())) {
                                it2.remove();
                                break;
                            }
                            ((HashSet) this.d).add(obj3.toString());
                        }
                        i4++;
                    }
                }
            }
            if (((HashMap) this.a).isEmpty()) {
                jpe.a(arrayList3);
            } else {
                ArrayList arrayList6 = new ArrayList(((HashMap) this.a).keySet());
                arrayList6.addAll(arrayList3);
                jpe.a(arrayList6);
            }
            int size3 = arrayList3.size();
            int i5 = 0;
            while (i5 < size3) {
                Object obj4 = arrayList3.get(i5);
                i5++;
                es2 es2Var2 = (es2) obj4;
                ((HashMap) this.a).put(es2Var2, new z76(new vs2(this, es2Var2, objArr == true ? 1 : 0)));
            }
            arrayList5.addAll(t(arrayList3));
            arrayList5.addAll(u());
            q();
        }
        int size4 = arrayList5.size();
        while (i < size4) {
            Object obj5 = arrayList5.get(i);
            i++;
            ((Runnable) obj5).run();
        }
        Boolean bool = (Boolean) ((AtomicReference) this.f).get();
        if (bool != null) {
            h((HashMap) this.a, bool.booleanValue());
        }
    }

    public static byte[] g(int i, int i2, jf1 jf1Var) {
        byte[] bArr = new byte[i];
        for (int i3 = 0; i3 < i; i3++) {
            bArr[i3] = (byte) jf1Var.f(i2);
        }
        return bArr;
    }

    public static int[] j() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i = 1; i < 16; i++) {
            if (i < 8) {
                iArr[i] = l(ru7.d4, (i & 1) != 0 ? 255 : 0, (i & 2) != 0 ? 255 : 0, (i & 4) != 0 ? 255 : 0);
            } else {
                int i2 = i & 1;
                int i3 = ru7.K1;
                int i4 = i2 != 0 ? 127 : 0;
                int i5 = (i & 2) != 0 ? 127 : 0;
                if ((i & 4) == 0) {
                    i3 = 0;
                }
                iArr[i] = l(ru7.d4, i4, i5, i3);
            }
        }
        return iArr;
    }

    public static int[] k() {
        int i;
        int[] iArr = new int[256];
        iArr[0] = 0;
        for (int i2 = 0; i2 < 256; i2++) {
            int i3 = ru7.d4;
            if (i2 < 8) {
                int i4 = (i2 & 1) != 0 ? 255 : 0;
                int i5 = (i2 & 2) != 0 ? 255 : 0;
                if ((i2 & 4) == 0) {
                    i3 = 0;
                }
                iArr[i2] = l(63, i4, i5, i3);
            } else {
                int i6 = i2 & 136;
                int i7 = ru7.z2;
                if (i6 == 0) {
                    int i8 = ((i2 & 1) != 0 ? 85 : 0) + ((i2 & 16) != 0 ? 170 : 0);
                    int i9 = ((i2 & 2) != 0 ? 85 : 0) + ((i2 & 32) != 0 ? 170 : 0);
                    i = (i2 & 4) == 0 ? 0 : 85;
                    if ((i2 & 64) == 0) {
                        i7 = 0;
                    }
                    iArr[i2] = l(ru7.d4, i8, i9, i + i7);
                } else if (i6 == 8) {
                    int i10 = ((i2 & 1) != 0 ? 85 : 0) + ((i2 & 16) != 0 ? 170 : 0);
                    int i11 = ((i2 & 2) != 0 ? 85 : 0) + ((i2 & 32) != 0 ? 170 : 0);
                    i = (i2 & 4) == 0 ? 0 : 85;
                    if ((i2 & 64) == 0) {
                        i7 = 0;
                    }
                    iArr[i2] = l(ru7.K1, i10, i11, i + i7);
                } else if (i6 == 128) {
                    iArr[i2] = l(ru7.d4, ((i2 & 1) != 0 ? 43 : 0) + ru7.K1 + ((i2 & 16) != 0 ? 85 : 0), ((i2 & 2) != 0 ? 43 : 0) + ru7.K1 + ((i2 & 32) != 0 ? 85 : 0), ((i2 & 4) == 0 ? 0 : 43) + ru7.K1 + ((i2 & 64) == 0 ? 0 : 85));
                } else if (i6 == 136) {
                    iArr[i2] = l(ru7.d4, ((i2 & 1) != 0 ? 43 : 0) + ((i2 & 16) != 0 ? 85 : 0), ((i2 & 2) != 0 ? 43 : 0) + ((i2 & 32) != 0 ? 85 : 0), ((i2 & 4) == 0 ? 0 : 43) + ((i2 & 64) == 0 ? 0 : 85));
                }
            }
        }
        return iArr;
    }

    public static int l(int i, int i2, int i3, int i4) {
        return (i << 24) | (i2 << 16) | (i3 << 8) | i4;
    }

    public static void n(byte[] bArr, int[] iArr, int i, int i2, int i3, Paint paint, Canvas canvas) {
        boolean z;
        int i4;
        int i5;
        int f;
        int i6;
        byte[] bArr2;
        boolean z2;
        int i7;
        int f2;
        int i8;
        int i9;
        int i10;
        int i11;
        boolean z3;
        boolean z4;
        int f3;
        int i12;
        Paint paint2 = paint;
        jf1 jf1Var = new jf1(bArr.length, bArr);
        int i13 = i2;
        int i14 = i3;
        byte[] bArr3 = null;
        byte[] bArr4 = null;
        byte[] bArr5 = null;
        while (jf1Var.b() != 0) {
            int i15 = 8;
            int f4 = jf1Var.f(8);
            if (f4 != 240) {
                int i16 = 3;
                int i17 = 2;
                int i18 = 4;
                switch (f4) {
                    case 16:
                        byte[] bArr6 = i == 3 ? bArr3 == null ? s : bArr3 : i == 2 ? bArr5 == null ? r : bArr5 : null;
                        boolean z5 = false;
                        while (true) {
                            int f5 = jf1Var.f(2);
                            if (f5 != 0) {
                                z = z5;
                                i4 = f5;
                                i5 = 1;
                            } else {
                                if (jf1Var.e()) {
                                    f = jf1Var.f(3) + 3;
                                    z = z5;
                                    i4 = jf1Var.f(2);
                                } else {
                                    if (jf1Var.e()) {
                                        z = z5;
                                        i5 = 1;
                                    } else {
                                        int f6 = jf1Var.f(2);
                                        if (f6 == 0) {
                                            z = true;
                                        } else if (f6 == 1) {
                                            z = z5;
                                            i5 = 2;
                                        } else if (f6 == 2) {
                                            i5 = jf1Var.f(4) + 12;
                                            i4 = jf1Var.f(2);
                                            z = z5;
                                        } else if (f6 != 3) {
                                            z = z5;
                                        } else {
                                            f = jf1Var.f(8) + 29;
                                            i4 = jf1Var.f(2);
                                            z = z5;
                                        }
                                        i4 = 0;
                                        i5 = 0;
                                    }
                                    i4 = 0;
                                }
                                i5 = f;
                            }
                            if (i5 == 0 || paint2 == null) {
                                i6 = i13;
                            } else {
                                if (bArr6 != 0) {
                                    i4 = bArr6[i4];
                                }
                                paint2.setColor(iArr[i4]);
                                i6 = i13;
                                canvas.drawRect(i13, i14, i13 + i5, i14 + 1, paint2);
                            }
                            i13 = i6 + i5;
                            if (z) {
                                jf1Var.c();
                                break;
                            } else {
                                paint2 = paint;
                                z5 = z;
                            }
                        }
                    case 17:
                        if (i == 3) {
                            bArr2 = bArr4 == null ? w : bArr4;
                        } else {
                            bArr2 = null;
                        }
                        boolean z6 = false;
                        while (true) {
                            int f7 = jf1Var.f(i18);
                            if (f7 != 0) {
                                z2 = z6;
                                i8 = f7;
                                i7 = 1;
                            } else if (jf1Var.e()) {
                                if (jf1Var.e()) {
                                    int f8 = jf1Var.f(i17);
                                    if (f8 == 0) {
                                        z2 = z6;
                                        i7 = 1;
                                    } else if (f8 != 1) {
                                        if (f8 == i17) {
                                            i7 = jf1Var.f(i18) + 9;
                                            f2 = jf1Var.f(i18);
                                        } else if (f8 != i16) {
                                            z2 = z6;
                                            i7 = 0;
                                        } else {
                                            i7 = jf1Var.f(i15) + 25;
                                            f2 = jf1Var.f(i18);
                                        }
                                        i8 = f2;
                                    } else {
                                        z2 = z6;
                                        i7 = i17;
                                    }
                                    i8 = 0;
                                } else {
                                    i7 = jf1Var.f(i17) + 4;
                                    i8 = jf1Var.f(i18);
                                }
                                z2 = z6;
                            } else {
                                int f9 = jf1Var.f(i16);
                                if (f9 != 0) {
                                    i7 = f9 + 2;
                                    z2 = z6;
                                    i8 = 0;
                                } else {
                                    z2 = true;
                                    i7 = 0;
                                    i8 = 0;
                                }
                            }
                            if (i7 == 0 || paint2 == null) {
                                i9 = i13;
                                i10 = i16;
                                i11 = i17;
                            } else {
                                if (bArr2 != 0) {
                                    i8 = bArr2[i8];
                                }
                                paint2.setColor(iArr[i8]);
                                i10 = i16;
                                i11 = 2;
                                i9 = i13;
                                canvas.drawRect(i13, i14, i13 + i7, i14 + 1, paint2);
                            }
                            i13 = i9 + i7;
                            if (z2) {
                                jf1Var.c();
                                break;
                            } else {
                                z6 = z2;
                                i16 = i10;
                                i17 = i11;
                                i18 = 4;
                                i15 = 8;
                            }
                        }
                    case 18:
                        while (true) {
                            int f10 = jf1Var.f(8);
                            if (f10 != 0) {
                                z4 = z3;
                                f3 = 1;
                            } else if (jf1Var.e()) {
                                z4 = z3;
                                f3 = jf1Var.f(7);
                                f10 = jf1Var.f(8);
                            } else {
                                int f11 = jf1Var.f(7);
                                if (f11 != 0) {
                                    z4 = z3;
                                    f3 = f11;
                                    f10 = 0;
                                } else {
                                    z4 = true;
                                    f10 = 0;
                                    f3 = 0;
                                }
                            }
                            if (f3 == 0 || paint2 == null) {
                                i12 = i13;
                            } else {
                                paint2.setColor(iArr[f10]);
                                i12 = i13;
                                canvas.drawRect(i13, i14, i13 + f3, i14 + 1, paint2);
                            }
                            i13 = i12 + f3;
                            z3 = z4 ? false : z4;
                        }
                        break;
                    default:
                        switch (f4) {
                            case 32:
                                bArr5 = g(4, 4, jf1Var);
                                break;
                            case 33:
                                bArr3 = g(4, 8, jf1Var);
                                break;
                            case 34:
                                bArr4 = g(16, 8, jf1Var);
                                break;
                        }
                }
            } else {
                i14 += 2;
                i13 = i2;
            }
            paint2 = paint;
        }
    }

    public static qu3 o(jf1 jf1Var, int i) {
        int f;
        int i2;
        int f2;
        int i3;
        int i4;
        int i5 = 8;
        int f3 = jf1Var.f(8);
        jf1Var.n(8);
        int i6 = 2;
        int i7 = i - 2;
        int i8 = 0;
        int[] iArr = {0, -1, -16777216, -8421505};
        int[] j = j();
        int[] k = k();
        while (i7 > 0) {
            int f4 = jf1Var.f(i5);
            int f5 = jf1Var.f(i5);
            int[] iArr2 = (f5 & 128) != 0 ? iArr : (f5 & 64) != 0 ? j : k;
            if ((f5 & 1) != 0) {
                i3 = jf1Var.f(i5);
                i4 = jf1Var.f(i5);
                f = jf1Var.f(i5);
                f2 = jf1Var.f(i5);
                i2 = i7 - 6;
            } else {
                int f6 = jf1Var.f(6) << i6;
                int f7 = jf1Var.f(4) << 4;
                f = jf1Var.f(4) << 4;
                i2 = i7 - 4;
                f2 = jf1Var.f(i6) << 6;
                i3 = f6;
                i4 = f7;
            }
            if (i3 == 0) {
                i4 = i8;
                f = i4;
                f2 = 255;
            }
            double d = i3;
            double d2 = i4 - 128;
            double d3 = f - 128;
            iArr2[f4] = l((byte) (255 - (f2 & ru7.d4)), nkc.i((int) ((1.402d * d2) + d), 0, ru7.d4), nkc.i((int) ((d - (0.34414d * d3)) - (d2 * 0.71414d)), 0, ru7.d4), nkc.i((int) ((d3 * 1.772d) + d), 0, ru7.d4));
            i7 = i2;
            i8 = 0;
            f3 = f3;
            k = k;
            i5 = 8;
            i6 = 2;
        }
        return new qu3(f3, iArr, j, k);
    }

    public static su3 p(jf1 jf1Var) {
        byte[] bArr;
        int f = jf1Var.f(16);
        jf1Var.n(4);
        int f2 = jf1Var.f(2);
        boolean e = jf1Var.e();
        jf1Var.n(1);
        byte[] bArr2 = nkc.b;
        if (f2 == 1) {
            jf1Var.n(jf1Var.f(8) << 4);
        } else if (f2 == 0) {
            int f3 = jf1Var.f(16);
            int f4 = jf1Var.f(16);
            if (f3 > 0) {
                bArr2 = new byte[f3];
                jf1Var.i(f3, bArr2);
            }
            if (f4 > 0) {
                bArr = new byte[f4];
                jf1Var.i(f4, bArr);
                return new su3(f, e, bArr2, bArr);
            }
        }
        bArr = bArr2;
        return new su3(f, e, bArr2, bArr);
    }

    @Override // ps2
    public final Object a(Class cls) {
        return f(i89.a(cls));
    }

    @Override // ps2
    public final Set b(i89 i89Var) {
        v49 v49Var;
        synchronized (this) {
            v49Var = (b86) ((HashMap) this.c).get(i89Var);
            if (v49Var == null) {
                v49Var = n;
            }
        }
        return (Set) v49Var.get();
    }

    @Override // ps2
    public final v49 c(Class cls) {
        return e(i89.a(cls));
    }

    @Override // ps2
    public final h18 d(i89 i89Var) {
        v49 e = e(i89Var);
        return e == null ? new h18(h18.c, h18.d) : e instanceof h18 ? (h18) e : new h18(null, e);
    }

    @Override // ps2
    public final synchronized v49 e(i89 i89Var) {
        h5f.a(i89Var, "Null interface requested.");
        return (v49) ((HashMap) this.b).get(i89Var);
    }

    @Override // ps2
    public final Object f(i89 i89Var) {
        v49 e = e(i89Var);
        if (e == null) {
            return null;
        }
        return e.get();
    }

    public final void h(HashMap hashMap, boolean z) {
        ArrayDeque arrayDeque;
        for (Map.Entry entry : hashMap.entrySet()) {
            es2 es2Var = (es2) entry.getKey();
            v49 v49Var = (v49) entry.getValue();
            byte b = es2Var.d;
            if (b == 1 || (b == 2 && z)) {
                v49Var.get();
            }
        }
        f74 f74Var = (f74) this.e;
        synchronized (f74Var) {
            arrayDeque = f74Var.b;
            if (arrayDeque != null) {
                f74Var.b = null;
            } else {
                arrayDeque = null;
            }
        }
        if (arrayDeque != null) {
            Iterator it = arrayDeque.iterator();
            if (it.hasNext()) {
                throw xz6.l(it);
            }
        }
    }

    @Override // bnb
    public final /* synthetic */ rmb i(int i, int i2, byte[] bArr) {
        return gp9.c(this, bArr, i2);
    }

    public final void m(boolean z) {
        HashMap hashMap;
        AtomicReference atomicReference = (AtomicReference) this.f;
        Boolean valueOf = Boolean.valueOf(z);
        while (!atomicReference.compareAndSet(null, valueOf)) {
            if (atomicReference.get() != null) {
                return;
            }
        }
        synchronized (this) {
            hashMap = new HashMap((HashMap) this.a);
        }
        h(hashMap, z);
    }

    public final void q() {
        HashMap hashMap = (HashMap) this.b;
        HashMap hashMap2 = (HashMap) this.c;
        for (es2 es2Var : ((HashMap) this.a).keySet()) {
            for (zg3 zg3Var : es2Var.c) {
                boolean z = zg3Var.b == 2;
                i89 i89Var = zg3Var.a;
                if (z && !hashMap2.containsKey(i89Var)) {
                    Set set = Collections.EMPTY_SET;
                    b86 b86Var = new b86();
                    b86Var.b = null;
                    b86Var.a = Collections.newSetFromMap(new ConcurrentHashMap());
                    b86Var.a.addAll(set);
                    hashMap2.put(i89Var, b86Var);
                } else if (hashMap.containsKey(i89Var)) {
                    continue;
                } else {
                    byte b = zg3Var.b;
                    if (b == 1) {
                        throw new ah3("Unsatisfied dependency for component " + es2Var + ": " + i89Var);
                    }
                    if (b != 2) {
                        hashMap.put(i89Var, new h18(h18.c, h18.d));
                    }
                }
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // bnb
    public final void r(byte[] bArr, int i, int i2, anb anbVar, sv2 sv2Var) {
        w63 w63Var;
        SparseArray sparseArray;
        int i3;
        int i4;
        ArrayList arrayList;
        Paint paint;
        int i5;
        SparseArray sparseArray2;
        int i6;
        uu3 uu3Var;
        int i7;
        int i8;
        int[] iArr;
        int i9;
        int[] iArr2;
        SparseArray sparseArray3;
        int i10;
        Paint paint2;
        int i11;
        uu3 uu3Var2;
        int i12;
        int i13;
        int i14;
        int i15;
        ws2 ws2Var = this;
        jf1 jf1Var = new jf1(i + i2, bArr);
        jf1Var.l(i);
        Paint paint3 = (Paint) ws2Var.b;
        Canvas canvas = (Canvas) ws2Var.c;
        wu3 wu3Var = (wu3) ws2Var.f;
        SparseArray sparseArray4 = wu3Var.f;
        SparseArray sparseArray5 = wu3Var.g;
        int i16 = wu3Var.b;
        SparseArray sparseArray6 = wu3Var.c;
        SparseArray sparseArray7 = wu3Var.d;
        SparseArray sparseArray8 = wu3Var.e;
        int i17 = wu3Var.a;
        while (jf1Var.b() >= 48 && jf1Var.f(8) == 15) {
            int f = jf1Var.f(8);
            int f2 = jf1Var.f(16);
            int f3 = jf1Var.f(16);
            int d = jf1Var.d() + f3;
            if ((f3 << 3) > jf1Var.b()) {
                hod.f("DvbParser", "Data field length exceeds limit");
                jf1Var.n(jf1Var.b());
                sparseArray3 = sparseArray5;
                i10 = i16;
                paint2 = paint3;
                i11 = i17;
            } else {
                switch (f) {
                    case 16:
                        sparseArray3 = sparseArray5;
                        i10 = i16;
                        paint2 = paint3;
                        if (f2 == i17) {
                            cl0 cl0Var = wu3Var.i;
                            int i18 = 8;
                            jf1Var.f(8);
                            int f4 = jf1Var.f(4);
                            int f5 = jf1Var.f(2);
                            jf1Var.n(2);
                            int i19 = f3 - 2;
                            SparseArray sparseArray9 = new SparseArray();
                            while (i19 > 0) {
                                int f6 = jf1Var.f(i18);
                                jf1Var.n(i18);
                                sparseArray9.put(f6, new tu3(jf1Var.f(16), jf1Var.f(16)));
                                i17 = i17;
                                i19 -= 6;
                                i18 = 8;
                            }
                            i11 = i17;
                            cl0 cl0Var2 = new cl0(f4, f5, sparseArray9);
                            if (f5 != 0) {
                                wu3Var.i = cl0Var2;
                                sparseArray6.clear();
                                sparseArray7.clear();
                                sparseArray8.clear();
                                break;
                            } else if (cl0Var != null && cl0Var.b != f4) {
                                wu3Var.i = cl0Var2;
                                break;
                            }
                        }
                        i11 = i17;
                        break;
                    case 17:
                        cl0 cl0Var3 = wu3Var.i;
                        if (f2 == i17 && cl0Var3 != null) {
                            int f7 = jf1Var.f(8);
                            jf1Var.n(4);
                            boolean e = jf1Var.e();
                            jf1Var.n(3);
                            int f8 = jf1Var.f(16);
                            int f9 = jf1Var.f(16);
                            jf1Var.f(3);
                            int f10 = jf1Var.f(3);
                            int i20 = 2;
                            jf1Var.n(2);
                            int f11 = jf1Var.f(8);
                            int f12 = jf1Var.f(8);
                            int f13 = jf1Var.f(4);
                            int f14 = jf1Var.f(2);
                            jf1Var.n(2);
                            int i21 = f3 - 10;
                            SparseArray sparseArray10 = new SparseArray();
                            while (i21 > 0) {
                                int i22 = i16;
                                int i23 = i21;
                                int f15 = jf1Var.f(16);
                                int f16 = jf1Var.f(i20);
                                jf1Var.f(i20);
                                Paint paint4 = paint3;
                                int f17 = jf1Var.f(12);
                                SparseArray sparseArray11 = sparseArray5;
                                jf1Var.n(4);
                                int f18 = jf1Var.f(12);
                                int i24 = i23 - 6;
                                if (f16 == 1 || f16 == 2) {
                                    jf1Var.f(8);
                                    jf1Var.f(8);
                                    i24 = i23 - 8;
                                }
                                sparseArray10.put(f15, new vu3(f17, f18));
                                i21 = i24;
                                i16 = i22;
                                paint3 = paint4;
                                sparseArray5 = sparseArray11;
                                i20 = 2;
                            }
                            sparseArray3 = sparseArray5;
                            i10 = i16;
                            paint2 = paint3;
                            uu3 uu3Var3 = new uu3(f7, e, f8, f9, f10, f11, f12, f13, f14, sparseArray10);
                            if (cl0Var3.c == 0 && (uu3Var2 = (uu3) sparseArray6.get(f7)) != null) {
                                SparseArray sparseArray12 = uu3Var2.j;
                                for (int i25 = 0; i25 < sparseArray12.size(); i25++) {
                                    uu3Var3.j.put(sparseArray12.keyAt(i25), (vu3) sparseArray12.valueAt(i25));
                                }
                            }
                            sparseArray6.put(uu3Var3.a, uu3Var3);
                            i11 = i17;
                            break;
                        }
                        sparseArray3 = sparseArray5;
                        i10 = i16;
                        paint2 = paint3;
                        i11 = i17;
                        break;
                    case 18:
                        if (f2 == i17) {
                            qu3 o = o(jf1Var, f3);
                            sparseArray7.put(o.a, o);
                        } else if (f2 == i16) {
                            qu3 o2 = o(jf1Var, f3);
                            sparseArray4.put(o2.a, o2);
                        }
                        sparseArray3 = sparseArray5;
                        i10 = i16;
                        paint2 = paint3;
                        i11 = i17;
                        break;
                    case 19:
                        if (f2 == i17) {
                            su3 p = p(jf1Var);
                            sparseArray8.put(p.a, p);
                        } else if (f2 == i16) {
                            su3 p2 = p(jf1Var);
                            sparseArray5.put(p2.a, p2);
                        }
                        sparseArray3 = sparseArray5;
                        i10 = i16;
                        paint2 = paint3;
                        i11 = i17;
                        break;
                    case 20:
                        if (f2 == i17) {
                            jf1Var.n(4);
                            boolean e2 = jf1Var.e();
                            jf1Var.n(3);
                            int f19 = jf1Var.f(16);
                            int f20 = jf1Var.f(16);
                            if (e2) {
                                int f21 = jf1Var.f(16);
                                int f22 = jf1Var.f(16);
                                int f23 = jf1Var.f(16);
                                i12 = f22;
                                i13 = jf1Var.f(16);
                                i15 = f23;
                                i14 = f21;
                            } else {
                                i12 = f19;
                                i13 = f20;
                                i14 = 0;
                                i15 = 0;
                            }
                            wu3Var.h = new ru3(f19, f20, i14, i12, i15, i13);
                        }
                        sparseArray3 = sparseArray5;
                        i10 = i16;
                        paint2 = paint3;
                        i11 = i17;
                        break;
                    default:
                        sparseArray3 = sparseArray5;
                        i10 = i16;
                        paint2 = paint3;
                        i11 = i17;
                        break;
                }
                jf1Var.o(d - jf1Var.d());
            }
            i17 = i11;
            i16 = i10;
            paint3 = paint2;
            sparseArray5 = sparseArray3;
        }
        SparseArray sparseArray13 = sparseArray5;
        Paint paint5 = paint3;
        cl0 cl0Var4 = wu3Var.i;
        if (cl0Var4 == null) {
            zt5 zt5Var = bu5.b;
            w63Var = new w63(-9223372036854775807L, -9223372036854775807L, dh9.e);
        } else {
            ru3 ru3Var = wu3Var.h;
            if (ru3Var == null) {
                ru3Var = (ru3) ws2Var.d;
            }
            int i26 = ru3Var.b;
            int i27 = ru3Var.a;
            Bitmap bitmap = (Bitmap) ws2Var.h;
            if (bitmap == null || i27 + 1 != bitmap.getWidth() || i26 + 1 != ((Bitmap) ws2Var.h).getHeight()) {
                Bitmap createBitmap = Bitmap.createBitmap(i27 + 1, i26 + 1, Bitmap.Config.ARGB_8888);
                ws2Var.h = createBitmap;
                canvas.setBitmap(createBitmap);
            }
            ArrayList arrayList2 = new ArrayList();
            SparseArray sparseArray14 = (SparseArray) cl0Var4.d;
            int i28 = 0;
            while (i28 < sparseArray14.size()) {
                canvas.save();
                tu3 tu3Var = (tu3) sparseArray14.valueAt(i28);
                uu3 uu3Var4 = (uu3) sparseArray6.get(sparseArray14.keyAt(i28));
                int i29 = tu3Var.a + ru3Var.c;
                int i30 = tu3Var.b + ru3Var.e;
                int i31 = uu3Var4.c;
                int i32 = uu3Var4.f;
                SparseArray sparseArray15 = sparseArray14;
                int i33 = uu3Var4.d;
                int i34 = i26;
                int i35 = i29 + i31;
                int i36 = i27;
                SparseArray sparseArray16 = sparseArray6;
                int i37 = i30 + i33;
                int i38 = i28;
                canvas.clipRect(i29, i30, Math.min(i35, ru3Var.d), Math.min(i37, ru3Var.f));
                qu3 qu3Var = (qu3) sparseArray7.get(i32);
                if (qu3Var == null && (qu3Var = (qu3) sparseArray4.get(i32)) == null) {
                    qu3Var = (qu3) ws2Var.e;
                }
                int[] iArr3 = qu3Var.b;
                int[] iArr4 = qu3Var.c;
                int[] iArr5 = qu3Var.d;
                ru3 ru3Var2 = ru3Var;
                SparseArray sparseArray17 = uu3Var4.j;
                SparseArray sparseArray18 = sparseArray4;
                int i39 = 0;
                while (i39 < sparseArray17.size()) {
                    int keyAt = sparseArray17.keyAt(i39);
                    SparseArray sparseArray19 = sparseArray17;
                    vu3 vu3Var = (vu3) sparseArray17.valueAt(i39);
                    su3 su3Var = (su3) sparseArray8.get(keyAt);
                    int i40 = i39;
                    SparseArray sparseArray20 = sparseArray13;
                    if (su3Var == null) {
                        su3Var = (su3) sparseArray20.get(keyAt);
                    }
                    su3 su3Var2 = su3Var;
                    if (su3Var2 != null) {
                        sparseArray13 = sparseArray20;
                        Paint paint6 = su3Var2.b ? null : (Paint) ws2Var.a;
                        uu3 uu3Var5 = uu3Var4;
                        int i41 = uu3Var5.e;
                        int i42 = vu3Var.a + i29;
                        int i43 = vu3Var.b + i30;
                        if (i41 == 3) {
                            sparseArray2 = sparseArray8;
                            i9 = i30;
                            iArr2 = iArr5;
                        } else {
                            sparseArray2 = sparseArray8;
                            i9 = i30;
                            iArr2 = i41 == 2 ? iArr4 : iArr3;
                        }
                        i7 = i29;
                        i8 = i31;
                        uu3Var = uu3Var5;
                        iArr = iArr4;
                        i5 = i33;
                        i6 = i9;
                        n(su3Var2.c, iArr2, i41, i42, i43, paint6, canvas);
                        n(su3Var2.d, iArr2, i41, i42, i43 + 1, paint6, canvas);
                    } else {
                        i5 = i33;
                        sparseArray13 = sparseArray20;
                        sparseArray2 = sparseArray8;
                        i6 = i30;
                        uu3Var = uu3Var4;
                        i7 = i29;
                        i8 = i31;
                        iArr = iArr4;
                    }
                    ws2Var = this;
                    i29 = i7;
                    i30 = i6;
                    uu3Var4 = uu3Var;
                    i39 = i40 + 1;
                    i33 = i5;
                    sparseArray17 = sparseArray19;
                    iArr4 = iArr;
                    sparseArray8 = sparseArray2;
                    i31 = i8;
                }
                int i44 = i33;
                SparseArray sparseArray21 = sparseArray8;
                int i45 = i30;
                uu3 uu3Var6 = uu3Var4;
                int i46 = i29;
                int i47 = i31;
                int[] iArr6 = iArr4;
                if (uu3Var6.b) {
                    int i48 = uu3Var6.e;
                    int i49 = i48 == 3 ? iArr5[uu3Var6.g] : i48 == 2 ? iArr6[uu3Var6.h] : iArr3[uu3Var6.i];
                    paint = paint5;
                    paint.setColor(i49);
                    sparseArray = sparseArray7;
                    i3 = i34;
                    i4 = i36;
                    arrayList = arrayList2;
                    canvas.drawRect(i46, i45, i35, i37, paint);
                } else {
                    sparseArray = sparseArray7;
                    i3 = i34;
                    i4 = i36;
                    arrayList = arrayList2;
                    paint = paint5;
                }
                Bitmap createBitmap2 = Bitmap.createBitmap((Bitmap) this.h, i46, i45, i47, i44);
                float f24 = i4;
                float f25 = i46 / f24;
                float f26 = i45;
                float f27 = i3;
                arrayList.add(new t63(null, null, null, createBitmap2, f26 / f27, 0, 0, f25, 0, TLObject.FLAG_31, -3.4028235E38f, i47 / f24, i44 / f27, false, -16777216, TLObject.FLAG_31, 0.0f, 0));
                canvas.drawColor(0, PorterDuff.Mode.CLEAR);
                canvas.restore();
                ws2Var = this;
                paint5 = paint;
                sparseArray7 = sparseArray;
                i26 = i3;
                i27 = i4;
                arrayList2 = arrayList;
                sparseArray14 = sparseArray15;
                sparseArray6 = sparseArray16;
                sparseArray4 = sparseArray18;
                sparseArray8 = sparseArray21;
                i28 = i38 + 1;
                ru3Var = ru3Var2;
            }
            w63Var = new w63(-9223372036854775807L, -9223372036854775807L, arrayList2);
        }
        sv2Var.accept(w63Var);
    }

    @Override // bnb
    public final void reset() {
        wu3 wu3Var = (wu3) this.f;
        wu3Var.c.clear();
        wu3Var.d.clear();
        wu3Var.e.clear();
        wu3Var.f.clear();
        wu3Var.g.clear();
        wu3Var.h = null;
        wu3Var.i = null;
    }

    @Override // bnb
    public final int s() {
        return 2;
    }

    public final ArrayList t(ArrayList arrayList) {
        HashMap hashMap = (HashMap) this.b;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            es2 es2Var = (es2) obj;
            if (!es2Var.e) {
                v49 v49Var = (v49) ((HashMap) this.a).get(es2Var);
                for (i89 i89Var : es2Var.b) {
                    if (hashMap.containsKey(i89Var)) {
                        arrayList2.add(new bc2((h18) ((v49) hashMap.get(i89Var)), v49Var, (byte) 23));
                    } else {
                        hashMap.put(i89Var, v49Var);
                    }
                }
            }
        }
        return arrayList2;
    }

    public final ArrayList u() {
        HashMap hashMap = (HashMap) this.c;
        ArrayList arrayList = new ArrayList();
        HashMap hashMap2 = new HashMap();
        for (Map.Entry entry : ((HashMap) this.a).entrySet()) {
            es2 es2Var = (es2) entry.getKey();
            if (es2Var.e) {
                v49 v49Var = (v49) entry.getValue();
                for (i89 i89Var : es2Var.b) {
                    if (!hashMap2.containsKey(i89Var)) {
                        hashMap2.put(i89Var, new HashSet());
                    }
                    ((Set) hashMap2.get(i89Var)).add(v49Var);
                }
            }
        }
        for (Map.Entry entry2 : hashMap2.entrySet()) {
            if (hashMap.containsKey(entry2.getKey())) {
                b86 b86Var = (b86) hashMap.get(entry2.getKey());
                Iterator it = ((Set) entry2.getValue()).iterator();
                while (it.hasNext()) {
                    arrayList.add(new bc2(b86Var, (v49) it.next(), (byte) 24));
                }
            } else {
                i89 i89Var2 = (i89) entry2.getKey();
                Set set = (Set) ((Collection) entry2.getValue());
                b86 b86Var2 = new b86();
                b86Var2.b = null;
                b86Var2.a = Collections.newSetFromMap(new ConcurrentHashMap());
                b86Var2.a.addAll(set);
                hashMap.put(i89Var2, b86Var2);
            }
        }
        return arrayList;
    }

    public ws2(String str, qg4 qg4Var, x27 x27Var) {
        this.d = new hl4(this, false);
        this.e = new hl4(this, true);
        this.f = new xp7((byte) 3);
        this.h = new AtomicMarkableReference(null, false);
        this.c = str;
        this.a = new gl7(qg4Var);
        this.b = x27Var;
    }

    public ws2(Context context, ewb ewbVar) {
        TextPaint textPaint = new TextPaint(1);
        this.b = textPaint;
        Paint paint = new Paint();
        this.c = paint;
        this.f = new Paint();
        this.h = new SparseArray();
        this.a = new HashMap();
        textPaint.setTextSize(am.M(12.0f));
        textPaint.setColor(-1);
        textPaint.setTypeface(am.o());
        Drawable mutate = context.getDrawable(R.drawable.play_mini_video).mutate();
        this.d = mutate;
        mutate.setBounds(0, 0, mutate.getIntrinsicWidth(), mutate.getIntrinsicHeight());
        Drawable mutate2 = context.getDrawable(R.drawable.filled_views).mutate();
        this.e = mutate2;
        mutate2.setBounds(0, 0, (int) (mutate2.getIntrinsicWidth() * 0.7f), (int) (mutate2.getIntrinsicHeight() * 0.7f));
        paint.setColor(jwb.w0(jwb.Ai, ewbVar));
    }
}
