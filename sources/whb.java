// default package

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.Parcel;
import android.os.SystemClock;
import android.util.Log;
import android.util.SparseArray;
import android.view.WindowInsetsAnimation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.Objects;
import j$.util.concurrent.ConcurrentHashMap;
import java.lang.ref.ReferenceQueue;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.xml.sax.Attributes;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class whb implements f3a, ip3, OnCompleteListener, le9, rid, qjd {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    public whb(Attributes attributes, HashMap hashMap) {
        this.a = (byte) 1;
        this.c = attributes;
        String k = jlb.k("style", attributes);
        if (k != null) {
            ArrayList arrayList = new ArrayList();
            this.b = arrayList;
            arrayList.add(new hlb(k));
            return;
        }
        String k2 = jlb.k("class", attributes);
        if (k2 != null) {
            this.b = new ArrayList();
            for (String str : k2.split(" ")) {
                hlb hlbVar = (hlb) hashMap.get(str.trim());
                if (hlbVar != null) {
                    ((ArrayList) this.b).add(hlbVar);
                }
            }
        }
    }

    public static String s(whb whbVar) {
        List<String> list = (List) whbVar.c;
        StringBuilder sb = new StringBuilder("com.google.android.gms.cast.CATEGORY_CAST");
        String str = (String) whbVar.b;
        if (str != null) {
            String upperCase = str.toUpperCase(Locale.ROOT);
            if (!upperCase.matches("[A-F0-9]+")) {
                ue6.j("Invalid application ID: ".concat(str));
                return null;
            }
            sb.append("/");
            sb.append(upperCase);
        }
        if (list != null) {
            if (list.isEmpty()) {
                ue6.j("Must specify at least one namespace");
                return null;
            }
            if (str == null) {
                sb.append("/");
            }
            sb.append("/");
            boolean z = true;
            for (String str2 : list) {
                ee1.b(str2);
                if (!z) {
                    sb.append(",");
                }
                if (!ee1.a.matcher(str2).matches()) {
                    StringBuilder sb2 = new StringBuilder(str2.length());
                    for (int i = 0; i < str2.length(); i++) {
                        char charAt = str2.charAt(i);
                        if ((charAt < 'A' || charAt > 'Z') && ((charAt < 'a' || charAt > 'z') && !((charAt >= '0' && charAt <= '9') || charAt == '_' || charAt == '-' || charAt == '.' || charAt == ':'))) {
                            sb2.append(String.format("%%%04x", Integer.valueOf(charAt)));
                        } else {
                            sb2.append(charAt);
                        }
                    }
                    str2 = sb2.toString();
                }
                sb.append(str2);
                z = false;
            }
        }
        if (str == null && list == null) {
            sb.append("/");
        }
        if (list == null) {
            sb.append("/");
        }
        sb.append("//ALLOW_IPV6");
        return sb.toString();
    }

    @Override // ip3
    public final void a(String str, String str2) {
        zsc zscVar = (zsc) this.c;
        jp3 jp3Var = (jp3) this.b;
        if (!zscVar.K) {
            if (jp3Var == zscVar.f) {
                zscVar.a(str, str2);
                return;
            }
            return;
        }
        if (jp3Var == zscVar.V) {
            zscVar.V = null;
            if (!str.isEmpty()) {
                zscVar.w(jp3Var, str);
            }
            zscVar.i();
            Log.d("VoiceLive", "field: final words in (" + zscVar.M.size() + " words)");
            zscVar.q();
            return;
        }
        if (jp3Var != zscVar.f) {
            return;
        }
        Log.d("VoiceLive", "field: recogniser ended by itself error=" + str2);
        if (!str.isEmpty()) {
            zscVar.w(jp3Var, str);
        }
        zscVar.f = null;
        if (m8f.a == zscVar) {
            m8f.a = null;
        }
        zscVar.d = null;
        zscVar.e = null;
        zscVar.i();
        zscVar.q();
    }

    @Override // le9
    public final void accept(Object obj, Object obj2) {
        int i;
        byte b = 1;
        switch (this.a) {
            case 10:
                idd iddVar = new idd((oc4) this.b, (TaskCompletionSource) obj2, b);
                zcd zcdVar = (zcd) ((wdd) obj).k();
                eo eoVar = (eo) this.c;
                Parcel c = zcdVar.c();
                ncd.c(c, iddVar);
                ncd.b(c, eoVar);
                c.writeStrongBinder(null);
                zcdVar.d(c, 2);
                return;
            default:
                oc4 oc4Var = (oc4) this.b;
                jxd jxdVar = (jxd) obj;
                e9e e9eVar = new e9e(oc4Var, (TaskCompletionSource) obj2);
                Context context = oc4Var.a;
                try {
                    i = a9d.a(context).b(0, context.getPackageName()).versionCode;
                } catch (PackageManager.NameNotFoundException unused) {
                    i = 0;
                }
                qd9 qd9Var = (qd9) this.c;
                qd9Var.f = i;
                k3e k3eVar = (k3e) jxdVar.k();
                ho hoVar = new ho(new fr2(-1, -1, 0, true), true);
                hoVar.c = false;
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.cloudmessaging.internal.ICloudMessagingService");
                int i2 = uqd.a;
                obtain.writeStrongBinder(e9eVar);
                obtain.writeInt(1);
                qd9Var.writeToParcel(obtain, 0);
                obtain.writeInt(1);
                hoVar.writeToParcel(obtain, 0);
                Parcel obtain2 = Parcel.obtain();
                try {
                    k3eVar.a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                    obtain.recycle();
                    obtain2.recycle();
                }
        }
    }

    @Override // f3a
    public final void b(m28 m28Var) {
        lbc lbcVar = (lbc) this.c;
        SparseArray sparseArray = lbcVar.h;
        ne1 ne1Var = (ne1) this.b;
        if (m28Var.A() != 0 || (m28Var.A() & 128) == 0) {
            return;
        }
        m28Var.O(6);
        int a = m28Var.a() / 4;
        for (int i = 0; i < a; i++) {
            m28Var.k(0, 4, ne1Var.b);
            ne1Var.l(0);
            int f = ne1Var.f(16);
            ne1Var.n(3);
            if (f == 0) {
                ne1Var.n(13);
            } else {
                int f2 = ne1Var.f(13);
                if (sparseArray.get(f2) == null) {
                    sparseArray.put(f2, new g3a(new g7c(lbcVar, f2)));
                    lbcVar.n++;
                }
            }
        }
        if (lbcVar.a != 2) {
            sparseArray.remove(0);
        }
    }

    @Override // qjd
    public final void c0(String str, long j, int i, cjd cjdVar, long j2, long j3) {
        int i2;
        jjd jjdVar = (jjd) this.c;
        if (((qjd) this.b) != null) {
            if (i == 2001) {
                Object[] objArr = {Integer.valueOf(jjdVar.i)};
                ph6 ph6Var = jjdVar.a;
                Log.w(ph6Var.a, ph6Var.d("Possibility of local queue out of sync with receiver queue. Refetching sequence number. Current Local Sequence Number = %d", objArr));
                Iterator it = ((oe9) jjdVar.h.b).i.iterator();
                while (it.hasNext()) {
                    ((ne9) it.next()).o();
                }
                i2 = 2001;
            } else {
                i2 = i;
            }
            ((qjd) this.b).c0(str, j, i2, cjdVar, j2, j3);
        }
    }

    @Override // ip3
    public final void d(String[] strArr, float[] fArr, int i) {
        jp3 jp3Var = (jp3) this.b;
        zsc zscVar = (zsc) this.c;
        if (jp3Var == zscVar.f) {
            String[] j = io3.j(strArr, fArr, i);
            zscVar.J = j;
            ctc ctcVar = zscVar.h;
            if (ctcVar != null) {
                ctcVar.setDetected(j);
            }
            rsc rscVar = zscVar.L;
            if (rscVar != null) {
                rscVar.setDetected(zscVar.J);
            }
        }
    }

    @Override // ip3
    public final void e(float f) {
        jp3 jp3Var = (jp3) this.b;
        zsc zscVar = (zsc) this.c;
        if (jp3Var == zscVar.f) {
            zscVar.e(f);
        }
    }

    @Override // ip3
    public final void f(String str) {
        ((zsc) this.c).p((jp3) this.b, str, -1);
    }

    @Override // ip3
    public final void g(int i, String str) {
        ((zsc) this.c).p((jp3) this.b, str, i);
    }

    @Override // ip3
    public final void h(String str) {
        jp3 jp3Var = (jp3) this.b;
        zsc zscVar = (zsc) this.c;
        if (jp3Var == zscVar.f) {
            zscVar.h(str);
        }
    }

    public final void i(yc9 yc9Var, c59 c59Var) {
        os osVar = (os) this.b;
        pmc pmcVar = (pmc) osVar.get(yc9Var);
        if (pmcVar == null) {
            pmcVar = pmc.a();
            osVar.put(yc9Var, pmcVar);
        }
        pmcVar.c = c59Var;
        pmcVar.a |= 8;
    }

    public final void j(va3 va3Var) {
        synchronized (va3Var) {
        }
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new ykc(this, va3Var, (byte) 1));
        }
    }

    public final String k(String str) {
        ArrayList arrayList = (ArrayList) this.b;
        String str2 = null;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                str2 = (String) ((hlb) arrayList.get(i)).a.get(str);
                if (str2 != null) {
                    break;
                }
            }
        }
        return str2 == null ? jlb.k(str, (Attributes) this.c) : str2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0077, code lost:
    
        if (r3.equals("red") == false) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Integer l(String str) {
        String k = k(str);
        if (k == null) {
            return null;
        }
        char c = 1;
        try {
            return Integer.valueOf(Integer.parseInt(k.substring(1), 16));
        } catch (NumberFormatException unused) {
            double[] dArr = jlb.a;
            String lowerCase = k.toLowerCase();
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

    public final boolean m() {
        cwc cwcVar = (cwc) this.c;
        return cwcVar.R0 > 0.0f || cwcVar.t0();
    }

    public final c59 n(yc9 yc9Var, int i) {
        pmc pmcVar;
        c59 c59Var;
        os osVar = (os) this.b;
        int d = osVar.d(yc9Var);
        if (d >= 0 && (pmcVar = (pmc) osVar.i(d)) != null) {
            int i2 = pmcVar.a;
            if ((i2 & i) != 0) {
                int i3 = i2 & (~i);
                pmcVar.a = i3;
                if (i == 4) {
                    c59Var = pmcVar.b;
                } else if (i == 8) {
                    c59Var = pmcVar.c;
                } else {
                    ue6.j("Must provide flag PRE or POST");
                }
                if ((i3 & 12) == 0) {
                    osVar.g(d);
                    pmcVar.a = 0;
                    pmcVar.b = null;
                    pmcVar.c = null;
                    pmc.d.q0(pmcVar);
                }
                return c59Var;
            }
        }
        return null;
    }

    public final void o(yc9 yc9Var) {
        pmc pmcVar = (pmc) ((os) this.b).get(yc9Var);
        if (pmcVar == null) {
            return;
        }
        pmcVar.a &= -2;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        switch (this.a) {
            case 8:
                q9d q9dVar = (q9d) this.b;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.c;
                synchronized (q9dVar.f) {
                    q9dVar.e.remove(taskCompletionSource);
                }
                return;
            default:
                ((Map) ((pob) this.c).c).remove((TaskCompletionSource) this.b);
                return;
        }
    }

    public final void p(yc9 yc9Var) {
        os osVar = (os) this.b;
        gl6 gl6Var = (gl6) this.c;
        int m = gl6Var.m() - 1;
        while (true) {
            if (m < 0) {
                break;
            }
            if (yc9Var == gl6Var.n(m)) {
                Object[] objArr = gl6Var.c;
                Object obj = objArr[m];
                Object obj2 = bld.a;
                if (obj != obj2) {
                    objArr[m] = obj2;
                    gl6Var.a = true;
                }
            } else {
                m--;
            }
        }
        pmc pmcVar = (pmc) osVar.get(yc9Var);
        if (pmcVar != null) {
            osVar.remove(yc9Var);
            pmcVar.a = 0;
            pmcVar.b = null;
            pmcVar.c = null;
            pmc.d.q0(pmcVar);
        }
    }

    public final void q(Object obj) {
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new kab((Object) this, obj, SystemClock.elapsedRealtime(), (byte) 14));
        }
    }

    public final void r(klc klcVar) {
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new xbc(this, klcVar, (byte) 23));
        }
    }

    public final String toString() {
        switch (this.a) {
            case 7:
                return "Bounds{lower=" + ((lt5) this.b) + " upper=" + ((lt5) this.c) + "}";
            default:
                return super.toString();
        }
    }

    @Override // qjd
    public final void u0(String str, long j, long j2, long j3) {
        qjd qjdVar = (qjd) this.b;
        if (qjdVar != null) {
            qjdVar.u0(str, j, j2, j3);
        }
    }

    @Override // rid
    public final Object zzp() {
        rgd rgdVar = (rgd) this.b;
        agd agdVar = (agd) this.c;
        agdVar.getClass();
        Map a = rgd.e() ? ((Boolean) rgd.c(new uy7("gms:phenotype:phenotype_flag:debug_disable_caching"))).booleanValue() : false ? agdVar.a() : agdVar.e;
        if (a == null) {
            synchronized (agdVar.d) {
                HashMap hashMap = agdVar.e;
                a = hashMap;
                if (hashMap == null) {
                    HashMap a2 = agdVar.a();
                    agdVar.e = a2;
                    a = a2;
                }
            }
        }
        if (a == null) {
            a = Collections.EMPTY_MAP;
        }
        return (String) a.get(rgdVar.b);
    }

    @Override // f3a
    public final void c(xxb xxbVar, n94 n94Var, nbc nbcVar) {
    }

    public whb(Context context) {
        this.a = (byte) 15;
        this.b = context;
    }

    public /* synthetic */ whb(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public /* synthetic */ whb(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ whb(String str, List list) {
        this.a = (byte) 21;
        this.b = str;
        this.c = list;
    }

    public whb(pob pobVar, TaskCompletionSource taskCompletionSource) {
        this.a = (byte) 11;
        this.b = taskCompletionSource;
        Objects.requireNonNull(pobVar);
        this.c = pobVar;
    }

    public whb(c3d c3dVar) {
        this.a = (byte) 19;
        this.b = c3dVar == null ? null : c3dVar.b;
    }

    public whb(byte b) {
        this.a = b;
        switch (b) {
            case 16:
                this.b = new ConcurrentHashMap(16, 0.75f, 10);
                this.c = new ReferenceQueue();
                break;
            default:
                this.b = new os(0);
                this.c = new gl6();
                break;
        }
    }

    public whb(Handler handler, zkc zkcVar) {
        this.a = (byte) 3;
        if (zkcVar != null) {
            handler.getClass();
        } else {
            handler = null;
        }
        this.b = handler;
        this.c = zkcVar;
    }

    public whb(WindowInsetsAnimation.Bounds bounds) {
        this.a = (byte) 7;
        this.b = n7d.f(bounds);
        this.c = n7d.e(bounds);
    }

    public whb(zsc zscVar) {
        this.a = (byte) 5;
        this.c = zscVar;
    }

    public whb(lbc lbcVar) {
        this.a = (byte) 2;
        this.c = lbcVar;
        this.b = new ne1(4, new byte[4]);
    }

    public /* synthetic */ whb(byte b, boolean z) {
        this.a = b;
    }
}
