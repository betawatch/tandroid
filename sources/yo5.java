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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class yo5 {
    public static final Pattern g = Pattern.compile("[^\\p{Alnum}]");
    public static final String h = "\\Q/\\E";
    public final nt5 a;
    public final Context b;
    public final String c;
    public final rk4 d;
    public final v73 e;
    public ha0 f;

    public yo5(Context context, String str, rk4 rk4Var, v73 v73Var) {
        if (context == null) {
            te6.i("appContext must not be null");
            throw null;
        }
        if (str == null) {
            te6.i("appIdentifier must not be null");
            throw null;
        }
        this.b = context;
        this.c = str;
        this.d = rk4Var;
        this.e = v73Var;
        this.a = new nt5();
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
    public final nk4 b(boolean z) {
        String str;
        String str2 = null;
        if (!((Boolean) new m13(0, u07.s, n13.class, "isNotMainThread", "isNotMainThread()Z", 0, (byte) 2).invoke()).booleanValue()) {
            String str3 = "Must not be called on a main thread, was called on " + Thread.currentThread().getName() + '.';
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str3, null);
            }
        }
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        rk4 rk4Var = this.d;
        if (z) {
            try {
                str = ((ja0) Tasks.await(((qk4) rk4Var).f(), 10000L, timeUnit)).a;
            } catch (Exception e) {
                Log.w("FirebaseCrashlytics", "Error getting Firebase authentication token.", e);
            }
            str2 = (String) Tasks.await(((qk4) rk4Var).e(), 10000L, timeUnit);
            return new nk4(str2, str);
        }
        str = null;
        str2 = (String) Tasks.await(((qk4) rk4Var).e(), 10000L, timeUnit);
        return new nk4(str2, str);
    }

    public final synchronized ha0 c() {
        String str;
        ha0 ha0Var = this.f;
        if (ha0Var != null && (ha0Var.b != null || !this.e.a())) {
            return this.f;
        }
        nge ngeVar = nge.b;
        ngeVar.k("Determining Crashlytics installation ID...");
        SharedPreferences sharedPreferences = this.b.getSharedPreferences("com.google.firebase.crashlytics", 0);
        String string = sharedPreferences.getString("firebase.installation.id", null);
        ngeVar.k("Cached Firebase Installation ID: " + string);
        if (this.e.a()) {
            nk4 b = b(false);
            ngeVar.k("Fetched Firebase Installation ID: " + b.a);
            if (b.a == null) {
                if (string == null) {
                    str = "SYN_" + UUID.randomUUID().toString();
                } else {
                    str = string;
                }
                b = new nk4(str, null);
            }
            if (Objects.equals(b.a, string)) {
                this.f = new ha0(sharedPreferences.getString("crashlytics.installation.id", null), b.a, b.b);
            } else {
                this.f = new ha0(a(b.a, sharedPreferences), b.a, b.b);
            }
        } else if (string == null || !string.startsWith("SYN_")) {
            this.f = new ha0(a("SYN_" + UUID.randomUUID().toString(), sharedPreferences), null, null);
        } else {
            this.f = new ha0(sharedPreferences.getString("crashlytics.installation.id", null), null, null);
        }
        ngeVar.k("Install IDs: " + this.f);
        return this.f;
    }

    public final String d() {
        String str;
        nt5 nt5Var = this.a;
        Context context = this.b;
        synchronized (nt5Var) {
            String str2 = nt5Var.a;
            if (str2 == null) {
                String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
                if (installerPackageName == null) {
                    installerPackageName = "";
                }
                str2 = installerPackageName;
                nt5Var.a = str2;
            }
            str = "".equals(str2) ? null : nt5Var.a;
        }
        return str;
    }
}
