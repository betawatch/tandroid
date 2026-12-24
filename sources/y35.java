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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class y35 {
    public int a;
    public final Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public y35() {
        this.b = new tp8();
        this.c = new tp8();
        this.d = new tp8();
        this.e = new tp8();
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
    public final void a(long j, ye8 ye8Var) {
        int i;
        ArrayDeque arrayDeque = (ArrayDeque) this.d;
        PriorityQueue priorityQueue = (PriorityQueue) this.e;
        if (j != -9223372036854775807L && (i = this.a) != 0) {
            if (i != -1 && priorityQueue.size() >= this.a) {
                js9 js9Var = (js9) priorityQueue.peek();
                String str = ayc.a;
            }
            ArrayDeque arrayDeque2 = (ArrayDeque) this.c;
            ye8 ye8Var2 = arrayDeque2.isEmpty() ? new ye8() : (ye8) arrayDeque2.pop();
            ye8Var2.K(ye8Var.a());
            System.arraycopy(ye8Var.a, ye8Var.b, ye8Var2.a, 0, ye8Var2.a());
            js9 js9Var2 = (js9) this.f;
            if (js9Var2 != null && j == js9Var2.b) {
                js9Var2.a.add(ye8Var2);
                return;
            }
            js9 js9Var3 = arrayDeque.isEmpty() ? new js9() : (js9) arrayDeque.pop();
            ArrayList arrayList = js9Var3.a;
            alf.f(j != -9223372036854775807L);
            alf.q(arrayList.isEmpty());
            js9Var3.b = j;
            arrayList.add(ye8Var2);
            priorityQueue.add(js9Var3);
            this.f = js9Var3;
            int i2 = this.a;
            if (i2 != -1) {
                d(i2);
                return;
            }
            return;
        }
        ((ks9) this.b).k(j, ye8Var);
    }

    public final void b() {
        View view = (View) this.b;
        Drawable background = view.getBackground();
        if (background != null) {
            if (((da4) this.d) != null) {
                da4 da4Var = (da4) this.f;
                if (da4Var == null) {
                    da4Var = new da4();
                    this.f = da4Var;
                }
                da4Var.d = null;
                da4Var.c = false;
                da4Var.e = null;
                da4Var.b = false;
                WeakHashMap weakHashMap = m4d.a;
                ColorStateList c = e4d.c(view);
                if (c != null) {
                    da4Var.c = true;
                    da4Var.d = c;
                }
                PorterDuff.Mode d = e4d.d(view);
                if (d != null) {
                    da4Var.b = true;
                    da4Var.e = d;
                }
                if (da4Var.c || da4Var.b) {
                    int[] drawableState = view.getDrawableState();
                    PorterDuff.Mode mode = gr.b;
                    hv9.n(background, da4Var, drawableState);
                    return;
                }
            }
            da4 da4Var2 = (da4) this.e;
            if (da4Var2 != null) {
                int[] drawableState2 = view.getDrawableState();
                PorterDuff.Mode mode2 = gr.b;
                hv9.n(background, da4Var2, drawableState2);
            } else {
                da4 da4Var3 = (da4) this.d;
                if (da4Var3 != null) {
                    int[] drawableState3 = view.getDrawableState();
                    PorterDuff.Mode mode3 = gr.b;
                    hv9.n(background, da4Var3, drawableState3);
                }
            }
        }
    }

    public final void c() {
        ByteBuffer byteBuffer = (ByteBuffer) this.f;
        byteBuffer.position(0);
        tp8 tp8Var = (tp8) this.b;
        if (tp8Var.f == null) {
            tp8Var.a();
        }
        float[] fArr = tp8Var.f;
        tp8 tp8Var2 = (tp8) this.c;
        if (tp8Var2.f == null) {
            tp8Var2.a();
        }
        float[] fArr2 = tp8Var2.f;
        tp8 tp8Var3 = (tp8) this.d;
        if (tp8Var3.f == null) {
            tp8Var3.a();
        }
        float[] fArr3 = tp8Var3.f;
        tp8 tp8Var4 = (tp8) this.e;
        if (tp8Var4.f == null) {
            tp8Var4.a();
        }
        float[] fArr4 = tp8Var4.f;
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
            js9 js9Var = (js9) priorityQueue.poll();
            String str = ayc.a;
            int i2 = 0;
            while (true) {
                arrayList = js9Var.a;
                if (i2 >= arrayList.size()) {
                    break;
                }
                ((ks9) this.b).k(js9Var.b, (ye8) arrayList.get(i2));
                ((ArrayDeque) this.c).push((ye8) arrayList.get(i2));
                i2++;
            }
            arrayList.clear();
            js9 js9Var2 = (js9) this.f;
            if (js9Var2 != null && js9Var2.b == js9Var.b) {
                this.f = null;
            }
            ((ArrayDeque) this.d).push(js9Var);
        }
    }

    public final xyc e(dj4 dj4Var) {
        b73 b = ((ud7) this.b).b(null, null);
        HashMap hashMap = (HashMap) b.d;
        u25[] u25VarArr = (u25[]) b.b;
        u25[] l = l(u25VarArr);
        u25[] u25VarArr2 = (u25[]) b.c;
        u25[] l2 = l(u25VarArr2);
        d53 d53Var = u25.k;
        Arrays.sort(l, d53Var);
        Arrays.sort(l2, d53Var);
        int length = u25VarArr.length + u25VarArr2.length;
        this.f = dj4Var;
        t35 t35Var = (t35) this.e;
        if (t35Var != null && Arrays.equals(l, t35Var.a) && Arrays.equals(l2, ((t35) this.e).b) && hashMap.equals(((t35) this.e).c) && ((s35) this.c).equals(((t35) this.e).d)) {
            return null;
        }
        return k(l, l2, hashMap, true, length);
    }

    public final ColorStateList f() {
        da4 da4Var = (da4) this.e;
        if (da4Var != null) {
            return (ColorStateList) da4Var.d;
        }
        return null;
    }

    public final PorterDuff.Mode g() {
        da4 da4Var = (da4) this.e;
        if (da4Var != null) {
            return (PorterDuff.Mode) da4Var.e;
        }
        return null;
    }

    public final void h(AttributeSet attributeSet, int i) {
        ColorStateList i2;
        View view = (View) this.b;
        Context context = view.getContext();
        int[] iArr = qj9.z;
        xh8 R = xh8.R(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) R.c;
        View view2 = (View) this.b;
        m4d.k(view2, view2.getContext(), iArr, attributeSet, (TypedArray) R.c, i);
        try {
            if (typedArray.hasValue(0)) {
                this.a = typedArray.getResourceId(0, -1);
                gr grVar = (gr) this.c;
                Context context2 = view.getContext();
                int i3 = this.a;
                synchronized (grVar) {
                    try {
                        i2 = grVar.a.i(context2, i3);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (i2 != null) {
                    n(i2);
                }
            }
            if (typedArray.hasValue(1)) {
                e4d.f(view, R.D(1));
            }
            if (typedArray.hasValue(2)) {
                e4d.g(view, zx3.b(typedArray.getInt(2, -1), null));
            }
        } finally {
            R.X();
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
        gr grVar = (gr) this.c;
        if (grVar != null) {
            Context context = ((View) this.b).getContext();
            synchronized (grVar) {
                colorStateList = grVar.a.i(context, i);
            }
        } else {
            colorStateList = null;
        }
        n(colorStateList);
        b();
    }

    public final xyc k(u25[] u25VarArr, u25[] u25VarArr2, HashMap hashMap, boolean z, int i) {
        HashMap hashMap2 = new HashMap();
        for (u25 u25Var : u25VarArr) {
            hashMap2.put(Integer.valueOf(u25Var.b), (String) hashMap.get(Integer.valueOf(u25Var.b)));
        }
        for (u25 u25Var2 : u25VarArr2) {
            hashMap2.put(Integer.valueOf(u25Var2.b), (String) hashMap.get(Integer.valueOf(u25Var2.b)));
        }
        this.a++;
        t35 b = t35.b(u25VarArr, u25VarArr2, hashMap2, (String) this.d, (s35) this.c, (t35) this.e);
        this.e = b;
        xyc xycVar = new xyc();
        xycVar.c = b;
        xycVar.a = z;
        xycVar.b = i;
        return xycVar;
    }

    public final u25[] l(u25[] u25VarArr) {
        u25[] u25VarArr2 = (u25[]) u25VarArr.clone();
        if (((t35) this.e) != null) {
            for (int i = 0; i < u25VarArr2.length; i++) {
                t35 t35Var = (t35) this.e;
                u25 u25Var = u25VarArr2[i];
                u25 c = t35Var.c(u25Var.a, u25Var.c);
                if (c != null && c.c(u25VarArr2[i])) {
                    u25VarArr2[i] = c;
                }
            }
        }
        return u25VarArr2;
    }

    public final void m(Runnable runnable) {
        h1c h1cVar = (h1c) this.b;
        if (h1cVar.a.getLooper().getThread().isAlive()) {
            h1cVar.f(runnable);
        }
    }

    public final void n(ColorStateList colorStateList) {
        if (colorStateList != null) {
            da4 da4Var = (da4) this.d;
            if (da4Var == null) {
                da4Var = new da4();
                this.d = da4Var;
            }
            da4Var.d = colorStateList;
            da4Var.c = true;
        } else {
            this.d = null;
        }
        b();
    }

    public final void o(int i) {
        alf.q(i >= 0);
        this.a = i;
        d(i);
    }

    public final void p(ColorStateList colorStateList) {
        da4 da4Var = (da4) this.e;
        if (da4Var == null) {
            da4Var = new da4();
            this.e = da4Var;
        }
        da4Var.d = colorStateList;
        da4Var.c = true;
        b();
    }

    public final void q(PorterDuff.Mode mode) {
        da4 da4Var = (da4) this.e;
        if (da4Var == null) {
            da4Var = new da4();
            this.e = da4Var;
        }
        da4Var.e = mode;
        da4Var.b = true;
        b();
    }

    public final boolean r() {
        return ((tp8) this.b).b() && ((tp8) this.c).b() && ((tp8) this.d).b() && ((tp8) this.e).b();
    }

    /* JADX WARN: Code restructure failed: missing block: B:126:0x02f8, code lost:
    
        if (java.util.Arrays.equals(r4, r5) != false) goto L107;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final xyc s(int i) {
        dj4 dj4Var;
        b73 b73Var;
        String str;
        String str2;
        String str3;
        ud7 ud7Var = (ud7) this.b;
        int i2 = Build.VERSION.SDK_INT;
        Context context = ud7Var.a;
        if (i2 < 33 ? context.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0 : !(context.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") == 0 || context.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") == 0 || context.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") == 0)) {
            this.f = null;
            t35 t35Var = (t35) this.e;
            if (t35Var != null && t35Var.a.length == 0 && t35Var.b.length == 0) {
                return null;
            }
            return k(new u25[0], new u25[0], new HashMap(), true, 0);
        }
        dj4 d = ud7Var.d();
        if (((t35) this.e) == null || i == 2 || d == null || (dj4Var = (dj4) this.f) == null || !d.a.equals(dj4Var.a)) {
            t35 t35Var2 = (t35) this.e;
            if (t35Var2 != null && d == null && i == 0 && ((s35) this.c).equals(t35Var2.d)) {
                long[] a = ud7Var.a(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, false);
                long[] a2 = ud7Var.a(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true);
                long[] copyOf = Arrays.copyOf(a, a.length + a2.length);
                System.arraycopy(a2, 0, copyOf, a.length, a2.length);
                Arrays.sort(copyOf);
                t35 t35Var3 = (t35) this.e;
                u25[] u25VarArr = t35Var3.a;
                u25[] u25VarArr2 = t35Var3.b;
                long[] jArr = new long[u25VarArr.length + u25VarArr2.length];
                int length = u25VarArr.length;
                int i3 = 0;
                int i4 = 0;
                while (i3 < length) {
                    jArr[i4] = u25VarArr[i3].b();
                    i3++;
                    i4++;
                }
                int length2 = u25VarArr2.length;
                int i5 = 0;
                while (i5 < length2) {
                    jArr[i4] = u25VarArr2[i5].b();
                    i5++;
                    i4++;
                }
                Arrays.sort(jArr);
            }
            return e(d);
        }
        b73 b = ud7Var.b("generation_modified > ?", new String[]{Long.toString(((dj4) this.f).b)});
        u25[] u25VarArr3 = (u25[]) b.c;
        u25[] u25VarArr4 = (u25[]) b.b;
        long[] a3 = ud7Var.a(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, false);
        long[] a4 = ud7Var.a(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true);
        long[] copyOf2 = Arrays.copyOf(a3, a3.length + a4.length);
        System.arraycopy(a4, 0, copyOf2, a3.length, a4.length);
        Arrays.sort(copyOf2);
        long[] jArr2 = new long[8];
        long[] jArr3 = new long[u25VarArr4.length + u25VarArr3.length];
        int length3 = u25VarArr4.length;
        int i6 = 0;
        int i7 = 0;
        while (i6 < length3) {
            jArr3[i7] = u25VarArr4[i6].b();
            i6++;
            i7++;
        }
        int length4 = u25VarArr3.length;
        int i8 = 0;
        while (i8 < length4) {
            jArr3[i7] = u25VarArr3[i8].b();
            i8++;
            i7++;
        }
        Arrays.sort(jArr3);
        int length5 = copyOf2.length;
        int i9 = 0;
        int i10 = 0;
        while (i9 < length5) {
            long j = copyOf2[i9];
            ud7 ud7Var2 = ud7Var;
            if (((t35) this.e).c((int) j, (j >>> 32) != 0) == null && Arrays.binarySearch(jArr3, j) < 0) {
                if (i10 == jArr2.length) {
                    jArr2 = Arrays.copyOf(jArr2, i10 << 1);
                }
                jArr2[i10] = j;
                i10++;
            }
            i9++;
            ud7Var = ud7Var2;
        }
        ud7 ud7Var3 = ud7Var;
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
                ud7Var3.c(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, false, "_id IN (" + TextUtils.join(",", arrayList.subList(i11, Math.min(arrayList.size(), i12))) + ")", null, arrayList3, hashMap);
                i11 = i12;
                arrayList4 = arrayList5;
            }
            ArrayList arrayList6 = arrayList4;
            ud7 ud7Var4 = ud7Var3;
            int i13 = 0;
            while (i13 < arrayList2.size()) {
                int i14 = i13 + 500;
                ud7Var4 = ud7Var4;
                ud7Var4.c(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true, str3 + TextUtils.join(str2, arrayList2.subList(i13, Math.min(arrayList2.size(), i14))) + str, null, arrayList6, hashMap);
                arrayList3 = arrayList3;
                i13 = i14;
                str = str;
                str2 = str2;
                str3 = str3;
            }
            b73Var = new b73(arrayList3.toArray(new u25[0]), arrayList6.toArray(new u25[0]), (Object) hashMap, (byte) 10);
        } else {
            b73Var = null;
        }
        u25[] u25VarArr5 = b73Var != null ? (u25[]) b73Var.b : null;
        if (u25VarArr5 != null && u25VarArr5.length != 0) {
            u25[] u25VarArr6 = (u25[]) Arrays.copyOf(u25VarArr4, u25VarArr4.length + u25VarArr5.length);
            System.arraycopy(u25VarArr5, 0, u25VarArr6, u25VarArr4.length, u25VarArr5.length);
            u25VarArr4 = u25VarArr6;
        }
        u25[] u25VarArr7 = b73Var != null ? (u25[]) b73Var.c : null;
        if (u25VarArr7 != null && u25VarArr7.length != 0) {
            u25[] u25VarArr8 = (u25[]) Arrays.copyOf(u25VarArr3, u25VarArr3.length + u25VarArr7.length);
            System.arraycopy(u25VarArr7, 0, u25VarArr8, u25VarArr3.length, u25VarArr7.length);
            u25VarArr3 = u25VarArr8;
        }
        u25[] a5 = l2e.a(((t35) this.e).a, u25VarArr4, copyOf2);
        u25[] a6 = l2e.a(((t35) this.e).b, u25VarArr3, copyOf2);
        int length6 = u25VarArr4.length + u25VarArr3.length;
        this.f = d;
        HashMap hashMap2 = new HashMap(((t35) this.e).c);
        hashMap2.putAll((HashMap) b.d);
        if (b73Var != null) {
            hashMap2.putAll((HashMap) b73Var.d);
        }
        t35 t35Var4 = (t35) this.e;
        if (a5 != t35Var4.a || a6 != t35Var4.b || !hashMap2.equals(t35Var4.c) || !((s35) this.c).equals(((t35) this.e).d)) {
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
        ae4 ae4Var = ((qd4) this.d).b;
        ((Integer) obj2).getClass();
        int intValue = ((Integer) obj).intValue();
        ae4Var.B1();
        ae4Var.l.h.b(40, intValue, 0).b();
        ae4Var.m.e(21, new vf(intValue, (byte) 5));
    }

    public y35(ud7 ud7Var, s35 s35Var, String str) {
        this.b = ud7Var;
        this.c = s35Var;
        this.d = str;
    }

    public y35(ks9 ks9Var) {
        this.b = ks9Var;
        this.c = new ArrayDeque();
        this.d = new ArrayDeque();
        this.e = new PriorityQueue();
        this.a = -1;
    }

    public y35(Object obj, Looper looper, Looper looper2, f1c f1cVar, qd4 qd4Var) {
        this.b = f1cVar.a(looper, null);
        this.c = f1cVar.a(looper2, null);
        this.e = obj;
        this.f = obj;
        this.d = qd4Var;
    }

    public y35(int[] iArr, smc[] smcVarArr, int[] iArr2, int[][][] iArr3, smc smcVar) {
        this.b = iArr;
        this.c = smcVarArr;
        this.e = iArr3;
        this.d = iArr2;
        this.f = smcVar;
        this.a = iArr.length;
    }

    public y35(View view) {
        this.a = -1;
        this.b = view;
        this.c = gr.a();
    }
}
