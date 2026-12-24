// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Messenger;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.os.WorkSource;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xml.sax.Attributes;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class zob implements f9a, er3, frb, nb4, pk9, lsd, OnCompleteListener, j2e, cod, Continuation {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    public zob(Attributes attributes, HashMap hashMap) {
        this.a = (byte) 1;
        this.c = attributes;
        String k = usb.k("style", attributes);
        if (k != null) {
            ArrayList arrayList = new ArrayList();
            this.b = arrayList;
            arrayList.add(new ssb(k));
            return;
        }
        String k2 = usb.k("class", attributes);
        if (k2 != null) {
            this.b = new ArrayList();
            for (String str : k2.split(" ")) {
                ssb ssbVar = (ssb) hashMap.get(str.trim());
                if (ssbVar != null) {
                    ((ArrayList) this.b).add(ssbVar);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0051 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16, types: [int] */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void j(Object obj, Object obj2) {
        boolean z;
        nxa nxaVar;
        i5e i5eVar;
        nxa nxaVar2;
        vb4 vb4Var;
        oy oyVar = (oy) this.b;
        LocationRequest locationRequest = (LocationRequest) this.c;
        v6e v6eVar = (v6e) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        v6eVar.getClass();
        ff6 j = oyVar.j();
        df6 df6Var = j.b;
        df6Var.getClass();
        a6f a6fVar = v6eVar.B;
        vb4[] vb4VarArr = a6fVar == null ? null : a6fVar.b;
        if (vb4VarArr != null) {
            int length = vb4VarArr.length;
            ?? r11 = 0;
            while (true) {
                if (r11 >= length) {
                    vb4Var = null;
                    break;
                }
                vb4Var = vb4VarArr[r11];
                if ("location_updates_with_callback".equals(vb4Var.a)) {
                    break;
                } else {
                    r11++;
                }
            }
            if (vb4Var != null && vb4Var.b() >= 1) {
                z = true;
                nxaVar = v6eVar.G;
                synchronized (nxaVar) {
                    try {
                        try {
                            i5e i5eVar2 = (i5e) v6eVar.G.get(df6Var);
                            if (i5eVar2 == null || z) {
                                i5eVar = new i5e(oyVar);
                                v6eVar.G.put(df6Var, i5eVar);
                            } else {
                                i5eVar2.U(j);
                                i5eVar = i5eVar2;
                                i5eVar2 = null;
                            }
                            int identityHashCode = System.identityHashCode(df6Var.a);
                            String str = df6Var.b;
                            StringBuilder sb = new StringBuilder(str.length() + 1 + String.valueOf(identityHashCode).length());
                            sb.append(str);
                            sb.append("@");
                            sb.append(identityHashCode);
                            String sb2 = sb.toString();
                            if (z) {
                                cmf cmfVar = (cmf) v6eVar.k();
                                if (i5eVar2 == null) {
                                    i5eVar2 = null;
                                }
                                h3e h3eVar = new h3e(null, taskCompletionSource);
                                Parcel R = cmfVar.R();
                                int i = wzd.a;
                                R.writeInt(1);
                                int r = vcf.r(R, 20293);
                                vcf.q(R, 1, 4);
                                R.writeInt(2);
                                vcf.f(R, 2, i5eVar2);
                                vcf.f(R, 3, i5eVar);
                                vcf.l(R, 6, sb2);
                                vcf.s(R, r);
                                R.writeInt(1);
                                locationRequest.writeToParcel(R, 0);
                                wzd.c(R, h3eVar);
                                cmfVar.V(R, 88);
                                nxaVar2 = nxaVar;
                            } else {
                                cmf cmfVar2 = (cmf) v6eVar.k();
                                int i2 = locationRequest.a;
                                nxaVar2 = nxaVar;
                                long j2 = locationRequest.b;
                                long j3 = locationRequest.c;
                                long j4 = locationRequest.d;
                                long j5 = locationRequest.e;
                                int i3 = locationRequest.f;
                                float f = locationRequest.h;
                                boolean z2 = locationRequest.n;
                                long j6 = locationRequest.r;
                                int i4 = locationRequest.s;
                                int i5 = locationRequest.w;
                                String str2 = locationRequest.x;
                                boolean z3 = locationRequest.y;
                                WorkSource workSource = locationRequest.E;
                                g6e g6eVar = locationRequest.F;
                                String str3 = Build.VERSION.SDK_INT < 30 ? null : str2;
                                if (j3 == -1) {
                                    j3 = j2;
                                } else if (i2 != 105) {
                                    j3 = Math.min(j3, j2);
                                }
                                n7e n7eVar = new n7e(new LocationRequest(i2, j2, j3, Math.max(j4, j2), Long.MAX_VALUE, j5, i3, f, z2, j6 == -1 ? j2 : j6, i4, i5, str3, z3, new WorkSource(workSource), g6eVar), null, false, false, null, false, false, null, Long.MAX_VALUE);
                                c4e c4eVar = new c4e(taskCompletionSource, i5eVar);
                                int i6 = i5e.c;
                                IInterface queryLocalInterface = i5eVar.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
                                IInterface nqfVar = queryLocalInterface instanceof duf ? (duf) queryLocalInterface : new nqf(i5eVar, "com.google.android.gms.location.ILocationCallback", (byte) 5);
                                IInterface queryLocalInterface2 = c4eVar.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
                                IInterface y0fVar = queryLocalInterface2 instanceof jbf ? (jbf) queryLocalInterface2 : new y0f(c4eVar, "com.google.android.gms.location.internal.IFusedLocationProviderCallback", (byte) 5);
                                Parcel R2 = cmfVar2.R();
                                int i7 = wzd.a;
                                R2.writeInt(1);
                                int r2 = vcf.r(R2, 20293);
                                vcf.q(R2, 1, 4);
                                R2.writeInt(1);
                                vcf.k(R2, 2, n7eVar, 0);
                                vcf.f(R2, 5, nqfVar.asBinder());
                                vcf.f(R2, 6, y0fVar.asBinder());
                                vcf.l(R2, 8, sb2);
                                vcf.s(R2, r2);
                                cmfVar2.V(R2, 59);
                            }
                            return;
                        } catch (Throwable th) {
                            th = th;
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        r11 = nxaVar;
                        throw th;
                    }
                }
            }
        }
        z = false;
        nxaVar = v6eVar.G;
        synchronized (nxaVar) {
        }
    }

    public final int A(Context context, k65 k65Var) {
        saf.h(context);
        saf.h(k65Var);
        int i = 0;
        if (!k65Var.v()) {
            return 0;
        }
        int i2 = k65Var.i();
        int B = B(i2);
        if (B != -1) {
            return B;
        }
        SparseIntArray sparseIntArray = (SparseIntArray) this.b;
        synchronized (sparseIntArray) {
            int i3 = 0;
            while (true) {
                if (i3 >= sparseIntArray.size()) {
                    i = -1;
                    break;
                }
                int keyAt = sparseIntArray.keyAt(i3);
                if (keyAt > i2 && sparseIntArray.get(keyAt) == 0) {
                    break;
                }
                i3++;
            }
            if (i == -1) {
                i = ((p65) this.c).c(context, i2);
            }
            sparseIntArray.put(i2, i);
        }
        return i;
    }

    public final int B(int i) {
        int i2;
        SparseIntArray sparseIntArray = (SparseIntArray) this.b;
        synchronized (sparseIntArray) {
            i2 = sparseIntArray.get(i, -1);
        }
        return i2;
    }

    public final void C(Status status, boolean z) {
        HashMap hashMap;
        HashMap hashMap2;
        Map map = (Map) this.b;
        synchronized (map) {
            hashMap = new HashMap(map);
        }
        Map map2 = (Map) this.c;
        synchronized (map2) {
            hashMap2 = new HashMap(map2);
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            if (z || ((Boolean) entry.getValue()).booleanValue()) {
                ((BasePendingResult) entry.getKey()).e(status);
            }
        }
        for (Map.Entry entry2 : hashMap2.entrySet()) {
            if (z || ((Boolean) entry2.getValue()).booleanValue()) {
                ((TaskCompletionSource) entry2.getKey()).trySetException(new bp(status));
            }
        }
    }

    public final void D(h0f h0fVar) {
        try {
            K(h0fVar, (o4f) this.b);
        } catch (Throwable th) {
            d0e.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void E(h0f h0fVar, int i, long j) {
        try {
            d4f d4fVar = (d4f) ((o4f) this.b).g();
            d4fVar.b();
            o4f.p((o4f) d4fVar.b, i);
            o4f o4fVar = (o4f) d4fVar.a();
            this.b = o4fVar;
            if (j != 0) {
                d4f d4fVar2 = (d4f) o4fVar.g();
                d4fVar2.b();
                o4f.r((o4f) d4fVar2.b, j);
                o4fVar = (o4f) d4fVar2.a();
            }
            K(h0fVar, o4fVar);
        } catch (Throwable th) {
            d0e.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void F(h0f h0fVar, long j, boolean z) {
        try {
            vze vzeVar = (vze) h0fVar.g();
            i6f i6fVar = (i6f) h0fVar.o().g();
            i6fVar.b();
            i7f.n((i7f) i6fVar.b, z);
            vzeVar.b();
            h0f.r((h0f) vzeVar.b, (i7f) i6fVar.a());
            h0f h0fVar2 = (h0f) vzeVar.a();
            o4f o4fVar = (o4f) this.b;
            if (j != 0) {
                d4f d4fVar = (d4f) o4fVar.g();
                d4fVar.b();
                o4f.r((o4f) d4fVar.b, j);
                o4fVar = (o4f) d4fVar.a();
            }
            K(h0fVar2, o4fVar);
        } catch (Throwable th) {
            d0e.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void G(h0f h0fVar, int i, long j, boolean z) {
        try {
            d4f d4fVar = (d4f) ((o4f) this.b).g();
            d4fVar.b();
            o4f.p((o4f) d4fVar.b, i);
            this.b = (o4f) d4fVar.a();
            vze vzeVar = (vze) h0fVar.g();
            i6f i6fVar = (i6f) h0fVar.o().g();
            i6fVar.b();
            i7f.n((i7f) i6fVar.b, z);
            vzeVar.b();
            h0f.r((h0f) vzeVar.b, (i7f) i6fVar.a());
            h0f h0fVar2 = (h0f) vzeVar.a();
            o4f o4fVar = (o4f) this.b;
            if (j != 0) {
                d4f d4fVar2 = (d4f) o4fVar.g();
                d4fVar2.b();
                o4f.r((o4f) d4fVar2.b, j);
                o4fVar = (o4f) d4fVar2.a();
            }
            K(h0fVar2, o4fVar);
        } catch (Throwable th) {
            d0e.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void H(x2f x2fVar) {
        try {
            o7f t = w7f.t();
            t.c((o4f) this.b);
            t.b();
            w7f.p((w7f) t.b, x2fVar);
            ((t41) this.c).o((w7f) t.a());
        } catch (Throwable th) {
            d0e.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void I(c9f c9fVar) {
        try {
            t41 t41Var = (t41) this.c;
            o7f t = w7f.t();
            t.c((o4f) this.b);
            t.b();
            w7f.r((w7f) t.b, c9fVar);
            t41Var.o((w7f) t.a());
        } catch (Throwable th) {
            d0e.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void J(r9f r9fVar) {
        if (r9fVar == null) {
            return;
        }
        try {
            o7f t = w7f.t();
            t.c((o4f) this.b);
            t.b();
            w7f.s((w7f) t.b, r9fVar);
            ((t41) this.c).o((w7f) t.a());
        } catch (Throwable th) {
            d0e.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void K(h0f h0fVar, o4f o4fVar) {
        if (h0fVar == null) {
            return;
        }
        try {
            o7f t = w7f.t();
            t.c(o4fVar);
            t.b();
            w7f.n((w7f) t.b, h0fVar);
            ((t41) this.c).o((w7f) t.a());
        } catch (Throwable th) {
            d0e.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void L(h1f h1fVar, o4f o4fVar) {
        try {
            o7f t = w7f.t();
            t.c(o4fVar);
            t.b();
            w7f.o((w7f) t.b, h1fVar);
            ((t41) this.c).o((w7f) t.a());
        } catch (Throwable th) {
            d0e.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // er3
    public final void a(String str, String str2) {
        q1d q1dVar = (q1d) this.c;
        fr3 fr3Var = (fr3) this.b;
        if (fr3Var != null && fr3Var == q1dVar.H) {
            if (!str.isEmpty()) {
                q1dVar.y(fr3Var, str);
            }
            zf4.b("VoiceLive: field: sent voice's last words in".concat(str2 != null ? " error=".concat(str2) : ""));
            q1dVar.k(false);
            return;
        }
        if (!q1dVar.N) {
            if (fr3Var == q1dVar.f) {
                q1dVar.a(str, str2);
                return;
            }
            return;
        }
        if (fr3Var == q1dVar.Y) {
            q1dVar.Y = null;
            if (!str.isEmpty()) {
                q1dVar.y(fr3Var, str);
            }
            q1dVar.g();
            zf4.b("VoiceLive: field: final words in (" + q1dVar.P.size() + " words)");
            q1dVar.r();
            return;
        }
        if (fr3Var != q1dVar.f) {
            return;
        }
        zf4.b("VoiceLive: field: recogniser ended by itself error=" + str2);
        if (!str.isEmpty()) {
            q1dVar.y(fr3Var, str);
        }
        q1dVar.f = null;
        if (khf.a == q1dVar) {
            khf.a = null;
        }
        q1dVar.d = null;
        q1dVar.e = null;
        q1dVar.g();
        q1dVar.r();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // pk9
    public final void accept(Object obj, Object obj2) {
        Object[] objArr = 0;
        switch (this.a) {
            case 11:
                dmd dmdVar = new dmd((ne4) this.b, (TaskCompletionSource) obj2, objArr == true ? 1 : 0);
                uld uldVar = (uld) ((rmd) obj).k();
                fp fpVar = (fp) this.c;
                Parcel c = uldVar.c();
                ild.c(c, dmdVar);
                ild.b(c, fpVar);
                uldVar.d(c, 1);
                return;
            case 14:
                j(obj, obj2);
                return;
            default:
                fyd fydVar = (fyd) this.b;
                String str = (String) this.c;
                n0g n0gVar = (n0g) obj;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                saf.j("Not connected to device", fydVar.G == 2);
                cqd cqdVar = (cqd) n0gVar.k();
                Parcel R = cqdVar.R();
                R.writeString(str);
                cqdVar.W(R, 5);
                synchronized (fydVar.t) {
                    if (fydVar.q != null) {
                        taskCompletionSource.setException(l5e.a(new Status(2001, null, null, null)));
                        return;
                    } else {
                        fydVar.q = taskCompletionSource;
                        return;
                    }
                }
        }
    }

    @Override // f9a
    public final void b(m88 m88Var) {
        jjc jjcVar = (jjc) this.c;
        SparseArray sparseArray = jjcVar.h;
        jf1 jf1Var = (jf1) this.b;
        if (m88Var.A() != 0 || (m88Var.A() & 128) == 0) {
            return;
        }
        m88Var.O(6);
        int a = m88Var.a() / 4;
        for (int i = 0; i < a; i++) {
            m88Var.k(0, 4, jf1Var.b);
            jf1Var.l(0);
            int f = jf1Var.f(16);
            jf1Var.n(3);
            if (f == 0) {
                jf1Var.n(13);
            } else {
                int f2 = jf1Var.f(13);
                if (sparseArray.get(f2) == null) {
                    sparseArray.put(f2, new g9a(new bs6(jjcVar, f2)));
                    jjcVar.n++;
                }
            }
        }
        if (jjcVar.a != 2) {
            sparseArray.remove(0);
        }
    }

    @Override // er3
    public final void d(String[] strArr, float[] fArr, int i) {
        fr3 fr3Var = (fr3) this.b;
        q1d q1dVar = (q1d) this.c;
        if (fr3Var == q1dVar.f) {
            String[] j = cq3.j(strArr, fArr, i);
            q1dVar.M = j;
            t1d t1dVar = q1dVar.h;
            if (t1dVar != null) {
                t1dVar.setDetected(j);
            }
            h1d h1dVar = q1dVar.O;
            if (h1dVar != null) {
                h1dVar.setDetected(q1dVar.M);
            }
        }
    }

    @Override // er3
    public final void e(float f) {
        fr3 fr3Var = (fr3) this.b;
        q1d q1dVar = (q1d) this.c;
        if (fr3Var == q1dVar.f) {
            q1dVar.e(f);
        }
    }

    @Override // er3
    public final void f(String str) {
        ((q1d) this.c).q((fr3) this.b, str, -1);
    }

    @Override // lsd
    public final void g(String str, long j, int i, wrd wrdVar, long j2, long j3) {
        ((esd) this.c).g = null;
        lsd lsdVar = (lsd) this.b;
        if (lsdVar != null) {
            lsdVar.g(str, j, i, wrdVar, j2, j3);
        }
    }

    @Override // er3
    public final void h(int i, String str) {
        ((q1d) this.c).q((fr3) this.b, str, i);
    }

    @Override // er3
    public final void i(String str) {
        fr3 fr3Var = (fr3) this.b;
        q1d q1dVar = (q1d) this.c;
        if (fr3Var == q1dVar.f) {
            q1dVar.i(str);
        }
    }

    @Override // frb
    public final /* synthetic */ vqb k(int i, int i2, byte[] bArr) {
        return nu9.c(this, bArr, i2);
    }

    @Override // lsd
    public final void l(String str, long j, long j2, long j3) {
        lsd lsdVar = (lsd) this.b;
        if (lsdVar != null) {
            lsdVar.l(str, j, j2, j3);
        }
    }

    public final void m(cj9 cj9Var, mb9 mb9Var) {
        pt ptVar = (pt) this.b;
        gvc gvcVar = (gvc) ptVar.get(cj9Var);
        if (gvcVar == null) {
            gvcVar = gvc.a();
            ptVar.put(cj9Var, gvcVar);
        }
        gvcVar.c = mb9Var;
        gvcVar.a |= 8;
    }

    /* JADX WARN: Code restructure failed: missing block: B:203:0x037e, code lost:
    
        r1.addAll(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:223:0x0110, code lost:
    
        if (")".equals(wdd.b(r11, r6)) == false) goto L58;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v29, types: [int] */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r0v47 */
    /* JADX WARN: Type inference failed for: r14v11, types: [java.util.regex.Matcher] */
    /* JADX WARN: Type inference failed for: r4v32, types: [java.util.regex.Matcher] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [int] */
    /* JADX WARN: Type inference failed for: r9v3 */
    @Override // frb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n(byte[] bArr, int i, int i2, erb erbVar, cw2 cw2Var) {
        ydd yddVar;
        String str;
        ?? r0;
        String sb;
        int i3;
        char c;
        zob zobVar = this;
        m88 m88Var = (m88) zobVar.b;
        m88Var.L(i + i2, bArr);
        m88Var.N(i);
        ArrayList arrayList = new ArrayList();
        try {
            fed.d(m88Var);
            while (!TextUtils.isEmpty(m88Var.n(StandardCharsets.UTF_8))) {
            }
            ArrayList arrayList2 = new ArrayList();
            while (true) {
                boolean z = false;
                int i4 = -1;
                int i5 = 0;
                char c2 = 65535;
                while (true) {
                    ?? r9 = 1;
                    if (c2 == 65535) {
                        i5 = m88Var.b;
                        String n = m88Var.n(StandardCharsets.UTF_8);
                        c2 = n == null ? (char) 0 : "STYLE".equals(n) ? (char) 2 : n.startsWith("NOTE") ? (char) 1 : (char) 3;
                    } else {
                        m88Var.N(i5);
                        if (c2 == 0) {
                            w6f.b(new on9(arrayList2), erbVar, cw2Var);
                            return;
                        }
                        if (c2 == 1) {
                            while (!TextUtils.isEmpty(m88Var.n(StandardCharsets.UTF_8))) {
                            }
                        } else {
                            String str2 = null;
                            if (c2 == 2) {
                                if (!arrayList2.isEmpty()) {
                                    vi6.i("A style block was found after the first cue.");
                                    return;
                                }
                                m88Var.n(StandardCharsets.UTF_8);
                                wdd wddVar = (wdd) zobVar.c;
                                m88 m88Var2 = wddVar.a;
                                StringBuilder sb2 = wddVar.b;
                                sb2.setLength(0);
                                int i6 = m88Var.b;
                                while (!TextUtils.isEmpty(m88Var.n(StandardCharsets.UTF_8))) {
                                }
                                m88Var2.L(m88Var.b, m88Var.a);
                                m88Var2.N(i6);
                                ArrayList arrayList3 = new ArrayList();
                                while (true) {
                                    wdd.c(m88Var2);
                                    if (m88Var2.a() >= 5 && "::cue".equals(m88Var2.y(5, StandardCharsets.UTF_8))) {
                                        int i7 = m88Var2.b;
                                        String b = wdd.b(m88Var2, sb2);
                                        if (b != null) {
                                            if ("{".equals(b)) {
                                                m88Var2.N(i7);
                                                str = "";
                                            } else if ("(".equals(b)) {
                                                int i8 = m88Var2.b;
                                                int i9 = m88Var2.c;
                                                boolean z2 = z ? 1 : 0;
                                                while (i8 < i9 && z2 == 0) {
                                                    int i10 = i8 + 1;
                                                    z2 = ((char) m88Var2.a[i8]) == ')' ? r9 : z ? 1 : 0;
                                                    i8 = i10;
                                                }
                                                str = m88Var2.y((i8 - 1) - m88Var2.b, StandardCharsets.UTF_8).trim();
                                            } else {
                                                str = str2;
                                            }
                                            if (str == null && "{".equals(wdd.b(m88Var2, sb2))) {
                                                xdd xddVar = new xdd();
                                                xddVar.a = "";
                                                xddVar.b = "";
                                                xddVar.c = Collections.EMPTY_SET;
                                                xddVar.d = "";
                                                xddVar.e = str2;
                                                xddVar.g = z;
                                                xddVar.i = z;
                                                xddVar.j = i4;
                                                xddVar.k = i4;
                                                xddVar.l = i4;
                                                xddVar.m = i4;
                                                xddVar.n = i4;
                                                xddVar.p = i4;
                                                xddVar.q = z;
                                                if (!str.isEmpty()) {
                                                    int indexOf = str.indexOf(91);
                                                    if (indexOf != i4) {
                                                        ?? matcher = wdd.c.matcher(str.substring(indexOf));
                                                        if (matcher.matches()) {
                                                            String group = matcher.group(r9);
                                                            group.getClass();
                                                            xddVar.d = group;
                                                        }
                                                        str = str.substring(z ? 1 : 0, indexOf);
                                                    }
                                                    String str3 = spc.a;
                                                    String[] split = str.split("\\.", i4);
                                                    String str4 = split[z ? 1 : 0];
                                                    int indexOf2 = str4.indexOf(35);
                                                    if (indexOf2 != i4) {
                                                        xddVar.b = str4.substring(z ? 1 : 0, indexOf2);
                                                        xddVar.a = str4.substring(indexOf2 + 1);
                                                    } else {
                                                        xddVar.b = str4;
                                                    }
                                                    if (split.length > r9) {
                                                        int length = split.length;
                                                        vaf.f(length <= split.length ? r9 : z ? 1 : 0);
                                                        xddVar.c = new HashSet(Arrays.asList((String[]) Arrays.copyOfRange(split, (int) r9, length)));
                                                    }
                                                }
                                                boolean z3 = z ? 1 : 0;
                                                String str5 = str2;
                                                boolean z4 = r9;
                                                while (z3 == 0) {
                                                    int i11 = m88Var2.b;
                                                    str5 = wdd.b(m88Var2, sb2);
                                                    boolean z5 = (str5 == null || "}".equals(str5)) ? z4 : z;
                                                    if (z5 == 0) {
                                                        m88Var2.N(i11);
                                                        wdd.c(m88Var2);
                                                        String a = wdd.a(m88Var2, sb2);
                                                        if (!a.isEmpty() && ":".equals(wdd.b(m88Var2, sb2))) {
                                                            wdd.c(m88Var2);
                                                            StringBuilder sb3 = new StringBuilder();
                                                            boolean z6 = false;
                                                            while (true) {
                                                                if (z6) {
                                                                    sb = sb3.toString();
                                                                } else {
                                                                    int i12 = m88Var2.b;
                                                                    String b2 = wdd.b(m88Var2, sb2);
                                                                    if (b2 == null) {
                                                                        sb = null;
                                                                    } else if ("}".equals(b2) || ";".equals(b2)) {
                                                                        m88Var2.N(i12);
                                                                        z6 = true;
                                                                    } else {
                                                                        sb3.append(b2);
                                                                    }
                                                                }
                                                            }
                                                            if (sb != null && !sb.isEmpty()) {
                                                                int i13 = m88Var2.b;
                                                                String b3 = wdd.b(m88Var2, sb2);
                                                                if (!";".equals(b3)) {
                                                                    if ("}".equals(b3)) {
                                                                        m88Var2.N(i13);
                                                                    }
                                                                }
                                                                if ("color".equals(a)) {
                                                                    i3 = 1;
                                                                    xddVar.f = mo2.a(sb, true);
                                                                    xddVar.g = true;
                                                                } else {
                                                                    i3 = 1;
                                                                    if ("background-color".equals(a)) {
                                                                        xddVar.h = mo2.a(sb, true);
                                                                        xddVar.i = true;
                                                                    } else {
                                                                        if ("ruby-position".equals(a)) {
                                                                            if ("over".equals(sb)) {
                                                                                xddVar.p = 1;
                                                                            } else if ("under".equals(sb)) {
                                                                                xddVar.p = 2;
                                                                            }
                                                                        } else if ("text-combine-upright".equals(a)) {
                                                                            xddVar.q = "all".equals(sb) || sb.startsWith("digits");
                                                                        } else if ("text-decoration".equals(a)) {
                                                                            if ("underline".equals(sb)) {
                                                                                i3 = 1;
                                                                                xddVar.k = 1;
                                                                            }
                                                                        } else if ("font-family".equals(a)) {
                                                                            xddVar.e = b6e.c(sb);
                                                                        } else if (!"font-weight".equals(a)) {
                                                                            i3 = 1;
                                                                            if ("font-style".equals(a)) {
                                                                                if ("italic".equals(sb)) {
                                                                                    xddVar.m = 1;
                                                                                }
                                                                            } else if ("font-size".equals(a)) {
                                                                                ?? matcher2 = wdd.d.matcher(b6e.c(sb));
                                                                                if (matcher2.matches()) {
                                                                                    String group2 = matcher2.group(2);
                                                                                    group2.getClass();
                                                                                    switch (group2.hashCode()) {
                                                                                        case 37:
                                                                                            if (group2.equals("%")) {
                                                                                                c = 0;
                                                                                                break;
                                                                                            }
                                                                                            break;
                                                                                        case 3240:
                                                                                            if (group2.equals("em")) {
                                                                                                c = 1;
                                                                                                break;
                                                                                            }
                                                                                            break;
                                                                                        case 3592:
                                                                                            if (group2.equals("px")) {
                                                                                                c = 2;
                                                                                                break;
                                                                                            }
                                                                                            break;
                                                                                    }
                                                                                    c = 65535;
                                                                                    switch (c) {
                                                                                        case 0:
                                                                                            r0 = 1;
                                                                                            xddVar.n = 3;
                                                                                            break;
                                                                                        case 1:
                                                                                            r0 = 1;
                                                                                            xddVar.n = 2;
                                                                                            break;
                                                                                        case 2:
                                                                                            r0 = 1;
                                                                                            xddVar.n = 1;
                                                                                            break;
                                                                                        default:
                                                                                            cub.a();
                                                                                            return;
                                                                                    }
                                                                                    String group3 = matcher2.group(r0);
                                                                                    group3.getClass();
                                                                                    xddVar.o = Float.parseFloat(group3);
                                                                                } else {
                                                                                    rtd.f("WebvttCssParser", "Invalid font-size: '" + sb + "'.");
                                                                                }
                                                                            }
                                                                        } else if ("bold".equals(sb)) {
                                                                            i3 = 1;
                                                                            xddVar.l = 1;
                                                                        }
                                                                        z4 = r0;
                                                                        z3 = z5;
                                                                        z = false;
                                                                    }
                                                                }
                                                                r0 = i3;
                                                                z4 = r0;
                                                                z3 = z5;
                                                                z = false;
                                                            }
                                                            r0 = 1;
                                                            z4 = r0;
                                                            z3 = z5;
                                                            z = false;
                                                        }
                                                    }
                                                    r0 = z4;
                                                    z4 = r0;
                                                    z3 = z5;
                                                    z = false;
                                                }
                                                boolean z7 = z4;
                                                if ("}".equals(str5)) {
                                                    arrayList3.add(xddVar);
                                                }
                                                r9 = z7;
                                                z = false;
                                                i4 = -1;
                                                str2 = null;
                                            }
                                        }
                                    }
                                    str = str2;
                                    if (str == null) {
                                    }
                                }
                            } else if (c2 == 3) {
                                Pattern pattern = ded.a;
                                Charset charset = StandardCharsets.UTF_8;
                                String n2 = m88Var.n(charset);
                                if (n2 == null) {
                                    yddVar = null;
                                } else {
                                    Pattern pattern2 = ded.a;
                                    Matcher matcher3 = pattern2.matcher(n2);
                                    if (matcher3.matches()) {
                                        yddVar = ded.d(null, matcher3, m88Var, arrayList);
                                    } else {
                                        yddVar = null;
                                        String n3 = m88Var.n(charset);
                                        if (n3 != null) {
                                            Matcher matcher4 = pattern2.matcher(n3);
                                            if (matcher4.matches()) {
                                                yddVar = ded.d(n2.trim(), matcher4, m88Var, arrayList);
                                            }
                                        }
                                    }
                                }
                                if (yddVar != null) {
                                    arrayList2.add(yddVar);
                                }
                            }
                            zobVar = this;
                        }
                    }
                }
            }
        } catch (p88 e) {
            throw new IllegalArgumentException(e);
        }
    }

    @Override // frb
    public final int o() {
        return 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002f  */
    @Override // nb4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o0(float f, int i) {
        boolean z;
        jhd jhdVar = (jhd) this.c;
        boolean z2 = true;
        if ((jhdVar.c() == 0.0f && jhdVar.s == 2) || jhdVar.s == 3) {
            jhdVar.s = (byte) 1;
            z = true;
        } else {
            z = false;
        }
        if (f == 1.0f) {
            int i2 = jhdVar.x;
            int i3 = jhdVar.w;
            if (i2 != i3) {
                jhdVar.x = i3;
                if (z2) {
                    ((Runnable) this.b).run();
                }
                jhdVar.a();
            }
        }
        z2 = z;
        if (z2) {
        }
        jhdVar.a();
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        boolean z;
        ve1 ve1Var;
        vvd vvdVar = (vvd) this.b;
        ve1 ve1Var2 = (ve1) this.c;
        u37 u37Var = vvdVar.b;
        ql6 ql6Var = vvd.i;
        if (task.isSuccessful()) {
            Bundle bundle = (Bundle) task.getResult();
            boolean z2 = bundle != null && bundle.containsKey("com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED");
            ql6Var.b("The module-to-client output switcher flag %s", true != z2 ? "not existed" : "existed");
            if (z2) {
                z = bundle.getBoolean("com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED");
                Log.i(ql6Var.a, ql6Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(ve1Var2.y)));
                boolean z3 = !z && ve1Var2.y;
                if (u37Var != null || (ve1Var = vvdVar.c) == null) {
                }
                boolean z4 = ve1Var.w;
                boolean z5 = ve1Var.s;
                v37 v37Var = new v37();
                if (Build.VERSION.SDK_INT >= 30) {
                    v37Var.b = z3;
                    v37Var.d = z4;
                    v37Var.c = z5;
                }
                u37.i(new w37(v37Var));
                Log.i(ql6Var.a, ql6Var.d("media transfer = %b, session transfer = %b, transfer to local = %b, in-app output switcher = %b", Boolean.valueOf(vvdVar.f), Boolean.valueOf(z3), Boolean.valueOf(z4), Boolean.valueOf(z5)));
                if (z4) {
                    dxd dxdVar = vvdVar.e;
                    saf.h(dxdVar);
                    bvd bvdVar = new bvd(dxdVar);
                    u37.b();
                    u37.c().f = bvdVar;
                    lof.a(nkf.c0);
                    return;
                }
                return;
            }
        }
        z = true;
        Log.i(ql6Var.a, ql6Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(ve1Var2.y)));
        if (z) {
        }
        if (u37Var != null) {
        }
    }

    public final void p(fc3 fc3Var) {
        synchronized (fc3Var) {
        }
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new otc(this, fc3Var, (byte) 1));
        }
    }

    public final String q(String str) {
        ArrayList arrayList = (ArrayList) this.b;
        String str2 = null;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                str2 = (String) ((ssb) arrayList.get(i)).a.get(str);
                if (str2 != null) {
                    break;
                }
            }
        }
        return str2 == null ? usb.k(str, (Attributes) this.c) : str2;
    }

    @Override // cod
    public final void r(Bitmap bitmap) {
        awb awbVar = (awb) this.b;
        awbVar.c = bitmap;
        fof fofVar = (fof) this.c;
        fofVar.l = awbVar;
        fofVar.b();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0077, code lost:
    
        if (r3.equals("red") == false) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Integer s(String str) {
        String q = q(str);
        if (q == null) {
            return null;
        }
        char c = 1;
        try {
            return Integer.valueOf(Integer.parseInt(q.substring(1), 16));
        } catch (NumberFormatException unused) {
            double[] dArr = usb.a;
            String lowerCase = q.toLowerCase();
            lowerCase.getClass();
            switch (lowerCase.hashCode()) {
                case -734239628:
                    if (lowerCase.equals("yellow")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case 112785:
                    break;
                case 3027034:
                    if (lowerCase.equals("blue")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case 3068707:
                    if (lowerCase.equals("cyan")) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case 3181155:
                    if (lowerCase.equals("gray")) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                case 93818879:
                    if (lowerCase.equals("black")) {
                        c = 5;
                        break;
                    }
                    c = 65535;
                    break;
                case 98619139:
                    if (lowerCase.equals("green")) {
                        c = 6;
                        break;
                    }
                    c = 65535;
                    break;
                case 113101865:
                    if (lowerCase.equals("white")) {
                        c = 7;
                        break;
                    }
                    c = 65535;
                    break;
                case 828922025:
                    if (lowerCase.equals("magenta")) {
                        c = '\b';
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            switch (c) {
                case 0:
                    return -256;
                case 1:
                    return -65536;
                case 2:
                    return -16776961;
                case 3:
                    return -16711681;
                case 4:
                    return -7829368;
                case 5:
                    return -16777216;
                case 6:
                    return -16711936;
                case 7:
                    return -1;
                case '\b':
                    return -65281;
                default:
                    return null;
            }
        }
    }

    public final boolean t() {
        s4d s4dVar = (s4d) this.c;
        return s4dVar.R0 > 0.0f || s4dVar.v0();
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        p0a p0aVar = (p0a) this.b;
        Bundle bundle = (Bundle) this.c;
        if (!task.isSuccessful()) {
            return task;
        }
        Bundle bundle2 = (Bundle) task.getResult();
        return (bundle2 == null || !bundle2.containsKey("google.messenger")) ? task : p0aVar.d(bundle).onSuccessTask(qr3.d, jpd.a);
    }

    public final mb9 u(cj9 cj9Var, int i) {
        gvc gvcVar;
        mb9 mb9Var;
        pt ptVar = (pt) this.b;
        int d = ptVar.d(cj9Var);
        if (d >= 0 && (gvcVar = (gvc) ptVar.i(d)) != null) {
            int i2 = gvcVar.a;
            if ((i2 & i) != 0) {
                int i3 = i2 & (~i);
                gvcVar.a = i3;
                if (i == 4) {
                    mb9Var = gvcVar.b;
                } else if (i == 8) {
                    mb9Var = gvcVar.c;
                } else {
                    vi6.i("Must provide flag PRE or POST");
                }
                if ((i3 & 12) == 0) {
                    ptVar.g(d);
                    gvcVar.a = 0;
                    gvcVar.b = null;
                    gvcVar.c = null;
                    gvc.d.q0(gvcVar);
                }
                return mb9Var;
            }
        }
        return null;
    }

    public final void v(cj9 cj9Var) {
        gvc gvcVar = (gvc) ((pt) this.b).get(cj9Var);
        if (gvcVar == null) {
            return;
        }
        gvcVar.a &= -2;
    }

    public final void w(cj9 cj9Var) {
        pt ptVar = (pt) this.b;
        kp6 kp6Var = (kp6) this.c;
        int m = kp6Var.m() - 1;
        while (true) {
            if (m < 0) {
                break;
            }
            if (cj9Var == kp6Var.n(m)) {
                Object[] objArr = kp6Var.c;
                Object obj = objArr[m];
                Object obj2 = vtd.a;
                if (obj != obj2) {
                    objArr[m] = obj2;
                    kp6Var.a = true;
                }
            } else {
                m--;
            }
        }
        gvc gvcVar = (gvc) ptVar.get(cj9Var);
        if (gvcVar != null) {
            ptVar.remove(cj9Var);
            gvcVar.a = 0;
            gvcVar.b = null;
            gvcVar.c = null;
            gvc.d.q0(gvcVar);
        }
    }

    public final void x(Object obj) {
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new fhb((Object) this, obj, SystemClock.elapsedRealtime(), (byte) 14));
        }
    }

    @Override // nb4
    public final void y(int i, float f, float f2, ob4 ob4Var) {
        jhd jhdVar = (jhd) this.c;
        jhdVar.c.a(f);
        jhdVar.d.a(f);
        jhdVar.b.a(f);
        ((Runnable) this.b).run();
    }

    public final void z(buc bucVar) {
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new dtc(this, bucVar, (byte) 2));
        }
    }

    @Override // frb
    public final void reset() {
    }

    @Override // f9a
    public final void c(w5c w5cVar, bb4 bb4Var, ljc ljcVar) {
    }

    public /* synthetic */ zob(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public /* synthetic */ zob(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public zob(Context context) {
        this.a = (byte) 25;
        this.c = new AtomicLong(-1L);
        this.b = new ne4(context, ne4.o, new xwb("mlkit:vision"), m65.c);
    }

    public zob(Context context, o4f o4fVar) {
        this.a = (byte) 17;
        t41 t41Var = new t41((byte) 12);
        try {
            iic.b(context);
            t41Var.c = iic.a().c(z61.e).a("PLAY_BILLING_LIBRARY", new m64("proto"), new dpd());
        } catch (Throwable unused) {
            t41Var.b = true;
        }
        this.c = t41Var;
        this.b = o4fVar;
    }

    public zob(IBinder iBinder) {
        this.a = (byte) 24;
        String interfaceDescriptor = iBinder.getInterfaceDescriptor();
        if (Objects.equals(interfaceDescriptor, "android.os.IMessenger")) {
            this.b = new Messenger(iBinder);
            this.c = null;
        } else if (Objects.equals(interfaceDescriptor, "com.google.android.gms.iid.IMessengerCompat")) {
            this.c = new m6e(iBinder);
            this.b = null;
        } else {
            Log.w("MessengerIpcClient", "Invalid interface descriptor: ".concat(String.valueOf(interfaceDescriptor)));
            throw new RemoteException();
        }
    }

    public zob(b0e b0eVar) {
        this.a = (byte) 22;
        this.c = new sbf();
        this.b = b0eVar;
        llf.M3();
    }

    public zob(p65 p65Var) {
        this.a = (byte) 10;
        this.b = new SparseIntArray();
        saf.h(p65Var);
        this.c = p65Var;
    }

    public zob(byte b) {
        this.a = b;
        switch (b) {
            case 7:
                this.b = new m88();
                this.c = new wdd();
                break;
            case 8:
            default:
                this.b = new pt(0);
                this.c = new kp6();
                break;
            case 9:
                this.b = DesugarCollections.synchronizedMap(new WeakHashMap());
                this.c = DesugarCollections.synchronizedMap(new WeakHashMap());
                break;
        }
    }

    public zob(Handler handler, qtc qtcVar) {
        this.a = (byte) 3;
        if (qtcVar != null) {
            handler.getClass();
        } else {
            handler = null;
        }
        this.b = handler;
        this.c = qtcVar;
    }

    public zob(q1d q1dVar) {
        this.a = (byte) 5;
        this.c = q1dVar;
    }

    public zob(jjc jjcVar) {
        this.a = (byte) 2;
        this.c = jjcVar;
        this.b = new jf1(4, new byte[4]);
    }

    public /* synthetic */ zob(byte b, boolean z) {
        this.a = b;
    }
}
