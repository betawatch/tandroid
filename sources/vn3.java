// default package

import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.app.NotificationManager;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ClipDescription;
import android.content.ComponentName;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.SurfaceTexture;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Bundle;
import android.os.Looper;
import android.os.PersistableBundle;
import android.os.Process;
import android.os.RemoteException;
import android.os.WorkSource;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.view.ViewGroup;
import androidx.core.graphics.drawable.IconCompat;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.messaging.FirebaseMessagingService;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.EOFException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Serializable;
import java.io.StringReader;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.security.Signature;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.locks.ReentrantLock;
import java.util.zip.Adler32;
import java.util.zip.InflaterInputStream;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import javax.net.ssl.HttpsURLConnection;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.ILocationServiceProvider;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.b;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class vn3 implements l19, ILocationServiceProvider, it5, vu4, uf7, f3a, mkc, ec8, dg9 {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;

    public vn3(wj4 wj4Var, bjc bjcVar, rj7 rj7Var) {
        bk7 bk7Var;
        int i;
        int i2;
        this.a = (byte) 22;
        this.c = wj4Var;
        this.d = new ArrayList();
        rj7 rj7Var2 = rj7Var;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            bk7Var = bk7.n;
            if (rj7Var2 == null) {
                break;
            }
            int i5 = rj7Var2.c;
            int i6 = i3 + rj7Var2.d;
            rj7 rj7Var3 = rj7Var2.e;
            int i7 = i4;
            bk7 bk7Var2 = rj7Var2.a;
            boolean z = (bk7Var2 == bk7.h && rj7Var3 == null && i5 != 0) || !(rj7Var3 == null || i5 == rj7Var3.c);
            i = z ? 1 : i7;
            if (rj7Var3 == null || rj7Var3.a != bk7Var2 || z) {
                ((ArrayList) this.d).add(0, new sj7(this, bk7Var2, rj7Var2.b, i5, i6));
                i2 = 0;
            } else {
                i2 = i6;
            }
            if (z) {
                ((ArrayList) this.d).add(0, new sj7(this, bk7Var, rj7Var2.b, rj7Var2.c, 0));
            }
            i4 = i;
            rj7Var2 = rj7Var3;
            i3 = i2;
        }
        int i8 = i4;
        boolean z2 = wj4Var.a;
        z54 z54Var = (z54) wj4Var.d;
        if (z2) {
            sj7 sj7Var = (sj7) ((ArrayList) this.d).get(0);
            if (sj7Var != null && sj7Var.a != bk7Var && i8 != 0) {
                ((ArrayList) this.d).add(0, new sj7(this, bk7Var, 0, 0, 0));
            }
            ((ArrayList) this.d).add(((sj7) ((ArrayList) this.d).get(0)).a == bk7Var ? 1 : 0, new sj7(this, bk7.s, 0, 0, 0));
        }
        int i9 = bjcVar.a;
        int i10 = 26;
        int F = yo8.F(i9 <= 9 ? 1 : i9 <= 26 ? 2 : 3);
        if (F == 0) {
            i10 = 9;
        } else if (F != 1) {
            i = 27;
            i10 = 40;
        } else {
            i = 10;
        }
        int y = y(bjcVar);
        while (i9 < i10 && !t44.d(y, bjc.c(i9), z54Var)) {
            i9++;
        }
        while (i9 > i && t44.d(y, bjc.c(i9 - 1), z54Var)) {
            i9--;
        }
        this.b = bjc.c(i9);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v38 */
    public static StringBuilder D(String str) {
        StringBuilder sb;
        boolean z;
        byte[] I;
        char c;
        try {
            BufferedReader bufferedReader = new BufferedReader(new StringReader(str));
            boolean z2 = false;
            boolean z3 = false;
            vn3 vn3Var = null;
            String str2 = null;
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                if (!readLine.startsWith("PHOTO")) {
                    z3 = z3;
                    if (readLine.indexOf(58) >= 0) {
                        if (readLine.startsWith("BEGIN:VCARD")) {
                            vn3Var = new vn3((byte) 20, z2);
                            vn3Var.d = new ArrayList();
                            vn3Var.b = new ArrayList();
                            z3 = z3;
                        } else {
                            z3 = z3;
                            z3 = z3;
                            if (readLine.startsWith("END:VCARD") && vn3Var != null) {
                                z3 = true;
                            }
                        }
                    }
                    if (str2 != null) {
                        readLine = str2 + readLine;
                        str2 = null;
                    }
                    if (readLine.contains("=QUOTED-PRINTABLE") && readLine.endsWith("=")) {
                        str2 = readLine.substring(z2 ? 1 : 0, readLine.length() - 1);
                    } else {
                        int indexOf = readLine.indexOf(":");
                        String[] strArr = indexOf >= 0 ? new String[]{readLine.substring(z2 ? 1 : 0, indexOf), readLine.substring(indexOf + 1).trim()} : new String[]{readLine.trim()};
                        if (strArr.length < 2 || vn3Var == null) {
                            z = z2 ? 1 : 0;
                        } else if (strArr[z2 ? 1 : 0].startsWith("ORG")) {
                            String[] split = strArr[z2 ? 1 : 0].split(";");
                            int length = split.length;
                            int i = z2 ? 1 : 0;
                            String str3 = null;
                            String str4 = null;
                            ?? r2 = z2;
                            while (i < length) {
                                String[] split2 = split[i].split("=");
                                sb = null;
                                try {
                                    if (split2.length != 2) {
                                        c = r2;
                                    } else {
                                        c = r2;
                                        if (split2[r2].equals("CHARSET")) {
                                            str4 = split2[1];
                                        } else if (split2[c].equals("ENCODING")) {
                                            str3 = split2[1];
                                        }
                                    }
                                    i++;
                                    r2 = c;
                                } catch (Throwable unused) {
                                    return sb;
                                }
                            }
                            z = r2;
                            vn3Var.c = strArr[1];
                            if (str3 != null && str3.equalsIgnoreCase("QUOTED-PRINTABLE") && (I = gl.I(gl.h1((String) vn3Var.c))) != null && I.length != 0) {
                                vn3Var.c = new String(I, str4);
                            }
                            vn3Var.c = ((String) vn3Var.c).replace(';', ' ');
                        } else {
                            ?? r17 = z2 ? 1 : 0;
                            if (strArr[r17].startsWith("TEL")) {
                                z = r17;
                                if (strArr[1].length() > 0) {
                                    ((ArrayList) vn3Var.b).add(strArr[1]);
                                    z = r17;
                                }
                            } else {
                                boolean startsWith = strArr[r17].startsWith("EMAIL");
                                z = r17;
                                if (startsWith) {
                                    String str5 = strArr[1];
                                    z = r17;
                                    if (str5.length() > 0) {
                                        ((ArrayList) vn3Var.d).add(str5);
                                        z = r17;
                                    }
                                }
                            }
                        }
                        z2 = z;
                    }
                }
                return sb;
            }
            int i2 = z2 ? 1 : 0;
            sb = null;
            try {
                bufferedReader.close();
            } catch (Exception e) {
                ae4.g(e, true);
            }
            if (!z3) {
                return null;
            }
            StringBuilder sb2 = new StringBuilder();
            for (int i3 = i2; i3 < ((ArrayList) vn3Var.b).size(); i3++) {
                if (sb2.length() > 0) {
                    sb2.append('\n');
                }
                String str6 = (String) ((ArrayList) vn3Var.b).get(i3);
                if (str6.contains("#") || str6.contains("*")) {
                    sb2.append(str6);
                } else {
                    sb2.append(ob8.f().e(str6));
                }
            }
            for (int i4 = i2; i4 < ((ArrayList) vn3Var.d).size(); i4++) {
                if (sb2.length() > 0) {
                    sb2.append('\n');
                }
                sb2.append(ob8.f().e((String) ((ArrayList) vn3Var.d).get(i4)));
            }
            if (!TextUtils.isEmpty((String) vn3Var.c)) {
                if (sb2.length() > 0) {
                    sb2.append('\n');
                }
                sb2.append((String) vn3Var.c);
            }
            return sb2;
        } catch (Throwable unused2) {
            return null;
        }
    }

    public static String r(String str, HashMap hashMap) {
        StringBuilder sb = new StringBuilder();
        Iterator it = hashMap.entrySet().iterator();
        Map.Entry entry = (Map.Entry) it.next();
        sb.append((String) entry.getKey());
        sb.append("=");
        sb.append(entry.getValue() != null ? URLEncoder.encode((String) entry.getValue(), "UTF-8") : "");
        while (it.hasNext()) {
            Map.Entry entry2 = (Map.Entry) it.next();
            sb.append("&");
            sb.append((String) entry2.getKey());
            sb.append("=");
            sb.append(entry2.getValue() != null ? URLEncoder.encode((String) entry2.getValue(), "UTF-8") : "");
        }
        String sb2 = sb.toString();
        if (sb2.isEmpty()) {
            return str;
        }
        if (!str.contains("?")) {
            return sw6.o(str, "?", sb2);
        }
        if (!str.endsWith("&")) {
            sb2 = "&".concat(sb2);
        }
        return str.concat(sb2);
    }

    public final boolean A() {
        String trim;
        ArrayDeque arrayDeque = (ArrayDeque) this.d;
        if (((String) this.c) == null) {
            if (!arrayDeque.isEmpty()) {
                String str = (String) arrayDeque.poll();
                str.getClass();
                this.c = str;
                return true;
            }
            do {
                String readLine = ((BufferedReader) this.b).readLine();
                this.c = readLine;
                if (readLine == null) {
                    return false;
                }
                trim = readLine.trim();
                this.c = trim;
            } while (trim.isEmpty());
        }
        return true;
    }

    public final void B(String str, String str2) {
        ((HashMap) this.d).put(str, str2);
    }

    public final String C() {
        if (!A()) {
            b95.m();
            return null;
        }
        String str = (String) this.c;
        this.c = null;
        return str;
    }

    public final void E(ej9 ej9Var, Serializable serializable) {
        EnumMap enumMap = (EnumMap) this.d;
        if (enumMap == null) {
            enumMap = new EnumMap(ej9.class);
            this.d = enumMap;
        }
        enumMap.put((EnumMap) ej9Var, (ej9) serializable);
    }

    public final void F(db0 db0Var, int i, boolean z) {
        char c;
        va0 va0Var = (va0) this.d;
        Context context = (Context) this.b;
        ComponentName componentName = new ComponentName(context, (Class<?>) JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        Adler32 adler32 = new Adler32();
        adler32.update(context.getPackageName().getBytes(Charset.forName("UTF-8")));
        String str = db0Var.a;
        adler32.update(str.getBytes(Charset.forName("UTF-8")));
        ByteBuffer allocate = ByteBuffer.allocate(4);
        gr8 gr8Var = db0Var.c;
        adler32.update(allocate.putInt(hr8.a(gr8Var)).array());
        byte[] bArr = db0Var.b;
        if (bArr != null) {
            adler32.update(bArr);
        }
        int value = (int) adler32.getValue();
        if (!z) {
            Iterator<JobInfo> it = jobScheduler.getAllPendingJobs().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                JobInfo next = it.next();
                int i2 = next.getExtras().getInt("attemptNumber");
                if (next.getId() == value) {
                    if (i2 >= i) {
                        mye.a(db0Var, "JobInfoScheduler", "Upload for context %s is already scheduled. Returning...");
                        return;
                    }
                }
            }
        }
        Cursor rawQuery = ((ww9) this.c).a().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{str, String.valueOf(hr8.a(gr8Var))});
        try {
            Long valueOf = rawQuery.moveToNext() ? Long.valueOf(rawQuery.getLong(0)) : 0L;
            rawQuery.close();
            long longValue = valueOf.longValue();
            JobInfo.Builder builder = new JobInfo.Builder(value, componentName);
            builder.setMinimumLatency(va0Var.a(gr8Var, longValue, i));
            Set set = ((wa0) va0Var.b.get(gr8Var)).c;
            Long l = valueOf;
            if (set.contains(xy9.a)) {
                builder.setRequiredNetworkType(2);
            } else {
                builder.setRequiredNetworkType(1);
            }
            if (set.contains(xy9.c)) {
                builder.setRequiresCharging(true);
            }
            if (set.contains(xy9.b)) {
                builder.setRequiresDeviceIdle(true);
            }
            PersistableBundle persistableBundle = new PersistableBundle();
            persistableBundle.putInt("attemptNumber", i);
            persistableBundle.putString("backendName", str);
            persistableBundle.putInt("priority", hr8.a(gr8Var));
            if (bArr != null) {
                c = 0;
                persistableBundle.putString("extras", Base64.encodeToString(bArr, 0));
            } else {
                c = 0;
            }
            builder.setExtras(persistableBundle);
            Integer valueOf2 = Integer.valueOf(value);
            Long valueOf3 = Long.valueOf(va0Var.a(gr8Var, longValue, i));
            Integer valueOf4 = Integer.valueOf(i);
            Object[] objArr = new Object[5];
            objArr[c] = db0Var;
            objArr[1] = valueOf2;
            objArr[2] = valueOf3;
            objArr[3] = l;
            objArr[4] = valueOf4;
            String c2 = mye.c("JobInfoScheduler");
            if (Log.isLoggable(c2, 3)) {
                Log.d(c2, String.format("Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", objArr));
            }
            jobScheduler.schedule(builder.build());
        } catch (Throwable th) {
            rawQuery.close();
            throw th;
        }
    }

    @Override // uf7
    public final void a() {
        ((rq1) this.b).c(false);
        ((e) this.c).presentFragment(new ov1((Bundle) this.d));
    }

    @Override // f3a
    public final void b(m28 m28Var) {
        long d;
        ((xxb) this.c).getClass();
        String str = jhc.a;
        xxb xxbVar = (xxb) this.c;
        synchronized (xxbVar) {
            long j = xxbVar.c;
            d = j != -9223372036854775807L ? j + xxbVar.b : xxbVar.d();
        }
        long e = ((xxb) this.c).e();
        if (d == -9223372036854775807L || e == -9223372036854775807L) {
            return;
        }
        kq4 kq4Var = (kq4) this.b;
        if (e != kq4Var.y) {
            jq4 a = kq4Var.a();
            a.x = e;
            kq4 kq4Var2 = new kq4(a);
            this.b = kq4Var2;
            ((a7c) this.d).g(kq4Var2);
        }
        int a2 = m28Var.a();
        ((a7c) this.d).e(a2, m28Var);
        ((a7c) this.d).a(d, 1, a2, 0, null);
    }

    @Override // f3a
    public final void c(xxb xxbVar, n94 n94Var, nbc nbcVar) {
        this.c = xxbVar;
        nbcVar.a();
        nbcVar.b();
        a7c c0 = n94Var.c0(nbcVar.d, 5);
        this.d = c0;
        c0.g((kq4) this.b);
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final void checkLocationSettings(rm5 rm5Var, su2 su2Var) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(((j35) rm5Var).a);
        oc4 oc4Var = (oc4) this.c;
        ug6 ug6Var = new ug6(arrayList, false, false);
        oc4Var.getClass();
        zob b = apb.b();
        b.a = new nsd((Object) ug6Var, (byte) 0);
        b.d = (char) 2426;
        oc4Var.e(0, b.a()).addOnCompleteListener(new g35(su2Var, (byte) 1));
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final boolean checkServices() {
        return b.b.hasServices();
    }

    @Override // ec8
    public final void d(ArrayList arrayList) {
        String str = !arrayList.isEmpty() ? ((mca) arrayList.get(0)).c : null;
        if (str == null) {
            return;
        }
        Utilities.e.c(new du8((Object) str, this.b, this.c, this.d, (byte) 7));
    }

    @Override // dg9
    public final void e() {
        shc shcVar;
        boolean[] zArr = (boolean[]) this.b;
        byte b = 1;
        if (!zArr[0] && (shcVar = (shc) this.c) != null) {
            zArr[0] = true;
            shcVar.a(Boolean.TRUE);
        }
        gl.e3(new i((p31) this.d, b), 200L);
    }

    @Override // uf7
    public final void f() {
        ((rq1) this.b).c(false);
        ((e) this.c).presentFragment(new ov1((Bundle) this.d));
    }

    @Override // it5
    public final Uri g() {
        return (Uri) this.b;
    }

    @Override // m19
    public final Object get() {
        Context context = (Context) ((fo3) this.b).b;
        qy2 qy2Var = (qy2) ((fo3) this.c).b;
        mea meaVar = (mea) ((l19) this.d).get();
        context.getClass();
        qy2Var.getClass();
        meaVar.getClass();
        return hl4.a(meaVar, new ac9((Object) new a2((Object) meaVar, (byte) 4), (byte) 2), ike.a(qy2Var), new gl4(context, (byte) 1));
    }

    @Override // it5
    public final ClipDescription getDescription() {
        return (ClipDescription) this.c;
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final void getLastLocation(su2 su2Var) {
        oc4 oc4Var = (oc4) this.b;
        oc4Var.getClass();
        zob b = apb.b();
        b.a = mge.d;
        b.d = (char) 2414;
        oc4Var.e(0, b.a()).addOnCompleteListener(new g35(su2Var, (byte) 0));
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final void init(Context context) {
        yn ynVar = tg6.a;
        yn ynVar2 = oc4.r;
        w25 w25Var = w25.c;
        un unVar = vn.g;
        this.b = new oc4(context, ynVar2, unVar, w25Var);
        this.c = new oc4(context, ynVar2, unVar, w25Var);
    }

    @Override // it5
    public final Uri j() {
        return (Uri) this.d;
    }

    @Override // vu4
    public final void k(Throwable th) {
        u17 u17Var = (u17) this.d;
        os osVar = u17Var.h;
        v17 v17Var = (v17) this.b;
        u17Var.i.remove(v17Var);
    }

    @Override // it5
    public final Object l() {
        return null;
    }

    public final void o() {
        v07 v07Var = (v07) this.b;
        if (v07Var != null) {
            int i = ((q25) this.d).n.d;
            i07 i07Var = (i07) v07Var.b;
            i07Var.getClass();
            AudioAttributes.Builder builder = new AudioAttributes.Builder();
            builder.setLegacyStreamType(i);
            i07Var.a.setPlaybackToLocal(builder.build());
            this.c = null;
        }
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final rm5 onCreateLocationRequest() {
        LocationRequest locationRequest = new LocationRequest(nr7.m1, 3600000L, 600000L, 0L, Long.MAX_VALUE, Long.MAX_VALUE, ConnectionsManager.DEFAULT_DATACENTER_ID, 0.0f, true, 3600000L, 0, 0, null, false, new WorkSource(), null);
        j35 j35Var = new j35();
        j35Var.a = locationRequest;
        return j35Var;
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final sm5 onCreateLocationServicesAPI(Context context, om5 om5Var, final pm5 pm5Var) {
        List list;
        Context context2 = a.b;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        boolean z = false;
        os osVar = new os(0);
        os osVar2 = new os(0);
        Object obj = y25.d;
        su5 su5Var = wcd.a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Looper mainLooper = context2.getMainLooper();
        String packageName = context2.getPackageName();
        String name = context2.getClass().getName();
        yn ynVar = tg6.a;
        w1f.i(ynVar, "Api must not be null");
        sm5 sm5Var = null;
        osVar2.put(ynVar, null);
        switch (ynVar.a.a) {
            case 9:
                list = Collections.EMPTY_LIST;
                break;
            default:
                list = Collections.EMPTY_LIST;
                break;
        }
        hashSet2.addAll(list);
        hashSet.addAll(list);
        arrayList.add(new i35(om5Var));
        arrayList2.add(new b35() { // from class: f35
            @Override // b35
            public final void onConnectionFailed(zt2 zt2Var) {
                pg6 pg6Var = (pg6) pm5.this;
                if (pg6Var.M) {
                    return;
                }
                pg6Var.L = Boolean.FALSE;
                if (pg6Var.E) {
                    pg6Var.E = false;
                    pg6Var.p();
                }
            }
        });
        boolean z2 = true;
        w1f.a("must call addApi() to add at least one API", !osVar2.isEmpty());
        zpa zpaVar = zpa.a;
        yn ynVar2 = wcd.b;
        if (osVar2.containsKey(ynVar2)) {
            zpaVar = (zpa) osVar2.get(ynVar2);
        }
        ef4 ef4Var = new ef4(hashSet, osVar, packageName, name, zpaVar);
        Map map = (Map) ef4Var.d;
        os osVar3 = new os(0);
        os osVar4 = new os(0);
        ArrayList arrayList3 = new ArrayList();
        Iterator it = ((ms) osVar2.keySet()).iterator();
        yn ynVar3 = null;
        while (true) {
            ls lsVar = (ls) it;
            if (!lsVar.hasNext()) {
                ef4 ef4Var2 = ef4Var;
                os osVar5 = osVar3;
                os osVar6 = osVar4;
                yn ynVar4 = ynVar3;
                sm5 sm5Var2 = sm5Var;
                Looper looper = mainLooper;
                if (ynVar4 != null) {
                    boolean equals = hashSet.equals(hashSet2);
                    String str = ynVar4.c;
                    if (!equals) {
                        qmb.g(sw6.o("Must not set scopes in GoogleApiClient.Builder when using ", str, ". Set account in GoogleSignInOptions.Builder instead."));
                        return sm5Var2;
                    }
                }
                vbd vbdVar = new vbd(context2, new ReentrantLock(), looper, ef4Var2, osVar5, arrayList, arrayList2, osVar6, vbd.f(osVar6.values(), true), arrayList3);
                Set set = c35.a;
                synchronized (set) {
                    set.add(vbdVar);
                }
                mi4 mi4Var = new mi4((byte) 5, false);
                mi4Var.b = vbdVar;
                return mi4Var;
            }
            sm5 sm5Var3 = sm5Var;
            yn ynVar5 = (yn) lsVar.next();
            Object obj2 = osVar2.get(ynVar5);
            boolean z3 = map.get(ynVar5) != null ? z2 : z;
            osVar3.put(ynVar5, Boolean.valueOf(z3));
            os osVar7 = osVar4;
            qdd qddVar = new qdd(ynVar5, z3);
            arrayList3.add(qddVar);
            Map map2 = map;
            ef4 ef4Var3 = ef4Var;
            Looper looper2 = mainLooper;
            yn ynVar6 = ynVar3;
            os osVar8 = osVar3;
            os osVar9 = osVar2;
            t25 a = ynVar5.a.a(context2, looper2, ef4Var3, obj2, qddVar, qddVar);
            osVar7.put(ynVar5.b, a);
            t25 t25Var = a;
            t25Var.getClass();
            if (!(t25Var instanceof ied)) {
                sm5Var = sm5Var3;
                mainLooper = looper2;
                ef4Var = ef4Var3;
                osVar4 = osVar7;
                ynVar3 = ynVar6;
                map = map2;
                osVar3 = osVar8;
                z = false;
                z2 = true;
            } else {
                if (ynVar6 != null) {
                    String str2 = ynVar5.c;
                    String str3 = ynVar6.c;
                    qmb.g(sw6.p(str2, " cannot be used with ", str3, new StringBuilder(str2.length() + 21 + str3.length())));
                    return sm5Var3;
                }
                mainLooper = looper2;
                ef4Var = ef4Var3;
                osVar4 = osVar7;
                ynVar3 = ynVar5;
                map = map2;
                osVar3 = osVar8;
                z = false;
                z2 = true;
                sm5Var = sm5Var3;
            }
            osVar2 = osVar9;
        }
    }

    @Override // mkc
    public final void onError(okc okcVar, Exception exc) {
        dfb dfbVar = ((dr8) this.d).O;
        if (dfbVar != null) {
            dfbVar.run();
        }
    }

    @Override // mkc
    public final void onRenderedFirstFrame() {
        cdb cdbVar = (cdb) this.b;
        Runnable[] runnableArr = (Runnable[]) this.c;
        dr8 dr8Var = (dr8) this.d;
        y00 y00Var = dr8Var.I;
        if (y00Var != null && y00Var.g) {
            int i = dr8Var.f;
            int i2 = dr8Var.h;
            y00Var.d = true;
            y00Var.e = i;
            y00Var.f = i2;
            fw4 fw4Var = (fw4) y00Var.c;
            if (fw4Var != null) {
                fw4Var.a(Integer.valueOf(i), Integer.valueOf(y00Var.f));
            }
        }
        Runnable runnable = runnableArr[0];
        if (runnable == null) {
            ojc ojcVar = dr8Var.n;
            if (ojcVar != null) {
                if (y00Var == null || !y00Var.g) {
                    ojcVar.animate().alpha(1.0f).setDuration(180L).withEndAction(new l68(this, cdbVar, (byte) 26)).start();
                    return;
                }
                return;
            }
            return;
        }
        dr8Var.post(runnable);
        runnableArr[0] = null;
        Bitmap bitmap = dr8Var.a;
        if (bitmap != null) {
            bitmap.recycle();
            if (cdbVar.M0 == dr8Var.a) {
                cdbVar.M0 = null;
            }
            dr8Var.a = null;
            dr8Var.invalidate();
        }
    }

    @Override // mkc
    public final void onStateChanged(boolean z, int i) {
        dr8 dr8Var = (dr8) this.d;
        okc okcVar = dr8Var.e;
        if (okcVar == null) {
            return;
        }
        boolean c0 = okcVar.c0();
        cr8 cr8Var = dr8Var.L;
        if (c0) {
            gl.d3(cr8Var);
        } else {
            gl.r(cr8Var);
        }
    }

    @Override // vu4
    public final void onSuccess(Object obj) {
        zz6 zz6Var = (zz6) obj;
        List list = (List) ((u17) this.d).i.remove((v17) this.b);
        if (((u17) this.d).j.i() || zz6Var == null) {
            return;
        }
        v07 v07Var = ((u17) this.d).g;
        b07 b07Var = (b07) this.c;
        v07Var.f(b07Var.a, b07Var, zz6Var.a, zz6Var.b);
        c17 c17Var = ((u17) this.d).j;
        b07 b07Var2 = (b07) this.c;
        if (!c17Var.x || !c17.j(b07Var2)) {
            c17Var.e.getClass();
        }
        u17 u17Var = (u17) this.d;
        d1 d1Var = u17Var.m;
        b07 b07Var3 = (b07) this.c;
        long j = u17Var.t;
        d1Var.removeMessages(1001, b07Var3);
        d1Var.sendMessageDelayed(d1Var.obtainMessage(1001, b07Var3), j);
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                try {
                    ((t17) it.next()).a((b07) this.c);
                } catch (RemoteException e) {
                    ald.g("MediaSessionLegacyStub", "Exception in " + ((b07) this.c), e);
                }
            }
        }
    }

    @Override // mkc
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // mkc
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        ((dr8) this.d).h();
    }

    @Override // mkc
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        dr8 dr8Var = (dr8) this.d;
        cdb cdbVar = (cdb) this.b;
        if (cdbVar != null) {
            bdb V = dr8Var.e.V(cdbVar.d1);
            cdbVar.d1 = V;
            ojc ojcVar = dr8Var.n;
            if (ojcVar != null) {
                ojcVar.setHDRInfo(V);
            }
        }
        int i4 = (int) (i * f);
        dr8Var.f = i4;
        int i5 = (int) (i2 * f);
        dr8Var.h = i5;
        if (cdbVar != null && (cdbVar.k0 != i4 || cdbVar.l0 != i5)) {
            cdbVar.k0 = i4;
            cdbVar.l0 = i5;
            cdbVar.z();
        }
        dr8Var.a();
        ojc ojcVar2 = dr8Var.n;
        if (ojcVar2 != null) {
            int i6 = dr8Var.f;
            int i7 = dr8Var.h;
            ojcVar2.d = i6;
            ojcVar2.e = i7;
            rh4 rh4Var = ojcVar2.b;
            if (rh4Var != null) {
                rh4Var.postRunnable(new nh4(rh4Var, i6, i7, (byte) 0));
            }
        }
    }

    public final void q(Canvas canvas, RectF rectF, float f) {
        Paint[] paintArr = (Paint[]) this.b;
        if (paintArr[0] == null) {
            Paint paint = new Paint(1);
            paintArr[0] = paint;
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        }
        paintArr[0].setShader((LinearGradient) this.c);
        paintArr[0].setAlpha((int) (f * 255.0f));
        canvas.drawRect(rectF, paintArr[0]);
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final synchronized void removeLocationUpdates(qm5 qm5Var) {
        h35 h35Var = (h35) ((HashMap) this.d).remove(qm5Var);
        if (h35Var != null) {
            oc4 oc4Var = (oc4) this.b;
            oc4Var.getClass();
            String simpleName = h35.class.getSimpleName();
            w1f.g(simpleName, "Listener type must not be empty");
            oc4Var.c(new cb6(h35Var, simpleName), 2418).continueWith(up3.c, dk7.e);
        }
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final synchronized void requestLocationUpdates(rm5 rm5Var, qm5 qm5Var) {
        h35 h35Var = (h35) ((HashMap) this.d).remove(qm5Var);
        if (h35Var != null) {
            oc4 oc4Var = (oc4) this.b;
            oc4Var.getClass();
            String simpleName = h35.class.getSimpleName();
            w1f.g(simpleName, "Listener type must not be empty");
            oc4Var.c(new cb6(h35Var, simpleName), 2418).continueWith(up3.c, dk7.e);
        }
        h35 h35Var2 = new h35(qm5Var);
        ((HashMap) this.d).put(qm5Var, h35Var2);
        ((oc4) this.b).j(((j35) rm5Var).a, h35Var2, Looper.getMainLooper());
    }

    public final void s(Canvas canvas, RectF rectF, int i, float f) {
        Paint[] paintArr = (Paint[]) this.b;
        Matrix matrix = (Matrix) this.d;
        if (f <= 0.0f) {
            return;
        }
        if (((LinearGradient) this.c) == null) {
            this.c = new LinearGradient(0.0f, 0.0f, 0.0f, 16.0f, new int[]{-65536, 16711680}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        }
        if (paintArr[i] == null) {
            Paint paint = new Paint(1);
            paintArr[i] = paint;
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        }
        paintArr[i].setShader((LinearGradient) this.c);
        matrix.reset();
        if (i == 0) {
            matrix.postScale(1.0f, rectF.width() / 16.0f);
            matrix.postRotate(-90.0f);
            matrix.postTranslate(rectF.left, rectF.top);
        } else if (i == 1) {
            matrix.postScale(1.0f, rectF.height() / 16.0f);
            matrix.postTranslate(rectF.left, rectF.top);
        } else if (i == 2) {
            matrix.postScale(1.0f, rectF.width() / 16.0f);
            matrix.postRotate(90.0f);
            matrix.postTranslate(rectF.right, rectF.top);
        } else if (i == 3) {
            matrix.postScale(1.0f, rectF.height() / 16.0f);
            matrix.postScale(1.0f, -1.0f);
            matrix.postTranslate(rectF.left, rectF.bottom);
        }
        ((LinearGradient) this.c).setLocalMatrix(matrix);
        paintArr[i].setAlpha((int) (255.0f * f));
        canvas.drawRect(rectF, paintArr[i]);
    }

    public final ql5 t() {
        HttpsURLConnection httpsURLConnection;
        v07.z();
        InputStream inputStream = null;
        String sb = null;
        inputStream = null;
        try {
            String r = r((String) this.c, (HashMap) this.b);
            String concat = "GET Request URL: ".concat(r);
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", concat, null);
            }
            httpsURLConnection = (HttpsURLConnection) new URL(r).openConnection();
            try {
                httpsURLConnection.setReadTimeout(10000);
                httpsURLConnection.setConnectTimeout(10000);
                httpsURLConnection.setRequestMethod("GET");
                for (Map.Entry entry : ((HashMap) this.d).entrySet()) {
                    httpsURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                }
                httpsURLConnection.connect();
                int responseCode = httpsURLConnection.getResponseCode();
                InputStream inputStream2 = httpsURLConnection.getInputStream();
                if (inputStream2 != null) {
                    try {
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream2, "UTF-8"));
                        char[] cArr = new char[TLObject.FLAG_13];
                        StringBuilder sb2 = new StringBuilder();
                        while (true) {
                            int read = bufferedReader.read(cArr);
                            if (read == -1) {
                                break;
                            }
                            sb2.append(cArr, 0, read);
                        }
                        sb = sb2.toString();
                    } catch (Throwable th) {
                        th = th;
                        inputStream = inputStream2;
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        if (httpsURLConnection != null) {
                            httpsURLConnection.disconnect();
                        }
                        throw th;
                    }
                }
                if (inputStream2 != null) {
                    inputStream2.close();
                }
                httpsURLConnection.disconnect();
                return new ql5(responseCode, sb);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            httpsURLConnection = null;
        }
    }

    public final String toString() {
        int i = 0;
        switch (this.a) {
            case 0:
                return ((tn3) this.b).a + ":" + ((String) this.c);
            case 11:
                StringBuilder sb = new StringBuilder("id3v2tag[pos=");
                c79 c79Var = (c79) this.b;
                sb.append(c79Var.b);
                sb.append(", ");
                sb.append(c79Var.e());
                sb.append(" left]");
                return sb.toString();
            case 14:
                return "JsonConfiguration(encodeDefaults=false, ignoreUnknownKeys=false, isLenient=false, allowStructuredMapKeys=false, prettyPrint=false, explicitNulls=true, prettyPrintIndent='" + ((String) this.c) + "', coerceInputValues=false, useArrayPolymorphism=false, classDiscriminator='" + ((String) this.b) + "', allowSpecialFloatingPointValues=false, useAlternativeNames=true, namingStrategy=null, decodeEnumsCaseInsensitive=false, allowTrailingComma=false, allowComments=false, classDiscriminatorMode=" + ((lj2) this.d) + ')';
            case 22:
                StringBuilder sb2 = new StringBuilder();
                ArrayList arrayList = (ArrayList) this.d;
                int size = arrayList.size();
                sj7 sj7Var = null;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    sj7 sj7Var2 = (sj7) obj;
                    if (sj7Var != null) {
                        sb2.append(",");
                    }
                    sb2.append(sj7Var2.toString());
                    sj7Var = sj7Var2;
                }
                return sb2.toString();
            case 23:
                StringBuilder sb3 = new StringBuilder(32);
                sb3.append((String) this.c);
                sb3.append('{');
                ap4 ap4Var = (ap4) this.b;
                String str = "";
                while (true) {
                    ap4Var = (ap4) ap4Var.c;
                    if (ap4Var == null) {
                        sb3.append('}');
                        return sb3.toString();
                    }
                    Object obj2 = ap4Var.b;
                    sb3.append(str);
                    if (obj2 == null || !obj2.getClass().isArray()) {
                        sb3.append(obj2);
                    } else {
                        String deepToString = Arrays.deepToString(new Object[]{obj2});
                        sb3.append((CharSequence) deepToString, 1, deepToString.length() - 1);
                    }
                    str = ", ";
                }
                break;
            case 28:
                return (String) this.c;
            default:
                return super.toString();
        }
    }

    public final String u() {
        String str = (String) this.c;
        int indexOf = str.indexOf(44);
        return indexOf < 0 ? str : str.substring(0, indexOf);
    }

    public final hm5 v(im5 im5Var) {
        InputStream inputStream;
        int i = im5Var.c;
        InputStream inputStream2 = (c79) this.b;
        if (im5Var.d) {
            mi4 mi4Var = (mi4) this.d;
            byte[] bArr = new byte[i];
            int i2 = 0;
            while (i2 < i) {
                int read = ((u51) mi4Var.b).read(bArr, i2, i - i2);
                if (read <= 0) {
                    throw new EOFException();
                }
                i2 += read;
            }
            int i3 = 0;
            boolean z = false;
            for (int i4 = 0; i4 < i; i4++) {
                byte b = bArr[i4];
                if (!z || b != 0) {
                    bArr[i3] = b;
                    i3++;
                }
                z = b == -1;
            }
            inputStream2 = new ByteArrayInputStream(bArr, 0, i3);
            i = i3;
        }
        if (im5Var.f) {
            throw new fm5("Frame encryption is not supported");
        }
        if (im5Var.e) {
            i = im5Var.g;
            inputStream = new InflaterInputStream(inputStream2);
        } else {
            inputStream = inputStream2;
        }
        return new hm5(inputStream, im5Var.b, i, (km5) this.c, im5Var);
    }

    public final ByteBuffer w() {
        Bitmap bitmap = (Bitmap) this.d;
        if (bitmap == null) {
            return (ByteBuffer) this.c;
        }
        if (bitmap == null) {
            return null;
        }
        int width = bitmap.getWidth();
        int height = ((Bitmap) this.d).getHeight();
        int i = width * height;
        ((Bitmap) this.d).getPixels(new int[i], 0, width, 0, 0, width, height);
        byte[] bArr = new byte[i];
        for (int i2 = 0; i2 < i; i2++) {
            bArr[i2] = (byte) ((Color.blue(r1[i2]) * 0.114f) + (Color.green(r1[i2]) * 0.587f) + (Color.red(r1[i2]) * 0.299f));
        }
        return ByteBuffer.wrap(bArr);
    }

    public final Paint x(float f, int i) {
        Paint[] paintArr = (Paint[]) this.b;
        if (paintArr[i] == null) {
            Paint paint = new Paint(1);
            paintArr[i] = paint;
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        }
        paintArr[i].setShader(null);
        paintArr[i].setColor(-65536);
        paintArr[i].setAlpha((int) (f * 255.0f));
        return paintArr[i];
    }

    public final int y(bjc bjcVar) {
        ArrayList arrayList = (ArrayList) this.d;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            sj7 sj7Var = (sj7) obj;
            int i3 = sj7Var.d;
            bk7 bk7Var = sj7Var.a;
            int a = bk7Var.a(bjcVar);
            int i4 = a + 4;
            int ordinal = bk7Var.ordinal();
            if (ordinal != 1) {
                if (ordinal == 2) {
                    i4 = ((i3 / 2) * 11) + i4 + (i3 % 2 != 1 ? 0 : 6);
                } else if (ordinal == 4) {
                    i4 += sj7Var.a() << 3;
                } else if (ordinal == 5) {
                    i4 = a + 12;
                } else if (ordinal == 6) {
                    i4 += i3 * 13;
                }
            } else {
                int i5 = ((i3 / 3) * 10) + i4;
                int i6 = i3 % 3;
                i4 = i5 + (i6 != 1 ? i6 == 2 ? 7 : 0 : 4);
            }
            i += i4;
        }
        return i;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00af A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean z() {
        gp5 gp5Var;
        if (((tw6) this.d).a("gcm.n.noui")) {
            return true;
        }
        FirebaseMessagingService firebaseMessagingService = (FirebaseMessagingService) this.c;
        if (!((KeyguardManager) firebaseMessagingService.getSystemService("keyguard")).inKeyguardRestrictedInputMode()) {
            int myPid = Process.myPid();
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) firebaseMessagingService.getSystemService("activity")).getRunningAppProcesses();
            if (runningAppProcesses != null) {
                Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    ActivityManager.RunningAppProcessInfo next = it.next();
                    if (next.pid == myPid) {
                        if (next.importance == 100) {
                            return false;
                        }
                    }
                }
            }
        }
        String e = ((tw6) this.d).e("gcm.n.image");
        if (!TextUtils.isEmpty(e)) {
            try {
                gp5Var = new gp5(new URL(e));
            } catch (MalformedURLException unused) {
                Log.w("FirebaseMessaging", "Not downloading image, bad URL: " + e);
            }
            if (gp5Var != null) {
                ExecutorService executorService = (ExecutorService) this.b;
                TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                gp5Var.b = executorService.submit(new uj5(gp5Var, taskCompletionSource, (byte) 2));
                gp5Var.c = taskCompletionSource.getTask();
            }
            u07 a = io2.a((FirebaseMessagingService) this.c, (tw6) this.d);
            as7 as7Var = (as7) a.b;
            if (gp5Var != null) {
                try {
                    Task task = gp5Var.c;
                    w1f.h(task);
                    Bitmap bitmap = (Bitmap) Tasks.await(task, 5L, TimeUnit.SECONDS);
                    as7Var.g(bitmap);
                    ur7 ur7Var = new ur7();
                    ur7Var.e = bitmap == null ? null : IconCompat.c(bitmap);
                    ur7Var.f = null;
                    ur7Var.g = true;
                    as7Var.i(ur7Var);
                } catch (InterruptedException unused2) {
                    Log.w("FirebaseMessaging", "Interrupted while downloading image, showing notification without it");
                    gp5Var.close();
                    Thread.currentThread().interrupt();
                } catch (ExecutionException e2) {
                    Log.w("FirebaseMessaging", "Failed to download image: " + e2.getCause());
                } catch (TimeoutException unused3) {
                    Log.w("FirebaseMessaging", "Failed to download image in time, showing notification without it");
                    gp5Var.close();
                }
            }
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Showing notification");
            }
            ((NotificationManager) ((FirebaseMessagingService) this.c).getSystemService("notification")).notify((String) a.c, 0, ((as7) a.b).b());
            return true;
        }
        gp5Var = null;
        if (gp5Var != null) {
        }
        u07 a2 = io2.a((FirebaseMessagingService) this.c, (tw6) this.d);
        as7 as7Var2 = (as7) a2.b;
        if (gp5Var != null) {
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
        }
        ((NotificationManager) ((FirebaseMessagingService) this.c).getSystemService("notification")).notify((String) a2.c, 0, ((as7) a2.b).b());
        return true;
    }

    @Override // dg9
    public final void h() {
    }

    @Override // it5
    public final void i() {
    }

    @Override // dg9
    public final void m() {
    }

    @Override // it5
    public final void n() {
    }

    @Override // ec8
    public final void p() {
    }

    @Override // mkc
    public final void onSeekFinished(tj tjVar) {
    }

    @Override // mkc
    public final void onSeekStarted(tj tjVar) {
    }

    @Override // mkc
    public final void onRenderedFirstFrame(tj tjVar) {
    }

    public /* synthetic */ vn3(ViewGroup viewGroup, Object obj, Object obj2, byte b) {
        this.a = b;
        this.d = viewGroup;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ vn3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
    }

    public /* synthetic */ vn3(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public vn3(byte b) {
        this.a = b;
        switch (b) {
            case 7:
                this.d = new HashMap();
                break;
            case 8:
                this.b = new Paint[4];
                this.d = new Matrix();
                break;
            case 14:
                this.c = "    ";
                this.b = TeXSymbolParser.TYPE_ATTR;
                this.d = lj2.a;
                break;
            default:
                this.b = new bd0();
                this.c = null;
                this.d = null;
                break;
        }
    }

    public vn3(InputStream inputStream, long j, int i, km5 km5Var) {
        this.a = (byte) 11;
        c79 c79Var = new c79(inputStream, j, i);
        this.b = c79Var;
        this.d = new mi4((Object) c79Var, (byte) 8);
        this.c = km5Var;
    }

    public vn3(String str, HashMap hashMap) {
        this.a = (byte) 10;
        this.c = str;
        this.b = hashMap;
        this.d = new HashMap();
    }

    public vn3(String str, fj9[] fj9VarArr) {
        this.a = (byte) 28;
        System.currentTimeMillis();
        this.c = str;
        this.b = fj9VarArr;
        this.d = null;
    }

    public vn3(FirebaseMessagingService firebaseMessagingService, tw6 tw6Var, ExecutorService executorService) {
        this.a = (byte) 1;
        this.b = executorService;
        this.c = firebaseMessagingService;
        this.d = tw6Var;
    }

    public vn3(Runnable runnable) {
        this.a = (byte) 19;
        this.c = new CopyOnWriteArrayList();
        this.d = new HashMap();
        this.b = runnable;
    }

    public vn3(String str, byte b) {
        this.a = b;
        switch (b) {
            case 24:
                jq4 jq4Var = new jq4();
                jq4Var.r = pj7.n("video/mp2t");
                jq4Var.s = pj7.n(str);
                this.b = new kq4(jq4Var);
                break;
            default:
                ap4 ap4Var = new ap4((byte) 12);
                this.b = ap4Var;
                this.d = ap4Var;
                this.c = str;
                break;
        }
    }

    public vn3(Signature signature) {
        this.a = (byte) 2;
        this.b = signature;
        this.c = null;
        this.d = null;
    }

    public vn3(Cipher cipher) {
        this.a = (byte) 2;
        this.c = cipher;
        this.b = null;
        this.d = null;
    }

    public vn3(Mac mac) {
        this.a = (byte) 2;
        this.d = mac;
        this.c = null;
        this.b = null;
    }

    public /* synthetic */ vn3(byte b, boolean z) {
        this.a = b;
    }

    public vn3(u17 u17Var, v17 v17Var, r17 r17Var, b07 b07Var) {
        this.a = (byte) 18;
        this.d = u17Var;
        this.b = v17Var;
        this.c = b07Var;
    }
}
