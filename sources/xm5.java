// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import com.google.android.gms.tasks.Tasks;
import j$.util.Objects;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class xm5 {
    public static final Pattern g = Pattern.compile("[^\\p{Alnum}]");
    public static final String h = "\\Q/\\E";
    public final bd3 a;
    public final Context b;
    public final String c;
    public final oj4 d;
    public final y63 e;
    public x90 f;

    public xm5(Context context, String str, oj4 oj4Var, y63 y63Var) {
        if (context == null) {
            kr5.i("appContext must not be null");
            throw null;
        }
        if (str == null) {
            kr5.i("appIdentifier must not be null");
            throw null;
        }
        this.b = context;
        this.c = str;
        this.d = oj4Var;
        this.e = y63Var;
        this.a = new bd3();
    }

    public final synchronized String a(String str, SharedPreferences sharedPreferences) {
        String lowerCase;
        lowerCase = g.matcher(UUID.randomUUID().toString()).replaceAll("").toLowerCase(Locale.US);
        String str2 = "Created new Crashlytics installation ID: " + lowerCase + " for FID: " + str;
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", str2, null);
        }
        sharedPreferences.edit().putString("crashlytics.installation.id", lowerCase).putString("firebase.installation.id", str).apply();
        return lowerCase;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:0|1|(2:3|(1:5))|6|(7:18|19|9|10|11|12|13)|8|9|10|11|12|13) */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0072, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0073, code lost:
    
        android.util.Log.w("FirebaseCrashlytics", "Error getting Firebase installation id.", r0);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final kj4 b(boolean z) {
        String str;
        String str2 = null;
        if (!((Boolean) new s03(0, vy6.s, t03.class, "isNotMainThread", "isNotMainThread()Z", 0, (byte) 2).invoke()).booleanValue()) {
            String str3 = "Must not be called on a main thread, was called on " + Thread.currentThread().getName() + '.';
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str3, null);
            }
        }
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        oj4 oj4Var = this.d;
        if (z) {
            try {
                str = ((z90) Tasks.await(((nj4) oj4Var).f(), 10000L, timeUnit)).a;
            } catch (Exception e) {
                Log.w("FirebaseCrashlytics", "Error getting Firebase authentication token.", e);
            }
            str2 = (String) Tasks.await(((nj4) oj4Var).e(), 10000L, timeUnit);
            return new kj4(str2, str);
        }
        str = null;
        str2 = (String) Tasks.await(((nj4) oj4Var).e(), 10000L, timeUnit);
        return new kj4(str2, str);
    }

    public final synchronized x90 c() {
        String str;
        x90 x90Var = this.f;
        if (x90Var != null && (x90Var.b != null || !this.e.a())) {
            return this.f;
        }
        pde pdeVar = pde.b;
        pdeVar.k("Determining Crashlytics installation ID...");
        SharedPreferences sharedPreferences = this.b.getSharedPreferences("com.google.firebase.crashlytics", 0);
        String string = sharedPreferences.getString("firebase.installation.id", null);
        pdeVar.k("Cached Firebase Installation ID: " + string);
        if (this.e.a()) {
            kj4 b = b(false);
            pdeVar.k("Fetched Firebase Installation ID: " + b.a);
            if (b.a == null) {
                if (string == null) {
                    str = "SYN_" + UUID.randomUUID().toString();
                } else {
                    str = string;
                }
                b = new kj4(str, null);
            }
            if (Objects.equals(b.a, string)) {
                this.f = new x90(sharedPreferences.getString("crashlytics.installation.id", null), b.a, b.b);
            } else {
                this.f = new x90(a(b.a, sharedPreferences), b.a, b.b);
            }
        } else if (string == null || !string.startsWith("SYN_")) {
            this.f = new x90(a("SYN_" + UUID.randomUUID().toString(), sharedPreferences), null, null);
        } else {
            this.f = new x90(sharedPreferences.getString("crashlytics.installation.id", null), null, null);
        }
        pdeVar.k("Install IDs: " + this.f);
        return this.f;
    }

    public final String d() {
        String str;
        bd3 bd3Var = this.a;
        Context context = this.b;
        synchronized (bd3Var) {
            String str2 = bd3Var.a;
            if (str2 == null) {
                String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
                if (installerPackageName == null) {
                    installerPackageName = "";
                }
                str2 = installerPackageName;
                bd3Var.a = str2;
            }
            str = "".equals(str2) ? null : bd3Var.a;
        }
        return str;
    }
}
