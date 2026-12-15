// default package

import android.content.Context;
import android.graphics.Canvas;
import android.media.session.MediaController;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.RemoteException;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.support.v4.media.session.a;
import android.util.Log;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.SerializedData;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class yt4 implements oj9, a69, o2c, e55, yj0, r99, z59, il0 {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    public yt4(ArrayList arrayList, ArrayList arrayList2) {
        this.a = (byte) 2;
        int size = arrayList.size();
        this.b = new int[size];
        this.c = new float[size];
        for (int i = 0; i < size; i++) {
            ((int[]) this.b)[i] = ((Integer) arrayList.get(i)).intValue();
            ((float[]) this.c)[i] = ((Float) arrayList2.get(i)).floatValue();
        }
    }

    public static yt4 D(int i, boolean z, byte[] bArr, byte[] bArr2) {
        yt4 yt4Var = new yt4((byte) 9, false);
        if (bArr == null || bArr.length == 0) {
            yt4Var.c = null;
            yt4Var.b = null;
            return yt4Var;
        }
        int i2 = z ? 8 : 0;
        if (i != 1) {
            if (i != 2) {
                return yt4Var;
            }
            SerializedData serializedData = new SerializedData();
            serializedData.writeBytes(bArr2, 0, 16);
            serializedData.writeBytes(bArr, i2, 36);
            byte[] byteArray = serializedData.toByteArray();
            Pattern pattern = Utilities.a;
            byte[] o = Utilities.o(byteArray.length, byteArray);
            serializedData.cleanup();
            SerializedData serializedData2 = new SerializedData();
            serializedData2.writeBytes(bArr, i2 + 40, 36);
            serializedData2.writeBytes(bArr2, 0, 16);
            byte[] o2 = Utilities.o(r9.length, serializedData2.toByteArray());
            serializedData2.cleanup();
            SerializedData serializedData3 = new SerializedData();
            serializedData3.writeBytes(o, 0, 8);
            serializedData3.writeBytes(o2, 8, 16);
            serializedData3.writeBytes(o, 24, 8);
            yt4Var.b = serializedData3.toByteArray();
            serializedData3.cleanup();
            SerializedData serializedData4 = new SerializedData();
            serializedData4.writeBytes(o2, 0, 8);
            serializedData4.writeBytes(o, 8, 16);
            serializedData4.writeBytes(o2, 24, 8);
            yt4Var.c = serializedData4.toByteArray();
            serializedData4.cleanup();
            return yt4Var;
        }
        SerializedData serializedData5 = new SerializedData();
        serializedData5.writeBytes(bArr2);
        serializedData5.writeBytes(bArr, i2, 32);
        byte[] n = Utilities.n(serializedData5.toByteArray());
        serializedData5.cleanup();
        SerializedData serializedData6 = new SerializedData();
        serializedData6.writeBytes(bArr, i2 + 32, 16);
        serializedData6.writeBytes(bArr2);
        serializedData6.writeBytes(bArr, i2 + 48, 16);
        byte[] n2 = Utilities.n(serializedData6.toByteArray());
        serializedData6.cleanup();
        SerializedData serializedData7 = new SerializedData();
        serializedData7.writeBytes(bArr, i2 + 64, 32);
        serializedData7.writeBytes(bArr2);
        byte[] n3 = Utilities.n(serializedData7.toByteArray());
        serializedData7.cleanup();
        SerializedData serializedData8 = new SerializedData();
        serializedData8.writeBytes(bArr2);
        serializedData8.writeBytes(bArr, i2 + 96, 32);
        byte[] n4 = Utilities.n(serializedData8.toByteArray());
        serializedData8.cleanup();
        SerializedData serializedData9 = new SerializedData();
        serializedData9.writeBytes(n, 0, 8);
        serializedData9.writeBytes(n2, 8, 12);
        serializedData9.writeBytes(n3, 4, 12);
        yt4Var.b = serializedData9.toByteArray();
        serializedData9.cleanup();
        SerializedData serializedData10 = new SerializedData();
        serializedData10.writeBytes(n, 8, 12);
        serializedData10.writeBytes(n2, 0, 8);
        serializedData10.writeBytes(n3, 16, 4);
        serializedData10.writeBytes(n4, 0, 8);
        yt4Var.c = serializedData10.toByteArray();
        serializedData10.cleanup();
        return yt4Var;
    }

    public final void A(et4 et4Var, boolean z) {
        et4 et4Var2 = ((iu4) this.b).y;
        if (et4Var2 != null) {
            et4Var2.p().o.A(et4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                pfc.e();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    @Override // o2c
    public final void B(boolean z, float f) {
        hl8 hl8Var = (hl8) this.b;
        fm8 fm8Var = (fm8) this.c;
        vpc vpcVar = fm8Var.d;
        if (vpcVar != null) {
            float max = 2.8f / Math.max(60L, r1);
            long U = (long) ((((f / (1.0f - max)) * max) + f) * vpcVar.U());
            fm8Var.e = U;
            fm8Var.d.p0(U, !z);
            if (z) {
                return;
            }
            bm.r(hl8Var);
            bm.g3(hl8Var, 120L);
        }
    }

    public final void C(et4 et4Var, boolean z) {
        et4 et4Var2 = ((iu4) this.b).y;
        if (et4Var2 != null) {
            et4Var2.p().o.C(et4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                pfc.e();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    @Override // oj9
    public final boolean E() {
        zk8 zk8Var = (zk8) this.c;
        boolean z = zk8Var.t0 == null;
        if (!z) {
            zk8Var.n0(null, true);
        }
        return z;
    }

    @Override // il0
    public final oe6 H(tz6 tz6Var) {
        oe6 H = ((qd) this.b).H(tz6Var);
        if (H == null) {
            return null;
        }
        return e4.o(H, new cv4(this, (byte) 2));
    }

    @Override // e55
    public final void J(float f, float f2, float f3, float f4, Canvas canvas) {
        w19 w19Var = (w19) this.c;
        float f5 = w19Var.l != null ? w19Var.o : 0.0f;
        if (f5 < 1.0f) {
            ((u19) this.b).J(f, f2, f3, f4, canvas);
        }
        if (f5 > 0.0f) {
            if (f5 < 1.0f) {
                canvas.saveLayerAlpha(f, f2, f3, f4, (int) (f5 * 255.0f));
            }
            w19Var.l.J(f, f2, f3, f4, canvas);
            if (f5 < 1.0f) {
                canvas.restore();
            }
        }
    }

    public final synchronized Map K() {
        Map map;
        map = (Map) this.c;
        if (map == null) {
            map = DesugarCollections.unmodifiableMap(new HashMap((HashMap) this.b));
            this.c = map;
        }
        return map;
    }

    public final iv6 M() {
        MediaController.TransportControls transportControls = ((a) this.b).a.getTransportControls();
        int i = Build.VERSION.SDK_INT;
        return i >= 29 ? new kv6(transportControls) : i >= 24 ? new jv6(transportControls) : new iv6(transportControls);
    }

    @Override // il0
    public final oe6 N(byte[] bArr) {
        return e4.o(((qd) this.b).N(bArr), new cv4(this, (byte) 2));
    }

    public final boolean O(Long l) {
        boolean z;
        synchronized (((HashMap) this.c)) {
            rh9 rh9Var = (rh9) ((HashMap) this.c).get(l);
            z = (rh9Var == null || rh9Var.isEmpty()) ? false : true;
        }
        return z;
    }

    public final void S(String str, String str2) {
        boolean equals = "PHONE_VERIFICATION_NEEDED".equals(str);
        s98 s98Var = ((d98) this.c).a;
        if (equals) {
            s98Var.S1(true, str2, (j38) this.b, this, s98Var.C1);
        } else {
            s98Var.R1(true, false);
        }
    }

    public final void T(boolean z, boolean z2, float f) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.b;
        af8 af8Var = (af8) this.c;
        qmb qmbVar = af8Var.e;
        qmb.B1 = f;
        pmb pmbVar = qmbVar.A0;
        if (pmbVar != null) {
            pmbVar.setSpeed(f);
        }
        ff8 ff8Var = af8Var.x;
        int i = ff8.F3;
        ff8Var.a1(z);
        if (!z2 || actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack() == null) {
            return;
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b(true);
    }

    public final void V(int i) {
        a11[] a11VarArr = (a11[]) this.b;
        a11 a11Var = a11VarArr[i];
        Integer num = (Integer) a11Var.e;
        if (num != null) {
            int i2 = i << 1;
            g(a11VarArr[i2], num.intValue());
            g(a11VarArr[i2 + 1], ((Integer) a11Var.e).intValue());
            a11Var.e = null;
        }
    }

    public final long W(int i, int i2) {
        long[] jArr = (long[]) this.c;
        if (jArr.length >= 30) {
            return c0(1, i, i2);
        }
        if (i < 0) {
            i = 0;
        }
        if (i2 > jArr.length - 1) {
            i2 = jArr.length - 1;
        }
        long j = Long.MIN_VALUE;
        while (i <= i2) {
            long j2 = jArr[i];
            if (j2 > j) {
                j = j2;
            }
            i++;
        }
        return j;
    }

    @Override // oj9
    public final void Y() {
        zk8 zk8Var = (zk8) this.c;
        zk8Var.g0.a.i();
        zk8Var.M0.setViewHidden(false);
    }

    @Override // r99
    public final void a(q99 q99Var, int i) {
        int[] iArr = (int[]) this.c;
        try {
            q99Var.read((byte[]) this.b, iArr[0], i);
            iArr[0] = iArr[0] + i;
        } finally {
            q99Var.close();
        }
    }

    @Override // yj0
    public final xj0 b(yd3 yd3Var, long j) {
        long j2 = yd3Var.d;
        int min = (int) Math.min(20000L, yd3Var.c - j2);
        t68 t68Var = (t68) this.c;
        t68Var.K(min);
        yd3Var.f(t68Var.a, 0, min, false);
        int i = -1;
        int i2 = -1;
        long j3 = -9223372036854775807L;
        while (t68Var.a() >= 4) {
            if (bo4.b(t68Var.b, t68Var.a) != 442) {
                t68Var.O(1);
            } else {
                t68Var.O(4);
                long c = v69.c(t68Var);
                if (c != -9223372036854775807L) {
                    long b = ((e3c) this.b).b(c);
                    if (b > j) {
                        return j3 == -9223372036854775807L ? new xj0(b, -1, j2) : new xj0(-9223372036854775807L, 0, j2 + i2);
                    }
                    long j4 = b + 100000;
                    int i3 = t68Var.b;
                    if (j4 > j) {
                        return new xj0(-9223372036854775807L, 0, j2 + i3);
                    }
                    i2 = i3;
                    j3 = b;
                }
                int i4 = t68Var.c;
                if (t68Var.a() >= 10) {
                    t68Var.O(9);
                    int A = t68Var.A() & 7;
                    if (t68Var.a() >= A) {
                        t68Var.O(A);
                        if (t68Var.a() >= 4) {
                            if (bo4.b(t68Var.b, t68Var.a) == 443) {
                                t68Var.O(4);
                                int H = t68Var.H();
                                if (t68Var.a() < H) {
                                    t68Var.N(i4);
                                } else {
                                    t68Var.O(H);
                                }
                            }
                            while (true) {
                                if (t68Var.a() < 4) {
                                    break;
                                }
                                int b2 = bo4.b(t68Var.b, t68Var.a);
                                if (b2 == 442 || b2 == 441 || (b2 >>> 8) != 1) {
                                    break;
                                }
                                t68Var.O(4);
                                if (t68Var.a() < 2) {
                                    t68Var.N(i4);
                                    break;
                                }
                                t68Var.N(Math.min(t68Var.c, t68Var.b + t68Var.H()));
                            }
                        } else {
                            t68Var.N(i4);
                        }
                    } else {
                        t68Var.N(i4);
                    }
                } else {
                    t68Var.N(i4);
                }
                i = t68Var.b;
            }
        }
        return j3 != -9223372036854775807L ? new xj0(j3, -2, j2 + i) : xj0.d;
    }

    public final long c0(int i, int i2, int i3) {
        a11 a11Var = ((a11[]) this.b)[i];
        if (((Integer) a11Var.e) != null) {
            int i4 = a11Var.c;
            int i5 = a11Var.d;
            if (i2 >= i4 && i3 <= i5) {
                return r1.intValue();
            }
        }
        int i6 = a11Var.c;
        int i7 = a11Var.d;
        if (i6 >= i2 && i7 <= i3) {
            return a11Var.a;
        }
        if ((i2 > i6 || i3 < i6) && (i2 < i6 || i2 > i7)) {
            return 0L;
        }
        V(i);
        int i8 = i << 1;
        return Math.max(c0(i8, i2, i3), c0(i8 + 1, i2, i3));
    }

    @Override // yj0
    public final void d() {
        t68 t68Var = (t68) this.c;
        byte[] bArr = pmc.b;
        t68Var.L(bArr.length, bArr);
    }

    public final long d0(int i, int i2) {
        long[] jArr = (long[]) this.c;
        if (jArr.length >= 30) {
            return g0(1, i, i2);
        }
        if (i < 0) {
            i = 0;
        }
        if (i2 > jArr.length - 1) {
            i2 = jArr.length - 1;
        }
        long j = Long.MAX_VALUE;
        while (i <= i2) {
            long j2 = jArr[i];
            if (j2 < j) {
                j = j2;
            }
            i++;
        }
        return j;
    }

    public final void e(Object obj, String str) {
        int length = str.length();
        String valueOf = String.valueOf(obj);
        ((ArrayList) this.b).add(e37.o(str, "=", valueOf, new StringBuilder(length + 1 + valueOf.length())));
    }

    public final void f(int i, int i2, int i3) {
        a11[] a11VarArr = (a11[]) this.b;
        a11 a11Var = new a11();
        a11Var.e = null;
        a11VarArr[i] = a11Var;
        a11Var.c = i2;
        a11Var.d = (i2 + i3) - 1;
        if (i3 == 1) {
            long j = ((long[]) this.c)[i2];
            a11Var.a = j;
            a11Var.b = j;
            return;
        }
        int i4 = i << 1;
        int i5 = i3 / 2;
        f(i4, i2, i5);
        int i6 = i4 + 1;
        f(i6, i2 + i5, i3 - i5);
        a11 a11Var2 = a11VarArr[i];
        a11 a11Var3 = a11VarArr[i4];
        a11Var3.getClass();
        a11 a11Var4 = a11VarArr[i6];
        a11Var4.getClass();
        a11Var2.getClass();
        a11Var2.a = Math.max(a11Var3.a, a11Var4.a);
        a11VarArr[i].b = Math.min(a11VarArr[i4].b, a11VarArr[i6].b);
    }

    public final void g(a11 a11Var, int i) {
        a11Var.e = Integer.valueOf(i);
        int i2 = a11Var.c;
        long j = i;
        a11Var.a = j;
        a11Var.b = j;
        ((long[]) this.c)[i2] = j;
    }

    public final long g0(int i, int i2, int i3) {
        a11 a11Var = ((a11[]) this.b)[i];
        if (((Integer) a11Var.e) != null) {
            int i4 = a11Var.c;
            int i5 = a11Var.d;
            if (i2 >= i4 && i3 <= i5) {
                return r1.intValue();
            }
        }
        int i6 = a11Var.c;
        int i7 = a11Var.d;
        if (i6 >= i2 && i7 <= i3) {
            return a11Var.b;
        }
        if ((i2 > i6 || i3 < i6) && (i2 < i6 || i2 > i7)) {
            return 2147483647L;
        }
        V(i);
        int i8 = i << 1;
        return Math.min(g0(i8, i2, i3), g0(i8 + 1, i2, i3));
    }

    @Override // a69
    public final Object get() {
        switch (this.a) {
            case 10:
                return new mm7((Context) ((pd3) this.b).b, (w37) ((u43) this.c).get());
            case 24:
                return new cj9((rs) ((z59) this.b).get(), (d03) ((yw5) this.c).a);
            case 26:
                wle wleVar = new wle();
                aif aifVar = new aif((byte) 28);
                Object obj = ((s89) this.b).get();
                a69 a69Var = (a69) this.c;
                return new b1a(wleVar, aifVar, bb0.f, (f3a) obj, a69Var);
            default:
                return new ika((hla) ((z59) this.b).get(), (hla) ((z59) this.c).get());
        }
    }

    public final void h(et4 et4Var, boolean z) {
        et4 et4Var2 = ((iu4) this.b).y;
        if (et4Var2 != null) {
            et4Var2.p().o.h(et4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                pfc.e();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    @Override // oj9
    public final void h0() {
        zk8 zk8Var = (zk8) this.c;
        if (zk8Var.t0 != null) {
            zk8Var.n0(null, true);
        }
        zk8Var.M0.setViewHidden(true);
    }

    public final void i(et4 et4Var, boolean z) {
        iu4 iu4Var = (iu4) this.b;
        Context context = iu4Var.w.b;
        et4 et4Var2 = iu4Var.y;
        if (et4Var2 != null) {
            et4Var2.p().o.i(et4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                pfc.e();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void i0(d17 d17Var) {
        if (d17Var == null) {
            hi6.j("callback must not be null");
            return;
        }
        if (!((Set) this.c).add(d17Var)) {
            Log.w("MediaControllerCompat", "the callback has already been registered");
            return;
        }
        Handler handler = new Handler();
        d17Var.f(handler);
        a aVar = (a) this.b;
        aVar.a.registerCallback(d17Var.a, handler);
        synchronized (aVar.b) {
            if (aVar.e.a() != null) {
                dv6 dv6Var = new dv6(d17Var);
                aVar.d.put(d17Var, dv6Var);
                d17Var.c = dv6Var;
                try {
                    aVar.e.a().F(dv6Var);
                    d17Var.e(13, null, null);
                } catch (RemoteException e) {
                    Log.e("MediaControllerCompat", "Dead object in registerCallback.", e);
                }
            } else {
                d17Var.c = null;
                aVar.c.add(d17Var);
            }
        }
    }

    public final void j0(int i) {
        try {
            ule uleVar = (ule) this.b;
            Parcel R = uleVar.R();
            R.writeInt(i);
            uleVar.V(R, 16);
        } catch (RemoteException e) {
            zad.g(e);
        }
    }

    public final void k(et4 et4Var, boolean z) {
        et4 et4Var2 = ((iu4) this.b).y;
        if (et4Var2 != null) {
            et4Var2.p().o.k(et4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                pfc.e();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void l(et4 et4Var, boolean z) {
        et4 et4Var2 = ((iu4) this.b).y;
        if (et4Var2 != null) {
            et4Var2.p().o.l(et4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                pfc.e();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void l0(d17 d17Var) {
        if (d17Var == null) {
            hi6.j("callback must not be null");
        } else {
            if (!((Set) this.c).remove(d17Var)) {
                Log.w("MediaControllerCompat", "the callback has never been registered");
                return;
            }
            try {
                ((a) this.b).b(d17Var);
            } finally {
                d17Var.f(null);
            }
        }
    }

    public final void m(et4 et4Var, boolean z) {
        et4 et4Var2 = ((iu4) this.b).y;
        if (et4Var2 != null) {
            et4Var2.p().o.m(et4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                pfc.e();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void o(et4 et4Var, boolean z) {
        et4 et4Var2 = ((iu4) this.b).y;
        if (et4Var2 != null) {
            et4Var2.p().o.o(et4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                pfc.e();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void q(et4 et4Var, boolean z) {
        iu4 iu4Var = (iu4) this.b;
        Context context = iu4Var.w.b;
        et4 et4Var2 = iu4Var.y;
        if (et4Var2 != null) {
            et4Var2.p().o.q(et4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                pfc.e();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void r(et4 et4Var, boolean z) {
        et4 et4Var2 = ((iu4) this.b).y;
        if (et4Var2 != null) {
            et4Var2.p().o.r(et4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                pfc.e();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    @Override // oj9
    public final void s() {
        ((pi8) this.b).run();
    }

    public final String toString() {
        switch (this.a) {
            case 13:
                StringBuilder sb = new StringBuilder(100);
                sb.append(this.c.getClass().getSimpleName());
                sb.append('{');
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    sb.append((String) arrayList.get(i));
                    if (i < size - 1) {
                        sb.append(", ");
                    }
                }
                sb.append('}');
                return sb.toString();
            default:
                return super.toString();
        }
    }

    @Override // oj9
    public final void u() {
        wb wbVar = ((zk8) this.c).y0;
        if (wbVar != null) {
            wbVar.invalidate();
        }
    }

    public final void v(et4 et4Var, boolean z) {
        et4 et4Var2 = ((iu4) this.b).y;
        if (et4Var2 != null) {
            et4Var2.p().o.v(et4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                pfc.e();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    @Override // oj9
    public final void w() {
        zk8 zk8Var = (zk8) this.c;
        if (zk8Var.L0) {
            zk8Var.L0 = false;
        } else {
            zk8Var.U0.b(1);
            zk8Var.s((e21) e21.a.get(0));
        }
    }

    public final void x(et4 et4Var, Bundle bundle, boolean z) {
        et4 et4Var2 = ((iu4) this.b).y;
        if (et4Var2 != null) {
            et4Var2.p().o.x(et4Var, bundle, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                pfc.e();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void z(et4 et4Var, boolean z) {
        et4 et4Var2 = ((iu4) this.b).y;
        if (et4Var2 != null) {
            et4Var2.p().o.z(et4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                pfc.e();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    @Override // o2c
    public final void b0() {
    }

    @Override // o2c
    public final void y() {
    }

    @Override // o2c
    public final void F(float f) {
    }

    @Override // o2c
    public final void G(boolean z) {
    }

    @Override // o2c
    public final void L(float f) {
    }

    @Override // o2c
    public final void P(long j) {
    }

    @Override // o2c
    public final void Q(boolean z) {
    }

    @Override // o2c
    public final void U(float f) {
    }

    @Override // o2c
    public final void X(float f) {
    }

    @Override // o2c
    public final void a0(float f) {
    }

    @Override // o2c
    public final void c(int i) {
    }

    @Override // o2c
    public final void e0(float f) {
    }

    @Override // o2c
    public final void j(float f) {
    }

    @Override // o2c
    public final void k0(long j) {
    }

    @Override // o2c
    public final void n(float f) {
    }

    @Override // o2c
    public final void I(float f, int i) {
    }

    @Override // o2c
    public final void R(float f, int i) {
    }

    @Override // o2c
    public final void Z(float f, int i) {
    }

    @Override // o2c
    public final void f0(int i, long j) {
    }

    @Override // o2c
    public final void p(long j, boolean z) {
    }

    public /* synthetic */ yt4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ yt4(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public /* synthetic */ yt4(Object obj) {
        this.a = (byte) 13;
        this.c = obj;
        this.b = new ArrayList();
    }

    public yt4(ule uleVar) {
        this.a = (byte) 1;
        l7f.h(uleVar);
        this.b = uleVar;
    }

    public yt4(long[] jArr) {
        this.a = (byte) 27;
        this.c = jArr;
        if (jArr.length >= 30) {
            this.b = new a11[(int) (Math.pow(2.0d, Math.floor((Math.log(jArr.length) / 0.6931471805599453d) + 1.0d)) * 2.0d)];
            f(1, 0, jArr.length);
        }
    }

    public yt4(iu4 iu4Var) {
        this.a = (byte) 0;
        this.b = iu4Var;
        this.c = new CopyOnWriteArrayList();
    }

    public yt4(ExecutorService executorService) {
        this.a = (byte) 25;
        this.c = new pt(0);
        this.b = executorService;
    }

    public yt4(e3c e3cVar) {
        this.a = (byte) 20;
        this.b = e3cVar;
        this.c = new t68();
    }

    public yt4(i48 i48Var) {
        this.a = (byte) 14;
        this.b = i48Var;
    }

    public yt4(fm8 fm8Var) {
        this.a = (byte) 17;
        this.c = fm8Var;
        this.b = new hl8(this, (byte) 5);
    }

    public yt4(byte b) {
        this.a = b;
        switch (b) {
            case 23:
                this.c = new HashMap();
                break;
            default:
                this.b = new HashMap();
                break;
        }
    }

    public /* synthetic */ yt4(byte b, boolean z) {
        this.a = b;
    }

    public yt4(int i, int i2) {
        this.a = (byte) 2;
        this.b = new int[]{i, i2};
        this.c = new float[]{0.0f, 1.0f};
    }

    public yt4(Context context, MediaSessionCompat$Token mediaSessionCompat$Token) {
        this.a = (byte) 7;
        if (mediaSessionCompat$Token != null) {
            this.c = DesugarCollections.synchronizedSet(new HashSet());
            if (Build.VERSION.SDK_INT >= 29) {
                this.b = new gv6(context, mediaSessionCompat$Token);
                return;
            } else {
                this.b = new a(context, mediaSessionCompat$Token);
                return;
            }
        }
        hi6.j("sessionToken must not be null");
        throw null;
    }

    public yt4(int i, int i2, int i3) {
        this.a = (byte) 2;
        this.b = new int[]{i, i2, i3};
        this.c = new float[]{0.0f, 0.5f, 1.0f};
    }

    public yt4(ji9 ji9Var, int[] iArr) {
        this.a = (byte) 12;
        this.b = zu5.q(ji9Var);
        this.c = iArr;
    }
}
