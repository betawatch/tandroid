// default package

import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.File;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class vd1 {
    public static final String[] o = {"34", "37"};
    public static final String[] p = {"60", "62", "64", "65"};
    public static final String[] q = {"35"};
    public static final String[] r = {"300", "301", "302", "303", "304", "305", "309", "36", "38", "39"};
    public static final String[] s = {"4"};
    public static final String[] t = {"2221", "2222", "2223", "2224", "2225", "2226", "2227", "2228", "2229", "223", "224", "225", "226", "227", "228", "229", "23", "24", "25", "26", "270", "271", "2720", "50", "51", "52", "53", "54", "55"};
    public final Object a;
    public final Object b;
    public final Object c;
    public Object d;
    public Object e;
    public Object f;
    public final Object g;
    public final Object h;
    public final Object i;
    public Object j;
    public Object k;
    public final Object l;
    public final Object m;
    public final Object n;

    public vd1(String str, Integer num, Integer num2, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15) {
        this.a = sbi.e(str == null ? null : str.trim().replaceAll("\\s+|-", ""));
        this.m = num;
        this.n = num2;
        this.b = sbi.e(str2);
        this.c = sbi.e(str3);
        this.d = sbi.e(str4);
        this.e = sbi.e(str5);
        this.f = sbi.e(str6);
        this.g = sbi.e(str7);
        this.h = sbi.e(str8);
        this.i = sbi.e(str9);
        this.k = sbi.a(str10) == null ? c() : str10;
        this.j = sbi.e(str11) == null ? d() : str11;
        sbi.e(str12);
        sbi.b(str13);
        sbi.e(str14);
        this.l = sbi.e(str15);
    }

    public final void a(e09 e09Var) {
        yy6.s();
        yy6.s();
        ((yg2) this.d).j();
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "Initialization marker file was created.", null);
        }
        try {
            try {
                ((al) this.i).a(new an2((byte) 6));
                ((fy2) this.f).i();
            } catch (Exception e) {
                Log.e("FirebaseCrashlytics", "Crashlytics encountered a problem during asynchronous initialization.", e);
            }
            if (!e09Var.c().b.a) {
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", "Collection of crash reports disabled in Crashlytics settings.", null);
                }
                throw new RuntimeException("Collection of crash reports disabled in Crashlytics settings.");
            }
            if (!((fy2) this.f).d(e09Var)) {
                Log.w("FirebaseCrashlytics", "Previous sessions could not be finalized.", null);
            }
            ((fy2) this.f).j(((TaskCompletionSource) ((AtomicReference) e09Var.h).get()).getTask());
        } finally {
            e();
        }
    }

    public final void b(e09 e09Var) {
        Future<?> submit = ((pz2) ((yy6) this.n).b).a.submit(new gy2(this, e09Var, (byte) 1));
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Crashlytics detected incomplete initialization on previous app launch. Will initialize synchronously.", null);
        }
        try {
            submit.get(3L, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            Log.e("FirebaseCrashlytics", "Crashlytics was interrupted during initialization.", e);
            Thread.currentThread().interrupt();
        } catch (ExecutionException e2) {
            Log.e("FirebaseCrashlytics", "Crashlytics encountered a problem during initialization.", e2);
        } catch (TimeoutException e3) {
            Log.e("FirebaseCrashlytics", "Crashlytics timed out during initialization.", e3);
        }
    }

    public final String c() {
        String str = (String) this.a;
        if (sbi.d((String) this.k) && !sbi.d(str)) {
            this.k = sbi.c(str, o) ? "American Express" : sbi.c(str, p) ? "Discover" : sbi.c(str, q) ? "JCB" : sbi.c(str, r) ? "Diners Club" : sbi.c(str, s) ? "Visa" : sbi.c(str, t) ? "MasterCard" : "Unknown";
        }
        return (String) this.k;
    }

    public final String d() {
        String str = (String) this.a;
        if (!sbi.d((String) this.j)) {
            return (String) this.j;
        }
        if (str == null || str.length() <= 4) {
            return null;
        }
        String substring = str.substring(str.length() - 4, str.length());
        this.j = substring;
        return substring;
    }

    public final void e() {
        yy6.s();
        try {
            yg2 yg2Var = (yg2) this.d;
            ee4 ee4Var = (ee4) yg2Var.c;
            if (new File((File) ee4Var.c, (String) yg2Var.b).delete()) {
                return;
            }
            Log.w("FirebaseCrashlytics", "Initialization marker file was not properly removed.", null);
        } catch (Exception e) {
            Log.e("FirebaseCrashlytics", "Problem encountered deleting Crashlytics initialization marker.", e);
        }
    }

    public vd1(xi4 xi4Var, jn5 jn5Var, hy2 hy2Var, x53 x53Var, al alVar, al alVar2, ee4 ee4Var, by2 by2Var, mq6 mq6Var, yy6 yy6Var) {
        this.b = x53Var;
        xi4Var.a();
        this.a = xi4Var.a;
        this.g = jn5Var;
        this.l = hy2Var;
        this.i = alVar;
        this.j = alVar2;
        this.h = ee4Var;
        this.k = by2Var;
        this.m = mq6Var;
        this.n = yy6Var;
        System.currentTimeMillis();
        this.c = new cu3((byte) 24);
    }
}
