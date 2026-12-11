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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class wo3 implements t49, ILocationServiceProvider, uv5, fw4, zh7, a6a, rnc, gf8, fj9 {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;

    public wo3(hl4 hl4Var, fmc fmcVar, vl7 vl7Var) {
        fm7 fm7Var;
        int i;
        int i2;
        this.a = (byte) 22;
        this.c = hl4Var;
        this.d = new ArrayList();
        vl7 vl7Var2 = vl7Var;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            fm7Var = fm7.n;
            if (vl7Var2 == null) {
                break;
            }
            int i5 = vl7Var2.c;
            int i6 = i3 + vl7Var2.d;
            vl7 vl7Var3 = vl7Var2.e;
            int i7 = i4;
            fm7 fm7Var2 = vl7Var2.a;
            boolean z = (fm7Var2 == fm7.h && vl7Var3 == null && i5 != 0) || !(vl7Var3 == null || i5 == vl7Var3.c);
            i = z ? 1 : i7;
            if (vl7Var3 == null || vl7Var3.a != fm7Var2 || z) {
                ((ArrayList) this.d).add(0, new wl7(this, fm7Var2, vl7Var2.b, i5, i6));
                i2 = 0;
            } else {
                i2 = i6;
            }
            if (z) {
                ((ArrayList) this.d).add(0, new wl7(this, fm7Var, vl7Var2.b, vl7Var2.c, 0));
            }
            i4 = i;
            vl7Var2 = vl7Var3;
            i3 = i2;
        }
        int i8 = i4;
        boolean z2 = hl4Var.a;
        a74 a74Var = (a74) hl4Var.d;
        if (z2) {
            wl7 wl7Var = (wl7) ((ArrayList) this.d).get(0);
            if (wl7Var != null && wl7Var.a != fm7Var && i8 != 0) {
                ((ArrayList) this.d).add(0, new wl7(this, fm7Var, 0, 0, 0));
            }
            ((ArrayList) this.d).add(((wl7) ((ArrayList) this.d).get(0)).a == fm7Var ? 1 : 0, new wl7(this, fm7.s, 0, 0, 0));
        }
        int i9 = fmcVar.a;
        int i10 = 26;
        int F = zr8.F(i9 <= 9 ? 1 : i9 <= 26 ? 2 : 3);
        if (F == 0) {
            i10 = 9;
        } else if (F != 1) {
            i = 27;
            i10 = 40;
        } else {
            i = 10;
        }
        int x = x(fmcVar);
        while (i9 < i10 && !u54.d(x, fmc.c(i9), a74Var)) {
            i9++;
        }
        while (i9 > i && u54.d(x, fmc.c(i9 - 1), a74Var)) {
            i9--;
        }
        this.b = fmc.c(i9);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v38 */
    public static StringBuilder C(String str) {
        StringBuilder sb;
        boolean z;
        byte[] I;
        char c;
        try {
            BufferedReader bufferedReader = new BufferedReader(new StringReader(str));
            boolean z2 = false;
            boolean z3 = false;
            wo3 wo3Var = null;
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
                            wo3Var = new wo3((byte) 20, z2);
                            wo3Var.d = new ArrayList();
                            wo3Var.b = new ArrayList();
                            z3 = z3;
                        } else {
                            z3 = z3;
                            z3 = z3;
                            if (readLine.startsWith("END:VCARD") && wo3Var != null) {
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
                        if (strArr.length < 2 || wo3Var == null) {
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
                            wo3Var.c = strArr[1];
                            if (str3 != null && str3.equalsIgnoreCase("QUOTED-PRINTABLE") && (I = am.I(am.j1((String) wo3Var.c))) != null && I.length != 0) {
                                wo3Var.c = new String(I, str4);
                            }
                            wo3Var.c = ((String) wo3Var.c).replace(';', ' ');
                        } else {
                            ?? r17 = z2 ? 1 : 0;
                            if (strArr[r17].startsWith("TEL")) {
                                z = r17;
                                if (strArr[1].length() > 0) {
                                    ((ArrayList) wo3Var.b).add(strArr[1]);
                                    z = r17;
                                }
                            } else {
                                boolean startsWith = strArr[r17].startsWith("EMAIL");
                                z = r17;
                                if (startsWith) {
                                    String str5 = strArr[1];
                                    z = r17;
                                    if (str5.length() > 0) {
                                        ((ArrayList) wo3Var.d).add(str5);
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
                lf4.g(e, true);
            }
            if (!z3) {
                return null;
            }
            StringBuilder sb2 = new StringBuilder();
            for (int i3 = i2; i3 < ((ArrayList) wo3Var.b).size(); i3++) {
                if (sb2.length() > 0) {
                    sb2.append('\n');
                }
                String str6 = (String) ((ArrayList) wo3Var.b).get(i3);
                if (str6.contains("#") || str6.contains("*")) {
                    sb2.append(str6);
                } else {
                    sb2.append(qe8.g().f(str6));
                }
            }
            for (int i4 = i2; i4 < ((ArrayList) wo3Var.d).size(); i4++) {
                if (sb2.length() > 0) {
                    sb2.append('\n');
                }
                sb2.append(qe8.g().f((String) ((ArrayList) wo3Var.d).get(i4)));
            }
            if (!TextUtils.isEmpty((String) wo3Var.c)) {
                if (sb2.length() > 0) {
                    sb2.append('\n');
                }
                sb2.append((String) wo3Var.c);
            }
            return sb2;
        } catch (Throwable unused2) {
            return null;
        }
    }

    public static String q(String str, HashMap hashMap) {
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
            return ah4.y(str, "?", sb2);
        }
        if (!str.endsWith("&")) {
            sb2 = "&".concat(sb2);
        }
        return str.concat(sb2);
    }

    public final void A(String str, String str2) {
        ((HashMap) this.d).put(str, str2);
    }

    public final String B() {
        if (!z()) {
            pb5.n();
            return null;
        }
        String str = (String) this.c;
        this.c = null;
        return str;
    }

    public final void D(xl9 xl9Var, Serializable serializable) {
        EnumMap enumMap = (EnumMap) this.d;
        if (enumMap == null) {
            enumMap = new EnumMap(xl9.class);
            this.d = enumMap;
        }
        enumMap.put((EnumMap) xl9Var, (xl9) serializable);
    }

    public final void E(bc0 bc0Var, int i, boolean z) {
        char c;
        tb0 tb0Var = (tb0) this.d;
        Context context = (Context) this.b;
        ComponentName componentName = new ComponentName(context, (Class<?>) JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        Adler32 adler32 = new Adler32();
        adler32.update(context.getPackageName().getBytes(Charset.forName("UTF-8")));
        String str = bc0Var.a;
        adler32.update(str.getBytes(Charset.forName("UTF-8")));
        ByteBuffer allocate = ByteBuffer.allocate(4);
        ju8 ju8Var = bc0Var.c;
        adler32.update(allocate.putInt(ku8.a(ju8Var)).array());
        byte[] bArr = bc0Var.b;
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
                        v1f.a(bc0Var, "JobInfoScheduler", "Upload for context %s is already scheduled. Returning...");
                        return;
                    }
                }
            }
        }
        Cursor rawQuery = ((rz9) this.c).a().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{str, String.valueOf(ku8.a(ju8Var))});
        try {
            Long valueOf = rawQuery.moveToNext() ? Long.valueOf(rawQuery.getLong(0)) : 0L;
            rawQuery.close();
            long longValue = valueOf.longValue();
            JobInfo.Builder builder = new JobInfo.Builder(value, componentName);
            builder.setMinimumLatency(tb0Var.a(ju8Var, longValue, i));
            Set set = ((ub0) tb0Var.b.get(ju8Var)).c;
            Long l = valueOf;
            if (set.contains(s1a.a)) {
                builder.setRequiredNetworkType(2);
            } else {
                builder.setRequiredNetworkType(1);
            }
            if (set.contains(s1a.c)) {
                builder.setRequiresCharging(true);
            }
            if (set.contains(s1a.b)) {
                builder.setRequiresDeviceIdle(true);
            }
            PersistableBundle persistableBundle = new PersistableBundle();
            persistableBundle.putInt("attemptNumber", i);
            persistableBundle.putString("backendName", str);
            persistableBundle.putInt("priority", ku8.a(ju8Var));
            if (bArr != null) {
                c = 0;
                persistableBundle.putString("extras", Base64.encodeToString(bArr, 0));
            } else {
                c = 0;
            }
            builder.setExtras(persistableBundle);
            Integer valueOf2 = Integer.valueOf(value);
            Long valueOf3 = Long.valueOf(tb0Var.a(ju8Var, longValue, i));
            Integer valueOf4 = Integer.valueOf(i);
            Object[] objArr = new Object[5];
            objArr[c] = bc0Var;
            objArr[1] = valueOf2;
            objArr[2] = valueOf3;
            objArr[3] = l;
            objArr[4] = valueOf4;
            String c2 = v1f.c("JobInfoScheduler");
            if (Log.isLoggable(c2, 3)) {
                Log.d(c2, String.format("Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", objArr));
            }
            jobScheduler.schedule(builder.build());
        } catch (Throwable th) {
            rawQuery.close();
            throw th;
        }
    }

    @Override // zh7
    public final void a() {
        ((nr1) this.b).c(false);
        ((e) this.c).presentFragment(new hw1((Bundle) this.d));
    }

    @Override // a6a
    public final void b(o58 o58Var) {
        long d;
        ((d1c) this.c).getClass();
        String str = nkc.a;
        d1c d1cVar = (d1c) this.c;
        synchronized (d1cVar) {
            long j = d1cVar.c;
            d = j != -9223372036854775807L ? j + d1cVar.b : d1cVar.d();
        }
        long e = ((d1c) this.c).e();
        if (d == -9223372036854775807L || e == -9223372036854775807L) {
            return;
        }
        sr4 sr4Var = (sr4) this.b;
        if (e != sr4Var.y) {
            rr4 a = sr4Var.a();
            a.x = e;
            sr4 sr4Var2 = new sr4(a);
            this.b = sr4Var2;
            ((dac) this.d).g(sr4Var2);
        }
        int a2 = o58Var.a();
        ((dac) this.d).e(a2, o58Var);
        ((dac) this.d).a(d, 1, a2, 0, null);
    }

    @Override // a6a
    public final void c(d1c d1cVar, na4 na4Var, tec tecVar) {
        this.c = d1cVar;
        tecVar.a();
        tecVar.b();
        dac o0 = na4Var.o0(tecVar.d, 5);
        this.d = o0;
        o0.g((sr4) this.b);
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final void checkLocationSettings(cp5 cp5Var, tv2 tv2Var) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(((w55) cp5Var).a);
        zd4 zd4Var = (zd4) this.c;
        ij6 ij6Var = new ij6(arrayList, false, false);
        zd4Var.getClass();
        esb b = fsb.b();
        b.a = new ykd((Object) ij6Var, (byte) 2);
        b.d = (char) 2426;
        zd4Var.e(0, b.a()).addOnCompleteListener(new t55(tv2Var, (byte) 1));
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final boolean checkServices() {
        return b.b.hasServices();
    }

    @Override // fj9
    public final void d() {
        xkc xkcVar;
        boolean[] zArr = (boolean[]) this.b;
        byte b = 1;
        if (!zArr[0] && (xkcVar = (xkc) this.c) != null) {
            zArr[0] = true;
            xkcVar.a(Boolean.TRUE);
        }
        am.g3(new i((m41) this.d, b), 200L);
    }

    @Override // uv5
    public final Uri e() {
        return (Uri) this.b;
    }

    @Override // u49
    public final Object get() {
        Context context = (Context) ((u9) this.b).a;
        qz2 qz2Var = (qz2) ((u9) this.c).a;
        hha hhaVar = (hha) ((t49) this.d).get();
        context.getClass();
        qz2Var.getClass();
        hhaVar.getClass();
        return rm4.a(hhaVar, new tf8(new a2((Object) hhaVar, (byte) 4), (byte) 11), nne.a(qz2Var), new qm4(context, (byte) 1));
    }

    @Override // uv5
    public final ClipDescription getDescription() {
        return (ClipDescription) this.c;
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final void getLastLocation(tv2 tv2Var) {
        zd4 zd4Var = (zd4) this.b;
        zd4Var.getClass();
        esb b = fsb.b();
        b.a = rje.d;
        b.d = (char) 2414;
        zd4Var.e(0, b.a()).addOnCompleteListener(new t55(tv2Var, (byte) 0));
    }

    @Override // uv5
    public final Uri h() {
        return (Uri) this.d;
    }

    @Override // gf8
    public final void i(ArrayList arrayList) {
        String str = !arrayList.isEmpty() ? ((hfa) arrayList.get(0)).c : null;
        if (str == null) {
            return;
        }
        Utilities.e.b(new ex8(str, (ykc) this.b, (e) this.c, (xkc) this.d));
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final void init(Context context) {
        zo zoVar = hj6.a;
        zo zoVar2 = zd4.r;
        j55 j55Var = j55.c;
        vo voVar = wo.g;
        this.b = new zd4(context, zoVar2, voVar, j55Var);
        this.c = new zd4(context, zoVar2, voVar, j55Var);
    }

    @Override // fw4
    public final void k(Throwable th) {
        w37 w37Var = (w37) this.d;
        ot otVar = w37Var.h;
        x37 x37Var = (x37) this.b;
        w37Var.i.remove(x37Var);
    }

    @Override // uv5
    public final Object l() {
        return null;
    }

    @Override // zh7
    public final void m(boolean z) {
        ((nr1) this.b).c(false);
        ((e) this.c).presentFragment(new hw1((Bundle) this.d));
    }

    public final void o() {
        x27 x27Var = (x27) this.b;
        if (x27Var != null) {
            int i = ((e55) this.d).n.d;
            k27 k27Var = (k27) x27Var.b;
            k27Var.getClass();
            AudioAttributes.Builder builder = new AudioAttributes.Builder();
            builder.setLegacyStreamType(i);
            k27Var.a.setPlaybackToLocal(builder.build());
            this.c = null;
        }
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final cp5 onCreateLocationRequest() {
        LocationRequest locationRequest = new LocationRequest(ru7.m1, 3600000L, 600000L, 0L, Long.MAX_VALUE, Long.MAX_VALUE, ConnectionsManager.DEFAULT_DATACENTER_ID, 0.0f, true, 3600000L, 0, 0, null, false, new WorkSource(), null);
        w55 w55Var = new w55();
        w55Var.a = locationRequest;
        return w55Var;
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final dp5 onCreateLocationServicesAPI(Context context, zo5 zo5Var, final ap5 ap5Var) {
        List list;
        Context context2 = a.b;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        boolean z = false;
        ot otVar = new ot(0);
        ot otVar2 = new ot(0);
        Object obj = l55.d;
        cx5 cx5Var = cgd.a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Looper mainLooper = context2.getMainLooper();
        String packageName = context2.getPackageName();
        String name = context2.getClass().getName();
        zo zoVar = hj6.a;
        f5f.i(zoVar, "Api must not be null");
        dp5 dp5Var = null;
        otVar2.put(zoVar, null);
        switch (zoVar.a.a) {
            case 9:
                list = Collections.EMPTY_LIST;
                break;
            default:
                list = Collections.EMPTY_LIST;
                break;
        }
        hashSet2.addAll(list);
        hashSet.addAll(list);
        arrayList.add(new v55(zo5Var));
        arrayList2.add(new o55() { // from class: s55
            @Override // o55
            public final void onConnectionFailed(av2 av2Var) {
                dj6 dj6Var = (dj6) ap5.this;
                if (dj6Var.M) {
                    return;
                }
                dj6Var.L = Boolean.FALSE;
                if (dj6Var.E) {
                    dj6Var.E = false;
                    dj6Var.p();
                }
            }
        });
        boolean z2 = true;
        f5f.a("must call addApi() to add at least one API", !otVar2.isEmpty());
        ysa ysaVar = ysa.a;
        zo zoVar2 = cgd.b;
        if (otVar2.containsKey(zoVar2)) {
            ysaVar = (ysa) otVar2.get(zoVar2);
        }
        qg4 qg4Var = new qg4(hashSet, otVar, packageName, name, ysaVar);
        Map map = (Map) qg4Var.d;
        ot otVar3 = new ot(0);
        ot otVar4 = new ot(0);
        ArrayList arrayList3 = new ArrayList();
        Iterator it = ((mt) otVar2.keySet()).iterator();
        zo zoVar3 = null;
        while (true) {
            lt ltVar = (lt) it;
            if (!ltVar.hasNext()) {
                qg4 qg4Var2 = qg4Var;
                ot otVar5 = otVar3;
                ot otVar6 = otVar4;
                zo zoVar4 = zoVar3;
                dp5 dp5Var2 = dp5Var;
                Looper looper = mainLooper;
                if (zoVar4 != null) {
                    boolean equals = hashSet.equals(hashSet2);
                    String str = zoVar4.c;
                    if (!equals) {
                        xpb.d(ah4.y("Must not set scopes in GoogleApiClient.Builder when using ", str, ". Set account in GoogleSignInOptions.Builder instead."));
                        return dp5Var2;
                    }
                }
                bfd bfdVar = new bfd(context2, new ReentrantLock(), looper, qg4Var2, otVar5, arrayList, arrayList2, otVar6, bfd.f(otVar6.values(), true), arrayList3);
                Set set = p55.a;
                synchronized (set) {
                    set.add(bfdVar);
                }
                fj4 fj4Var = new fj4((byte) 7, false);
                fj4Var.b = bfdVar;
                return fj4Var;
            }
            dp5 dp5Var3 = dp5Var;
            zo zoVar5 = (zo) ltVar.next();
            Object obj2 = otVar2.get(zoVar5);
            boolean z3 = map.get(zoVar5) != null ? z2 : z;
            otVar3.put(zoVar5, Boolean.valueOf(z3));
            ot otVar7 = otVar4;
            wgd wgdVar = new wgd(zoVar5, z3);
            arrayList3.add(wgdVar);
            Map map2 = map;
            qg4 qg4Var3 = qg4Var;
            Looper looper2 = mainLooper;
            zo zoVar6 = zoVar3;
            ot otVar8 = otVar3;
            ot otVar9 = otVar2;
            h55 a = zoVar5.a.a(context2, looper2, qg4Var3, obj2, wgdVar, wgdVar);
            otVar7.put(zoVar5.b, a);
            h55 h55Var = a;
            h55Var.getClass();
            if (!(h55Var instanceof ohd)) {
                dp5Var = dp5Var3;
                mainLooper = looper2;
                qg4Var = qg4Var3;
                otVar4 = otVar7;
                zoVar3 = zoVar6;
                map = map2;
                otVar3 = otVar8;
                z = false;
                z2 = true;
            } else {
                if (zoVar6 != null) {
                    String str2 = zoVar5.c;
                    String str3 = zoVar6.c;
                    xpb.d(xz6.o(str2, " cannot be used with ", str3, new StringBuilder(str2.length() + 21 + str3.length())));
                    return dp5Var3;
                }
                mainLooper = looper2;
                qg4Var = qg4Var3;
                otVar4 = otVar7;
                zoVar3 = zoVar5;
                map = map2;
                otVar3 = otVar8;
                z = false;
                z2 = true;
                dp5Var = dp5Var3;
            }
            otVar2 = otVar9;
        }
    }

    @Override // rnc
    public final void onError(tnc tncVar, Exception exc) {
        jib jibVar = ((gu8) this.d).O;
        if (jibVar != null) {
            jibVar.run();
        }
    }

    @Override // rnc
    public final void onRenderedFirstFrame() {
        kgb kgbVar = (kgb) this.b;
        Runnable[] runnableArr = (Runnable[]) this.c;
        gu8 gu8Var = (gu8) this.d;
        v10 v10Var = gu8Var.I;
        if (v10Var != null && v10Var.g) {
            int i = gu8Var.f;
            int i2 = gu8Var.h;
            v10Var.d = true;
            v10Var.e = i;
            v10Var.f = i2;
            qx4 qx4Var = (qx4) v10Var.c;
            if (qx4Var != null) {
                qx4Var.a(Integer.valueOf(i), Integer.valueOf(v10Var.f));
            }
        }
        Runnable runnable = runnableArr[0];
        if (runnable == null) {
            smc smcVar = gu8Var.n;
            if (smcVar != null) {
                if (v10Var == null || !v10Var.g) {
                    smcVar.animate().alpha(1.0f).setDuration(180L).withEndAction(new bk8(this, kgbVar, (byte) 10)).start();
                    return;
                }
                return;
            }
            return;
        }
        gu8Var.post(runnable);
        runnableArr[0] = null;
        Bitmap bitmap = gu8Var.a;
        if (bitmap != null) {
            bitmap.recycle();
            if (kgbVar.M0 == gu8Var.a) {
                kgbVar.M0 = null;
            }
            gu8Var.a = null;
            gu8Var.invalidate();
        }
    }

    @Override // rnc
    public final void onStateChanged(boolean z, int i) {
        gu8 gu8Var = (gu8) this.d;
        tnc tncVar = gu8Var.e;
        if (tncVar == null) {
            return;
        }
        boolean c0 = tncVar.c0();
        eu8 eu8Var = gu8Var.L;
        if (c0) {
            am.f3(eu8Var);
        } else {
            am.r(eu8Var);
        }
    }

    @Override // fw4
    public final void onSuccess(Object obj) {
        b27 b27Var = (b27) obj;
        List list = (List) ((w37) this.d).i.remove((x37) this.b);
        if (((w37) this.d).j.i() || b27Var == null) {
            return;
        }
        x27 x27Var = ((w37) this.d).g;
        d27 d27Var = (d27) this.c;
        x27Var.d(d27Var.a, d27Var, b27Var.a, b27Var.b);
        e37 e37Var = ((w37) this.d).j;
        d27 d27Var2 = (d27) this.c;
        if (!e37Var.x || !e37.j(d27Var2)) {
            e37Var.e.getClass();
        }
        w37 w37Var = (w37) this.d;
        d1 d1Var = w37Var.m;
        d27 d27Var3 = (d27) this.c;
        long j = w37Var.t;
        d1Var.removeMessages(1001, d27Var3);
        d1Var.sendMessageDelayed(d1Var.obtainMessage(1001, d27Var3), j);
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                try {
                    ((v37) it.next()).a((d27) this.c);
                } catch (RemoteException e) {
                    hod.g("MediaSessionLegacyStub", "Exception in " + ((d27) this.c), e);
                }
            }
        }
    }

    @Override // rnc
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // rnc
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        ((gu8) this.d).h();
    }

    @Override // rnc
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        gu8 gu8Var = (gu8) this.d;
        kgb kgbVar = (kgb) this.b;
        if (kgbVar != null) {
            jgb V = gu8Var.e.V(kgbVar.d1);
            kgbVar.d1 = V;
            smc smcVar = gu8Var.n;
            if (smcVar != null) {
                smcVar.setHDRInfo(V);
            }
        }
        int i4 = (int) (i * f);
        gu8Var.f = i4;
        int i5 = (int) (i2 * f);
        gu8Var.h = i5;
        if (kgbVar != null && (kgbVar.k0 != i4 || kgbVar.l0 != i5)) {
            kgbVar.k0 = i4;
            kgbVar.l0 = i5;
            kgbVar.z();
        }
        gu8Var.a();
        smc smcVar2 = gu8Var.n;
        if (smcVar2 != null) {
            int i6 = gu8Var.f;
            int i7 = gu8Var.h;
            smcVar2.d = i6;
            smcVar2.e = i7;
            cj4 cj4Var = smcVar2.b;
            if (cj4Var != null) {
                cj4Var.postRunnable(new zi4(cj4Var, i6, i7, (byte) 0));
            }
        }
    }

    public final void p(Canvas canvas, RectF rectF, float f) {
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

    public final void r(Canvas canvas, RectF rectF, int i, float f) {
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

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final synchronized void removeLocationUpdates(bp5 bp5Var) {
        u55 u55Var = (u55) ((HashMap) this.d).remove(bp5Var);
        if (u55Var != null) {
            zd4 zd4Var = (zd4) this.b;
            zd4Var.getClass();
            String simpleName = u55.class.getSimpleName();
            f5f.g(simpleName, "Listener type must not be empty");
            zd4Var.c(new qd6(u55Var, simpleName), 2418).continueWith(wq3.c, hm7.e);
        }
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final synchronized void requestLocationUpdates(cp5 cp5Var, bp5 bp5Var) {
        u55 u55Var = (u55) ((HashMap) this.d).remove(bp5Var);
        if (u55Var != null) {
            zd4 zd4Var = (zd4) this.b;
            zd4Var.getClass();
            String simpleName = u55.class.getSimpleName();
            f5f.g(simpleName, "Listener type must not be empty");
            zd4Var.c(new qd6(u55Var, simpleName), 2418).continueWith(wq3.c, hm7.e);
        }
        u55 u55Var2 = new u55(bp5Var);
        ((HashMap) this.d).put(bp5Var, u55Var2);
        ((zd4) this.b).j(((w55) cp5Var).a, u55Var2, Looper.getMainLooper());
    }

    public final bo5 s() {
        HttpsURLConnection httpsURLConnection;
        x27.z();
        InputStream inputStream = null;
        String sb = null;
        inputStream = null;
        try {
            String q = q((String) this.c, (HashMap) this.b);
            String concat = "GET Request URL: ".concat(q);
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", concat, null);
            }
            httpsURLConnection = (HttpsURLConnection) new URL(q).openConnection();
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
                return new bo5(responseCode, sb);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            httpsURLConnection = null;
        }
    }

    public final String t() {
        String str = (String) this.c;
        int indexOf = str.indexOf(44);
        return indexOf < 0 ? str : str.substring(0, indexOf);
    }

    public final String toString() {
        int i = 0;
        switch (this.a) {
            case 0:
                return ((uo3) this.b).a + ":" + ((String) this.c);
            case 11:
                StringBuilder sb = new StringBuilder("id3v2tag[pos=");
                ka9 ka9Var = (ka9) this.b;
                sb.append(ka9Var.b);
                sb.append(", ");
                sb.append(ka9Var.e());
                sb.append(" left]");
                return sb.toString();
            case 14:
                return "JsonConfiguration(encodeDefaults=false, ignoreUnknownKeys=false, isLenient=false, allowStructuredMapKeys=false, prettyPrint=false, explicitNulls=true, prettyPrintIndent='" + ((String) this.c) + "', coerceInputValues=false, useArrayPolymorphism=false, classDiscriminator='" + ((String) this.b) + "', allowSpecialFloatingPointValues=false, useAlternativeNames=true, namingStrategy=null, decodeEnumsCaseInsensitive=false, allowTrailingComma=false, allowComments=false, classDiscriminatorMode=" + ((hk2) this.d) + ')';
            case 22:
                StringBuilder sb2 = new StringBuilder();
                ArrayList arrayList = (ArrayList) this.d;
                int size = arrayList.size();
                wl7 wl7Var = null;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    wl7 wl7Var2 = (wl7) obj;
                    if (wl7Var != null) {
                        sb2.append(",");
                    }
                    sb2.append(wl7Var2.toString());
                    wl7Var = wl7Var2;
                }
                return sb2.toString();
            case 23:
                StringBuilder sb3 = new StringBuilder(32);
                sb3.append((String) this.c);
                sb3.append('{');
                it4 it4Var = (it4) this.b;
                String str = "";
                while (true) {
                    it4Var = (it4) it4Var.c;
                    if (it4Var == null) {
                        sb3.append('}');
                        return sb3.toString();
                    }
                    Object obj2 = it4Var.b;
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
            case 29:
                return (String) this.c;
            default:
                return super.toString();
        }
    }

    public final so5 u(to5 to5Var) {
        InputStream inputStream;
        int i = to5Var.c;
        InputStream inputStream2 = (ka9) this.b;
        if (to5Var.d) {
            fj4 fj4Var = (fj4) this.d;
            byte[] bArr = new byte[i];
            int i2 = 0;
            while (i2 < i) {
                int read = ((r61) fj4Var.b).read(bArr, i2, i - i2);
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
        if (to5Var.f) {
            throw new qo5("Frame encryption is not supported");
        }
        if (to5Var.e) {
            i = to5Var.g;
            inputStream = new InflaterInputStream(inputStream2);
        } else {
            inputStream = inputStream2;
        }
        return new so5(inputStream, to5Var.b, i, (vo5) this.c, to5Var);
    }

    public final ByteBuffer v() {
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

    public final Paint w(float f, int i) {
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

    public final int x(fmc fmcVar) {
        ArrayList arrayList = (ArrayList) this.d;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            wl7 wl7Var = (wl7) obj;
            int i3 = wl7Var.d;
            fm7 fm7Var = wl7Var.a;
            int a = fm7Var.a(fmcVar);
            int i4 = a + 4;
            int ordinal = fm7Var.ordinal();
            if (ordinal != 1) {
                if (ordinal == 2) {
                    i4 = ((i3 / 2) * 11) + i4 + (i3 % 2 != 1 ? 0 : 6);
                } else if (ordinal == 4) {
                    i4 += wl7Var.a() << 3;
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
    public final boolean y() {
        sr5 sr5Var;
        if (((vy6) this.d).a("gcm.n.noui")) {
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
        String e = ((vy6) this.d).e("gcm.n.image");
        if (!TextUtils.isEmpty(e)) {
            try {
                sr5Var = new sr5(new URL(e));
            } catch (MalformedURLException unused) {
                Log.w("FirebaseMessaging", "Not downloading image, bad URL: " + e);
            }
            if (sr5Var != null) {
                ExecutorService executorService = (ExecutorService) this.b;
                TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                sr5Var.b = executorService.submit(new ti5(sr5Var, taskCompletionSource, (byte) 7));
                sr5Var.c = taskCompletionSource.getTask();
            }
            w27 a = fp2.a((FirebaseMessagingService) this.c, (vy6) this.d);
            ev7 ev7Var = (ev7) a.b;
            if (sr5Var != null) {
                try {
                    Task task = sr5Var.c;
                    f5f.h(task);
                    Bitmap bitmap = (Bitmap) Tasks.await(task, 5L, TimeUnit.SECONDS);
                    ev7Var.g(bitmap);
                    yu7 yu7Var = new yu7();
                    yu7Var.e = bitmap == null ? null : IconCompat.c(bitmap);
                    yu7Var.f = null;
                    yu7Var.g = true;
                    ev7Var.i(yu7Var);
                } catch (InterruptedException unused2) {
                    Log.w("FirebaseMessaging", "Interrupted while downloading image, showing notification without it");
                    sr5Var.close();
                    Thread.currentThread().interrupt();
                } catch (ExecutionException e2) {
                    Log.w("FirebaseMessaging", "Failed to download image: " + e2.getCause());
                } catch (TimeoutException unused3) {
                    Log.w("FirebaseMessaging", "Failed to download image in time, showing notification without it");
                    sr5Var.close();
                }
            }
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Showing notification");
            }
            ((NotificationManager) ((FirebaseMessagingService) this.c).getSystemService("notification")).notify((String) a.c, 0, ((ev7) a.b).b());
            return true;
        }
        sr5Var = null;
        if (sr5Var != null) {
        }
        w27 a2 = fp2.a((FirebaseMessagingService) this.c, (vy6) this.d);
        ev7 ev7Var2 = (ev7) a2.b;
        if (sr5Var != null) {
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
        }
        ((NotificationManager) ((FirebaseMessagingService) this.c).getSystemService("notification")).notify((String) a2.c, 0, ((ev7) a2.b).b());
        return true;
    }

    public final boolean z() {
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

    @Override // gf8
    public final void F() {
    }

    @Override // fj9
    public final void f() {
    }

    @Override // uv5
    public final void g() {
    }

    @Override // fj9
    public final void j() {
    }

    @Override // uv5
    public final void n() {
    }

    @Override // rnc
    public final void onSeekFinished(nk nkVar) {
    }

    @Override // rnc
    public final void onSeekStarted(nk nkVar) {
    }

    @Override // rnc
    public final void onRenderedFirstFrame(nk nkVar) {
    }

    public /* synthetic */ wo3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
    }

    public /* synthetic */ wo3(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public wo3(byte b) {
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
                this.d = hk2.a;
                break;
            default:
                this.b = new zd0();
                this.c = null;
                this.d = null;
                break;
        }
    }

    public wo3(InputStream inputStream, long j, int i, vo5 vo5Var) {
        this.a = (byte) 11;
        ka9 ka9Var = new ka9(inputStream, j, i);
        this.b = ka9Var;
        this.d = new fj4((Object) ka9Var, (byte) 10);
        this.c = vo5Var;
    }

    public wo3(String str, HashMap hashMap) {
        this.a = (byte) 10;
        this.c = str;
        this.b = hashMap;
        this.d = new HashMap();
    }

    public wo3(String str, yl9[] yl9VarArr) {
        this.a = (byte) 29;
        System.currentTimeMillis();
        this.c = str;
        this.b = yl9VarArr;
        this.d = null;
    }

    public wo3(FirebaseMessagingService firebaseMessagingService, vy6 vy6Var, ExecutorService executorService) {
        this.a = (byte) 1;
        this.b = executorService;
        this.c = firebaseMessagingService;
        this.d = vy6Var;
    }

    public wo3(Runnable runnable) {
        this.a = (byte) 19;
        this.c = new CopyOnWriteArrayList();
        this.d = new HashMap();
        this.b = runnable;
    }

    public wo3(String str, byte b) {
        this.a = b;
        switch (b) {
            case 24:
                rr4 rr4Var = new rr4();
                rr4Var.r = tl7.n("video/mp2t");
                rr4Var.s = tl7.n(str);
                this.b = new sr4(rr4Var);
                break;
            default:
                it4 it4Var = new it4((byte) 11, false);
                this.b = it4Var;
                this.d = it4Var;
                this.c = str;
                break;
        }
    }

    public wo3(Signature signature) {
        this.a = (byte) 2;
        this.b = signature;
        this.c = null;
        this.d = null;
    }

    public wo3(Cipher cipher) {
        this.a = (byte) 2;
        this.c = cipher;
        this.b = null;
        this.d = null;
    }

    public wo3(Mac mac) {
        this.a = (byte) 2;
        this.d = mac;
        this.c = null;
        this.b = null;
    }

    public /* synthetic */ wo3(byte b, boolean z) {
        this.a = b;
    }

    public wo3(gu8 gu8Var, kgb kgbVar, Runnable[] runnableArr) {
        this.a = (byte) 25;
        this.d = gu8Var;
        this.b = kgbVar;
        this.c = runnableArr;
    }

    public wo3(w37 w37Var, x37 x37Var, t37 t37Var, d27 d27Var) {
        this.a = (byte) 18;
        this.d = w37Var;
        this.b = x37Var;
        this.c = d27Var;
    }
}
