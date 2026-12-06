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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class yx4 {
    public int a;
    public final Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public yx4() {
        this.b = new of8();
        this.c = new of8();
        this.d = new of8();
        this.e = new of8();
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
    public final void a(long j, r48 r48Var) {
        int i;
        ArrayDeque arrayDeque = (ArrayDeque) this.d;
        PriorityQueue priorityQueue = (PriorityQueue) this.e;
        if (j != -9223372036854775807L && (i = this.a) != 0) {
            if (i != -1 && priorityQueue.size() >= this.a) {
                sh9 sh9Var = (sh9) priorityQueue.peek();
                String str = dkc.a;
            }
            ArrayDeque arrayDeque2 = (ArrayDeque) this.c;
            r48 r48Var2 = arrayDeque2.isEmpty() ? new r48() : (r48) arrayDeque2.pop();
            r48Var2.K(r48Var.a());
            System.arraycopy(r48Var.a, r48Var.b, r48Var2.a, 0, r48Var2.a());
            sh9 sh9Var2 = (sh9) this.f;
            if (sh9Var2 != null && j == sh9Var2.b) {
                sh9Var2.a.add(r48Var2);
                return;
            }
            sh9 sh9Var3 = arrayDeque.isEmpty() ? new sh9() : (sh9) arrayDeque.pop();
            ArrayList arrayList = sh9Var3.a;
            u4f.f(j != -9223372036854775807L);
            u4f.p(arrayList.isEmpty());
            sh9Var3.b = j;
            arrayList.add(r48Var2);
            priorityQueue.add(sh9Var3);
            this.f = sh9Var3;
            int i2 = this.a;
            if (i2 != -1) {
                d(i2);
                return;
            }
            return;
        }
        ((th9) this.b).m(j, r48Var);
    }

    public final void b() {
        View view = (View) this.b;
        Drawable background = view.getBackground();
        if (background != null) {
            if (((k54) this.d) != null) {
                k54 k54Var = (k54) this.f;
                if (k54Var == null) {
                    k54Var = new k54();
                    this.f = k54Var;
                }
                k54Var.c = null;
                k54Var.b = false;
                k54Var.d = null;
                k54Var.a = false;
                WeakHashMap weakHashMap = gpc.a;
                ColorStateList c = yoc.c(view);
                if (c != null) {
                    k54Var.b = true;
                    k54Var.c = c;
                }
                PorterDuff.Mode d = yoc.d(view);
                if (d != null) {
                    k54Var.a = true;
                    k54Var.d = d;
                }
                if (k54Var.b || k54Var.a) {
                    int[] drawableState = view.getDrawableState();
                    PorterDuff.Mode mode = xp.b;
                    xk9.n(background, k54Var, drawableState);
                    return;
                }
            }
            k54 k54Var2 = (k54) this.e;
            if (k54Var2 != null) {
                int[] drawableState2 = view.getDrawableState();
                PorterDuff.Mode mode2 = xp.b;
                xk9.n(background, k54Var2, drawableState2);
            } else {
                k54 k54Var3 = (k54) this.d;
                if (k54Var3 != null) {
                    int[] drawableState3 = view.getDrawableState();
                    PorterDuff.Mode mode3 = xp.b;
                    xk9.n(background, k54Var3, drawableState3);
                }
            }
        }
    }

    public final void c() {
        ByteBuffer byteBuffer = (ByteBuffer) this.f;
        byteBuffer.position(0);
        of8 of8Var = (of8) this.b;
        if (of8Var.f == null) {
            of8Var.a();
        }
        float[] fArr = of8Var.f;
        of8 of8Var2 = (of8) this.c;
        if (of8Var2.f == null) {
            of8Var2.a();
        }
        float[] fArr2 = of8Var2.f;
        of8 of8Var3 = (of8) this.d;
        if (of8Var3.f == null) {
            of8Var3.a();
        }
        float[] fArr3 = of8Var3.f;
        of8 of8Var4 = (of8) this.e;
        if (of8Var4.f == null) {
            of8Var4.a();
        }
        float[] fArr4 = of8Var4.f;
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
            sh9 sh9Var = (sh9) priorityQueue.poll();
            String str = dkc.a;
            int i2 = 0;
            while (true) {
                arrayList = sh9Var.a;
                if (i2 >= arrayList.size()) {
                    break;
                }
                ((th9) this.b).m(sh9Var.b, (r48) arrayList.get(i2));
                ((ArrayDeque) this.c).push((r48) arrayList.get(i2));
                i2++;
            }
            arrayList.clear();
            sh9 sh9Var2 = (sh9) this.f;
            if (sh9Var2 != null && sh9Var2.b == sh9Var.b) {
                this.f = null;
            }
            ((ArrayDeque) this.d).push(sh9Var);
        }
    }

    public final zkc e(sd4 sd4Var) {
        uo3 b = ((y47) this.b).b(null, null);
        HashMap hashMap = (HashMap) b.d;
        sw4[] sw4VarArr = (sw4[]) b.b;
        sw4[] l = l(sw4VarArr);
        sw4[] sw4VarArr2 = (sw4[]) b.c;
        sw4[] l2 = l(sw4VarArr2);
        g23 g23Var = sw4.k;
        Arrays.sort(l, g23Var);
        Arrays.sort(l2, g23Var);
        int length = sw4VarArr.length + sw4VarArr2.length;
        this.f = sd4Var;
        tx4 tx4Var = (tx4) this.e;
        if (tx4Var != null && Arrays.equals(l, tx4Var.a) && Arrays.equals(l2, ((tx4) this.e).b) && hashMap.equals(((tx4) this.e).c) && ((sx4) this.c).equals(((tx4) this.e).d)) {
            return null;
        }
        return k(l, l2, hashMap, true, length);
    }

    public final ColorStateList f() {
        k54 k54Var = (k54) this.e;
        if (k54Var != null) {
            return (ColorStateList) k54Var.c;
        }
        return null;
    }

    public final PorterDuff.Mode g() {
        k54 k54Var = (k54) this.e;
        if (k54Var != null) {
            return (PorterDuff.Mode) k54Var.d;
        }
        return null;
    }

    public final void h(AttributeSet attributeSet, int i) {
        ColorStateList i2;
        View view = (View) this.b;
        Context context = view.getContext();
        int[] iArr = y89.z;
        ou9 v = ou9.v(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) v.c;
        View view2 = (View) this.b;
        gpc.k(view2, view2.getContext(), iArr, attributeSet, (TypedArray) v.c, i);
        try {
            if (typedArray.hasValue(0)) {
                this.a = typedArray.getResourceId(0, -1);
                xp xpVar = (xp) this.c;
                Context context2 = view.getContext();
                int i3 = this.a;
                synchronized (xpVar) {
                    try {
                        i2 = xpVar.a.i(context2, i3);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (i2 != null) {
                    n(i2);
                }
            }
            if (typedArray.hasValue(1)) {
                yoc.f(view, v.n(1));
            }
            if (typedArray.hasValue(2)) {
                yoc.g(view, jt3.b(typedArray.getInt(2, -1), null));
            }
        } finally {
            v.y();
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
        xp xpVar = (xp) this.c;
        if (xpVar != null) {
            Context context = ((View) this.b).getContext();
            synchronized (xpVar) {
                colorStateList = xpVar.a.i(context, i);
            }
        } else {
            colorStateList = null;
        }
        n(colorStateList);
        b();
    }

    public final zkc k(sw4[] sw4VarArr, sw4[] sw4VarArr2, HashMap hashMap, boolean z, int i) {
        HashMap hashMap2 = new HashMap();
        for (sw4 sw4Var : sw4VarArr) {
            hashMap2.put(Integer.valueOf(sw4Var.b), (String) hashMap.get(Integer.valueOf(sw4Var.b)));
        }
        for (sw4 sw4Var2 : sw4VarArr2) {
            hashMap2.put(Integer.valueOf(sw4Var2.b), (String) hashMap.get(Integer.valueOf(sw4Var2.b)));
        }
        this.a++;
        tx4 b = tx4.b(sw4VarArr, sw4VarArr2, hashMap2, (String) this.d, (sx4) this.c, (tx4) this.e);
        this.e = b;
        zkc zkcVar = new zkc();
        zkcVar.c = b;
        zkcVar.a = z;
        zkcVar.b = i;
        return zkcVar;
    }

    public final sw4[] l(sw4[] sw4VarArr) {
        sw4[] sw4VarArr2 = (sw4[]) sw4VarArr.clone();
        if (((tx4) this.e) != null) {
            for (int i = 0; i < sw4VarArr2.length; i++) {
                tx4 tx4Var = (tx4) this.e;
                sw4 sw4Var = sw4VarArr2[i];
                sw4 c = tx4Var.c(sw4Var.a, sw4Var.c);
                if (c != null && c.c(sw4VarArr2[i])) {
                    sw4VarArr2[i] = c;
                }
            }
        }
        return sw4VarArr2;
    }

    public final void m(Runnable runnable) {
        oob oobVar = (oob) this.b;
        if (oobVar.a.getLooper().getThread().isAlive()) {
            oobVar.e(runnable);
        }
    }

    public final void n(ColorStateList colorStateList) {
        if (colorStateList != null) {
            k54 k54Var = (k54) this.d;
            if (k54Var == null) {
                k54Var = new k54();
                this.d = k54Var;
            }
            k54Var.c = colorStateList;
            k54Var.b = true;
        } else {
            this.d = null;
        }
        b();
    }

    public final void o(int i) {
        u4f.p(i >= 0);
        this.a = i;
        d(i);
    }

    public final void p(ColorStateList colorStateList) {
        k54 k54Var = (k54) this.e;
        if (k54Var == null) {
            k54Var = new k54();
            this.e = k54Var;
        }
        k54Var.c = colorStateList;
        k54Var.b = true;
        b();
    }

    public final void q(PorterDuff.Mode mode) {
        k54 k54Var = (k54) this.e;
        if (k54Var == null) {
            k54Var = new k54();
            this.e = k54Var;
        }
        k54Var.d = mode;
        k54Var.a = true;
        b();
    }

    public final boolean r() {
        return ((of8) this.b).b() && ((of8) this.c).b() && ((of8) this.d).b() && ((of8) this.e).b();
    }

    /* JADX WARN: Code restructure failed: missing block: B:126:0x02f7, code lost:
    
        if (java.util.Arrays.equals(r4, r5) != false) goto L107;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final zkc s(int i) {
        sd4 sd4Var;
        uo3 uo3Var;
        String str;
        String str2;
        String str3;
        y47 y47Var = (y47) this.b;
        int i2 = Build.VERSION.SDK_INT;
        Context context = y47Var.a;
        if (i2 < 33 ? context.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0 : !(context.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") == 0 || context.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") == 0 || context.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") == 0)) {
            this.f = null;
            tx4 tx4Var = (tx4) this.e;
            if (tx4Var != null && tx4Var.a.length == 0 && tx4Var.b.length == 0) {
                return null;
            }
            return k(new sw4[0], new sw4[0], new HashMap(), true, 0);
        }
        sd4 d = y47Var.d();
        if (((tx4) this.e) == null || i == 2 || d == null || (sd4Var = (sd4) this.f) == null || !d.a.equals(sd4Var.a)) {
            tx4 tx4Var2 = (tx4) this.e;
            if (tx4Var2 != null && d == null && i == 0 && ((sx4) this.c).equals(tx4Var2.d)) {
                long[] a = y47Var.a(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, false);
                long[] a2 = y47Var.a(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true);
                long[] copyOf = Arrays.copyOf(a, a.length + a2.length);
                System.arraycopy(a2, 0, copyOf, a.length, a2.length);
                Arrays.sort(copyOf);
                tx4 tx4Var3 = (tx4) this.e;
                sw4[] sw4VarArr = tx4Var3.a;
                sw4[] sw4VarArr2 = tx4Var3.b;
                long[] jArr = new long[sw4VarArr.length + sw4VarArr2.length];
                int length = sw4VarArr.length;
                int i3 = 0;
                int i4 = 0;
                while (i3 < length) {
                    jArr[i4] = sw4VarArr[i3].b();
                    i3++;
                    i4++;
                }
                int length2 = sw4VarArr2.length;
                int i5 = 0;
                while (i5 < length2) {
                    jArr[i4] = sw4VarArr2[i5].b();
                    i5++;
                    i4++;
                }
                Arrays.sort(jArr);
            }
            return e(d);
        }
        uo3 b = y47Var.b("generation_modified > ?", new String[]{Long.toString(((sd4) this.f).b)});
        sw4[] sw4VarArr3 = (sw4[]) b.c;
        sw4[] sw4VarArr4 = (sw4[]) b.b;
        long[] a3 = y47Var.a(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, false);
        long[] a4 = y47Var.a(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true);
        long[] copyOf2 = Arrays.copyOf(a3, a3.length + a4.length);
        System.arraycopy(a4, 0, copyOf2, a3.length, a4.length);
        Arrays.sort(copyOf2);
        long[] jArr2 = new long[8];
        long[] jArr3 = new long[sw4VarArr4.length + sw4VarArr3.length];
        int length3 = sw4VarArr4.length;
        int i6 = 0;
        int i7 = 0;
        while (i6 < length3) {
            jArr3[i7] = sw4VarArr4[i6].b();
            i6++;
            i7++;
        }
        int length4 = sw4VarArr3.length;
        int i8 = 0;
        while (i8 < length4) {
            jArr3[i7] = sw4VarArr3[i8].b();
            i8++;
            i7++;
        }
        Arrays.sort(jArr3);
        int length5 = copyOf2.length;
        int i9 = 0;
        int i10 = 0;
        while (i9 < length5) {
            long j = copyOf2[i9];
            y47 y47Var2 = y47Var;
            if (((tx4) this.e).c((int) j, (j >>> 32) != 0) == null && Arrays.binarySearch(jArr3, j) < 0) {
                if (i10 == jArr2.length) {
                    jArr2 = Arrays.copyOf(jArr2, i10 << 1);
                }
                jArr2[i10] = j;
                i10++;
            }
            i9++;
            y47Var = y47Var2;
        }
        y47 y47Var3 = y47Var;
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
                y47Var3.c(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, false, "_id IN (" + TextUtils.join(",", arrayList.subList(i11, Math.min(arrayList.size(), i12))) + ")", null, arrayList3, hashMap);
                i11 = i12;
                arrayList4 = arrayList5;
            }
            ArrayList arrayList6 = arrayList4;
            y47 y47Var4 = y47Var3;
            int i13 = 0;
            while (i13 < arrayList2.size()) {
                int i14 = i13 + 500;
                y47Var4 = y47Var4;
                y47Var4.c(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true, str3 + TextUtils.join(str2, arrayList2.subList(i13, Math.min(arrayList2.size(), i14))) + str, null, arrayList6, hashMap);
                arrayList3 = arrayList3;
                i13 = i14;
                str = str;
                str2 = str2;
                str3 = str3;
            }
            uo3Var = new uo3(arrayList3.toArray(new sw4[0]), arrayList6.toArray(new sw4[0]), (Object) hashMap, (byte) 5);
        } else {
            uo3Var = null;
        }
        sw4[] sw4VarArr5 = uo3Var != null ? (sw4[]) uo3Var.b : null;
        if (sw4VarArr5 != null && sw4VarArr5.length != 0) {
            sw4[] sw4VarArr6 = (sw4[]) Arrays.copyOf(sw4VarArr4, sw4VarArr4.length + sw4VarArr5.length);
            System.arraycopy(sw4VarArr5, 0, sw4VarArr6, sw4VarArr4.length, sw4VarArr5.length);
            sw4VarArr4 = sw4VarArr6;
        }
        sw4[] sw4VarArr7 = uo3Var != null ? (sw4[]) uo3Var.c : null;
        if (sw4VarArr7 != null && sw4VarArr7.length != 0) {
            sw4[] sw4VarArr8 = (sw4[]) Arrays.copyOf(sw4VarArr3, sw4VarArr3.length + sw4VarArr7.length);
            System.arraycopy(sw4VarArr7, 0, sw4VarArr8, sw4VarArr3.length, sw4VarArr7.length);
            sw4VarArr3 = sw4VarArr8;
        }
        sw4[] a5 = cnd.a(((tx4) this.e).a, sw4VarArr4, copyOf2);
        sw4[] a6 = cnd.a(((tx4) this.e).b, sw4VarArr3, copyOf2);
        int length6 = sw4VarArr4.length + sw4VarArr3.length;
        this.f = d;
        HashMap hashMap2 = new HashMap(((tx4) this.e).c);
        hashMap2.putAll((HashMap) b.d);
        if (uo3Var != null) {
            hashMap2.putAll((HashMap) uo3Var.d);
        }
        tx4 tx4Var4 = (tx4) this.e;
        if (a5 != tx4Var4.a || a6 != tx4Var4.b || !hashMap2.equals(tx4Var4.c) || !((sx4) this.c).equals(((tx4) this.e).d)) {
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
        x84 x84Var = ((o84) this.d).b;
        ((Integer) obj2).getClass();
        int intValue = ((Integer) obj).intValue();
        x84Var.y1();
        x84Var.l.h.b(40, intValue, 0).b();
        x84Var.m.e(21, new me(intValue, (byte) 4));
    }

    public yx4(y47 y47Var, sx4 sx4Var, String str) {
        this.b = y47Var;
        this.c = sx4Var;
        this.d = str;
    }

    public yx4(th9 th9Var) {
        this.b = th9Var;
        this.c = new ArrayDeque();
        this.d = new ArrayDeque();
        this.e = new PriorityQueue();
        this.a = -1;
    }

    public yx4(Object obj, Looper looper, Looper looper2, mob mobVar, o84 o84Var) {
        this.b = mobVar.a(looper, null);
        this.c = mobVar.a(looper2, null);
        this.e = obj;
        this.f = obj;
        this.d = o84Var;
    }

    public yx4(int[] iArr, m9c[] m9cVarArr, int[] iArr2, int[][][] iArr3, m9c m9cVar) {
        this.b = iArr;
        this.c = m9cVarArr;
        this.e = iArr3;
        this.d = iArr2;
        this.f = m9cVar;
        this.a = iArr.length;
    }

    public yx4(View view) {
        this.a = -1;
        this.b = view;
        this.c = xp.a();
    }
}
