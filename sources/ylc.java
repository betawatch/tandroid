// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Messenger;
import android.os.Parcel;
import android.os.PowerManager;
import android.os.RemoteException;
import android.os.WorkSource;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ylc implements qu7, pib, d94, hd9, nid, y34, OnCompleteListener, jsd, fed, Continuation {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    public ylc(byte b) {
        this.a = b;
        switch (b) {
            case 4:
                this.b = DesugarCollections.synchronizedMap(new WeakHashMap());
                this.c = DesugarCollections.synchronizedMap(new WeakHashMap());
                break;
            case 9:
                this.b = new HashMap();
                this.c = new HashMap();
                break;
            default:
                this.b = new i18();
                this.c = new y3d();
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
    private final void c(Object obj, Object obj2) {
        boolean z;
        npa npaVar;
        kvd kvdVar;
        npa npaVar2;
        l94 l94Var;
        qx qxVar = (qx) this.b;
        LocationRequest locationRequest = (LocationRequest) this.c;
        xwd xwdVar = (xwd) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        xwdVar.getClass();
        ga6 j = qxVar.j();
        ea6 ea6Var = j.b;
        ea6Var.getClass();
        ewe eweVar = xwdVar.B;
        l94[] l94VarArr = eweVar == null ? null : eweVar.b;
        if (l94VarArr != null) {
            int length = l94VarArr.length;
            ?? r11 = 0;
            while (true) {
                if (r11 >= length) {
                    l94Var = null;
                    break;
                }
                l94Var = l94VarArr[r11];
                if ("location_updates_with_callback".equals(l94Var.a)) {
                    break;
                } else {
                    r11++;
                }
            }
            if (l94Var != null && l94Var.b() >= 1) {
                z = true;
                npaVar = xwdVar.G;
                synchronized (npaVar) {
                    try {
                        try {
                            kvd kvdVar2 = (kvd) xwdVar.G.get(ea6Var);
                            if (kvdVar2 == null || z) {
                                kvdVar = new kvd(qxVar);
                                xwdVar.G.put(ea6Var, kvdVar);
                            } else {
                                kvdVar2.U(j);
                                kvdVar = kvdVar2;
                                kvdVar2 = null;
                            }
                            int identityHashCode = System.identityHashCode(ea6Var.a);
                            String str = ea6Var.b;
                            StringBuilder sb = new StringBuilder(str.length() + 1 + String.valueOf(identityHashCode).length());
                            sb.append(str);
                            sb.append("@");
                            sb.append(identityHashCode);
                            String sb2 = sb.toString();
                            if (z) {
                                fcf fcfVar = (fcf) xwdVar.k();
                                if (kvdVar2 == null) {
                                    kvdVar2 = null;
                                }
                                htd htdVar = new htd(null, taskCompletionSource);
                                Parcel R = fcfVar.R();
                                int i = xpd.a;
                                R.writeInt(1);
                                int r = u2f.r(R, 20293);
                                u2f.q(R, 1, 4);
                                R.writeInt(2);
                                u2f.f(R, 2, kvdVar2);
                                u2f.f(R, 3, kvdVar);
                                u2f.l(R, 6, sb2);
                                u2f.s(R, r);
                                R.writeInt(1);
                                locationRequest.writeToParcel(R, 0);
                                xpd.c(R, htdVar);
                                fcfVar.V(R, 88);
                                npaVar2 = npaVar;
                            } else {
                                fcf fcfVar2 = (fcf) xwdVar.k();
                                int i2 = locationRequest.a;
                                npaVar2 = npaVar;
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
                                hwd hwdVar = locationRequest.F;
                                String str3 = Build.VERSION.SDK_INT < 30 ? null : str2;
                                if (j3 == -1) {
                                    j3 = j2;
                                } else if (i2 != 105) {
                                    j3 = Math.min(j3, j2);
                                }
                                qxd qxdVar = new qxd(new LocationRequest(i2, j2, j3, Math.max(j4, j2), Long.MAX_VALUE, j5, i3, f, z2, j6 == -1 ? j2 : j6, i4, i5, str3, z3, new WorkSource(workSource), hwdVar), null, false, false, null, false, false, null, Long.MAX_VALUE);
                                cud cudVar = new cud(taskCompletionSource, kvdVar);
                                int i6 = kvd.c;
                                IInterface queryLocalInterface = kvdVar.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
                                IInterface qgfVar = queryLocalInterface instanceof gkf ? (gkf) queryLocalInterface : new qgf(kvdVar, "com.google.android.gms.location.ILocationCallback", (byte) 5);
                                IInterface queryLocalInterface2 = cudVar.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
                                IInterface creVar = queryLocalInterface2 instanceof n1f ? (n1f) queryLocalInterface2 : new cre(cudVar, "com.google.android.gms.location.internal.IFusedLocationProviderCallback", (byte) 5);
                                Parcel R2 = fcfVar2.R();
                                int i7 = xpd.a;
                                R2.writeInt(1);
                                int r2 = u2f.r(R2, 20293);
                                u2f.q(R2, 1, 4);
                                R2.writeInt(1);
                                u2f.k(R2, 2, qxdVar, 0);
                                u2f.f(R2, 5, qgfVar.asBinder());
                                u2f.f(R2, 6, creVar.asBinder());
                                u2f.l(R2, 8, sb2);
                                u2f.s(R2, r2);
                                fcfVar2.V(R2, 59);
                            }
                            return;
                        } catch (Throwable th) {
                            th = th;
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        r11 = npaVar;
                        throw th;
                    }
                }
            }
        }
        z = false;
        npaVar = xwdVar.G;
        synchronized (npaVar) {
        }
    }

    @Override // d94
    public final void B(int i, float f, float f2, e94 e94Var) {
        k7d k7dVar = (k7d) this.c;
        k7dVar.c.a(f);
        k7dVar.d.a(f);
        k7dVar.b.a(f);
        ((Runnable) this.b).run();
    }

    @Override // qu7
    public final a7d O(View view, a7d a7dVar) {
        emc emcVar = (emc) this.c;
        a7d i = hlc.i(view, a7dVar);
        if (i.a.n()) {
            return i;
        }
        Rect rect = (Rect) this.b;
        rect.left = i.b();
        rect.top = i.d();
        rect.right = i.c();
        rect.bottom = i.a();
        int childCount = emcVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            a7d b = hlc.b(emcVar.getChildAt(i2), i);
            rect.left = Math.min(b.b(), rect.left);
            rect.top = Math.min(b.d(), rect.top);
            rect.right = Math.min(b.c(), rect.right);
            rect.bottom = Math.min(b.a(), rect.bottom);
        }
        return i.f(rect.left, rect.top, rect.right, rect.bottom);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002f  */
    @Override // d94
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void X(float f, int i) {
        boolean z;
        k7d k7dVar = (k7d) this.c;
        boolean z2 = true;
        if ((k7dVar.c() == 0.0f && k7dVar.s == 2) || k7dVar.s == 3) {
            k7dVar.s = (byte) 1;
            z = true;
        } else {
            z = false;
        }
        if (f == 1.0f) {
            int i2 = k7dVar.x;
            int i3 = k7dVar.w;
            if (i2 != i3) {
                k7dVar.x = i3;
                if (z2) {
                    ((Runnable) this.b).run();
                }
                k7dVar.a();
            }
        }
        z2 = z;
        if (z2) {
        }
        k7dVar.a();
    }

    @Override // y34
    public final /* bridge */ /* synthetic */ y34 a(Class cls, cu7 cu7Var) {
        ((HashMap) this.b).put(cls, cu7Var);
        ((HashMap) this.c).remove(cls);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // hd9
    public final void accept(Object obj, Object obj2) {
        Object[] objArr = 0;
        switch (this.a) {
            case 6:
                fcd fcdVar = new fcd((sb4) this.b, (TaskCompletionSource) obj2, objArr == true ? 1 : 0);
                wbd wbdVar = (wbd) ((tcd) obj).k();
                fo foVar = (fo) this.c;
                Parcel c = wbdVar.c();
                kbd.c(c, fcdVar);
                kbd.b(c, foVar);
                wbdVar.d(c, 1);
                return;
            case 10:
                c(obj, obj2);
                return;
            default:
                god godVar = (god) this.b;
                String str = (String) this.c;
                qqf qqfVar = (qqf) obj;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                r0f.j("Not connected to device", godVar.G == 2);
                fgd fgdVar = (fgd) qqfVar.k();
                Parcel R = fgdVar.R();
                R.writeString(str);
                fgdVar.W(R, 5);
                synchronized (godVar.t) {
                    if (godVar.q != null) {
                        taskCompletionSource.setException(nvd.a(new Status(2001, null, null, null)));
                        return;
                    } else {
                        godVar.q = taskCompletionSource;
                        return;
                    }
                }
        }
    }

    @Override // fed
    public final void b(Bitmap bitmap) {
        gbb gbbVar = (gbb) this.b;
        gbbVar.c = bitmap;
        ief iefVar = (ief) this.c;
        iefVar.l = gbbVar;
        iefVar.b();
    }

    @Override // nid
    public final void b0(String str, long j, int i, zhd zhdVar, long j2, long j3) {
        ((gid) this.c).g = null;
        nid nidVar = (nid) this.b;
        if (nidVar != null) {
            nidVar.b0(str, j, i, zhdVar, j2, j3);
        }
    }

    public final synchronized void d(boolean z, boolean z2) {
        boolean z3 = false;
        if (z) {
            if (((PowerManager.WakeLock) this.c) == null) {
                if (((Context) this.b).checkSelfPermission("android.permission.WAKE_LOCK") != 0) {
                    xjd.f("WakeLockManager", "WAKE_LOCK permission not granted, can't acquire wake lock for playback");
                    return;
                }
                PowerManager powerManager = (PowerManager) ((Context) this.b).getSystemService("power");
                if (powerManager == null) {
                    xjd.f("WakeLockManager", "PowerManager is null, therefore not creating the WakeLock.");
                    return;
                } else {
                    PowerManager.WakeLock newWakeLock = powerManager.newWakeLock(1, "ExoPlayer:WakeLockManager");
                    this.c = newWakeLock;
                    newWakeLock.setReferenceCounted(false);
                }
            }
        }
        PowerManager.WakeLock wakeLock = (PowerManager.WakeLock) this.c;
        if (wakeLock == null) {
            return;
        }
        if (z && z2) {
            z3 = true;
        }
        if (z3) {
            wakeLock.acquire();
        } else {
            wakeLock.release();
        }
    }

    @Override // pib
    public final /* synthetic */ fib e(int i, int i2, byte[] bArr) {
        return jl9.c(this, bArr, i2);
    }

    public final int f(Context context, v15 v15Var) {
        r0f.h(context);
        r0f.h(v15Var);
        int i = 0;
        if (!v15Var.v()) {
            return 0;
        }
        int i2 = v15Var.i();
        int g = g(i2);
        if (g != -1) {
            return g;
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
                i = ((a25) this.c).c(context, i2);
            }
            sparseIntArray.put(i2, i);
        }
        return i;
    }

    public final int g(int i) {
        int i2;
        SparseIntArray sparseIntArray = (SparseIntArray) this.b;
        synchronized (sparseIntArray) {
            i2 = sparseIntArray.get(i, -1);
        }
        return i2;
    }

    public final void h(Status status, boolean z) {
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
                ((TaskCompletionSource) entry2.getKey()).trySetException(new ao(status));
            }
        }
    }

    public final void i(lqe lqeVar) {
        try {
            q(lqeVar, (sue) this.b);
        } catch (Throwable th) {
            dqd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void j(lqe lqeVar, int i, long j) {
        try {
            hue hueVar = (hue) ((sue) this.b).g();
            hueVar.b();
            sue.p((sue) hueVar.b, i);
            sue sueVar = (sue) hueVar.a();
            this.b = sueVar;
            if (j != 0) {
                hue hueVar2 = (hue) sueVar.g();
                hueVar2.b();
                sue.r((sue) hueVar2.b, j);
                sueVar = (sue) hueVar2.a();
            }
            q(lqeVar, sueVar);
        } catch (Throwable th) {
            dqd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void k(lqe lqeVar, long j, boolean z) {
        try {
            zpe zpeVar = (zpe) lqeVar.g();
            mwe mweVar = (mwe) lqeVar.o().g();
            mweVar.b();
            mxe.n((mxe) mweVar.b, z);
            zpeVar.b();
            lqe.r((lqe) zpeVar.b, (mxe) mweVar.a());
            lqe lqeVar2 = (lqe) zpeVar.a();
            sue sueVar = (sue) this.b;
            if (j != 0) {
                hue hueVar = (hue) sueVar.g();
                hueVar.b();
                sue.r((sue) hueVar.b, j);
                sueVar = (sue) hueVar.a();
            }
            q(lqeVar2, sueVar);
        } catch (Throwable th) {
            dqd.i("BillingLogger", "Unable to log.", th);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:203:0x037e, code lost:
    
        r1.addAll(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:223:0x0110, code lost:
    
        if (")".equals(y3d.b(r11, r6)) == false) goto L58;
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
    @Override // pib
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l(byte[] bArr, int i, int i2, oib oibVar, xt2 xt2Var) {
        a4d a4dVar;
        String str;
        ?? r0;
        String sb;
        int i3;
        char c;
        ylc ylcVar = this;
        i18 i18Var = (i18) ylcVar.b;
        i18Var.L(i + i2, bArr);
        i18Var.N(i);
        ArrayList arrayList = new ArrayList();
        try {
            h4d.d(i18Var);
            while (!TextUtils.isEmpty(i18Var.n(StandardCharsets.UTF_8))) {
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
                        i5 = i18Var.b;
                        String n = i18Var.n(StandardCharsets.UTF_8);
                        c2 = n == null ? (char) 0 : "STYLE".equals(n) ? (char) 2 : n.startsWith("NOTE") ? (char) 1 : (char) 3;
                    } else {
                        i18Var.N(i5);
                        if (c2 == 0) {
                            zwe.b(new er9(arrayList2), oibVar, xt2Var);
                            return;
                        }
                        if (c2 == 1) {
                            while (!TextUtils.isEmpty(i18Var.n(StandardCharsets.UTF_8))) {
                            }
                        } else {
                            String str2 = null;
                            if (c2 == 2) {
                                if (!arrayList2.isEmpty()) {
                                    wd6.i("A style block was found after the first cue.");
                                    return;
                                }
                                i18Var.n(StandardCharsets.UTF_8);
                                y3d y3dVar = (y3d) ylcVar.c;
                                i18 i18Var2 = y3dVar.a;
                                StringBuilder sb2 = y3dVar.b;
                                sb2.setLength(0);
                                int i6 = i18Var.b;
                                while (!TextUtils.isEmpty(i18Var.n(StandardCharsets.UTF_8))) {
                                }
                                i18Var2.L(i18Var.b, i18Var.a);
                                i18Var2.N(i6);
                                ArrayList arrayList3 = new ArrayList();
                                while (true) {
                                    y3d.c(i18Var2);
                                    if (i18Var2.a() >= 5 && "::cue".equals(i18Var2.y(5, StandardCharsets.UTF_8))) {
                                        int i7 = i18Var2.b;
                                        String b = y3d.b(i18Var2, sb2);
                                        if (b != null) {
                                            if ("{".equals(b)) {
                                                i18Var2.N(i7);
                                                str = "";
                                            } else if ("(".equals(b)) {
                                                int i8 = i18Var2.b;
                                                int i9 = i18Var2.c;
                                                boolean z2 = z ? 1 : 0;
                                                while (i8 < i9 && z2 == 0) {
                                                    int i10 = i8 + 1;
                                                    z2 = ((char) i18Var2.a[i8]) == ')' ? r9 : z ? 1 : 0;
                                                    i8 = i10;
                                                }
                                                str = i18Var2.y((i8 - 1) - i18Var2.b, StandardCharsets.UTF_8).trim();
                                            } else {
                                                str = str2;
                                            }
                                            if (str == null && "{".equals(y3d.b(i18Var2, sb2))) {
                                                z3d z3dVar = new z3d();
                                                z3dVar.a = "";
                                                z3dVar.b = "";
                                                z3dVar.c = Collections.EMPTY_SET;
                                                z3dVar.d = "";
                                                z3dVar.e = str2;
                                                z3dVar.g = z;
                                                z3dVar.i = z;
                                                z3dVar.j = i4;
                                                z3dVar.k = i4;
                                                z3dVar.l = i4;
                                                z3dVar.m = i4;
                                                z3dVar.n = i4;
                                                z3dVar.p = i4;
                                                z3dVar.q = z;
                                                if (!str.isEmpty()) {
                                                    int indexOf = str.indexOf(91);
                                                    if (indexOf != i4) {
                                                        ?? matcher = y3d.c.matcher(str.substring(indexOf));
                                                        if (matcher.matches()) {
                                                            String group = matcher.group(r9);
                                                            group.getClass();
                                                            z3dVar.d = group;
                                                        }
                                                        str = str.substring(z ? 1 : 0, indexOf);
                                                    }
                                                    String str3 = egc.a;
                                                    String[] split = str.split("\\.", i4);
                                                    String str4 = split[z ? 1 : 0];
                                                    int indexOf2 = str4.indexOf(35);
                                                    if (indexOf2 != i4) {
                                                        z3dVar.b = str4.substring(z ? 1 : 0, indexOf2);
                                                        z3dVar.a = str4.substring(indexOf2 + 1);
                                                    } else {
                                                        z3dVar.b = str4;
                                                    }
                                                    if (split.length > r9) {
                                                        int length = split.length;
                                                        u0f.f(length <= split.length ? r9 : z ? 1 : 0);
                                                        z3dVar.c = new HashSet(Arrays.asList((String[]) Arrays.copyOfRange(split, (int) r9, length)));
                                                    }
                                                }
                                                boolean z3 = z ? 1 : 0;
                                                String str5 = str2;
                                                boolean z4 = r9;
                                                while (z3 == 0) {
                                                    int i11 = i18Var2.b;
                                                    str5 = y3d.b(i18Var2, sb2);
                                                    boolean z5 = (str5 == null || "}".equals(str5)) ? z4 : z;
                                                    if (z5 == 0) {
                                                        i18Var2.N(i11);
                                                        y3d.c(i18Var2);
                                                        String a = y3d.a(i18Var2, sb2);
                                                        if (!a.isEmpty() && ":".equals(y3d.b(i18Var2, sb2))) {
                                                            y3d.c(i18Var2);
                                                            StringBuilder sb3 = new StringBuilder();
                                                            boolean z6 = false;
                                                            while (true) {
                                                                if (z6) {
                                                                    sb = sb3.toString();
                                                                } else {
                                                                    int i12 = i18Var2.b;
                                                                    String b2 = y3d.b(i18Var2, sb2);
                                                                    if (b2 == null) {
                                                                        sb = null;
                                                                    } else if ("}".equals(b2) || ";".equals(b2)) {
                                                                        i18Var2.N(i12);
                                                                        z6 = true;
                                                                    } else {
                                                                        sb3.append(b2);
                                                                    }
                                                                }
                                                            }
                                                            if (sb != null && !sb.isEmpty()) {
                                                                int i13 = i18Var2.b;
                                                                String b3 = y3d.b(i18Var2, sb2);
                                                                if (!";".equals(b3)) {
                                                                    if ("}".equals(b3)) {
                                                                        i18Var2.N(i13);
                                                                    }
                                                                }
                                                                if ("color".equals(a)) {
                                                                    i3 = 1;
                                                                    z3dVar.f = mm2.a(sb, true);
                                                                    z3dVar.g = true;
                                                                } else {
                                                                    i3 = 1;
                                                                    if ("background-color".equals(a)) {
                                                                        z3dVar.h = mm2.a(sb, true);
                                                                        z3dVar.i = true;
                                                                    } else {
                                                                        if ("ruby-position".equals(a)) {
                                                                            if ("over".equals(sb)) {
                                                                                z3dVar.p = 1;
                                                                            } else if ("under".equals(sb)) {
                                                                                z3dVar.p = 2;
                                                                            }
                                                                        } else if ("text-combine-upright".equals(a)) {
                                                                            z3dVar.q = "all".equals(sb) || sb.startsWith("digits");
                                                                        } else if ("text-decoration".equals(a)) {
                                                                            if ("underline".equals(sb)) {
                                                                                i3 = 1;
                                                                                z3dVar.k = 1;
                                                                            }
                                                                        } else if ("font-family".equals(a)) {
                                                                            z3dVar.e = dwd.c(sb);
                                                                        } else if (!"font-weight".equals(a)) {
                                                                            i3 = 1;
                                                                            if ("font-style".equals(a)) {
                                                                                if ("italic".equals(sb)) {
                                                                                    z3dVar.m = 1;
                                                                                }
                                                                            } else if ("font-size".equals(a)) {
                                                                                ?? matcher2 = y3d.d.matcher(dwd.c(sb));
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
                                                                                            z3dVar.n = 3;
                                                                                            break;
                                                                                        case 1:
                                                                                            r0 = 1;
                                                                                            z3dVar.n = 2;
                                                                                            break;
                                                                                        case 2:
                                                                                            r0 = 1;
                                                                                            z3dVar.n = 1;
                                                                                            break;
                                                                                        default:
                                                                                            llb.c();
                                                                                            return;
                                                                                    }
                                                                                    String group3 = matcher2.group(r0);
                                                                                    group3.getClass();
                                                                                    z3dVar.o = Float.parseFloat(group3);
                                                                                } else {
                                                                                    xjd.f("WebvttCssParser", "Invalid font-size: '" + sb + "'.");
                                                                                }
                                                                            }
                                                                        } else if ("bold".equals(sb)) {
                                                                            i3 = 1;
                                                                            z3dVar.l = 1;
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
                                                    arrayList3.add(z3dVar);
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
                                Pattern pattern = f4d.a;
                                Charset charset = StandardCharsets.UTF_8;
                                String n2 = i18Var.n(charset);
                                if (n2 == null) {
                                    a4dVar = null;
                                } else {
                                    Pattern pattern2 = f4d.a;
                                    Matcher matcher3 = pattern2.matcher(n2);
                                    if (matcher3.matches()) {
                                        a4dVar = f4d.d(null, matcher3, i18Var, arrayList);
                                    } else {
                                        a4dVar = null;
                                        String n3 = i18Var.n(charset);
                                        if (n3 != null) {
                                            Matcher matcher4 = pattern2.matcher(n3);
                                            if (matcher4.matches()) {
                                                a4dVar = f4d.d(n2.trim(), matcher4, i18Var, arrayList);
                                            }
                                        }
                                    }
                                }
                                if (a4dVar != null) {
                                    arrayList2.add(a4dVar);
                                }
                            }
                            ylcVar = this;
                        }
                    }
                }
            }
        } catch (l18 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final void m(lqe lqeVar, int i, long j, boolean z) {
        try {
            hue hueVar = (hue) ((sue) this.b).g();
            hueVar.b();
            sue.p((sue) hueVar.b, i);
            this.b = (sue) hueVar.a();
            zpe zpeVar = (zpe) lqeVar.g();
            mwe mweVar = (mwe) lqeVar.o().g();
            mweVar.b();
            mxe.n((mxe) mweVar.b, z);
            zpeVar.b();
            lqe.r((lqe) zpeVar.b, (mxe) mweVar.a());
            lqe lqeVar2 = (lqe) zpeVar.a();
            sue sueVar = (sue) this.b;
            if (j != 0) {
                hue hueVar2 = (hue) sueVar.g();
                hueVar2.b();
                sue.r((sue) hueVar2.b, j);
                sueVar = (sue) hueVar2.a();
            }
            q(lqeVar2, sueVar);
        } catch (Throwable th) {
            dqd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void n(cte cteVar) {
        try {
            sxe t = aye.t();
            t.c((sue) this.b);
            t.b();
            aye.p((aye) t.b, cteVar);
            ((o31) this.c).p((aye) t.a());
        } catch (Throwable th) {
            dqd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void o(gze gzeVar) {
        try {
            o31 o31Var = (o31) this.c;
            sxe t = aye.t();
            t.c((sue) this.b);
            t.b();
            aye.r((aye) t.b, gzeVar);
            o31Var.p((aye) t.a());
        } catch (Throwable th) {
            dqd.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        boolean z;
        nd1 nd1Var;
        wld wldVar = (wld) this.b;
        nd1 nd1Var2 = (nd1) this.c;
        qy6 qy6Var = wldVar.b;
        rg6 rg6Var = wld.i;
        if (task.isSuccessful()) {
            Bundle bundle = (Bundle) task.getResult();
            boolean z2 = bundle != null && bundle.containsKey("com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED");
            rg6Var.b("The module-to-client output switcher flag %s", true != z2 ? "not existed" : "existed");
            if (z2) {
                z = bundle.getBoolean("com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED");
                Log.i(rg6Var.a, rg6Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(nd1Var2.y)));
                boolean z3 = !z && nd1Var2.y;
                if (qy6Var != null || (nd1Var = wldVar.c) == null) {
                }
                boolean z4 = nd1Var.w;
                boolean z5 = nd1Var.s;
                ry6 ry6Var = new ry6();
                if (Build.VERSION.SDK_INT >= 30) {
                    ry6Var.b = z3;
                    ry6Var.d = z4;
                    ry6Var.c = z5;
                }
                qy6.i(new sy6(ry6Var));
                Log.i(rg6Var.a, rg6Var.d("media transfer = %b, session transfer = %b, transfer to local = %b, in-app output switcher = %b", Boolean.valueOf(wldVar.f), Boolean.valueOf(z3), Boolean.valueOf(z4), Boolean.valueOf(z5)));
                if (z4) {
                    end endVar = wldVar.e;
                    r0f.h(endVar);
                    dld dldVar = new dld(endVar);
                    qy6.b();
                    qy6.c().f = dldVar;
                    oef.a(qaf.c0);
                    return;
                }
                return;
            }
        }
        z = true;
        Log.i(rg6Var.a, rg6Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(nd1Var2.y)));
        if (z) {
        }
        if (qy6Var != null) {
        }
    }

    public final void p(vze vzeVar) {
        if (vzeVar == null) {
            return;
        }
        try {
            sxe t = aye.t();
            t.c((sue) this.b);
            t.b();
            aye.s((aye) t.b, vzeVar);
            ((o31) this.c).p((aye) t.a());
        } catch (Throwable th) {
            dqd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void q(lqe lqeVar, sue sueVar) {
        if (lqeVar == null) {
            return;
        }
        try {
            sxe t = aye.t();
            t.c(sueVar);
            t.b();
            aye.n((aye) t.b, lqeVar);
            ((o31) this.c).p((aye) t.a());
        } catch (Throwable th) {
            dqd.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // pib
    public final int r() {
        return 1;
    }

    public final void s(lre lreVar, sue sueVar) {
        try {
            sxe t = aye.t();
            t.c(sueVar);
            t.b();
            aye.o((aye) t.b, lreVar);
            ((o31) this.c).p((aye) t.a());
        } catch (Throwable th) {
            dqd.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // nid
    public final void t0(String str, long j, long j2, long j3) {
        nid nidVar = (nid) this.b;
        if (nidVar != null) {
            nidVar.t0(str, j, j2, j3);
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        lt9 lt9Var = (lt9) this.b;
        Bundle bundle = (Bundle) this.c;
        if (!task.isSuccessful()) {
            return task;
        }
        Bundle bundle2 = (Bundle) task.getResult();
        return (bundle2 == null || !bundle2.containsKey("google.messenger")) ? task : lt9Var.d(bundle).onSuccessTask(ap3.d, mfd.a);
    }

    @Override // pib
    public final void reset() {
    }

    public /* synthetic */ ylc(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public /* synthetic */ ylc(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public ylc(Context context, sue sueVar) {
        this.a = (byte) 13;
        o31 o31Var = new o31((byte) 12);
        try {
            f9c.b(context);
            o31Var.c = f9c.a().c(r51.e).a("PLAY_BILLING_LIBRARY", new z34("proto"), new gfd());
        } catch (Throwable unused) {
            o31Var.b = true;
        }
        this.c = o31Var;
        this.b = sueVar;
    }

    public ylc(IBinder iBinder) {
        this.a = (byte) 20;
        String interfaceDescriptor = iBinder.getInterfaceDescriptor();
        if (Objects.equals(interfaceDescriptor, "android.os.IMessenger")) {
            this.b = new Messenger(iBinder);
            this.c = null;
        } else if (Objects.equals(interfaceDescriptor, "com.google.android.gms.iid.IMessengerCompat")) {
            this.c = new owd(iBinder);
            this.b = null;
        } else {
            Log.w("MessengerIpcClient", "Invalid interface descriptor: ".concat(String.valueOf(interfaceDescriptor)));
            throw new RemoteException();
        }
    }

    public ylc(jwd jwdVar) {
        this.a = (byte) 18;
        this.c = new w1f();
        this.b = jwdVar;
        obf.O3();
    }

    public ylc(a25 a25Var) {
        this.a = (byte) 5;
        this.b = new SparseIntArray();
        r0f.h(a25Var);
        this.c = a25Var;
    }

    public /* synthetic */ ylc(byte b, boolean z) {
        this.a = b;
    }

    public ylc(Context context, byte b) {
        this.a = b;
        switch (b) {
            case 21:
                this.c = new AtomicLong(-1L);
                this.b = new sb4(context, sb4.o, new gob("mlkit:vision"), x15.c);
                break;
            default:
                this.b = context;
                break;
        }
    }

    public ylc(emc emcVar) {
        this.a = (byte) 0;
        this.c = emcVar;
        this.b = new Rect();
    }
}
