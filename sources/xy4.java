// default package

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Looper;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.PriorityQueue;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class xy4 {
    public int a;
    public final Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public xy4() {
        this.b = new gj8();
        this.c = new gj8();
        this.d = new gj8();
        this.e = new gj8();
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(800);
        this.f = allocateDirect;
        allocateDirect.order(ByteOrder.LITTLE_ENDIAN);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002c, code lost:
    
        if (r10 >= r3.b) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(long j, m88 m88Var) {
        int i;
        ArrayDeque arrayDeque = (ArrayDeque) this.d;
        PriorityQueue priorityQueue = (PriorityQueue) this.e;
        if (j != -9223372036854775807L && (i = this.a) != 0) {
            if (i != -1 && priorityQueue.size() >= this.a) {
                pl9 pl9Var = (pl9) priorityQueue.peek();
                String str = spc.a;
            }
            ArrayDeque arrayDeque2 = (ArrayDeque) this.c;
            m88 m88Var2 = arrayDeque2.isEmpty() ? new m88() : (m88) arrayDeque2.pop();
            m88Var2.K(m88Var.a());
            System.arraycopy(m88Var.a, m88Var.b, m88Var2.a, 0, m88Var2.a());
            pl9 pl9Var2 = (pl9) this.f;
            if (pl9Var2 != null && j == pl9Var2.b) {
                pl9Var2.a.add(m88Var2);
                return;
            }
            pl9 pl9Var3 = arrayDeque.isEmpty() ? new pl9() : (pl9) arrayDeque.pop();
            ArrayList arrayList = pl9Var3.a;
            vaf.f(j != -9223372036854775807L);
            vaf.p(arrayList.isEmpty());
            pl9Var3.b = j;
            arrayList.add(m88Var2);
            priorityQueue.add(pl9Var3);
            this.f = pl9Var3;
            int i2 = this.a;
            if (i2 != -1) {
                d(i2);
                return;
            }
            return;
        }
        ((ql9) this.b).x(j, m88Var);
    }

    public final void b() {
        View view = (View) this.b;
        Drawable background = view.getBackground();
        if (background != null) {
            if (((b64) this.d) != null) {
                b64 b64Var = (b64) this.f;
                if (b64Var == null) {
                    b64Var = new b64();
                    this.f = b64Var;
                }
                b64Var.c = null;
                b64Var.b = false;
                b64Var.d = null;
                b64Var.a = false;
                WeakHashMap weakHashMap = cvc.a;
                ColorStateList c = uuc.c(view);
                if (c != null) {
                    b64Var.b = true;
                    b64Var.c = c;
                }
                PorterDuff.Mode d = uuc.d(view);
                if (d != null) {
                    b64Var.a = true;
                    b64Var.d = d;
                }
                if (b64Var.b || b64Var.a) {
                    int[] drawableState = view.getDrawableState();
                    PorterDuff.Mode mode = fq.b;
                    po9.n(background, b64Var, drawableState);
                    return;
                }
            }
            b64 b64Var2 = (b64) this.e;
            if (b64Var2 != null) {
                int[] drawableState2 = view.getDrawableState();
                PorterDuff.Mode mode2 = fq.b;
                po9.n(background, b64Var2, drawableState2);
            } else {
                b64 b64Var3 = (b64) this.d;
                if (b64Var3 != null) {
                    int[] drawableState3 = view.getDrawableState();
                    PorterDuff.Mode mode3 = fq.b;
                    po9.n(background, b64Var3, drawableState3);
                }
            }
        }
    }

    public final void c() {
        ByteBuffer byteBuffer = (ByteBuffer) this.f;
        byteBuffer.position(0);
        gj8 gj8Var = (gj8) this.b;
        if (gj8Var.f == null) {
            gj8Var.a();
        }
        float[] fArr = gj8Var.f;
        gj8 gj8Var2 = (gj8) this.c;
        if (gj8Var2.f == null) {
            gj8Var2.a();
        }
        float[] fArr2 = gj8Var2.f;
        gj8 gj8Var3 = (gj8) this.d;
        if (gj8Var3.f == null) {
            gj8Var3.a();
        }
        float[] fArr3 = gj8Var3.f;
        gj8 gj8Var4 = (gj8) this.e;
        if (gj8Var4.f == null) {
            gj8Var4.a();
        }
        float[] fArr4 = gj8Var4.f;
        for (int i = 0; i < 200; i++) {
            byteBuffer.put((byte) (fArr2[i] * 255.0f));
            byteBuffer.put((byte) (fArr3[i] * 255.0f));
            byteBuffer.put((byte) (fArr4[i] * 255.0f));
            byteBuffer.put((byte) (fArr[i] * 255.0f));
        }
        byteBuffer.position(0);
    }

    public final void d(int i) {
        ArrayList arrayList;
        PriorityQueue priorityQueue = (PriorityQueue) this.e;
        while (priorityQueue.size() > i) {
            pl9 pl9Var = (pl9) priorityQueue.poll();
            String str = spc.a;
            int i2 = 0;
            while (true) {
                arrayList = pl9Var.a;
                if (i2 >= arrayList.size()) {
                    break;
                }
                ((ql9) this.b).x(pl9Var.b, (m88) arrayList.get(i2));
                ((ArrayDeque) this.c).push((m88) arrayList.get(i2));
                i2++;
            }
            arrayList.clear();
            pl9 pl9Var2 = (pl9) this.f;
            if (pl9Var2 != null && pl9Var2.b == pl9Var.b) {
                this.f = null;
            }
            ((ArrayDeque) this.d).push(pl9Var);
        }
    }

    public final pqc e(je4 je4Var) {
        ue3 b = ((u77) this.b).b(null, null);
        HashMap hashMap = (HashMap) b.b;
        sx4[] sx4VarArr = (sx4[]) b.c;
        sx4[] l = l(sx4VarArr);
        sx4[] sx4VarArr2 = (sx4[]) b.d;
        sx4[] l2 = l(sx4VarArr2);
        t23 t23Var = sx4.k;
        Arrays.sort(l, t23Var);
        Arrays.sort(l2, t23Var);
        int length = sx4VarArr.length + sx4VarArr2.length;
        this.f = je4Var;
        sy4 sy4Var = (sy4) this.e;
        if (sy4Var != null && Arrays.equals(l, sy4Var.a) && Arrays.equals(l2, ((sy4) this.e).b) && hashMap.equals(((sy4) this.e).c) && ((ry4) this.c).equals(((sy4) this.e).d)) {
            return null;
        }
        return k(l, l2, hashMap, true, length);
    }

    public final ColorStateList f() {
        b64 b64Var = (b64) this.e;
        if (b64Var != null) {
            return (ColorStateList) b64Var.c;
        }
        return null;
    }

    public final PorterDuff.Mode g() {
        b64 b64Var = (b64) this.e;
        if (b64Var != null) {
            return (PorterDuff.Mode) b64Var.d;
        }
        return null;
    }

    public final void h(AttributeSet attributeSet, int i) {
        ColorStateList i2;
        View view = (View) this.b;
        Context context = view.getContext();
        int[] iArr = wc9.z;
        on9 G = on9.G(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) G.c;
        View view2 = (View) this.b;
        cvc.k(view2, view2.getContext(), iArr, attributeSet, (TypedArray) G.c, i);
        try {
            if (typedArray.hasValue(0)) {
                this.a = typedArray.getResourceId(0, -1);
                fq fqVar = (fq) this.c;
                Context context2 = view.getContext();
                int i3 = this.a;
                synchronized (fqVar) {
                    try {
                        i2 = fqVar.a.i(context2, i3);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (i2 != null) {
                    n(i2);
                }
            }
            if (typedArray.hasValue(1)) {
                uuc.f(view, G.s(1));
            }
            if (typedArray.hasValue(2)) {
                uuc.g(view, fu3.b(typedArray.getInt(2, -1), null));
            }
        } finally {
            G.M();
        }
    }

    public final void i() {
        this.a = -1;
        n(null);
        b();
    }

    public final void j(int i) {
        ColorStateList colorStateList;
        this.a = i;
        fq fqVar = (fq) this.c;
        if (fqVar != null) {
            Context context = ((View) this.b).getContext();
            synchronized (fqVar) {
                colorStateList = fqVar.a.i(context, i);
            }
        } else {
            colorStateList = null;
        }
        n(colorStateList);
        b();
    }

    public final pqc k(sx4[] sx4VarArr, sx4[] sx4VarArr2, HashMap hashMap, boolean z, int i) {
        HashMap hashMap2 = new HashMap();
        for (sx4 sx4Var : sx4VarArr) {
            hashMap2.put(Integer.valueOf(sx4Var.b), (String) hashMap.get(Integer.valueOf(sx4Var.b)));
        }
        for (sx4 sx4Var2 : sx4VarArr2) {
            hashMap2.put(Integer.valueOf(sx4Var2.b), (String) hashMap.get(Integer.valueOf(sx4Var2.b)));
        }
        this.a++;
        sy4 b = sy4.b(sx4VarArr, sx4VarArr2, hashMap2, (String) this.d, (ry4) this.c, (sy4) this.e);
        this.e = b;
        pqc pqcVar = new pqc();
        pqcVar.c = b;
        pqcVar.a = z;
        pqcVar.b = i;
        return pqcVar;
    }

    public final sx4[] l(sx4[] sx4VarArr) {
        sx4[] sx4VarArr2 = (sx4[]) sx4VarArr.clone();
        if (((sy4) this.e) != null) {
            for (int i = 0; i < sx4VarArr2.length; i++) {
                sy4 sy4Var = (sy4) this.e;
                sx4 sx4Var = sx4VarArr2[i];
                sx4 c = sy4Var.c(sx4Var.a, sx4Var.c);
                if (c != null && c.c(sx4VarArr2[i])) {
                    sx4VarArr2[i] = c;
                }
            }
        }
        return sx4VarArr2;
    }

    public final void m(Runnable runnable) {
        ktb ktbVar = (ktb) this.b;
        if (ktbVar.a.getLooper().getThread().isAlive()) {
            ktbVar.e(runnable);
        }
    }

    public final void n(ColorStateList colorStateList) {
        if (colorStateList != null) {
            b64 b64Var = (b64) this.d;
            if (b64Var == null) {
                b64Var = new b64();
                this.d = b64Var;
            }
            b64Var.c = colorStateList;
            b64Var.b = true;
        } else {
            this.d = null;
        }
        b();
    }

    public final void o(int i) {
        vaf.p(i >= 0);
        this.a = i;
        d(i);
    }

    public final void p(ColorStateList colorStateList) {
        b64 b64Var = (b64) this.e;
        if (b64Var == null) {
            b64Var = new b64();
            this.e = b64Var;
        }
        b64Var.c = colorStateList;
        b64Var.b = true;
        b();
    }

    public final void q(PorterDuff.Mode mode) {
        b64 b64Var = (b64) this.e;
        if (b64Var == null) {
            b64Var = new b64();
            this.e = b64Var;
        }
        b64Var.d = mode;
        b64Var.a = true;
        b();
    }

    public final boolean r() {
        return ((gj8) this.b).b() && ((gj8) this.c).b() && ((gj8) this.d).b() && ((gj8) this.e).b();
    }

    /* JADX WARN: Code restructure failed: missing block: B:126:0x0302, code lost:
    
        if (java.util.Arrays.equals(r4, r5) != false) goto L107;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final pqc s(int i) {
        je4 je4Var;
        ue3 ue3Var;
        String str;
        String str2;
        String str3;
        u77 u77Var = (u77) this.b;
        int i2 = Build.VERSION.SDK_INT;
        Context context = u77Var.a;
        if (i2 < 33 ? context.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0 : !(context.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") == 0 || context.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") == 0 || context.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") == 0)) {
            this.f = null;
            sy4 sy4Var = (sy4) this.e;
            if (sy4Var != null && sy4Var.a.length == 0 && sy4Var.b.length == 0) {
                return null;
            }
            return k(new sx4[0], new sx4[0], new HashMap(), true, 0);
        }
        je4 d = u77Var.d();
        if (((sy4) this.e) == null || i == 2 || d == null || (je4Var = (je4) this.f) == null || !d.a.equals(je4Var.a)) {
            sy4 sy4Var2 = (sy4) this.e;
            if (sy4Var2 != null && d == null && i == 0 && ((ry4) this.c).equals(sy4Var2.d)) {
                long[] a = u77Var.a(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, false);
                long[] a2 = u77Var.a(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true);
                long[] copyOf = Arrays.copyOf(a, a.length + a2.length);
                System.arraycopy(a2, 0, copyOf, a.length, a2.length);
                Arrays.sort(copyOf);
                sy4 sy4Var3 = (sy4) this.e;
                sx4[] sx4VarArr = sy4Var3.a;
                sx4[] sx4VarArr2 = sy4Var3.b;
                long[] jArr = new long[sx4VarArr.length + sx4VarArr2.length];
                int length = sx4VarArr.length;
                int i3 = 0;
                int i4 = 0;
                while (i3 < length) {
                    jArr[i4] = sx4VarArr[i3].b();
                    i3++;
                    i4++;
                }
                int length2 = sx4VarArr2.length;
                int i5 = 0;
                while (i5 < length2) {
                    jArr[i4] = sx4VarArr2[i5].b();
                    i5++;
                    i4++;
                }
                Arrays.sort(jArr);
            }
            return e(d);
        }
        ue3 b = u77Var.b("generation_modified > ?", new String[]{Long.toString(((je4) this.f).b)});
        sx4[] sx4VarArr3 = (sx4[]) b.d;
        sx4[] sx4VarArr4 = (sx4[]) b.c;
        long[] a3 = u77Var.a(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, false);
        long[] a4 = u77Var.a(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true);
        long[] copyOf2 = Arrays.copyOf(a3, a3.length + a4.length);
        System.arraycopy(a4, 0, copyOf2, a3.length, a4.length);
        Arrays.sort(copyOf2);
        long[] jArr2 = new long[8];
        long[] jArr3 = new long[sx4VarArr4.length + sx4VarArr3.length];
        int length3 = sx4VarArr4.length;
        int i6 = 0;
        int i7 = 0;
        while (i6 < length3) {
            jArr3[i7] = sx4VarArr4[i6].b();
            i6++;
            i7++;
        }
        int length4 = sx4VarArr3.length;
        int i8 = 0;
        while (i8 < length4) {
            jArr3[i7] = sx4VarArr3[i8].b();
            i8++;
            i7++;
        }
        Arrays.sort(jArr3);
        int length5 = copyOf2.length;
        int i9 = 0;
        int i10 = 0;
        while (i9 < length5) {
            long j = copyOf2[i9];
            u77 u77Var2 = u77Var;
            if (((sy4) this.e).c((int) j, (j >>> 32) != 0) == null && Arrays.binarySearch(jArr3, j) < 0) {
                if (i10 == jArr2.length) {
                    jArr2 = Arrays.copyOf(jArr2, i10 << 1);
                }
                jArr2[i10] = j;
                i10++;
            }
            i9++;
            u77Var = u77Var2;
        }
        u77 u77Var3 = u77Var;
        if (i10 > Math.max(500, copyOf2.length / 4)) {
            return e(d);
        }
        if (i10 > 0) {
            long[] copyOf3 = Arrays.copyOf(jArr2, i10);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (long j2 : copyOf3) {
                ((j2 >>> 32) != 0 ? arrayList2 : arrayList).add(Integer.toString((int) j2));
            }
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            HashMap hashMap = new HashMap();
            int i11 = 0;
            while (true) {
                str = ")";
                str2 = ",";
                str3 = "_id IN (";
                if (i11 >= arrayList.size()) {
                    break;
                }
                ArrayList arrayList5 = arrayList4;
                int i12 = i11 + 500;
                u77Var3.c(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, false, "_id IN (" + TextUtils.join(",", arrayList.subList(i11, Math.min(arrayList.size(), i12))) + ")", null, arrayList3, hashMap);
                i11 = i12;
                arrayList4 = arrayList5;
            }
            ArrayList arrayList6 = arrayList4;
            u77 u77Var4 = u77Var3;
            int i13 = 0;
            while (i13 < arrayList2.size()) {
                int i14 = i13 + 500;
                u77Var4 = u77Var4;
                u77Var4.c(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true, str3 + TextUtils.join(str2, arrayList2.subList(i13, Math.min(arrayList2.size(), i14))) + str, null, arrayList6, hashMap);
                arrayList3 = arrayList3;
                i13 = i14;
                str = str;
                str2 = str2;
                str3 = str3;
            }
            ue3Var = new ue3(arrayList3.toArray(new sx4[0]), arrayList6.toArray(new sx4[0]), (Object) hashMap, false, (byte) 6);
        } else {
            ue3Var = null;
        }
        sx4[] sx4VarArr5 = ue3Var != null ? (sx4[]) ue3Var.c : null;
        if (sx4VarArr5 != null && sx4VarArr5.length != 0) {
            sx4[] sx4VarArr6 = (sx4[]) Arrays.copyOf(sx4VarArr4, sx4VarArr4.length + sx4VarArr5.length);
            System.arraycopy(sx4VarArr5, 0, sx4VarArr6, sx4VarArr4.length, sx4VarArr5.length);
            sx4VarArr4 = sx4VarArr6;
        }
        sx4[] sx4VarArr7 = ue3Var != null ? (sx4[]) ue3Var.d : null;
        if (sx4VarArr7 != null && sx4VarArr7.length != 0) {
            sx4[] sx4VarArr8 = (sx4[]) Arrays.copyOf(sx4VarArr3, sx4VarArr3.length + sx4VarArr7.length);
            System.arraycopy(sx4VarArr7, 0, sx4VarArr8, sx4VarArr3.length, sx4VarArr7.length);
            sx4VarArr3 = sx4VarArr8;
        }
        sx4[] a5 = xsd.a(((sy4) this.e).a, sx4VarArr4, copyOf2);
        sx4[] a6 = xsd.a(((sy4) this.e).b, sx4VarArr3, copyOf2);
        int length6 = sx4VarArr4.length + sx4VarArr3.length;
        this.f = d;
        HashMap hashMap2 = new HashMap(((sy4) this.e).c);
        hashMap2.putAll((HashMap) b.b);
        if (ue3Var != null) {
            hashMap2.putAll((HashMap) ue3Var.b);
        }
        sy4 sy4Var4 = (sy4) this.e;
        if (a5 != sy4Var4.a || a6 != sy4Var4.b || !hashMap2.equals(sy4Var4.c) || !((ry4) this.c).equals(((sy4) this.e).d)) {
            return k(a5, a6, hashMap2, false, length6);
        }
        return null;
    }

    public final void t(Object obj) {
        Object obj2 = this.e;
        this.e = obj;
        if (obj2.equals(obj)) {
            return;
        }
        o94 o94Var = ((f94) this.d).b;
        ((Integer) obj2).getClass();
        int intValue = ((Integer) obj).intValue();
        o94Var.y1();
        o94Var.l.h.b(40, intValue, 0).b();
        o94Var.m.e(21, new te(intValue, (byte) 5));
    }

    public xy4(u77 u77Var, ry4 ry4Var, String str) {
        this.b = u77Var;
        this.c = ry4Var;
        this.d = str;
    }

    public xy4(ql9 ql9Var) {
        this.b = ql9Var;
        this.c = new ArrayDeque();
        this.d = new ArrayDeque();
        this.e = new PriorityQueue();
        this.a = -1;
    }

    public xy4(Object obj, Looper looper, Looper looper2, itb itbVar, f94 f94Var) {
        this.b = itbVar.a(looper, null);
        this.c = itbVar.a(looper2, null);
        this.e = obj;
        this.f = obj;
        this.d = f94Var;
    }

    public xy4(int[] iArr, tec[] tecVarArr, int[] iArr2, int[][][] iArr3, tec tecVar) {
        this.b = iArr;
        this.c = tecVarArr;
        this.e = iArr3;
        this.d = iArr2;
        this.f = tecVar;
        this.a = iArr.length;
    }

    public xy4(View view) {
        this.a = -1;
        this.b = view;
        this.c = fq.a();
    }
}
