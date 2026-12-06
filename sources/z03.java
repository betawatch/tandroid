// default package

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.ProfilingManager;
import android.os.ProfilingResult;
import android.os.ProfilingTrigger;
import android.os.StatFs;
import android.text.TextUtils;
import android.util.Base64;
import android.util.JsonReader;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import j$.util.Collection;
import j$.util.DesugarCollections;
import j$.util.Objects;
import j$.util.Optional;
import j$.util.stream.Collectors;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.io.StringReader;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NavigableSet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.function.Supplier;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class z03 {
    public static final u03 r = new u03((byte) 1);
    public static final Charset s = Charset.forName("UTF-8");
    public final Context a;
    public final t83 b;
    public final e27 c;
    public final ss2 d;
    public final f27 e;
    public final iq5 f;
    public final ng4 g;
    public final vr h;
    public final fj2 i;
    public final b13 j;
    public final gk k;
    public final v03 l;
    public final kha m;
    public i23 n;
    public final TaskCompletionSource o = new TaskCompletionSource();
    public final TaskCompletionSource p = new TaskCompletionSource();
    public final TaskCompletionSource q = new TaskCompletionSource();

    public z03(Context context, iq5 iq5Var, t83 t83Var, ng4 ng4Var, e27 e27Var, vr vrVar, ss2 ss2Var, fj2 fj2Var, kha khaVar, b13 b13Var, gk gkVar, v03 v03Var, f27 f27Var) {
        new AtomicBoolean(false);
        this.a = context;
        this.f = iq5Var;
        this.b = t83Var;
        this.g = ng4Var;
        this.c = e27Var;
        this.h = vrVar;
        this.d = ss2Var;
        this.i = fj2Var;
        this.j = b13Var;
        this.k = gkVar;
        this.l = v03Var;
        this.m = khaVar;
        this.e = f27Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:190:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x013f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v22, types: [int] */
    /* JADX WARN: Type inference failed for: r10v35 */
    /* JADX WARN: Type inference failed for: r32v0, types: [boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(boolean z, md1 md1Var, boolean z2) {
        ArrayList arrayList;
        int i;
        byte b;
        boolean z3;
        String str;
        boolean z4;
        String[] list;
        List list2;
        String str2;
        String processName;
        int i2;
        List list3;
        InputStream traceInputStream;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2;
        f27.u();
        ArrayList arrayList2 = new ArrayList(this.m.b.d());
        if (arrayList2.size() <= z) {
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "No open sessions to be closed.", null);
                return;
            }
            return;
        }
        final String str3 = (String) arrayList2.get(z == true ? 1 : 0);
        if (z2 && md1Var.c().b.b) {
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 30) {
                List<ApplicationExitInfo> historicalProcessExitReasons = ((ActivityManager) this.a.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
                if (historicalProcessExitReasons.size() != 0) {
                    ng4 ng4Var = this.g;
                    fj2 fj2Var = new fj2(ng4Var);
                    fj2Var.c = fj2.f;
                    if (str3 != null) {
                        fj2Var.c = new r79(ng4Var.b(str3, "userlog"));
                    }
                    ng4 ng4Var2 = this.g;
                    f27 f27Var = this.e;
                    nk7 nk7Var = new nk7(ng4Var2);
                    i = 8;
                    ss2 ss2Var = new ss2(str3, ng4Var2, f27Var);
                    b = 4;
                    ((g26) ((AtomicMarkableReference) ((dl4) ss2Var.d).b).getReference()).d(nk7Var.c(str3, false));
                    ((g26) ((AtomicMarkableReference) ((dl4) ss2Var.e).b).getReference()).d(nk7Var.c(str3, true));
                    ((AtomicMarkableReference) ss2Var.h).set(nk7Var.d(str3), false);
                    kj2 kj2Var = (kj2) ss2Var.f;
                    File b2 = ng4Var2.b(str3, "rollouts-state");
                    if (!b2.exists() || b2.length() == 0) {
                        nk7.g(b2, "The file has a length of zero for session: " + str3);
                        list2 = Collections.EMPTY_LIST;
                    } else {
                        try {
                            fileInputStream2 = new FileInputStream(b2);
                            try {
                                try {
                                    list2 = nk7.b(dp2.l(fileInputStream2));
                                    String str4 = "Loaded rollouts state:\n" + list2 + "\nfor session " + str3;
                                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                        Log.d("FirebaseCrashlytics", str4, null);
                                    }
                                    dp2.b(fileInputStream2, "Failed to close rollouts state file.");
                                } catch (Exception e) {
                                    e = e;
                                    Log.w("FirebaseCrashlytics", "Error deserializing rollouts state.", e);
                                    nk7.f(b2);
                                    dp2.b(fileInputStream2, "Failed to close rollouts state file.");
                                    list2 = Collections.EMPTY_LIST;
                                    synchronized (kj2Var) {
                                    }
                                }
                            } catch (Throwable th) {
                                th = th;
                                fileInputStream = fileInputStream2;
                                dp2.b(fileInputStream, "Failed to close rollouts state file.");
                                throw th;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            fileInputStream2 = null;
                        } catch (Throwable th2) {
                            th = th2;
                            fileInputStream = null;
                            dp2.b(fileInputStream, "Failed to close rollouts state file.");
                            throw th;
                        }
                    }
                    synchronized (kj2Var) {
                        kj2Var.b.clear();
                        if (list2.size() > 128) {
                            Log.w("FirebaseCrashlytics", "Ignored 0 entries when adding rollout assignments. Maximum allowable: 128", null);
                            kj2Var.b.addAll(list2.subList(0, 128));
                        } else {
                            kj2Var.b.addAll(list2);
                        }
                    }
                    kha khaVar = this.m;
                    ApplicationExitInfo e3 = khaVar.e(str3, historicalProcessExitReasons, new sh((byte) 6));
                    if (e3 == null) {
                        String i4 = f10.i("No relevant ApplicationExitInfo occurred during session: ", str3);
                        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                            Log.v("FirebaseCrashlytics", i4, null);
                        }
                        arrayList = arrayList2;
                    } else {
                        e23 e23Var = khaVar.a;
                        try {
                            traceInputStream = e3.getTraceInputStream();
                        } catch (IOException e4) {
                            Log.w("FirebaseCrashlytics", "Could not get input trace in application exit info: " + e3.toString() + " Error: " + e4, null);
                        }
                        if (traceInputStream != null) {
                            str2 = kha.c(traceInputStream);
                            h90 h90Var = new h90();
                            h90Var.d = e3.getImportance();
                            h90Var.j = (byte) (h90Var.j | 4);
                            processName = e3.getProcessName();
                            if (processName != null) {
                                i8d.i("Null processName");
                                return;
                            }
                            h90Var.b = processName;
                            h90Var.c = e3.getReason();
                            h90Var.j = (byte) (h90Var.j | 2);
                            h90Var.g = e3.getTimestamp();
                            h90Var.j = (byte) (h90Var.j | 32);
                            h90Var.a = e3.getPid();
                            h90Var.j = (byte) (h90Var.j | 1);
                            h90Var.e = e3.getPss();
                            h90Var.j = (byte) (h90Var.j | 8);
                            h90Var.f = e3.getRss();
                            h90Var.j = (byte) (h90Var.j | 16);
                            h90Var.h = str2;
                            i90 a = h90Var.a();
                            int i5 = e23Var.a.getResources().getConfiguration().orientation;
                            v90 v90Var = new v90();
                            v90Var.b = "anr";
                            long j = a.g;
                            v90Var.a = j;
                            v90Var.g = (byte) (v90Var.g | 1);
                            vr vrVar = e23Var.c;
                            if (!e23Var.e.c().b.c || vrVar.c.size() <= 0) {
                                arrayList = arrayList2;
                                i2 = i5;
                                list3 = null;
                            } else {
                                ArrayList arrayList3 = new ArrayList();
                                ArrayList arrayList4 = vrVar.c;
                                int size = arrayList4.size();
                                i2 = i5;
                                int i6 = 0;
                                while (i6 < size) {
                                    Object obj = arrayList4.get(i6);
                                    int i7 = i6 + 1;
                                    int i8 = size;
                                    h21 h21Var = (h21) obj;
                                    String str5 = h21Var.a;
                                    if (str5 == null) {
                                        i8d.i("Null libraryName");
                                        return;
                                    }
                                    ArrayList arrayList5 = arrayList4;
                                    String str6 = h21Var.b;
                                    if (str6 == null) {
                                        i8d.i("Null arch");
                                        return;
                                    }
                                    String str7 = h21Var.c;
                                    if (str7 == null) {
                                        i8d.i("Null buildId");
                                        return;
                                    }
                                    arrayList3.add(new j90(str6, str5, str7));
                                    size = i8;
                                    i6 = i7;
                                    arrayList4 = arrayList5;
                                    arrayList2 = arrayList2;
                                }
                                arrayList = arrayList2;
                                list3 = DesugarCollections.unmodifiableList(arrayList3);
                            }
                            h90 h90Var2 = new h90();
                            h90Var2.d = a.d;
                            byte b3 = (byte) (h90Var2.j | 4);
                            h90Var2.j = b3;
                            String str8 = a.b;
                            if (str8 == null) {
                                i8d.i("Null processName");
                                return;
                            }
                            h90Var2.b = str8;
                            h90Var2.c = a.c;
                            h90Var2.g = j;
                            h90Var2.a = a.a;
                            h90Var2.e = a.e;
                            h90Var2.f = a.f;
                            h90Var2.j = (byte) (((byte) (((byte) (((byte) (((byte) (b3 | 2)) | 32)) | 1)) | 8)) | 16);
                            h90Var2.h = a.h;
                            h90Var2.i = list3;
                            i90 a2 = h90Var2.a();
                            int i9 = a2.d;
                            Boolean valueOf = Boolean.valueOf(i9 != 100);
                            String str9 = a2.b;
                            int i10 = a2.a;
                            str9.getClass();
                            ji5 ji5Var = new ji5();
                            ji5Var.e = str9;
                            ji5Var.a = i10;
                            byte b4 = (byte) (ji5Var.d | 1);
                            ji5Var.b = i9;
                            ji5Var.c = false;
                            ji5Var.d = (byte) (((byte) (b4 | 2)) | 4);
                            ga0 a3 = ji5Var.a();
                            ca0 e5 = e23.e();
                            List a4 = e23Var.a();
                            if (a4 == null) {
                                i8d.i("Null binaries");
                                return;
                            }
                            v90Var.c = new y90(new z90(null, null, a2, null, e5, a4), null, null, valueOf, a3, null, i2);
                            v90Var.d = e23Var.b(i2);
                            w90 a5 = v90Var.a();
                            String i11 = f10.i("Persisting anr for session ", str3);
                            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                Log.d("FirebaseCrashlytics", i11, null);
                            }
                            khaVar.b.e(kha.b(kha.a(a5, fj2Var, ss2Var, Collections.EMPTY_MAP), ss2Var), str3, true);
                        }
                        str2 = null;
                        h90 h90Var3 = new h90();
                        h90Var3.d = e3.getImportance();
                        h90Var3.j = (byte) (h90Var3.j | 4);
                        processName = e3.getProcessName();
                        if (processName != null) {
                        }
                    }
                } else {
                    arrayList = arrayList2;
                    i = 8;
                    b = 4;
                    String i12 = f10.i("No ApplicationExitInfo available. Session: ", str3);
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", i12, null);
                    }
                }
            } else {
                arrayList = arrayList2;
                i = 8;
                b = 4;
                String k = to9.k(i3, "ANR feature enabled, but device is API ");
                if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                    Log.v("FirebaseCrashlytics", k, null);
                }
            }
        } else {
            arrayList = arrayList2;
            i = 8;
            b = 4;
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "ANR feature disabled.", null);
            }
        }
        if (z2 && this.j.c()) {
            String i13 = f10.i("Finalizing native report for session ", str3);
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", i13, null);
            }
            this.j.a().getClass();
            Log.w("FirebaseCrashlytics", "No minidump data found for session " + str3, null);
            Log.i("FirebaseCrashlytics", "No Tombstones data found for session " + str3, null);
            Log.w("FirebaseCrashlytics", "No native core present", null);
        }
        if (Build.VERSION.SDK_INT >= 37) {
            ActivityManager activityManager = (ActivityManager) this.a.getSystemService("activity");
            ng4 ng4Var3 = this.g;
            u03 u03Var = new u03((byte) 2);
            File file = new File((File) ng4Var3.d, str3);
            file.mkdirs();
            List list4 = (List) Collection.-EL.stream(ng4.g(file.listFiles(u03Var))).map(new c10(b)).filter(new sh((byte) 3)).collect(Collectors.toList());
            final List<ApplicationExitInfo> historicalProcessExitReasons2 = activityManager.getHistoricalProcessExitReasons(null, 0, 0);
            final kha khaVar2 = this.m;
            Collection.-EL.stream(list4).findFirst().or(new Supplier() { // from class: jha
                @Override // java.util.function.Supplier
                public final Object get() {
                    return kha.this.e(str3, historicalProcessExitReasons2, new sh((byte) 7)) != null ? Optional.of(7) : Optional.empty();
                }
            }).ifPresent(new w03(khaVar2, str3, (byte) 3));
        }
        if (z != 0) {
            z3 = false;
            str = (String) arrayList.get(0);
        } else {
            z3 = false;
            this.l.b(null);
            str = null;
        }
        kha khaVar3 = this.m;
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        h23 h23Var = khaVar3.b;
        ng4 ng4Var4 = h23Var.b;
        ng4Var4.a(".com.google.firebase.crashlytics");
        ng4Var4.a(".com.google.firebase.crashlytics-ndk");
        if (!((String) ng4Var4.a).isEmpty()) {
            ng4Var4.a(".com.google.firebase.crashlytics.files.v1");
            final String str10 = ".com.google.firebase.crashlytics.files.v2" + File.pathSeparator;
            File file2 = (File) ng4Var4.b;
            if (file2.exists() && (list = file2.list(new FilenameFilter() { // from class: mg4
                @Override // java.io.FilenameFilter
                public final boolean accept(File file3, String str11) {
                    return str11.startsWith(str10);
                }
            })) != null) {
                int length = list.length;
                for (?? r10 = z3; r10 < length; r10++) {
                    ng4Var4.a(list[r10]);
                }
            }
        }
        NavigableSet<String> d = h23Var.d();
        if (str != null) {
            d.remove(str);
        }
        int i14 = i;
        if (d.size() > i14) {
            while (d.size() > i14) {
                String str11 = (String) d.last();
                String i15 = f10.i("Removing session over cap: ", str11);
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", i15, null);
                }
                ng4.f(new File((File) ng4Var4.d, str11));
                d.remove(str11);
            }
        }
        for (String str12 : d) {
            String i16 = f10.i("Finalizing report for session ", str12);
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", i16, null);
            }
            f23 f23Var = h23.g;
            u03 u03Var2 = h23.i;
            File file3 = new File((File) ng4Var4.d, str12);
            file3.mkdirs();
            List<File> g = ng4.g(file3.listFiles(u03Var2));
            if (g.isEmpty()) {
                String y = xg4.y("Session ", str12, " has no events.");
                if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                    Log.v("FirebaseCrashlytics", y, null);
                }
            } else {
                Collections.sort(g);
                ArrayList arrayList6 = new ArrayList();
                boolean z5 = z3;
                for (File file4 : g) {
                    try {
                        String f = h23.f(file4);
                        f23Var.getClass();
                        try {
                            JsonReader jsonReader = new JsonReader(new StringReader(f));
                            try {
                                w90 d2 = f23.d(jsonReader);
                                jsonReader.close();
                                arrayList6.add(h23Var.a(str12, d2));
                            } finally {
                            }
                        } catch (IllegalStateException e6) {
                            throw new IOException(e6);
                        }
                    } catch (IOException e7) {
                        Log.w("FirebaseCrashlytics", "Could not add event to report for " + file4, e7);
                    }
                    if (!z5) {
                        String name = file4.getName();
                        if (!name.startsWith("event") || !name.endsWith("_")) {
                            z4 = z3;
                            z5 = z4;
                        }
                    }
                    z4 = true;
                    z5 = z4;
                }
                if (arrayList6.isEmpty()) {
                    Log.w("FirebaseCrashlytics", "Could not parse event files for session " + str12, null);
                } else {
                    String d3 = new nk7(ng4Var4).d(str12);
                    String a6 = h23Var.d.a(str12);
                    File b5 = ng4Var4.b(str12, "report");
                    try {
                        String f2 = h23.f(b5);
                        f23Var.getClass();
                        f90 j2 = f23.j(f2);
                        e90 a7 = j2.a();
                        q90 q90Var = j2.k;
                        if (q90Var != null) {
                            p90 a8 = q90Var.a();
                            a8.e = Long.valueOf(currentTimeMillis);
                            a8.f = z5;
                            a8.m = (byte) (a8.m | 2);
                            if (d3 != null) {
                                a8.h = new qa0(d3);
                            }
                            a7.j = a8.a();
                        }
                        f90 a9 = a7.a();
                        e90 a10 = a9.a();
                        a10.g = a6;
                        q90 q90Var2 = a9.k;
                        if (q90Var2 != null) {
                            p90 a11 = q90Var2.a();
                            a11.c = a6;
                            a10.j = a11.a();
                        }
                        f90 a12 = a10.a();
                        q90 q90Var3 = a12.k;
                        if (q90Var3 == null) {
                            throw new IllegalStateException("Reports without sessions cannot have events added to them.");
                        }
                        e90 a13 = a12.a();
                        p90 a14 = q90Var3.a();
                        a14.k = arrayList6;
                        a13.j = a14.a();
                        f90 a15 = a13.a();
                        q90 q90Var4 = a15.k;
                        if (q90Var4 != null) {
                            String str13 = "appQualitySessionId: " + a6;
                            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                Log.d("FirebaseCrashlytics", str13, null);
                            }
                            h23.g(z5 ? new File((File) ng4Var4.f, q90Var4.b) : new File((File) ng4Var4.e, q90Var4.b), f23.a.z(a15));
                        }
                    } catch (IOException e8) {
                        Log.w("FirebaseCrashlytics", "Could not synthesize final report file for " + b5, e8);
                    }
                }
            }
            ng4.f(new File((File) ng4Var4.d, str12));
            z3 = false;
        }
        j40 j40Var = h23Var.c.c().a;
        ArrayList c = h23Var.c();
        int size2 = c.size();
        if (size2 > 4) {
            Iterator it = c.subList(4, size2).iterator();
            while (it.hasNext()) {
                ((File) it.next()).delete();
            }
        }
    }

    public final void b(String str, Boolean bool) {
        String str2;
        String str3;
        String str4;
        String str5;
        int i;
        Integer num;
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        String i2 = f10.i("Opening a new session with ID ", str);
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", i2, null);
        }
        Locale locale = Locale.US;
        iq5 iq5Var = this.f;
        vr vrVar = this.h;
        sb0 sb0Var = new sb0(iq5Var.c, vrVar.f, vrVar.g, iq5Var.c().a, gu2.f(vrVar.d != null ? 4 : 1), vrVar.h);
        String str6 = Build.VERSION.RELEASE;
        String str7 = Build.VERSION.CODENAME;
        ub0 ub0Var = new ub0(dp2.i());
        Context context = this.a;
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        long blockCount = statFs.getBlockCount() * statFs.getBlockSize();
        bp2 bp2Var = bp2.a;
        String str8 = Build.CPU_ABI;
        if (!TextUtils.isEmpty(str8)) {
            bp2 bp2Var2 = (bp2) bp2.b.get(str8.toLowerCase(locale));
            if (bp2Var2 != null) {
                bp2Var = bp2Var2;
            }
        } else if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "Architecture#getValue()::Build.CPU_ABI returned null or empty", null);
        }
        int ordinal = bp2Var.ordinal();
        String str9 = Build.MODEL;
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        long a = dp2.a(context);
        boolean h = dp2.h();
        int d = dp2.d();
        String str10 = Build.MANUFACTURER;
        String str11 = Build.PRODUCT;
        this.j.d(str, currentTimeMillis, new rb0(sb0Var, ub0Var, new tb0(ordinal, availableProcessors, d, a, blockCount, h)));
        if (!bool.booleanValue() || str == null) {
            str2 = str7;
            str3 = str10;
            str4 = str11;
            str5 = str9;
            i = 4;
        } else {
            ss2 ss2Var = this.d;
            synchronized (((String) ss2Var.c)) {
                ss2Var.c = str;
                str4 = str11;
                str5 = str9;
                str2 = str7;
                str3 = str10;
                i = 4;
                ((j23) ((f27) ss2Var.b).c).a(new zza((Object) ss2Var, (Object) str, (Object) ((g26) ((AtomicMarkableReference) ((dl4) ss2Var.d).b).getReference()).a(), (Object) ((kj2) ss2Var.f).g(), (byte) 22));
            }
        }
        fj2 fj2Var = this.i;
        ((jf4) fj2Var.c).a();
        fj2Var.c = fj2.f;
        if (str != null) {
            fj2Var.c = new r79(((ng4) fj2Var.b).b(str, "userlog"));
        }
        this.l.b(str);
        kha khaVar = this.m;
        e23 e23Var = khaVar.a;
        Charset charset = d23.a;
        e90 e90Var = new e90();
        e90Var.a = "20.1.1";
        vr vrVar2 = e23Var.c;
        String str12 = vrVar2.a;
        if (str12 == null) {
            i8d.i("Null gmpAppId");
            return;
        }
        e90Var.b = str12;
        iq5 iq5Var2 = e23Var.b;
        String str13 = iq5Var2.c().a;
        if (str13 == null) {
            i8d.i("Null installationUuid");
            return;
        }
        e90Var.d = str13;
        e90Var.e = iq5Var2.c().b;
        e90Var.f = iq5Var2.c().c;
        String str14 = vrVar2.f;
        if (str14 == null) {
            i8d.i("Null buildVersion");
            return;
        }
        e90Var.h = str14;
        String str15 = vrVar2.g;
        if (str15 == null) {
            i8d.i("Null displayVersion");
            return;
        }
        e90Var.i = str15;
        e90Var.c = i;
        e90Var.m = (byte) (e90Var.m | 1);
        p90 p90Var = new p90();
        p90Var.f = false;
        byte b = (byte) (p90Var.m | 2);
        p90Var.d = currentTimeMillis;
        p90Var.m = (byte) (b | 1);
        if (str == null) {
            i8d.i("Null identifier");
            return;
        }
        p90Var.b = str;
        String str16 = e23.g;
        if (str16 == null) {
            i8d.i("Null generator");
            return;
        }
        p90Var.a = str16;
        String str17 = iq5Var2.c;
        if (str17 == null) {
            i8d.i("Null identifier");
            return;
        }
        fj2 fj2Var2 = vrVar2.h;
        String str18 = iq5Var2.c().a;
        j5 j5Var = (j5) fj2Var2.c;
        if (j5Var == null) {
            j5Var = new j5(fj2Var2);
            fj2Var2.c = j5Var;
        }
        j5 j5Var2 = j5Var;
        String str19 = j5Var.b;
        if (j5Var2 == null) {
            j5Var2 = new j5(fj2Var2);
            fj2Var2.c = j5Var2;
        }
        p90Var.g = new r90(str17, str14, str15, str18, str19, j5Var2.c);
        oa0 oa0Var = new oa0();
        oa0Var.a = 3;
        oa0Var.e = (byte) (oa0Var.e | 1);
        if (str6 == null) {
            i8d.i("Null version");
            return;
        }
        oa0Var.b = str6;
        if (str2 == null) {
            i8d.i("Null buildVersion");
            return;
        }
        oa0Var.c = str2;
        oa0Var.d = dp2.i();
        oa0Var.e = (byte) (oa0Var.e | 2);
        p90Var.i = oa0Var.a();
        StatFs statFs2 = new StatFs(Environment.getDataDirectory().getPath());
        int i3 = 7;
        if (!TextUtils.isEmpty(str8) && (num = (Integer) e23.f.get(str8.toLowerCase(locale))) != null) {
            i3 = num.intValue();
        }
        int availableProcessors2 = Runtime.getRuntime().availableProcessors();
        long a2 = dp2.a(e23Var.a);
        long blockCount2 = statFs2.getBlockCount() * statFs2.getBlockSize();
        boolean h2 = dp2.h();
        int d2 = dp2.d();
        t90 t90Var = new t90();
        t90Var.a = i3;
        byte b2 = (byte) (t90Var.j | 1);
        t90Var.j = b2;
        if (str5 == null) {
            i8d.i("Null model");
            return;
        }
        t90Var.b = str5;
        t90Var.c = availableProcessors2;
        t90Var.d = a2;
        t90Var.e = blockCount2;
        t90Var.f = h2;
        t90Var.g = d2;
        t90Var.j = (byte) (((byte) (((byte) (((byte) (((byte) (b2 | 2)) | 4)) | 8)) | 16)) | 32);
        String str20 = str3;
        if (str20 == null) {
            i8d.i("Null manufacturer");
            return;
        }
        t90Var.h = str20;
        String str21 = str4;
        if (str21 == null) {
            i8d.i("Null modelClass");
            return;
        }
        t90Var.i = str21;
        p90Var.j = t90Var.a();
        p90Var.l = 3;
        p90Var.m = (byte) (p90Var.m | 4);
        e90Var.j = p90Var.a();
        f90 a3 = e90Var.a();
        ng4 ng4Var = khaVar.b.b;
        q90 q90Var = a3.k;
        if (q90Var == null) {
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Could not get session for report", null);
                return;
            }
            return;
        }
        String str22 = q90Var.b;
        try {
            h23.g.getClass();
            h23.g(ng4Var.b(str22, "report"), f23.a.z(a3));
            File b3 = ng4Var.b(str22, "start-time");
            long j = q90Var.d;
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(b3), h23.e);
            try {
                outputStreamWriter.write("");
                b3.setLastModified(j * 1000);
                outputStreamWriter.close();
            } finally {
            }
        } catch (IOException e) {
            String i4 = f10.i("Could not persist report for session ", str22);
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", i4, e);
            }
        }
    }

    public final void c(String str) {
        ExecutorService executorService = ((j23) this.e.c).a;
        ProfilingManager profilingManager = (ProfilingManager) this.a.getSystemService(ProfilingManager.class);
        byte b = 0;
        Object[] objArr = {new ProfilingTrigger.Builder(7).build(), new ProfilingTrigger.Builder(8).build()};
        ArrayList arrayList = new ArrayList(2);
        for (int i = 0; i < 2; i++) {
            Object obj = objArr[i];
            Objects.requireNonNull(obj);
            arrayList.add(obj);
        }
        profilingManager.addProfilingTriggers(DesugarCollections.unmodifiableList(arrayList));
        profilingManager.registerForAllProfilingResults(executorService, new w03(this, str, b));
    }

    public final boolean d(md1 md1Var) {
        f27.u();
        i23 i23Var = this.n;
        boolean z = i23Var != null && i23Var.e.get();
        fje fjeVar = fje.b;
        if (z) {
            fjeVar.l("Skipping session finalization because a crash has already occurred.", null);
            return false;
        }
        fjeVar.k("Finalizing previously open sessions.");
        try {
            a(true, md1Var, true);
            fjeVar.k("Closed all previously open sessions.");
            return true;
        } catch (Exception e) {
            Log.e("FirebaseCrashlytics", "Unable to finalize previously open sessions.", e);
            return false;
        }
    }

    public final String e() {
        NavigableSet d = this.m.b.d();
        if (d.isEmpty()) {
            return null;
        }
        return (String) d.first();
    }

    public final String f() {
        InputStream resourceAsStream;
        Context context = this.a;
        int e = dp2.e(context, "com.google.firebase.crashlytics.version_control_info", "string");
        String string = e == 0 ? null : context.getResources().getString(e);
        if (string != null) {
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Read version control info from string resource", null);
            }
            return Base64.encodeToString(string.getBytes(s), 0);
        }
        ClassLoader classLoader = z03.class.getClassLoader();
        if (classLoader == null) {
            Log.w("FirebaseCrashlytics", "Couldn't get Class Loader", null);
            resourceAsStream = null;
        } else {
            resourceAsStream = classLoader.getResourceAsStream("META-INF/version-control-info.textproto");
        }
        if (resourceAsStream == null) {
            if (resourceAsStream != null) {
                resourceAsStream.close();
            }
            Log.i("FirebaseCrashlytics", "No version control information found", null);
            return null;
        }
        try {
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Read version control info from file", null);
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int read = resourceAsStream.read(bArr);
                    if (read == -1) {
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        byteArrayOutputStream.close();
                        String encodeToString = Base64.encodeToString(byteArray, 0);
                        resourceAsStream.close();
                        return encodeToString;
                    }
                    byteArrayOutputStream.write(bArr, 0, read);
                }
            } finally {
            }
        } catch (Throwable th) {
            try {
                resourceAsStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final void g(String str, ProfilingResult profilingResult) {
        int triggerType = profilingResult.getTriggerType();
        String str2 = triggerType == 8 ? "trigger-type-anomaly" : triggerType == 7 ? "trigger-type-oom" : "trigger-type-unknown";
        try {
            if (this.g.b(str, str2).createNewFile()) {
                return;
            }
            String str3 = "Trigger file " + str2 + " exists for session: " + str;
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str3, null);
            }
        } catch (IOException unused) {
            Log.e("FirebaseCrashlytics", "Unable to touch trigger file ".concat(str2), null);
        }
    }

    public final Task h() {
        Task call;
        ArrayList arrayList = new ArrayList();
        for (File file : ng4.g(((File) this.g.c).listFiles(r))) {
            try {
                long parseLong = Long.parseLong(file.getName().substring(3));
                try {
                    Class.forName("com.google.firebase.crash.FirebaseCrash");
                    Log.w("FirebaseCrashlytics", "Skipping logging Crashlytics event to Firebase, FirebaseCrash exists", null);
                    call = Tasks.forResult(null);
                } catch (ClassNotFoundException unused) {
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", "Logging app exception event to Firebase Analytics", null);
                    }
                    call = Tasks.call(new ScheduledThreadPoolExecutor(1), new y03(this, parseLong));
                }
                arrayList.add(call);
            } catch (NumberFormatException unused2) {
                Log.w("FirebaseCrashlytics", "Could not parse app exception timestamp from file " + file.getName(), null);
            }
            file.delete();
        }
        return Tasks.whenAll(arrayList);
    }

    public final void i() {
        try {
            String f = f();
            if (f != null) {
                try {
                    ((dl4) this.d.e).H("com.crashlytics.version-control-info", f);
                } catch (IllegalArgumentException e) {
                    Context context = this.a;
                    if (context != null) {
                        if ((context.getApplicationInfo().flags & 2) != 0) {
                            throw e;
                        }
                    }
                    Log.e("FirebaseCrashlytics", "Attempting to set custom attribute with null key, ignoring.", null);
                }
                Log.i("FirebaseCrashlytics", "Saved version control info", null);
            }
        } catch (IOException e2) {
            Log.w("FirebaseCrashlytics", "Unable to save version control info", e2);
        }
    }

    public final void j(Task task) {
        Task task2;
        Task c;
        TaskCompletionSource taskCompletionSource = this.o;
        ng4 ng4Var = this.m.b.b;
        if (ng4.g(((File) ng4Var.e).listFiles()).isEmpty() && ng4.g(((File) ng4Var.f).listFiles()).isEmpty() && ng4.g(((File) ng4Var.h).listFiles()).isEmpty()) {
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "No crash reports are available to be sent.", null);
            }
            taskCompletionSource.trySetResult(Boolean.FALSE);
            return;
        }
        fje fjeVar = fje.b;
        fjeVar.k("Crash reports are available to be sent.");
        t83 t83Var = this.b;
        if (t83Var.a()) {
            fjeVar.g("Automatic data collection is enabled. Allowing upload.");
            taskCompletionSource.trySetResult(Boolean.FALSE);
            c = Tasks.forResult(Boolean.TRUE);
        } else {
            fjeVar.g("Automatic data collection is disabled.");
            fjeVar.k("Notifying that unsent reports are available.");
            taskCompletionSource.trySetResult(Boolean.TRUE);
            synchronized (t83Var.c) {
                task2 = t83Var.d.getTask();
            }
            Task onSuccessTask = task2.onSuccessTask(new ol7((byte) 16));
            fjeVar.g("Waiting for send/deleteUnsentReports to be called.");
            c = dw5.c(onSuccessTask, this.p.getTask());
        }
        c.onSuccessTask((j23) this.e.b, new fj2(this, task, false, (byte) 17));
    }
}
