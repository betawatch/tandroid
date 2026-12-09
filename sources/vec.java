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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class vec implements i6a, lq3, fnb, ab4, vh9, end, OnCompleteListener, axd, vid, Continuation {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    public vec(byte b) {
        this.a = b;
        switch (b) {
            case 5:
                this.b = new z58();
                this.c = new r8d();
                break;
            case 6:
            default:
                this.b = new ot(0);
                this.c = new wn6();
                break;
            case 7:
                this.b = DesugarCollections.synchronizedMap(new WeakHashMap());
                this.c = DesugarCollections.synchronizedMap(new WeakHashMap());
                break;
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
    private final void k(Object obj, Object obj2) {
        boolean z;
        hua huaVar;
        a0e a0eVar;
        hua huaVar2;
        ib4 ib4Var;
        oy oyVar = (oy) this.b;
        LocationRequest locationRequest = (LocationRequest) this.c;
        n1e n1eVar = (n1e) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        n1eVar.getClass();
        td6 j = oyVar.j();
        rd6 rd6Var = j.b;
        rd6Var.getClass();
        t0f t0fVar = n1eVar.B;
        ib4[] ib4VarArr = t0fVar == null ? null : t0fVar.b;
        if (ib4VarArr != null) {
            int length = ib4VarArr.length;
            ?? r11 = 0;
            while (true) {
                if (r11 >= length) {
                    ib4Var = null;
                    break;
                }
                ib4Var = ib4VarArr[r11];
                if ("location_updates_with_callback".equals(ib4Var.a)) {
                    break;
                } else {
                    r11++;
                }
            }
            if (ib4Var != null && ib4Var.b() >= 1) {
                z = true;
                huaVar = n1eVar.G;
                synchronized (huaVar) {
                    try {
                        try {
                            a0e a0eVar2 = (a0e) n1eVar.G.get(rd6Var);
                            if (a0eVar2 == null || z) {
                                a0eVar = new a0e(oyVar);
                                n1eVar.G.put(rd6Var, a0eVar);
                            } else {
                                a0eVar2.U(j);
                                a0eVar = a0eVar2;
                                a0eVar2 = null;
                            }
                            int identityHashCode = System.identityHashCode(rd6Var.a);
                            String str = rd6Var.b;
                            StringBuilder sb = new StringBuilder(str.length() + 1 + String.valueOf(identityHashCode).length());
                            sb.append(str);
                            sb.append("@");
                            sb.append(identityHashCode);
                            String sb2 = sb.toString();
                            if (z) {
                                vgf vgfVar = (vgf) n1eVar.k();
                                if (a0eVar2 == null) {
                                    a0eVar2 = null;
                                }
                                yxd yxdVar = new yxd(null, taskCompletionSource);
                                Parcel R = vgfVar.R();
                                int i = nud.a;
                                R.writeInt(1);
                                int r = r7f.r(R, 20293);
                                r7f.q(R, 1, 4);
                                R.writeInt(2);
                                r7f.f(R, 2, a0eVar2);
                                r7f.f(R, 3, a0eVar);
                                r7f.l(R, 6, sb2);
                                r7f.s(R, r);
                                R.writeInt(1);
                                locationRequest.writeToParcel(R, 0);
                                nud.c(R, yxdVar);
                                vgfVar.V(R, 88);
                                huaVar2 = huaVar;
                            } else {
                                vgf vgfVar2 = (vgf) n1eVar.k();
                                int i2 = locationRequest.a;
                                huaVar2 = huaVar;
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
                                x0e x0eVar = locationRequest.F;
                                String str3 = Build.VERSION.SDK_INT < 30 ? null : str2;
                                if (j3 == -1) {
                                    j3 = j2;
                                } else if (i2 != 105) {
                                    j3 = Math.min(j3, j2);
                                }
                                g2e g2eVar = new g2e(new LocationRequest(i2, j2, j3, Math.max(j4, j2), Long.MAX_VALUE, j5, i3, f, z2, j6 == -1 ? j2 : j6, i4, i5, str3, z3, new WorkSource(workSource), x0eVar), null, false, false, null, false, false, null, Long.MAX_VALUE);
                                tyd tydVar = new tyd(taskCompletionSource, a0eVar);
                                int i6 = a0e.c;
                                IInterface queryLocalInterface = a0eVar.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
                                IInterface glfVar = queryLocalInterface instanceof wof ? (wof) queryLocalInterface : new glf(a0eVar, "com.google.android.gms.location.ILocationCallback", (byte) 5);
                                IInterface queryLocalInterface2 = tydVar.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
                                IInterface rveVar = queryLocalInterface2 instanceof c6f ? (c6f) queryLocalInterface2 : new rve(tydVar, "com.google.android.gms.location.internal.IFusedLocationProviderCallback", (byte) 5);
                                Parcel R2 = vgfVar2.R();
                                int i7 = nud.a;
                                R2.writeInt(1);
                                int r2 = r7f.r(R2, 20293);
                                r7f.q(R2, 1, 4);
                                R2.writeInt(1);
                                r7f.k(R2, 2, g2eVar, 0);
                                r7f.f(R2, 5, glfVar.asBinder());
                                r7f.f(R2, 6, rveVar.asBinder());
                                r7f.l(R2, 8, sb2);
                                r7f.s(R2, r2);
                                vgfVar2.V(R2, 59);
                            }
                            return;
                        } catch (Throwable th) {
                            th = th;
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        r11 = huaVar;
                        throw th;
                    }
                }
            }
        }
        z = false;
        huaVar = n1eVar.G;
        synchronized (huaVar) {
        }
    }

    public final void A(ave aveVar, int i, long j) {
        try {
            wye wyeVar = (wye) ((hze) this.b).g();
            wyeVar.b();
            hze.p((hze) wyeVar.b, i);
            hze hzeVar = (hze) wyeVar.a();
            this.b = hzeVar;
            if (j != 0) {
                wye wyeVar2 = (wye) hzeVar.g();
                wyeVar2.b();
                hze.r((hze) wyeVar2.b, j);
                hzeVar = (hze) wyeVar2.a();
            }
            H(aveVar, hzeVar);
        } catch (Throwable th) {
            tud.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void B(ave aveVar, long j, boolean z) {
        try {
            oue oueVar = (oue) aveVar.g();
            b1f b1fVar = (b1f) aveVar.o().g();
            b1fVar.b();
            b2f.n((b2f) b1fVar.b, z);
            oueVar.b();
            ave.r((ave) oueVar.b, (b2f) b1fVar.a());
            ave aveVar2 = (ave) oueVar.a();
            hze hzeVar = (hze) this.b;
            if (j != 0) {
                wye wyeVar = (wye) hzeVar.g();
                wyeVar.b();
                hze.r((hze) wyeVar.b, j);
                hzeVar = (hze) wyeVar.a();
            }
            H(aveVar2, hzeVar);
        } catch (Throwable th) {
            tud.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void C(ave aveVar, int i, long j, boolean z) {
        try {
            wye wyeVar = (wye) ((hze) this.b).g();
            wyeVar.b();
            hze.p((hze) wyeVar.b, i);
            this.b = (hze) wyeVar.a();
            oue oueVar = (oue) aveVar.g();
            b1f b1fVar = (b1f) aveVar.o().g();
            b1fVar.b();
            b2f.n((b2f) b1fVar.b, z);
            oueVar.b();
            ave.r((ave) oueVar.b, (b2f) b1fVar.a());
            ave aveVar2 = (ave) oueVar.a();
            hze hzeVar = (hze) this.b;
            if (j != 0) {
                wye wyeVar2 = (wye) hzeVar.g();
                wyeVar2.b();
                hze.r((hze) wyeVar2.b, j);
                hzeVar = (hze) wyeVar2.a();
            }
            H(aveVar2, hzeVar);
        } catch (Throwable th) {
            tud.i("BillingLogger", "Unable to log.", th);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002f  */
    @Override // ab4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D(float f, int i) {
        boolean z;
        bcd bcdVar = (bcd) this.c;
        boolean z2 = true;
        if ((bcdVar.c() == 0.0f && bcdVar.s == 2) || bcdVar.s == 3) {
            bcdVar.s = (byte) 1;
            z = true;
        } else {
            z = false;
        }
        if (f == 1.0f) {
            int i2 = bcdVar.x;
            int i3 = bcdVar.w;
            if (i2 != i3) {
                bcdVar.x = i3;
                if (z2) {
                    ((Runnable) this.b).run();
                }
                bcdVar.a();
            }
        }
        z2 = z;
        if (z2) {
        }
        bcdVar.a();
    }

    public final void E(qxe qxeVar) {
        try {
            h2f t = p2f.t();
            t.c((hze) this.b);
            t.b();
            p2f.p((p2f) t.b, qxeVar);
            ((w41) this.c).p((p2f) t.a());
        } catch (Throwable th) {
            tud.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void F(v3f v3fVar) {
        try {
            w41 w41Var = (w41) this.c;
            h2f t = p2f.t();
            t.c((hze) this.b);
            t.b();
            p2f.r((p2f) t.b, v3fVar);
            w41Var.p((p2f) t.a());
        } catch (Throwable th) {
            tud.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void G(k4f k4fVar) {
        if (k4fVar == null) {
            return;
        }
        try {
            h2f t = p2f.t();
            t.c((hze) this.b);
            t.b();
            p2f.s((p2f) t.b, k4fVar);
            ((w41) this.c).p((p2f) t.a());
        } catch (Throwable th) {
            tud.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void H(ave aveVar, hze hzeVar) {
        if (aveVar == null) {
            return;
        }
        try {
            h2f t = p2f.t();
            t.c(hzeVar);
            t.b();
            p2f.n((p2f) t.b, aveVar);
            ((w41) this.c).p((p2f) t.a());
        } catch (Throwable th) {
            tud.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void I(awe aweVar, hze hzeVar) {
        try {
            h2f t = p2f.t();
            t.c(hzeVar);
            t.b();
            p2f.o((p2f) t.b, aweVar);
            ((w41) this.c).p((p2f) t.a());
        } catch (Throwable th) {
            tud.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // lq3
    public final void a(String str, String str2) {
        mwc mwcVar = (mwc) this.c;
        mq3 mq3Var = (mq3) this.b;
        if (!mwcVar.K) {
            if (mq3Var == mwcVar.f) {
                mwcVar.a(str, str2);
                return;
            }
            return;
        }
        if (mq3Var == mwcVar.V) {
            mwcVar.V = null;
            if (!str.isEmpty()) {
                mwcVar.v(mq3Var, str);
            }
            mwcVar.f();
            mf4.b("VoiceLive: field: final words in (" + mwcVar.M.size() + " words)");
            mwcVar.p();
            return;
        }
        if (mq3Var != mwcVar.f) {
            return;
        }
        mf4.b("VoiceLive: field: recogniser ended by itself error=" + str2);
        if (!str.isEmpty()) {
            mwcVar.v(mq3Var, str);
        }
        mwcVar.f = null;
        if (gcf.a == mwcVar) {
            gcf.a = null;
        }
        mwcVar.d = null;
        mwcVar.e = null;
        mwcVar.f();
        mwcVar.p();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // vh9
    public final void accept(Object obj, Object obj2) {
        Object[] objArr = 0;
        switch (this.a) {
            case 9:
                vgd vgdVar = new vgd((ae4) this.b, (TaskCompletionSource) obj2, objArr == true ? 1 : 0);
                mgd mgdVar = (mgd) ((khd) obj).k();
                ep epVar = (ep) this.c;
                Parcel c = mgdVar.c();
                agd.c(c, vgdVar);
                agd.b(c, epVar);
                mgdVar.d(c, 1);
                return;
            case 12:
                k(obj, obj2);
                return;
            default:
                xsd xsdVar = (xsd) this.b;
                String str = (String) this.c;
                hvf hvfVar = (hvf) obj;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                o5f.j("Not connected to device", xsdVar.G == 2);
                vkd vkdVar = (vkd) hvfVar.k();
                Parcel R = vkdVar.R();
                R.writeString(str);
                vkdVar.W(R, 5);
                synchronized (xsdVar.t) {
                    if (xsdVar.q != null) {
                        taskCompletionSource.setException(d0e.a(new Status(2001, null, null, null)));
                        return;
                    } else {
                        xsdVar.q = taskCompletionSource;
                        return;
                    }
                }
        }
    }

    @Override // i6a
    public final void b(z58 z58Var) {
        wec wecVar = (wec) this.c;
        SparseArray sparseArray = wecVar.h;
        kf1 kf1Var = (kf1) this.b;
        if (z58Var.A() != 0 || (z58Var.A() & 128) == 0) {
            return;
        }
        z58Var.O(6);
        int a = z58Var.a() / 4;
        for (int i = 0; i < a; i++) {
            z58Var.k(0, 4, kf1Var.b);
            kf1Var.l(0);
            int f = kf1Var.f(16);
            kf1Var.n(3);
            if (f == 0) {
                kf1Var.n(13);
            } else {
                int f2 = kf1Var.f(13);
                if (sparseArray.get(f2) == null) {
                    sparseArray.put(f2, new j6a(new pac(wecVar, f2)));
                    wecVar.n++;
                }
            }
        }
        if (wecVar.a != 2) {
            sparseArray.remove(0);
        }
    }

    @Override // end
    public final void b0(String str, long j, int i, pmd pmdVar, long j2, long j3) {
        ((xmd) this.c).g = null;
        end endVar = (end) this.b;
        if (endVar != null) {
            endVar.b0(str, j, i, pmdVar, j2, j3);
        }
    }

    @Override // lq3
    public final void d(String[] strArr, float[] fArr, int i) {
        mq3 mq3Var = (mq3) this.b;
        mwc mwcVar = (mwc) this.c;
        if (mq3Var == mwcVar.f) {
            String[] h = lp3.h(strArr, fArr, i);
            mwcVar.J = h;
            pwc pwcVar = mwcVar.h;
            if (pwcVar != null) {
                pwcVar.setDetected(h);
            }
            dwc dwcVar = mwcVar.L;
            if (dwcVar != null) {
                dwcVar.setDetected(mwcVar.J);
            }
        }
    }

    @Override // lq3
    public final void e(float f) {
        mq3 mq3Var = (mq3) this.b;
        mwc mwcVar = (mwc) this.c;
        if (mq3Var == mwcVar.f) {
            mwcVar.e(f);
        }
    }

    @Override // vid
    public final void f(Bitmap bitmap) {
        yxa yxaVar = (yxa) this.b;
        yxaVar.b = bitmap;
        yif yifVar = (yif) this.c;
        yifVar.l = yxaVar;
        yifVar.b();
    }

    @Override // lq3
    public final void g(String str) {
        ((mwc) this.c).o((mq3) this.b, str, -1);
    }

    @Override // fnb
    public final /* synthetic */ vmb h(int i, int i2, byte[] bArr) {
        return op9.c(this, bArr, i2);
    }

    @Override // lq3
    public final void i(int i, String str) {
        ((mwc) this.c).o((mq3) this.b, str, i);
    }

    @Override // lq3
    public final void j(String str) {
        mq3 mq3Var = (mq3) this.b;
        mwc mwcVar = (mwc) this.c;
        if (mq3Var == mwcVar.f) {
            mwcVar.j(str);
        }
    }

    public final void l(ig9 ig9Var, t89 t89Var) {
        ot otVar = (ot) this.b;
        eqc eqcVar = (eqc) otVar.get(ig9Var);
        if (eqcVar == null) {
            eqcVar = eqc.a();
            otVar.put(ig9Var, eqcVar);
        }
        eqcVar.c = t89Var;
        eqcVar.a |= 8;
    }

    /* JADX WARN: Code restructure failed: missing block: B:203:0x037e, code lost:
    
        r1.addAll(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:223:0x0110, code lost:
    
        if (")".equals(r8d.b(r11, r6)) == false) goto L58;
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
    @Override // fnb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(byte[] bArr, int i, int i2, enb enbVar, uv2 uv2Var) {
        t8d t8dVar;
        String str;
        ?? r0;
        String sb;
        int i3;
        char c;
        vec vecVar = this;
        z58 z58Var = (z58) vecVar.b;
        z58Var.L(i + i2, bArr);
        z58Var.N(i);
        ArrayList arrayList = new ArrayList();
        try {
            a9d.d(z58Var);
            while (!TextUtils.isEmpty(z58Var.n(StandardCharsets.UTF_8))) {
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
                        i5 = z58Var.b;
                        String n = z58Var.n(StandardCharsets.UTF_8);
                        c2 = n == null ? (char) 0 : "STYLE".equals(n) ? (char) 2 : n.startsWith("NOTE") ? (char) 1 : (char) 3;
                    } else {
                        z58Var.N(i5);
                        if (c2 == 0) {
                            t1f.b(new kv9(arrayList2), enbVar, uv2Var);
                            return;
                        }
                        if (c2 == 1) {
                            while (!TextUtils.isEmpty(z58Var.n(StandardCharsets.UTF_8))) {
                            }
                        } else {
                            String str2 = null;
                            if (c2 == 2) {
                                if (!arrayList2.isEmpty()) {
                                    jh6.j("A style block was found after the first cue.");
                                    return;
                                }
                                z58Var.n(StandardCharsets.UTF_8);
                                r8d r8dVar = (r8d) vecVar.c;
                                z58 z58Var2 = r8dVar.a;
                                StringBuilder sb2 = r8dVar.b;
                                sb2.setLength(0);
                                int i6 = z58Var.b;
                                while (!TextUtils.isEmpty(z58Var.n(StandardCharsets.UTF_8))) {
                                }
                                z58Var2.L(z58Var.b, z58Var.a);
                                z58Var2.N(i6);
                                ArrayList arrayList3 = new ArrayList();
                                while (true) {
                                    r8d.c(z58Var2);
                                    if (z58Var2.a() >= 5 && "::cue".equals(z58Var2.y(5, StandardCharsets.UTF_8))) {
                                        int i7 = z58Var2.b;
                                        String b = r8d.b(z58Var2, sb2);
                                        if (b != null) {
                                            if ("{".equals(b)) {
                                                z58Var2.N(i7);
                                                str = "";
                                            } else if ("(".equals(b)) {
                                                int i8 = z58Var2.b;
                                                int i9 = z58Var2.c;
                                                boolean z2 = z ? 1 : 0;
                                                while (i8 < i9 && z2 == 0) {
                                                    int i10 = i8 + 1;
                                                    z2 = ((char) z58Var2.a[i8]) == ')' ? r9 : z ? 1 : 0;
                                                    i8 = i10;
                                                }
                                                str = z58Var2.y((i8 - 1) - z58Var2.b, StandardCharsets.UTF_8).trim();
                                            } else {
                                                str = str2;
                                            }
                                            if (str == null && "{".equals(r8d.b(z58Var2, sb2))) {
                                                s8d s8dVar = new s8d();
                                                s8dVar.a = "";
                                                s8dVar.b = "";
                                                s8dVar.c = Collections.EMPTY_SET;
                                                s8dVar.d = "";
                                                s8dVar.e = str2;
                                                s8dVar.g = z;
                                                s8dVar.i = z;
                                                s8dVar.j = i4;
                                                s8dVar.k = i4;
                                                s8dVar.l = i4;
                                                s8dVar.m = i4;
                                                s8dVar.n = i4;
                                                s8dVar.p = i4;
                                                s8dVar.q = z;
                                                if (!str.isEmpty()) {
                                                    int indexOf = str.indexOf(91);
                                                    if (indexOf != i4) {
                                                        ?? matcher = r8d.c.matcher(str.substring(indexOf));
                                                        if (matcher.matches()) {
                                                            String group = matcher.group(r9);
                                                            group.getClass();
                                                            s8dVar.d = group;
                                                        }
                                                        str = str.substring(z ? 1 : 0, indexOf);
                                                    }
                                                    String str3 = wkc.a;
                                                    String[] split = str.split("\\.", i4);
                                                    String str4 = split[z ? 1 : 0];
                                                    int indexOf2 = str4.indexOf(35);
                                                    if (indexOf2 != i4) {
                                                        s8dVar.b = str4.substring(z ? 1 : 0, indexOf2);
                                                        s8dVar.a = str4.substring(indexOf2 + 1);
                                                    } else {
                                                        s8dVar.b = str4;
                                                    }
                                                    if (split.length > r9) {
                                                        int length = split.length;
                                                        p5f.f(length <= split.length ? r9 : z ? 1 : 0);
                                                        s8dVar.c = new HashSet(Arrays.asList((String[]) Arrays.copyOfRange(split, (int) r9, length)));
                                                    }
                                                }
                                                boolean z3 = z ? 1 : 0;
                                                String str5 = str2;
                                                boolean z4 = r9;
                                                while (z3 == 0) {
                                                    int i11 = z58Var2.b;
                                                    str5 = r8d.b(z58Var2, sb2);
                                                    boolean z5 = (str5 == null || "}".equals(str5)) ? z4 : z;
                                                    if (z5 == 0) {
                                                        z58Var2.N(i11);
                                                        r8d.c(z58Var2);
                                                        String a = r8d.a(z58Var2, sb2);
                                                        if (!a.isEmpty() && ":".equals(r8d.b(z58Var2, sb2))) {
                                                            r8d.c(z58Var2);
                                                            StringBuilder sb3 = new StringBuilder();
                                                            boolean z6 = false;
                                                            while (true) {
                                                                if (z6) {
                                                                    sb = sb3.toString();
                                                                } else {
                                                                    int i12 = z58Var2.b;
                                                                    String b2 = r8d.b(z58Var2, sb2);
                                                                    if (b2 == null) {
                                                                        sb = null;
                                                                    } else if ("}".equals(b2) || ";".equals(b2)) {
                                                                        z58Var2.N(i12);
                                                                        z6 = true;
                                                                    } else {
                                                                        sb3.append(b2);
                                                                    }
                                                                }
                                                            }
                                                            if (sb != null && !sb.isEmpty()) {
                                                                int i13 = z58Var2.b;
                                                                String b3 = r8d.b(z58Var2, sb2);
                                                                if (!";".equals(b3)) {
                                                                    if ("}".equals(b3)) {
                                                                        z58Var2.N(i13);
                                                                    }
                                                                }
                                                                if ("color".equals(a)) {
                                                                    i3 = 1;
                                                                    s8dVar.f = co2.a(sb, true);
                                                                    s8dVar.g = true;
                                                                } else {
                                                                    i3 = 1;
                                                                    if ("background-color".equals(a)) {
                                                                        s8dVar.h = co2.a(sb, true);
                                                                        s8dVar.i = true;
                                                                    } else {
                                                                        if ("ruby-position".equals(a)) {
                                                                            if ("over".equals(sb)) {
                                                                                s8dVar.p = 1;
                                                                            } else if ("under".equals(sb)) {
                                                                                s8dVar.p = 2;
                                                                            }
                                                                        } else if ("text-combine-upright".equals(a)) {
                                                                            s8dVar.q = "all".equals(sb) || sb.startsWith("digits");
                                                                        } else if ("text-decoration".equals(a)) {
                                                                            if ("underline".equals(sb)) {
                                                                                i3 = 1;
                                                                                s8dVar.k = 1;
                                                                            }
                                                                        } else if ("font-family".equals(a)) {
                                                                            s8dVar.e = t0e.c(sb);
                                                                        } else if (!"font-weight".equals(a)) {
                                                                            i3 = 1;
                                                                            if ("font-style".equals(a)) {
                                                                                if ("italic".equals(sb)) {
                                                                                    s8dVar.m = 1;
                                                                                }
                                                                            } else if ("font-size".equals(a)) {
                                                                                ?? matcher2 = r8d.d.matcher(t0e.c(sb));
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
                                                                                            s8dVar.n = 3;
                                                                                            break;
                                                                                        case 1:
                                                                                            r0 = 1;
                                                                                            s8dVar.n = 2;
                                                                                            break;
                                                                                        case 2:
                                                                                            r0 = 1;
                                                                                            s8dVar.n = 1;
                                                                                            break;
                                                                                        default:
                                                                                            bqb.b();
                                                                                            return;
                                                                                    }
                                                                                    String group3 = matcher2.group(r0);
                                                                                    group3.getClass();
                                                                                    s8dVar.o = Float.parseFloat(group3);
                                                                                } else {
                                                                                    ood.f("WebvttCssParser", "Invalid font-size: '" + sb + "'.");
                                                                                }
                                                                            }
                                                                        } else if ("bold".equals(sb)) {
                                                                            i3 = 1;
                                                                            s8dVar.l = 1;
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
                                                    arrayList3.add(s8dVar);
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
                                Pattern pattern = y8d.a;
                                Charset charset = StandardCharsets.UTF_8;
                                String n2 = z58Var.n(charset);
                                if (n2 == null) {
                                    t8dVar = null;
                                } else {
                                    Pattern pattern2 = y8d.a;
                                    Matcher matcher3 = pattern2.matcher(n2);
                                    if (matcher3.matches()) {
                                        t8dVar = y8d.d(null, matcher3, z58Var, arrayList);
                                    } else {
                                        t8dVar = null;
                                        String n3 = z58Var.n(charset);
                                        if (n3 != null) {
                                            Matcher matcher4 = pattern2.matcher(n3);
                                            if (matcher4.matches()) {
                                                t8dVar = y8d.d(n2.trim(), matcher4, z58Var, arrayList);
                                            }
                                        }
                                    }
                                }
                                if (t8dVar != null) {
                                    arrayList2.add(t8dVar);
                                }
                            }
                            vecVar = this;
                        }
                    }
                }
            }
        } catch (c68 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final void n(yb3 yb3Var) {
        synchronized (yb3Var) {
        }
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new noc(this, yb3Var, (byte) 1));
        }
    }

    public final boolean o() {
        ozc ozcVar = (ozc) this.c;
        return ozcVar.R0 > 0.0f || ozcVar.u0();
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        boolean z;
        we1 we1Var;
        nqd nqdVar = (nqd) this.b;
        we1 we1Var2 = (we1) this.c;
        d27 d27Var = nqdVar.b;
        ek6 ek6Var = nqd.i;
        if (task.isSuccessful()) {
            Bundle bundle = (Bundle) task.getResult();
            boolean z2 = bundle != null && bundle.containsKey("com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED");
            ek6Var.b("The module-to-client output switcher flag %s", true != z2 ? "not existed" : "existed");
            if (z2) {
                z = bundle.getBoolean("com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED");
                Log.i(ek6Var.a, ek6Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(we1Var2.y)));
                boolean z3 = !z && we1Var2.y;
                if (d27Var != null || (we1Var = nqdVar.c) == null) {
                }
                boolean z4 = we1Var.w;
                boolean z5 = we1Var.s;
                e27 e27Var = new e27();
                if (Build.VERSION.SDK_INT >= 30) {
                    e27Var.b = z3;
                    e27Var.d = z4;
                    e27Var.c = z5;
                }
                d27.i(new f27(e27Var));
                Log.i(ek6Var.a, ek6Var.d("media transfer = %b, session transfer = %b, transfer to local = %b, in-app output switcher = %b", Boolean.valueOf(nqdVar.f), Boolean.valueOf(z3), Boolean.valueOf(z4), Boolean.valueOf(z5)));
                if (z4) {
                    vrd vrdVar = nqdVar.e;
                    o5f.h(vrdVar);
                    upd updVar = new upd(vrdVar);
                    d27.b();
                    d27.c().f = updVar;
                    ejf.a(gff.c0);
                    return;
                }
                return;
            }
        }
        z = true;
        Log.i(ek6Var.a, ek6Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(we1Var2.y)));
        if (z) {
        }
        if (d27Var != null) {
        }
    }

    public final t89 p(ig9 ig9Var, int i) {
        eqc eqcVar;
        t89 t89Var;
        ot otVar = (ot) this.b;
        int d = otVar.d(ig9Var);
        if (d >= 0 && (eqcVar = (eqc) otVar.i(d)) != null) {
            int i2 = eqcVar.a;
            if ((i2 & i) != 0) {
                int i3 = i2 & (~i);
                eqcVar.a = i3;
                if (i == 4) {
                    t89Var = eqcVar.b;
                } else if (i == 8) {
                    t89Var = eqcVar.c;
                } else {
                    jh6.j("Must provide flag PRE or POST");
                }
                if ((i3 & 12) == 0) {
                    otVar.g(d);
                    eqcVar.a = 0;
                    eqcVar.b = null;
                    eqcVar.c = null;
                    eqc.d.r0(eqcVar);
                }
                return t89Var;
            }
        }
        return null;
    }

    public final void q(ig9 ig9Var) {
        eqc eqcVar = (eqc) ((ot) this.b).get(ig9Var);
        if (eqcVar == null) {
            return;
        }
        eqcVar.a &= -2;
    }

    @Override // fnb
    public final int r() {
        return 1;
    }

    public final void s(ig9 ig9Var) {
        ot otVar = (ot) this.b;
        wn6 wn6Var = (wn6) this.c;
        int m = wn6Var.m() - 1;
        while (true) {
            if (m < 0) {
                break;
            }
            if (ig9Var == wn6Var.n(m)) {
                Object[] objArr = wn6Var.c;
                Object obj = objArr[m];
                Object obj2 = pod.a;
                if (obj != obj2) {
                    objArr[m] = obj2;
                    wn6Var.a = true;
                }
            } else {
                m--;
            }
        }
        eqc eqcVar = (eqc) otVar.get(ig9Var);
        if (eqcVar != null) {
            otVar.remove(ig9Var);
            eqcVar.a = 0;
            eqcVar.b = null;
            eqcVar.c = null;
            eqc.d.r0(eqcVar);
        }
    }

    @Override // ab4
    public final void t(int i, float f, float f2, bb4 bb4Var) {
        bcd bcdVar = (bcd) this.c;
        bcdVar.c.a(f);
        bcdVar.d.a(f);
        bcdVar.b.a(f);
        ((Runnable) this.b).run();
    }

    @Override // end
    public final void t0(String str, long j, long j2, long j3) {
        end endVar = (end) this.b;
        if (endVar != null) {
            endVar.t0(str, j, j2, j3);
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        sx9 sx9Var = (sx9) this.b;
        Bundle bundle = (Bundle) this.c;
        if (!task.isSuccessful()) {
            return task;
        }
        Bundle bundle2 = (Bundle) task.getResult();
        return (bundle2 == null || !bundle2.containsKey("google.messenger")) ? task : sx9Var.d(bundle).onSuccessTask(xq3.d, ckd.a);
    }

    public final void u(Object obj) {
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new ydb((Object) this, obj, SystemClock.elapsedRealtime(), (byte) 14));
        }
    }

    public final void v(zoc zocVar) {
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new rjc(this, zocVar, (byte) 15));
        }
    }

    public final int w(Context context, h55 h55Var) {
        o5f.h(context);
        o5f.h(h55Var);
        int i = 0;
        if (!h55Var.v()) {
            return 0;
        }
        int i2 = h55Var.i();
        int x = x(i2);
        if (x != -1) {
            return x;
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
                i = ((m55) this.c).c(context, i2);
            }
            sparseIntArray.put(i2, i);
        }
        return i;
    }

    public final int x(int i) {
        int i2;
        SparseIntArray sparseIntArray = (SparseIntArray) this.b;
        synchronized (sparseIntArray) {
            i2 = sparseIntArray.get(i, -1);
        }
        return i2;
    }

    public final void y(Status status, boolean z) {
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
                ((TaskCompletionSource) entry2.getKey()).trySetException(new ap(status));
            }
        }
    }

    public final void z(ave aveVar) {
        try {
            H(aveVar, (hze) this.b);
        } catch (Throwable th) {
            tud.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // fnb
    public final void reset() {
    }

    public /* synthetic */ vec(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public /* synthetic */ vec(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // i6a
    public final void c(i1c i1cVar, oa4 oa4Var, yec yecVar) {
    }

    public vec(Context context) {
        this.a = (byte) 23;
        this.c = new AtomicLong(-1L);
        this.b = new ae4(context, ae4.o, new xsb("mlkit:vision"), j55.c);
    }

    public vec(Context context, hze hzeVar) {
        this.a = (byte) 15;
        w41 w41Var = new w41((byte) 12);
        try {
            udc.b(context);
            w41Var.c = udc.a().c(z61.e).a("PLAY_BILLING_LIBRARY", new z54("proto"), new wjd());
        } catch (Throwable unused) {
            w41Var.b = true;
        }
        this.c = w41Var;
        this.b = hzeVar;
    }

    public vec(IBinder iBinder) {
        this.a = (byte) 22;
        String interfaceDescriptor = iBinder.getInterfaceDescriptor();
        if (Objects.equals(interfaceDescriptor, "android.os.IMessenger")) {
            this.b = new Messenger(iBinder);
            this.c = null;
        } else if (Objects.equals(interfaceDescriptor, "com.google.android.gms.iid.IMessengerCompat")) {
            this.c = new e1e(iBinder);
            this.b = null;
        } else {
            Log.w("MessengerIpcClient", "Invalid interface descriptor: ".concat(String.valueOf(interfaceDescriptor)));
            throw new RemoteException();
        }
    }

    public vec(z0e z0eVar) {
        this.a = (byte) 20;
        this.c = new l6f();
        this.b = z0eVar;
        egf.L3();
    }

    public vec(m55 m55Var) {
        this.a = (byte) 8;
        this.b = new SparseIntArray();
        o5f.h(m55Var);
        this.c = m55Var;
    }

    public /* synthetic */ vec(byte b, boolean z) {
        this.a = b;
    }

    public vec(Handler handler, ooc oocVar) {
        this.a = (byte) 1;
        if (oocVar != null) {
            handler.getClass();
        } else {
            handler = null;
        }
        this.b = handler;
        this.c = oocVar;
    }

    public vec(mwc mwcVar) {
        this.a = (byte) 3;
        this.c = mwcVar;
    }

    public vec(wec wecVar) {
        this.a = (byte) 0;
        this.c = wecVar;
        this.b = new kf1(4, new byte[4]);
    }
}
