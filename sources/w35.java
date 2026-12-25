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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class w35 {
    public int a;
    public final Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public w35() {
        this.b = new to8();
        this.c = new to8();
        this.d = new to8();
        this.e = new to8();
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
    public final void a(long j, yd8 yd8Var) {
        int i;
        ArrayDeque arrayDeque = (ArrayDeque) this.d;
        PriorityQueue priorityQueue = (PriorityQueue) this.e;
        if (j != -9223372036854775807L && (i = this.a) != 0) {
            if (i != -1 && priorityQueue.size() >= this.a) {
                jr9 jr9Var = (jr9) priorityQueue.peek();
                String str = swc.a;
            }
            ArrayDeque arrayDeque2 = (ArrayDeque) this.c;
            yd8 yd8Var2 = arrayDeque2.isEmpty() ? new yd8() : (yd8) arrayDeque2.pop();
            yd8Var2.K(yd8Var.a());
            System.arraycopy(yd8Var.a, yd8Var.b, yd8Var2.a, 0, yd8Var2.a());
            jr9 jr9Var2 = (jr9) this.f;
            if (jr9Var2 != null && j == jr9Var2.b) {
                jr9Var2.a.add(yd8Var2);
                return;
            }
            jr9 jr9Var3 = arrayDeque.isEmpty() ? new jr9() : (jr9) arrayDeque.pop();
            ArrayList arrayList = jr9Var3.a;
            tjf.f(j != -9223372036854775807L);
            tjf.q(arrayList.isEmpty());
            jr9Var3.b = j;
            arrayList.add(yd8Var2);
            priorityQueue.add(jr9Var3);
            this.f = jr9Var3;
            int i2 = this.a;
            if (i2 != -1) {
                d(i2);
                return;
            }
            return;
        }
        ((kr9) this.b).k(j, yd8Var);
    }

    public final void b() {
        View view = (View) this.b;
        Drawable background = view.getBackground();
        if (background != null) {
            if (((ba4) this.d) != null) {
                ba4 ba4Var = (ba4) this.f;
                if (ba4Var == null) {
                    ba4Var = new ba4();
                    this.f = ba4Var;
                }
                ba4Var.d = null;
                ba4Var.c = false;
                ba4Var.e = null;
                ba4Var.b = false;
                WeakHashMap weakHashMap = b3d.a;
                ColorStateList c = t2d.c(view);
                if (c != null) {
                    ba4Var.c = true;
                    ba4Var.d = c;
                }
                PorterDuff.Mode d = t2d.d(view);
                if (d != null) {
                    ba4Var.b = true;
                    ba4Var.e = d;
                }
                if (ba4Var.c || ba4Var.b) {
                    int[] drawableState = view.getDrawableState();
                    PorterDuff.Mode mode = gr.b;
                    hu9.n(background, ba4Var, drawableState);
                    return;
                }
            }
            ba4 ba4Var2 = (ba4) this.e;
            if (ba4Var2 != null) {
                int[] drawableState2 = view.getDrawableState();
                PorterDuff.Mode mode2 = gr.b;
                hu9.n(background, ba4Var2, drawableState2);
            } else {
                ba4 ba4Var3 = (ba4) this.d;
                if (ba4Var3 != null) {
                    int[] drawableState3 = view.getDrawableState();
                    PorterDuff.Mode mode3 = gr.b;
                    hu9.n(background, ba4Var3, drawableState3);
                }
            }
        }
    }

    public final void c() {
        ByteBuffer byteBuffer = (ByteBuffer) this.f;
        byteBuffer.position(0);
        to8 to8Var = (to8) this.b;
        if (to8Var.f == null) {
            to8Var.a();
        }
        float[] fArr = to8Var.f;
        to8 to8Var2 = (to8) this.c;
        if (to8Var2.f == null) {
            to8Var2.a();
        }
        float[] fArr2 = to8Var2.f;
        to8 to8Var3 = (to8) this.d;
        if (to8Var3.f == null) {
            to8Var3.a();
        }
        float[] fArr3 = to8Var3.f;
        to8 to8Var4 = (to8) this.e;
        if (to8Var4.f == null) {
            to8Var4.a();
        }
        float[] fArr4 = to8Var4.f;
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
            jr9 jr9Var = (jr9) priorityQueue.poll();
            String str = swc.a;
            int i2 = 0;
            while (true) {
                arrayList = jr9Var.a;
                if (i2 >= arrayList.size()) {
                    break;
                }
                ((kr9) this.b).k(jr9Var.b, (yd8) arrayList.get(i2));
                ((ArrayDeque) this.c).push((yd8) arrayList.get(i2));
                i2++;
            }
            arrayList.clear();
            jr9 jr9Var2 = (jr9) this.f;
            if (jr9Var2 != null && jr9Var2.b == jr9Var.b) {
                this.f = null;
            }
            ((ArrayDeque) this.d).push(jr9Var);
        }
    }

    public final pxc e(bj4 bj4Var) {
        z63 b = ((fd7) this.b).b(null, null);
        HashMap hashMap = (HashMap) b.d;
        s25[] s25VarArr = (s25[]) b.b;
        s25[] l = l(s25VarArr);
        s25[] s25VarArr2 = (s25[]) b.c;
        s25[] l2 = l(s25VarArr2);
        b53 b53Var = s25.k;
        Arrays.sort(l, b53Var);
        Arrays.sort(l2, b53Var);
        int length = s25VarArr.length + s25VarArr2.length;
        this.f = bj4Var;
        r35 r35Var = (r35) this.e;
        if (r35Var != null && Arrays.equals(l, r35Var.a) && Arrays.equals(l2, ((r35) this.e).b) && hashMap.equals(((r35) this.e).c) && ((q35) this.c).equals(((r35) this.e).d)) {
            return null;
        }
        return k(l, l2, hashMap, true, length);
    }

    public final ColorStateList f() {
        ba4 ba4Var = (ba4) this.e;
        if (ba4Var != null) {
            return (ColorStateList) ba4Var.d;
        }
        return null;
    }

    public final PorterDuff.Mode g() {
        ba4 ba4Var = (ba4) this.e;
        if (ba4Var != null) {
            return (PorterDuff.Mode) ba4Var.e;
        }
        return null;
    }

    public final void h(AttributeSet attributeSet, int i) {
        ColorStateList i2;
        View view = (View) this.b;
        Context context = view.getContext();
        int[] iArr = qi9.z;
        xg8 R = xg8.R(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) R.c;
        View view2 = (View) this.b;
        b3d.k(view2, view2.getContext(), iArr, attributeSet, (TypedArray) R.c, i);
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
                t2d.f(view, R.D(1));
            }
            if (typedArray.hasValue(2)) {
                t2d.g(view, xx3.b(typedArray.getInt(2, -1), null));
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

    public final pxc k(s25[] s25VarArr, s25[] s25VarArr2, HashMap hashMap, boolean z, int i) {
        HashMap hashMap2 = new HashMap();
        for (s25 s25Var : s25VarArr) {
            hashMap2.put(Integer.valueOf(s25Var.b), (String) hashMap.get(Integer.valueOf(s25Var.b)));
        }
        for (s25 s25Var2 : s25VarArr2) {
            hashMap2.put(Integer.valueOf(s25Var2.b), (String) hashMap.get(Integer.valueOf(s25Var2.b)));
        }
        this.a++;
        r35 b = r35.b(s25VarArr, s25VarArr2, hashMap2, (String) this.d, (q35) this.c, (r35) this.e);
        this.e = b;
        pxc pxcVar = new pxc();
        pxcVar.c = b;
        pxcVar.a = z;
        pxcVar.b = i;
        return pxcVar;
    }

    public final s25[] l(s25[] s25VarArr) {
        s25[] s25VarArr2 = (s25[]) s25VarArr.clone();
        if (((r35) this.e) != null) {
            for (int i = 0; i < s25VarArr2.length; i++) {
                r35 r35Var = (r35) this.e;
                s25 s25Var = s25VarArr2[i];
                s25 c = r35Var.c(s25Var.a, s25Var.c);
                if (c != null && c.c(s25VarArr2[i])) {
                    s25VarArr2[i] = c;
                }
            }
        }
        return s25VarArr2;
    }

    public final void m(Runnable runnable) {
        a0c a0cVar = (a0c) this.b;
        if (a0cVar.a.getLooper().getThread().isAlive()) {
            a0cVar.f(runnable);
        }
    }

    public final void n(ColorStateList colorStateList) {
        if (colorStateList != null) {
            ba4 ba4Var = (ba4) this.d;
            if (ba4Var == null) {
                ba4Var = new ba4();
                this.d = ba4Var;
            }
            ba4Var.d = colorStateList;
            ba4Var.c = true;
        } else {
            this.d = null;
        }
        b();
    }

    public final void o(int i) {
        tjf.q(i >= 0);
        this.a = i;
        d(i);
    }

    public final void p(ColorStateList colorStateList) {
        ba4 ba4Var = (ba4) this.e;
        if (ba4Var == null) {
            ba4Var = new ba4();
            this.e = ba4Var;
        }
        ba4Var.d = colorStateList;
        ba4Var.c = true;
        b();
    }

    public final void q(PorterDuff.Mode mode) {
        ba4 ba4Var = (ba4) this.e;
        if (ba4Var == null) {
            ba4Var = new ba4();
            this.e = ba4Var;
        }
        ba4Var.e = mode;
        ba4Var.b = true;
        b();
    }

    public final boolean r() {
        return ((to8) this.b).b() && ((to8) this.c).b() && ((to8) this.d).b() && ((to8) this.e).b();
    }

    /* JADX WARN: Code restructure failed: missing block: B:126:0x02f8, code lost:
    
        if (java.util.Arrays.equals(r4, r5) != false) goto L107;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final pxc s(int i) {
        bj4 bj4Var;
        z63 z63Var;
        String str;
        String str2;
        String str3;
        fd7 fd7Var = (fd7) this.b;
        int i2 = Build.VERSION.SDK_INT;
        Context context = fd7Var.a;
        if (i2 < 33 ? context.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0 : !(context.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") == 0 || context.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") == 0 || context.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") == 0)) {
            this.f = null;
            r35 r35Var = (r35) this.e;
            if (r35Var != null && r35Var.a.length == 0 && r35Var.b.length == 0) {
                return null;
            }
            return k(new s25[0], new s25[0], new HashMap(), true, 0);
        }
        bj4 d = fd7Var.d();
        if (((r35) this.e) == null || i == 2 || d == null || (bj4Var = (bj4) this.f) == null || !d.a.equals(bj4Var.a)) {
            r35 r35Var2 = (r35) this.e;
            if (r35Var2 != null && d == null && i == 0 && ((q35) this.c).equals(r35Var2.d)) {
                long[] a = fd7Var.a(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, false);
                long[] a2 = fd7Var.a(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true);
                long[] copyOf = Arrays.copyOf(a, a.length + a2.length);
                System.arraycopy(a2, 0, copyOf, a.length, a2.length);
                Arrays.sort(copyOf);
                r35 r35Var3 = (r35) this.e;
                s25[] s25VarArr = r35Var3.a;
                s25[] s25VarArr2 = r35Var3.b;
                long[] jArr = new long[s25VarArr.length + s25VarArr2.length];
                int length = s25VarArr.length;
                int i3 = 0;
                int i4 = 0;
                while (i3 < length) {
                    jArr[i4] = s25VarArr[i3].b();
                    i3++;
                    i4++;
                }
                int length2 = s25VarArr2.length;
                int i5 = 0;
                while (i5 < length2) {
                    jArr[i4] = s25VarArr2[i5].b();
                    i5++;
                    i4++;
                }
                Arrays.sort(jArr);
            }
            return e(d);
        }
        z63 b = fd7Var.b("generation_modified > ?", new String[]{Long.toString(((bj4) this.f).b)});
        s25[] s25VarArr3 = (s25[]) b.c;
        s25[] s25VarArr4 = (s25[]) b.b;
        long[] a3 = fd7Var.a(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, false);
        long[] a4 = fd7Var.a(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true);
        long[] copyOf2 = Arrays.copyOf(a3, a3.length + a4.length);
        System.arraycopy(a4, 0, copyOf2, a3.length, a4.length);
        Arrays.sort(copyOf2);
        long[] jArr2 = new long[8];
        long[] jArr3 = new long[s25VarArr4.length + s25VarArr3.length];
        int length3 = s25VarArr4.length;
        int i6 = 0;
        int i7 = 0;
        while (i6 < length3) {
            jArr3[i7] = s25VarArr4[i6].b();
            i6++;
            i7++;
        }
        int length4 = s25VarArr3.length;
        int i8 = 0;
        while (i8 < length4) {
            jArr3[i7] = s25VarArr3[i8].b();
            i8++;
            i7++;
        }
        Arrays.sort(jArr3);
        int length5 = copyOf2.length;
        int i9 = 0;
        int i10 = 0;
        while (i9 < length5) {
            long j = copyOf2[i9];
            fd7 fd7Var2 = fd7Var;
            if (((r35) this.e).c((int) j, (j >>> 32) != 0) == null && Arrays.binarySearch(jArr3, j) < 0) {
                if (i10 == jArr2.length) {
                    jArr2 = Arrays.copyOf(jArr2, i10 << 1);
                }
                jArr2[i10] = j;
                i10++;
            }
            i9++;
            fd7Var = fd7Var2;
        }
        fd7 fd7Var3 = fd7Var;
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
                fd7Var3.c(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, false, "_id IN (" + TextUtils.join(",", arrayList.subList(i11, Math.min(arrayList.size(), i12))) + ")", null, arrayList3, hashMap);
                i11 = i12;
                arrayList4 = arrayList5;
            }
            ArrayList arrayList6 = arrayList4;
            fd7 fd7Var4 = fd7Var3;
            int i13 = 0;
            while (i13 < arrayList2.size()) {
                int i14 = i13 + 500;
                fd7Var4 = fd7Var4;
                fd7Var4.c(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true, str3 + TextUtils.join(str2, arrayList2.subList(i13, Math.min(arrayList2.size(), i14))) + str, null, arrayList6, hashMap);
                arrayList3 = arrayList3;
                i13 = i14;
                str = str;
                str2 = str2;
                str3 = str3;
            }
            z63Var = new z63(arrayList3.toArray(new s25[0]), arrayList6.toArray(new s25[0]), (Object) hashMap, (byte) 10);
        } else {
            z63Var = null;
        }
        s25[] s25VarArr5 = z63Var != null ? (s25[]) z63Var.b : null;
        if (s25VarArr5 != null && s25VarArr5.length != 0) {
            s25[] s25VarArr6 = (s25[]) Arrays.copyOf(s25VarArr4, s25VarArr4.length + s25VarArr5.length);
            System.arraycopy(s25VarArr5, 0, s25VarArr6, s25VarArr4.length, s25VarArr5.length);
            s25VarArr4 = s25VarArr6;
        }
        s25[] s25VarArr7 = z63Var != null ? (s25[]) z63Var.c : null;
        if (s25VarArr7 != null && s25VarArr7.length != 0) {
            s25[] s25VarArr8 = (s25[]) Arrays.copyOf(s25VarArr3, s25VarArr3.length + s25VarArr7.length);
            System.arraycopy(s25VarArr7, 0, s25VarArr8, s25VarArr3.length, s25VarArr7.length);
            s25VarArr3 = s25VarArr8;
        }
        s25[] a5 = h1e.a(((r35) this.e).a, s25VarArr4, copyOf2);
        s25[] a6 = h1e.a(((r35) this.e).b, s25VarArr3, copyOf2);
        int length6 = s25VarArr4.length + s25VarArr3.length;
        this.f = d;
        HashMap hashMap2 = new HashMap(((r35) this.e).c);
        hashMap2.putAll((HashMap) b.d);
        if (z63Var != null) {
            hashMap2.putAll((HashMap) z63Var.d);
        }
        r35 r35Var4 = (r35) this.e;
        if (a5 != r35Var4.a || a6 != r35Var4.b || !hashMap2.equals(r35Var4.c) || !((q35) this.c).equals(((r35) this.e).d)) {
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
        yd4 yd4Var = ((od4) this.d).b;
        ((Integer) obj2).getClass();
        int intValue = ((Integer) obj).intValue();
        yd4Var.B1();
        yd4Var.l.h.b(40, intValue, 0).b();
        yd4Var.m.e(21, new vf(intValue, (byte) 5));
    }

    public w35(fd7 fd7Var, q35 q35Var, String str) {
        this.b = fd7Var;
        this.c = q35Var;
        this.d = str;
    }

    public w35(kr9 kr9Var) {
        this.b = kr9Var;
        this.c = new ArrayDeque();
        this.d = new ArrayDeque();
        this.e = new PriorityQueue();
        this.a = -1;
    }

    public w35(Object obj, Looper looper, Looper looper2, yzb yzbVar, od4 od4Var) {
        this.b = yzbVar.a(looper, null);
        this.c = yzbVar.a(looper2, null);
        this.e = obj;
        this.f = obj;
        this.d = od4Var;
    }

    public w35(int[] iArr, ilc[] ilcVarArr, int[] iArr2, int[][][] iArr3, ilc ilcVar) {
        this.b = iArr;
        this.c = ilcVarArr;
        this.e = iArr3;
        this.d = iArr2;
        this.f = ilcVar;
        this.a = iArr.length;
    }

    public w35(View view) {
        this.a = -1;
        this.b = view;
        this.c = gr.a();
    }
}
