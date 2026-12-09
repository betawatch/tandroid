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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class xo3 implements e59, ILocationServiceProvider, vv5, hw4, mi7, i6a, boc, pf8, oj9 {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;

    public xo3(hl4 hl4Var, omc omcVar, im7 im7Var) {
        sm7 sm7Var;
        int i;
        int i2;
        this.a = (byte) 22;
        this.c = hl4Var;
        this.d = new ArrayList();
        im7 im7Var2 = im7Var;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            sm7Var = sm7.n;
            if (im7Var2 == null) {
                break;
            }
            int i5 = im7Var2.c;
            int i6 = i3 + im7Var2.d;
            im7 im7Var3 = im7Var2.e;
            int i7 = i4;
            sm7 sm7Var2 = im7Var2.a;
            boolean z = (sm7Var2 == sm7.h && im7Var3 == null && i5 != 0) || !(im7Var3 == null || i5 == im7Var3.c);
            i = z ? 1 : i7;
            if (im7Var3 == null || im7Var3.a != sm7Var2 || z) {
                ((ArrayList) this.d).add(0, new jm7(this, sm7Var2, im7Var2.b, i5, i6));
                i2 = 0;
            } else {
                i2 = i6;
            }
            if (z) {
                ((ArrayList) this.d).add(0, new jm7(this, sm7Var, im7Var2.b, im7Var2.c, 0));
            }
            i4 = i;
            im7Var2 = im7Var3;
            i3 = i2;
        }
        int i8 = i4;
        boolean z2 = hl4Var.a;
        b74 b74Var = (b74) hl4Var.d;
        if (z2) {
            jm7 jm7Var = (jm7) ((ArrayList) this.d).get(0);
            if (jm7Var != null && jm7Var.a != sm7Var && i8 != 0) {
                ((ArrayList) this.d).add(0, new jm7(this, sm7Var, 0, 0, 0));
            }
            ((ArrayList) this.d).add(((jm7) ((ArrayList) this.d).get(0)).a == sm7Var ? 1 : 0, new jm7(this, sm7.s, 0, 0, 0));
        }
        int i9 = omcVar.a;
        int i10 = 26;
        int F = js8.F(i9 <= 9 ? 1 : i9 <= 26 ? 2 : 3);
        if (F == 0) {
            i10 = 9;
        } else if (F != 1) {
            i = 27;
            i10 = 40;
        } else {
            i = 10;
        }
        int x = x(omcVar);
        while (i9 < i10 && !w54.d(x, omc.c(i9), b74Var)) {
            i9++;
        }
        while (i9 > i && w54.d(x, omc.c(i9 - 1), b74Var)) {
            i9--;
        }
        this.b = omc.c(i9);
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
            xo3 xo3Var = null;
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
                            xo3Var = new xo3((byte) 20, z2);
                            xo3Var.d = new ArrayList();
                            xo3Var.b = new ArrayList();
                            z3 = z3;
                        } else {
                            z3 = z3;
                            z3 = z3;
                            if (readLine.startsWith("END:VCARD") && xo3Var != null) {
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
                        if (strArr.length < 2 || xo3Var == null) {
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
                            xo3Var.c = strArr[1];
                            if (str3 != null && str3.equalsIgnoreCase("QUOTED-PRINTABLE") && (I = bm.I(bm.j1((String) xo3Var.c))) != null && I.length != 0) {
                                xo3Var.c = new String(I, str4);
                            }
                            xo3Var.c = ((String) xo3Var.c).replace(';', ' ');
                        } else {
                            ?? r17 = z2 ? 1 : 0;
                            if (strArr[r17].startsWith("TEL")) {
                                z = r17;
                                if (strArr[1].length() > 0) {
                                    ((ArrayList) xo3Var.b).add(strArr[1]);
                                    z = r17;
                                }
                            } else {
                                boolean startsWith = strArr[r17].startsWith("EMAIL");
                                z = r17;
                                if (startsWith) {
                                    String str5 = strArr[1];
                                    z = r17;
                                    if (str5.length() > 0) {
                                        ((ArrayList) xo3Var.d).add(str5);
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
                mf4.g(e, true);
            }
            if (!z3) {
                return null;
            }
            StringBuilder sb2 = new StringBuilder();
            for (int i3 = i2; i3 < ((ArrayList) xo3Var.b).size(); i3++) {
                if (sb2.length() > 0) {
                    sb2.append('\n');
                }
                String str6 = (String) ((ArrayList) xo3Var.b).get(i3);
                if (str6.contains("#") || str6.contains("*")) {
                    sb2.append(str6);
                } else {
                    sb2.append(ze8.g().f(str6));
                }
            }
            for (int i4 = i2; i4 < ((ArrayList) xo3Var.d).size(); i4++) {
                if (sb2.length() > 0) {
                    sb2.append('\n');
                }
                sb2.append(ze8.g().f((String) ((ArrayList) xo3Var.d).get(i4)));
            }
            if (!TextUtils.isEmpty((String) xo3Var.c)) {
                if (sb2.length() > 0) {
                    sb2.append('\n');
                }
                sb2.append((String) xo3Var.c);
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
            return bh4.y(str, "?", sb2);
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
            pb5.o();
            return null;
        }
        String str = (String) this.c;
        this.c = null;
        return str;
    }

    public final void D(fm9 fm9Var, Serializable serializable) {
        EnumMap enumMap = (EnumMap) this.d;
        if (enumMap == null) {
            enumMap = new EnumMap(fm9.class);
            this.d = enumMap;
        }
        enumMap.put((EnumMap) fm9Var, (fm9) serializable);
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
        su8 su8Var = bc0Var.c;
        adler32.update(allocate.putInt(tu8.a(su8Var)).array());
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
                        e2f.a(bc0Var, "JobInfoScheduler", "Upload for context %s is already scheduled. Returning...");
                        return;
                    }
                }
            }
        }
        Cursor rawQuery = ((a0a) this.c).a().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{str, String.valueOf(tu8.a(su8Var))});
        try {
            Long valueOf = rawQuery.moveToNext() ? Long.valueOf(rawQuery.getLong(0)) : 0L;
            rawQuery.close();
            long longValue = valueOf.longValue();
            JobInfo.Builder builder = new JobInfo.Builder(value, componentName);
            builder.setMinimumLatency(tb0Var.a(su8Var, longValue, i));
            Set set = ((ub0) tb0Var.b.get(su8Var)).c;
            Long l = valueOf;
            if (set.contains(b2a.a)) {
                builder.setRequiredNetworkType(2);
            } else {
                builder.setRequiredNetworkType(1);
            }
            if (set.contains(b2a.c)) {
                builder.setRequiresCharging(true);
            }
            if (set.contains(b2a.b)) {
                builder.setRequiresDeviceIdle(true);
            }
            PersistableBundle persistableBundle = new PersistableBundle();
            persistableBundle.putInt("attemptNumber", i);
            persistableBundle.putString("backendName", str);
            persistableBundle.putInt("priority", tu8.a(su8Var));
            if (bArr != null) {
                c = 0;
                persistableBundle.putString("extras", Base64.encodeToString(bArr, 0));
            } else {
                c = 0;
            }
            builder.setExtras(persistableBundle);
            Integer valueOf2 = Integer.valueOf(value);
            Long valueOf3 = Long.valueOf(tb0Var.a(su8Var, longValue, i));
            Integer valueOf4 = Integer.valueOf(i);
            Object[] objArr = new Object[5];
            objArr[c] = bc0Var;
            objArr[1] = valueOf2;
            objArr[2] = valueOf3;
            objArr[3] = l;
            objArr[4] = valueOf4;
            String c2 = e2f.c("JobInfoScheduler");
            if (Log.isLoggable(c2, 3)) {
                Log.d(c2, String.format("Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", objArr));
            }
            jobScheduler.schedule(builder.build());
        } catch (Throwable th) {
            rawQuery.close();
            throw th;
        }
    }

    @Override // mi7
    public final void a() {
        ((pr1) this.b).c(false);
        ((e) this.c).presentFragment(new kw1((Bundle) this.d));
    }

    @Override // i6a
    public final void b(z58 z58Var) {
        long d;
        ((i1c) this.c).getClass();
        String str = wkc.a;
        i1c i1cVar = (i1c) this.c;
        synchronized (i1cVar) {
            long j = i1cVar.c;
            d = j != -9223372036854775807L ? j + i1cVar.b : i1cVar.d();
        }
        long e = ((i1c) this.c).e();
        if (d == -9223372036854775807L || e == -9223372036854775807L) {
            return;
        }
        ur4 ur4Var = (ur4) this.b;
        if (e != ur4Var.y) {
            tr4 a = ur4Var.a();
            a.x = e;
            ur4 ur4Var2 = new ur4(a);
            this.b = ur4Var2;
            ((jac) this.d).g(ur4Var2);
        }
        int a2 = z58Var.a();
        ((jac) this.d).e(a2, z58Var);
        ((jac) this.d).a(d, 1, a2, 0, null);
    }

    @Override // i6a
    public final void c(i1c i1cVar, oa4 oa4Var, yec yecVar) {
        this.c = i1cVar;
        yecVar.a();
        yecVar.b();
        jac m0 = oa4Var.m0(yecVar.d, 5);
        this.d = m0;
        m0.g((ur4) this.b);
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final void checkLocationSettings(dp5 dp5Var, vv2 vv2Var) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(((w55) dp5Var).a);
        ae4 ae4Var = (ae4) this.c;
        jj6 jj6Var = new jj6(arrayList, false, false);
        ae4Var.getClass();
        isb b = jsb.b();
        b.a = new awd((Object) jj6Var, (byte) 0);
        b.d = (char) 2426;
        ae4Var.e(0, b.a()).addOnCompleteListener(new t55(vv2Var, (byte) 1));
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final boolean checkServices() {
        return b.b.hasServices();
    }

    @Override // oj9
    public final void d() {
        glc glcVar;
        boolean[] zArr = (boolean[]) this.b;
        byte b = 1;
        if (!zArr[0] && (glcVar = (glc) this.c) != null) {
            zArr[0] = true;
            glcVar.a(Boolean.TRUE);
        }
        bm.g3(new i((m41) this.d, b), 200L);
    }

    @Override // vv5
    public final Uri e() {
        return (Uri) this.b;
    }

    @Override // f59
    public final Object get() {
        Context context = (Context) ((bw5) this.b).a;
        tz2 tz2Var = (tz2) ((bw5) this.c).a;
        pha phaVar = (pha) ((e59) this.d).get();
        context.getClass();
        tz2Var.getClass();
        phaVar.getClass();
        return rm4.a(phaVar, new wl8((Object) new a2((Object) phaVar, (byte) 4), (byte) 8), vne.a(tz2Var), new qm4(context, (byte) 1));
    }

    @Override // vv5
    public final ClipDescription getDescription() {
        return (ClipDescription) this.c;
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final void getLastLocation(vv2 vv2Var) {
        ae4 ae4Var = (ae4) this.b;
        ae4Var.getClass();
        isb b = jsb.b();
        b.a = yje.d;
        b.d = (char) 2414;
        ae4Var.e(0, b.a()).addOnCompleteListener(new t55(vv2Var, (byte) 0));
    }

    @Override // vv5
    public final Uri h() {
        return (Uri) this.d;
    }

    @Override // pf8
    public final void i(ArrayList arrayList) {
        String str = !arrayList.isEmpty() ? ((pfa) arrayList.get(0)).c : null;
        if (str == null) {
            return;
        }
        Utilities.e.b(new nx8(str, (hlc) this.b, (e) this.c, (glc) this.d));
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final void init(Context context) {
        zo zoVar = ij6.a;
        zo zoVar2 = ae4.r;
        j55 j55Var = j55.c;
        vo voVar = wo.g;
        this.b = new ae4(context, zoVar2, voVar, j55Var);
        this.c = new ae4(context, zoVar2, voVar, j55Var);
    }

    @Override // hw4
    public final void k(Throwable th) {
        i47 i47Var = (i47) this.d;
        ot otVar = i47Var.h;
        j47 j47Var = (j47) this.b;
        i47Var.i.remove(j47Var);
    }

    @Override // vv5
    public final Object l() {
        return null;
    }

    @Override // mi7
    public final void m(boolean z) {
        ((pr1) this.b).c(false);
        ((e) this.c).presentFragment(new kw1((Bundle) this.d));
    }

    public final void o() {
        j37 j37Var = (j37) this.b;
        if (j37Var != null) {
            int i = ((e55) this.d).n.d;
            w27 w27Var = (w27) j37Var.b;
            w27Var.getClass();
            AudioAttributes.Builder builder = new AudioAttributes.Builder();
            builder.setLegacyStreamType(i);
            w27Var.a.setPlaybackToLocal(builder.build());
            this.c = null;
        }
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final dp5 onCreateLocationRequest() {
        LocationRequest locationRequest = new LocationRequest(dv7.m1, 3600000L, 600000L, 0L, Long.MAX_VALUE, Long.MAX_VALUE, ConnectionsManager.DEFAULT_DATACENTER_ID, 0.0f, true, 3600000L, 0, 0, null, false, new WorkSource(), null);
        w55 w55Var = new w55();
        w55Var.a = locationRequest;
        return w55Var;
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final ep5 onCreateLocationServicesAPI(Context context, ap5 ap5Var, final bp5 bp5Var) {
        List list;
        Context context2 = a.b;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        boolean z = false;
        ot otVar = new ot(0);
        ot otVar2 = new ot(0);
        Object obj = l55.d;
        ex5 ex5Var = jgd.a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Looper mainLooper = context2.getMainLooper();
        String packageName = context2.getPackageName();
        String name = context2.getClass().getName();
        zo zoVar = ij6.a;
        o5f.i(zoVar, "Api must not be null");
        ep5 ep5Var = null;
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
        arrayList.add(new v55(ap5Var));
        arrayList2.add(new o55() { // from class: s55
            @Override // o55
            public final void onConnectionFailed(bv2 bv2Var) {
                ej6 ej6Var = (ej6) bp5.this;
                if (ej6Var.M) {
                    return;
                }
                ej6Var.L = Boolean.FALSE;
                if (ej6Var.E) {
                    ej6Var.E = false;
                    ej6Var.p();
                }
            }
        });
        boolean z2 = true;
        o5f.a("must call addApi() to add at least one API", !otVar2.isEmpty());
        fta ftaVar = fta.a;
        zo zoVar2 = jgd.b;
        if (otVar2.containsKey(zoVar2)) {
            ftaVar = (fta) otVar2.get(zoVar2);
        }
        rg4 rg4Var = new rg4(hashSet, otVar, packageName, name, ftaVar);
        Map map = (Map) rg4Var.d;
        ot otVar3 = new ot(0);
        ot otVar4 = new ot(0);
        ArrayList arrayList3 = new ArrayList();
        Iterator it = ((mt) otVar2.keySet()).iterator();
        zo zoVar3 = null;
        while (true) {
            lt ltVar = (lt) it;
            if (!ltVar.hasNext()) {
                rg4 rg4Var2 = rg4Var;
                ot otVar5 = otVar3;
                ot otVar6 = otVar4;
                zo zoVar4 = zoVar3;
                ep5 ep5Var2 = ep5Var;
                Looper looper = mainLooper;
                if (zoVar4 != null) {
                    boolean equals = hashSet.equals(hashSet2);
                    String str = zoVar4.c;
                    if (!equals) {
                        bqb.d(bh4.y("Must not set scopes in GoogleApiClient.Builder when using ", str, ". Set account in GoogleSignInOptions.Builder instead."));
                        return ep5Var2;
                    }
                }
                ifd ifdVar = new ifd(context2, new ReentrantLock(), looper, rg4Var2, otVar5, arrayList, arrayList2, otVar6, ifd.f(otVar6.values(), true), arrayList3);
                Set set = p55.a;
                synchronized (set) {
                    set.add(ifdVar);
                }
                so4 so4Var = new so4((byte) 5, false);
                so4Var.b = ifdVar;
                return so4Var;
            }
            ep5 ep5Var3 = ep5Var;
            zo zoVar5 = (zo) ltVar.next();
            Object obj2 = otVar2.get(zoVar5);
            boolean z3 = map.get(zoVar5) != null ? z2 : z;
            otVar3.put(zoVar5, Boolean.valueOf(z3));
            ot otVar7 = otVar4;
            dhd dhdVar = new dhd(zoVar5, z3);
            arrayList3.add(dhdVar);
            Map map2 = map;
            rg4 rg4Var3 = rg4Var;
            Looper looper2 = mainLooper;
            zo zoVar6 = zoVar3;
            ot otVar8 = otVar3;
            ot otVar9 = otVar2;
            h55 a = zoVar5.a.a(context2, looper2, rg4Var3, obj2, dhdVar, dhdVar);
            otVar7.put(zoVar5.b, a);
            h55 h55Var = a;
            h55Var.getClass();
            if (!(h55Var instanceof whd)) {
                ep5Var = ep5Var3;
                mainLooper = looper2;
                rg4Var = rg4Var3;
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
                    bqb.d(j07.o(str2, " cannot be used with ", str3, new StringBuilder(str2.length() + 21 + str3.length())));
                    return ep5Var3;
                }
                mainLooper = looper2;
                rg4Var = rg4Var3;
                otVar4 = otVar7;
                zoVar3 = zoVar5;
                map = map2;
                otVar3 = otVar8;
                z = false;
                z2 = true;
                ep5Var = ep5Var3;
            }
            otVar2 = otVar9;
        }
    }

    @Override // boc
    public final void onError(doc docVar, Exception exc) {
        pib pibVar = ((pu8) this.d).O;
        if (pibVar != null) {
            pibVar.run();
        }
    }

    @Override // boc
    public final void onRenderedFirstFrame() {
        pgb pgbVar = (pgb) this.b;
        Runnable[] runnableArr = (Runnable[]) this.c;
        pu8 pu8Var = (pu8) this.d;
        w10 w10Var = pu8Var.I;
        if (w10Var != null && w10Var.g) {
            int i = pu8Var.f;
            int i2 = pu8Var.h;
            w10Var.d = true;
            w10Var.e = i;
            w10Var.f = i2;
            sx4 sx4Var = (sx4) w10Var.c;
            if (sx4Var != null) {
                sx4Var.a(Integer.valueOf(i), Integer.valueOf(w10Var.f));
            }
        }
        Runnable runnable = runnableArr[0];
        if (runnable == null) {
            cnc cncVar = pu8Var.n;
            if (cncVar != null) {
                if (w10Var == null || !w10Var.g) {
                    cncVar.animate().alpha(1.0f).setDuration(180L).withEndAction(new kk8(this, pgbVar, (byte) 10)).start();
                    return;
                }
                return;
            }
            return;
        }
        pu8Var.post(runnable);
        runnableArr[0] = null;
        Bitmap bitmap = pu8Var.a;
        if (bitmap != null) {
            bitmap.recycle();
            if (pgbVar.M0 == pu8Var.a) {
                pgbVar.M0 = null;
            }
            pu8Var.a = null;
            pu8Var.invalidate();
        }
    }

    @Override // boc
    public final void onStateChanged(boolean z, int i) {
        pu8 pu8Var = (pu8) this.d;
        doc docVar = pu8Var.e;
        if (docVar == null) {
            return;
        }
        boolean c0 = docVar.c0();
        ou8 ou8Var = pu8Var.L;
        if (c0) {
            bm.f3(ou8Var);
        } else {
            bm.r(ou8Var);
        }
    }

    @Override // hw4
    public final void onSuccess(Object obj) {
        n27 n27Var = (n27) obj;
        List list = (List) ((i47) this.d).i.remove((j47) this.b);
        if (((i47) this.d).j.i() || n27Var == null) {
            return;
        }
        j37 j37Var = ((i47) this.d).g;
        p27 p27Var = (p27) this.c;
        j37Var.d(p27Var.a, p27Var, n27Var.a, n27Var.b);
        q37 q37Var = ((i47) this.d).j;
        p27 p27Var2 = (p27) this.c;
        if (!q37Var.x || !q37.j(p27Var2)) {
            q37Var.e.getClass();
        }
        i47 i47Var = (i47) this.d;
        d1 d1Var = i47Var.m;
        p27 p27Var3 = (p27) this.c;
        long j = i47Var.t;
        d1Var.removeMessages(1001, p27Var3);
        d1Var.sendMessageDelayed(d1Var.obtainMessage(1001, p27Var3), j);
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                try {
                    ((h47) it.next()).a((p27) this.c);
                } catch (RemoteException e) {
                    ood.g("MediaSessionLegacyStub", "Exception in " + ((p27) this.c), e);
                }
            }
        }
    }

    @Override // boc
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // boc
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        ((pu8) this.d).h();
    }

    @Override // boc
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        pu8 pu8Var = (pu8) this.d;
        pgb pgbVar = (pgb) this.b;
        if (pgbVar != null) {
            ogb V = pu8Var.e.V(pgbVar.d1);
            pgbVar.d1 = V;
            cnc cncVar = pu8Var.n;
            if (cncVar != null) {
                cncVar.setHDRInfo(V);
            }
        }
        int i4 = (int) (i * f);
        pu8Var.f = i4;
        int i5 = (int) (i2 * f);
        pu8Var.h = i5;
        if (pgbVar != null && (pgbVar.k0 != i4 || pgbVar.l0 != i5)) {
            pgbVar.k0 = i4;
            pgbVar.l0 = i5;
            pgbVar.z();
        }
        pu8Var.a();
        cnc cncVar2 = pu8Var.n;
        if (cncVar2 != null) {
            int i6 = pu8Var.f;
            int i7 = pu8Var.h;
            cncVar2.d = i6;
            cncVar2.e = i7;
            dj4 dj4Var = cncVar2.b;
            if (dj4Var != null) {
                dj4Var.postRunnable(new aj4(dj4Var, i6, i7, (byte) 0));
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
    public final synchronized void removeLocationUpdates(cp5 cp5Var) {
        u55 u55Var = (u55) ((HashMap) this.d).remove(cp5Var);
        if (u55Var != null) {
            ae4 ae4Var = (ae4) this.b;
            ae4Var.getClass();
            String simpleName = u55.class.getSimpleName();
            o5f.g(simpleName, "Listener type must not be empty");
            ae4Var.c(new rd6(u55Var, simpleName), 2418).continueWith(xq3.c, um7.e);
        }
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final synchronized void requestLocationUpdates(dp5 dp5Var, cp5 cp5Var) {
        u55 u55Var = (u55) ((HashMap) this.d).remove(cp5Var);
        if (u55Var != null) {
            ae4 ae4Var = (ae4) this.b;
            ae4Var.getClass();
            String simpleName = u55.class.getSimpleName();
            o5f.g(simpleName, "Listener type must not be empty");
            ae4Var.c(new rd6(u55Var, simpleName), 2418).continueWith(xq3.c, um7.e);
        }
        u55 u55Var2 = new u55(cp5Var);
        ((HashMap) this.d).put(cp5Var, u55Var2);
        ((ae4) this.b).j(((w55) dp5Var).a, u55Var2, Looper.getMainLooper());
    }

    public final co5 s() {
        HttpsURLConnection httpsURLConnection;
        j37.y();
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
                return new co5(responseCode, sb);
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
                return ((vo3) this.b).a + ":" + ((String) this.c);
            case 11:
                StringBuilder sb = new StringBuilder("id3v2tag[pos=");
                ta9 ta9Var = (ta9) this.b;
                sb.append(ta9Var.b);
                sb.append(", ");
                sb.append(ta9Var.e());
                sb.append(" left]");
                return sb.toString();
            case 14:
                return "JsonConfiguration(encodeDefaults=false, ignoreUnknownKeys=false, isLenient=false, allowStructuredMapKeys=false, prettyPrint=false, explicitNulls=true, prettyPrintIndent='" + ((String) this.c) + "', coerceInputValues=false, useArrayPolymorphism=false, classDiscriminator='" + ((String) this.b) + "', allowSpecialFloatingPointValues=false, useAlternativeNames=true, namingStrategy=null, decodeEnumsCaseInsensitive=false, allowTrailingComma=false, allowComments=false, classDiscriminatorMode=" + ((hk2) this.d) + ')';
            case 22:
                StringBuilder sb2 = new StringBuilder();
                ArrayList arrayList = (ArrayList) this.d;
                int size = arrayList.size();
                jm7 jm7Var = null;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    jm7 jm7Var2 = (jm7) obj;
                    if (jm7Var != null) {
                        sb2.append(",");
                    }
                    sb2.append(jm7Var2.toString());
                    jm7Var = jm7Var2;
                }
                return sb2.toString();
            case 23:
                StringBuilder sb3 = new StringBuilder(32);
                sb3.append((String) this.c);
                sb3.append('{');
                kt4 kt4Var = (kt4) this.b;
                String str = "";
                while (true) {
                    kt4Var = (kt4) kt4Var.c;
                    if (kt4Var == null) {
                        sb3.append('}');
                        return sb3.toString();
                    }
                    Object obj2 = kt4Var.b;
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

    public final to5 u(uo5 uo5Var) {
        InputStream inputStream;
        int i = uo5Var.c;
        InputStream inputStream2 = (ta9) this.b;
        if (uo5Var.d) {
            so4 so4Var = (so4) this.d;
            byte[] bArr = new byte[i];
            int i2 = 0;
            while (i2 < i) {
                int read = ((r61) so4Var.b).read(bArr, i2, i - i2);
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
        if (uo5Var.f) {
            throw new ro5("Frame encryption is not supported");
        }
        if (uo5Var.e) {
            i = uo5Var.g;
            inputStream = new InflaterInputStream(inputStream2);
        } else {
            inputStream = inputStream2;
        }
        return new to5(inputStream, uo5Var.b, i, (wo5) this.c, uo5Var);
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

    public final int x(omc omcVar) {
        ArrayList arrayList = (ArrayList) this.d;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            jm7 jm7Var = (jm7) obj;
            int i3 = jm7Var.d;
            sm7 sm7Var = jm7Var.a;
            int a = sm7Var.a(omcVar);
            int i4 = a + 4;
            int ordinal = sm7Var.ordinal();
            if (ordinal != 1) {
                if (ordinal == 2) {
                    i4 = ((i3 / 2) * 11) + i4 + (i3 % 2 != 1 ? 0 : 6);
                } else if (ordinal == 4) {
                    i4 += jm7Var.a() << 3;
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
        tr5 tr5Var;
        if (((hz6) this.d).a("gcm.n.noui")) {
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
        String e = ((hz6) this.d).e("gcm.n.image");
        if (!TextUtils.isEmpty(e)) {
            try {
                tr5Var = new tr5(new URL(e));
            } catch (MalformedURLException unused) {
                Log.w("FirebaseMessaging", "Not downloading image, bad URL: " + e);
            }
            if (tr5Var != null) {
                ExecutorService executorService = (ExecutorService) this.b;
                TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                tr5Var.b = executorService.submit(new ui5(tr5Var, taskCompletionSource, (byte) 7));
                tr5Var.c = taskCompletionSource.getTask();
            }
            i37 a = fp2.a((FirebaseMessagingService) this.c, (hz6) this.d);
            qv7 qv7Var = (qv7) a.b;
            if (tr5Var != null) {
                try {
                    Task task = tr5Var.c;
                    o5f.h(task);
                    Bitmap bitmap = (Bitmap) Tasks.await(task, 5L, TimeUnit.SECONDS);
                    qv7Var.g(bitmap);
                    kv7 kv7Var = new kv7();
                    kv7Var.e = bitmap == null ? null : IconCompat.c(bitmap);
                    kv7Var.f = null;
                    kv7Var.g = true;
                    qv7Var.i(kv7Var);
                } catch (InterruptedException unused2) {
                    Log.w("FirebaseMessaging", "Interrupted while downloading image, showing notification without it");
                    tr5Var.close();
                    Thread.currentThread().interrupt();
                } catch (ExecutionException e2) {
                    Log.w("FirebaseMessaging", "Failed to download image: " + e2.getCause());
                } catch (TimeoutException unused3) {
                    Log.w("FirebaseMessaging", "Failed to download image in time, showing notification without it");
                    tr5Var.close();
                }
            }
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Showing notification");
            }
            ((NotificationManager) ((FirebaseMessagingService) this.c).getSystemService("notification")).notify((String) a.c, 0, ((qv7) a.b).b());
            return true;
        }
        tr5Var = null;
        if (tr5Var != null) {
        }
        i37 a2 = fp2.a((FirebaseMessagingService) this.c, (hz6) this.d);
        qv7 qv7Var2 = (qv7) a2.b;
        if (tr5Var != null) {
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
        }
        ((NotificationManager) ((FirebaseMessagingService) this.c).getSystemService("notification")).notify((String) a2.c, 0, ((qv7) a2.b).b());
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

    @Override // pf8
    public final void N() {
    }

    @Override // oj9
    public final void f() {
    }

    @Override // vv5
    public final void g() {
    }

    @Override // oj9
    public final void j() {
    }

    @Override // vv5
    public final void n() {
    }

    @Override // boc
    public final void onSeekFinished(ok okVar) {
    }

    @Override // boc
    public final void onSeekStarted(ok okVar) {
    }

    @Override // boc
    public final void onRenderedFirstFrame(ok okVar) {
    }

    public /* synthetic */ xo3(ViewGroup viewGroup, Object obj, Object obj2, byte b) {
        this.a = b;
        this.d = viewGroup;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ xo3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
    }

    public /* synthetic */ xo3(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public xo3(byte b) {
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

    public xo3(InputStream inputStream, long j, int i, wo5 wo5Var) {
        this.a = (byte) 11;
        ta9 ta9Var = new ta9(inputStream, j, i);
        this.b = ta9Var;
        this.d = new so4((Object) ta9Var, (byte) 8);
        this.c = wo5Var;
    }

    public xo3(String str, HashMap hashMap) {
        this.a = (byte) 10;
        this.c = str;
        this.b = hashMap;
        this.d = new HashMap();
    }

    public xo3(String str, gm9[] gm9VarArr) {
        this.a = (byte) 28;
        System.currentTimeMillis();
        this.c = str;
        this.b = gm9VarArr;
        this.d = null;
    }

    public xo3(FirebaseMessagingService firebaseMessagingService, hz6 hz6Var, ExecutorService executorService) {
        this.a = (byte) 1;
        this.b = executorService;
        this.c = firebaseMessagingService;
        this.d = hz6Var;
    }

    public xo3(Runnable runnable) {
        this.a = (byte) 19;
        this.c = new CopyOnWriteArrayList();
        this.d = new HashMap();
        this.b = runnable;
    }

    public xo3(String str, byte b) {
        this.a = b;
        switch (b) {
            case 24:
                tr4 tr4Var = new tr4();
                tr4Var.r = gm7.n("video/mp2t");
                tr4Var.s = gm7.n(str);
                this.b = new ur4(tr4Var);
                break;
            default:
                kt4 kt4Var = new kt4((byte) 11, false);
                this.b = kt4Var;
                this.d = kt4Var;
                this.c = str;
                break;
        }
    }

    public xo3(Signature signature) {
        this.a = (byte) 2;
        this.b = signature;
        this.c = null;
        this.d = null;
    }

    public xo3(Cipher cipher) {
        this.a = (byte) 2;
        this.c = cipher;
        this.b = null;
        this.d = null;
    }

    public xo3(Mac mac) {
        this.a = (byte) 2;
        this.d = mac;
        this.c = null;
        this.b = null;
    }

    public /* synthetic */ xo3(byte b, boolean z) {
        this.a = b;
    }

    public xo3(i47 i47Var, j47 j47Var, f47 f47Var, p27 p27Var) {
        this.a = (byte) 18;
        this.d = i47Var;
        this.b = j47Var;
        this.c = p27Var;
    }
}
