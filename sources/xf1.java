// default package

import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.File;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class xf1 {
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

    public xf1(String str, Integer num, Integer num2, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15) {
        this.a = a6h.e(str == null ? null : str.trim().replaceAll("\\s+|-", ""));
        this.m = num;
        this.n = num2;
        this.b = a6h.e(str2);
        this.c = a6h.e(str3);
        this.d = a6h.e(str4);
        this.e = a6h.e(str5);
        this.f = a6h.e(str6);
        this.g = a6h.e(str7);
        this.h = a6h.e(str8);
        this.i = a6h.e(str9);
        this.k = a6h.a(str10) == null ? c() : str10;
        this.j = a6h.e(str11) == null ? d() : str11;
        a6h.e(str12);
        a6h.b(str13);
        a6h.e(str14);
        this.l = a6h.e(str15);
    }

    public final void a(ef1 ef1Var) {
        fa7.t();
        fa7.t();
        ((ea7) this.d).c();
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "Initialization marker file was created.", null);
        }
        try {
            try {
                ((ll) this.i).a(new xr2((byte) 6));
                ((m33) this.f).i();
            } catch (Exception e) {
                Log.e("FirebaseCrashlytics", "Crashlytics encountered a problem during asynchronous initialization.", e);
            }
            if (!ef1Var.c().b.a) {
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", "Collection of crash reports disabled in Crashlytics settings.", null);
                }
                throw new RuntimeException("Collection of crash reports disabled in Crashlytics settings.");
            }
            if (!((m33) this.f).d(ef1Var)) {
                Log.w("FirebaseCrashlytics", "Previous sessions could not be finalized.", null);
            }
            ((m33) this.f).j(((TaskCompletionSource) ((AtomicReference) ef1Var.h).get()).getTask());
        } finally {
            e();
        }
    }

    public final void b(ef1 ef1Var) {
        Future<?> submit = ((x43) ((fa7) this.n).b).a.submit(new n33(this, ef1Var, (byte) 1));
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
        if (a6h.d((String) this.k) && !a6h.d(str)) {
            this.k = a6h.c(str, o) ? "American Express" : a6h.c(str, p) ? "Discover" : a6h.c(str, q) ? "JCB" : a6h.c(str, r) ? "Diners Club" : a6h.c(str, s) ? "Visa" : a6h.c(str, t) ? "MasterCard" : "Unknown";
        }
        return (String) this.k;
    }

    public final String d() {
        String str = (String) this.a;
        if (!a6h.d((String) this.j)) {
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
        fa7.t();
        try {
            ea7 ea7Var = (ea7) this.d;
            sl4 sl4Var = (sl4) ea7Var.c;
            if (new File((File) sl4Var.c, (String) ea7Var.b).delete()) {
                return;
            }
            Log.w("FirebaseCrashlytics", "Initialization marker file was not properly removed.", null);
        } catch (Exception e) {
            Log.e("FirebaseCrashlytics", "Problem encountered deleting Crashlytics initialization marker.", e);
        }
    }

    public xf1(xq4 xq4Var, zx5 zx5Var, p33 p33Var, lb3 lb3Var, ll llVar, ll llVar2, sl4 sl4Var, i33 i33Var, qr8 qr8Var, fa7 fa7Var) {
        this.b = lb3Var;
        xq4Var.a();
        this.a = xq4Var.a;
        this.g = zx5Var;
        this.l = p33Var;
        this.i = llVar;
        this.j = llVar2;
        this.h = sl4Var;
        this.k = i33Var;
        this.m = qr8Var;
        this.n = fa7Var;
        System.currentTimeMillis();
        this.c = new si4((byte) 16);
    }
}
