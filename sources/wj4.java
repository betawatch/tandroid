// default package

import android.net.TrafficStats;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.messaging.FirebaseMessaging;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class wj4 implements xj4 {
    public static final Object l = new Object();
    public final oj4 a;
    public final uj4 b;
    public final pk4 c;
    public final vfc d;
    public final f46 e;
    public final Object f;
    public final ExecutorService g;
    public final gba h;
    public String i;
    public final HashSet j;
    public final ArrayList k;

    static {
        new AtomicInteger(1);
    }

    public wj4(oj4 oj4Var, kz8 kz8Var, ExecutorService executorService, gba gbaVar) {
        oj4Var.a();
        uj4 uj4Var = new uj4(oj4Var.a, kz8Var);
        pk4 pk4Var = new pk4(oj4Var);
        dee deeVar = dee.E;
        if (deeVar == null) {
            deeVar = new dee();
            dee.E = deeVar;
        }
        vfc vfcVar = vfc.c;
        if (vfcVar == null) {
            vfcVar = new vfc(deeVar);
            vfc.c = vfcVar;
        }
        f46 f46Var = new f46(new yr2(oj4Var, (byte) 2));
        this.f = new Object();
        this.j = new HashSet();
        this.k = new ArrayList();
        this.a = oj4Var;
        this.b = uj4Var;
        this.c = pk4Var;
        this.d = vfcVar;
        this.e = f46Var;
        this.g = executorService;
        this.h = gbaVar;
    }

    public final void a(g3b g3bVar) {
        synchronized (this.f) {
            this.k.add(g3bVar);
        }
    }

    public final synchronized void b(ib0 ib0Var, ib0 ib0Var2) {
        boolean z = ib0Var2.b == 4;
        String str = ib0Var2.a;
        if (z && !TextUtils.isEmpty(str)) {
            if (TextUtils.equals(ib0Var.a, str)) {
                r2 = !(ib0Var.b == 4);
            } else {
                r2 = true;
            }
        }
        if (r2) {
            Iterator it = this.j.iterator();
            while (it.hasNext()) {
                FirebaseMessaging firebaseMessaging = ((ak4) it.next()).a;
                if (firebaseMessaging.d() != null) {
                    if (Log.isLoggable("FirebaseMessaging", 3)) {
                        Log.d("FirebaseMessaging", "FID Change detected! Triggering re-sync");
                    }
                    firebaseMessaging.h();
                }
            }
        }
    }

    public final void c() {
        ib0 x;
        byte b;
        synchronized (l) {
            oj4 oj4Var = this.a;
            oj4Var.a();
            nz6 e = nz6.e(oj4Var.a);
            try {
                x = this.c.x();
                int i = x.b;
                b = 2;
                boolean z = true;
                if (i != 2 && i != 1) {
                    z = false;
                }
                if (z) {
                    String i2 = i(x);
                    pk4 pk4Var = this.c;
                    hb0 a = x.a();
                    a.a = i2;
                    a.b = 3;
                    x = a.a();
                    pk4Var.q(x);
                }
            } finally {
                if (e != null) {
                    e.F();
                }
            }
        }
        l(x);
        this.h.execute(new vj4(this, b));
    }

    public final ib0 d(ib0 ib0Var) {
        HttpURLConnection httpURLConnection;
        int responseCode;
        String str;
        sb0 sb0Var;
        oj4 oj4Var = this.a;
        oj4Var.a();
        String str2 = oj4Var.c.a;
        String str3 = ib0Var.a;
        oj4Var.a();
        String str4 = oj4Var.c.h;
        String str5 = ib0Var.d;
        uj4 uj4Var = this.b;
        se1 se1Var = uj4Var.c;
        if (!se1Var.c()) {
            throw new yj4("Firebase Installations Service is unavailable. Please try again later.");
        }
        URL a = uj4.a("projects/" + str4 + "/installations/" + str3 + "/authTokens:generate");
        for (int i = 0; i <= 1; i++) {
            TrafficStats.setThreadStatsTag(32771);
            HttpURLConnection c = uj4Var.c(a, str2);
            try {
                try {
                    c.setRequestMethod("POST");
                    c.addRequestProperty("Authorization", "FIS_v2 " + str5);
                    c.setDoOutput(true);
                    uj4.h(c);
                    responseCode = c.getResponseCode();
                    se1Var.e(responseCode);
                } catch (Throwable th) {
                    th = th;
                    httpURLConnection = c;
                }
            } catch (IOException | AssertionError unused) {
                httpURLConnection = c;
            }
            if (responseCode >= 200 && responseCode < 300) {
                sb0Var = uj4.f(c);
                c.disconnect();
                TrafficStats.clearThreadStatsTag();
                str = null;
            } else {
                uj4.b(c, null, str2, str4);
                httpURLConnection = c;
                try {
                    try {
                    } catch (IOException | AssertionError unused2) {
                        continue;
                    }
                    if (responseCode == 401 || responseCode == 404) {
                        if (((byte) (0 | 1)) != 1) {
                            throw new IllegalStateException("Missing required properties: tokenExpirationTimestamp");
                        }
                        str = null;
                        sb0 sb0Var2 = new sb0(null, 0L, 3);
                        httpURLConnection.disconnect();
                        TrafficStats.clearThreadStatsTag();
                        sb0Var = sb0Var2;
                    } else {
                        if (responseCode == 429) {
                            throw new yj4("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");
                        }
                        if (responseCode < 500 || responseCode >= 600) {
                            Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
                            if (((byte) (0 | 1)) != 1) {
                                throw new IllegalStateException("Missing required properties: tokenExpirationTimestamp");
                            }
                            sb0 sb0Var3 = new sb0(null, 0L, 2);
                            httpURLConnection.disconnect();
                            TrafficStats.clearThreadStatsTag();
                            sb0Var = sb0Var3;
                            str = null;
                        } else {
                            httpURLConnection.disconnect();
                            TrafficStats.clearThreadStatsTag();
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    httpURLConnection.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    throw th;
                }
            }
            int F = um8.F(sb0Var.c);
            if (F != 0) {
                if (F == 1) {
                    hb0 a2 = ib0Var.a();
                    a2.g = "BAD CONFIG";
                    a2.b = 5;
                    return a2.a();
                }
                if (F != 2) {
                    throw new yj4("Firebase Installations Service is unavailable. Please try again later.");
                }
                m(str);
                hb0 a3 = ib0Var.a();
                a3.b = 2;
                return a3.a();
            }
            String str6 = sb0Var.a;
            long j = sb0Var.b;
            this.d.a.getClass();
            long currentTimeMillis = System.currentTimeMillis() / 1000;
            hb0 a4 = ib0Var.a();
            a4.c = str6;
            a4.e = j;
            byte b = (byte) (a4.h | 1);
            a4.f = currentTimeMillis;
            a4.h = (byte) (b | 2);
            return a4.a();
        }
        throw new yj4("Firebase Installations Service is unavailable. Please try again later.");
    }

    public final Task e() {
        String str;
        h();
        synchronized (this) {
            str = this.i;
        }
        if (str != null) {
            return Tasks.forResult(str);
        }
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        a(new vw4(taskCompletionSource));
        Task task = taskCompletionSource.getTask();
        this.g.execute(new vj4(this, (byte) 0));
        return task;
    }

    public final Task f() {
        h();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        a(new mw4(this.d, taskCompletionSource));
        Task task = taskCompletionSource.getTask();
        this.g.execute(new vj4(this, (byte) 1));
        return task;
    }

    public final void g(ib0 ib0Var) {
        synchronized (l) {
            oj4 oj4Var = this.a;
            oj4Var.a();
            nz6 e = nz6.e(oj4Var.a);
            try {
                this.c.q(ib0Var);
            } finally {
                if (e != null) {
                    e.F();
                }
            }
        }
    }

    public final void h() {
        oj4 oj4Var = this.a;
        oj4Var.a();
        hze.g(oj4Var.c.b, "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        oj4Var.a();
        hze.g(oj4Var.c.h, "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        oj4Var.a();
        hze.g(oj4Var.c.a, "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        oj4Var.a();
        String str = oj4Var.c.b;
        Pattern pattern = vfc.b;
        hze.a("Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.", str.contains(":"));
        oj4Var.a();
        hze.a("Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.", vfc.b.matcher(oj4Var.c.a).matches());
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0018, code lost:
    
        if ("[DEFAULT]".equals(r1) != false) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String i(ib0 ib0Var) {
        PublicKey publicKey;
        oj4 oj4Var = this.a;
        oj4Var.a();
        String str = oj4Var.b;
        if (!str.equals("CHIME_ANDROID_SDK")) {
            oj4Var.a();
        }
        if (ib0Var.b == 1) {
            ww5 ww5Var = ((xn5) this.e.get()).a;
            String str2 = null;
            String str3 = (String) ww5Var.b(xn5.d, null);
            if (str3 != null) {
                str2 = str3;
            } else {
                String str4 = (String) ww5Var.b(xn5.c, null);
                if (str4 != null) {
                    try {
                        publicKey = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(str4, 8)));
                    } catch (IllegalArgumentException | NoSuchAlgorithmException | InvalidKeySpecException e) {
                        Log.w("ContentValues", "Invalid key stored " + e);
                        publicKey = null;
                    }
                    if (publicKey != null) {
                        try {
                            byte[] digest = MessageDigest.getInstance("SHA1").digest(publicKey.getEncoded());
                            digest[0] = (byte) (((digest[0] & 15) + op7.w1) & op7.d4);
                            str2 = Base64.encodeToString(digest, 0, 8, 11);
                        } catch (NoSuchAlgorithmException unused) {
                            Log.w("ContentValues", "Unexpected error, device missing required algorithms");
                        }
                    }
                }
            }
            return TextUtils.isEmpty(str2) ? odf.x0() : str2;
        }
        return odf.x0();
    }

    public final ib0 j(ib0 ib0Var) {
        int responseCode;
        ya0 e;
        String str = ib0Var.a;
        String str2 = null;
        if (str != null && str.length() == 11) {
            xn5 xn5Var = (xn5) this.e.get();
            xn5Var.getClass();
            String[] strArr = xn5.e;
            int length = strArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                String str3 = (String) xn5Var.a.b(new lm8(te4.q("|T|", xn5Var.b, "|", strArr[i])), null);
                if (str3 == null || str3.isEmpty()) {
                    i++;
                } else if (str3.startsWith("{")) {
                    try {
                        str2 = new JSONObject(str3).getString("token");
                    } catch (JSONException unused) {
                    }
                } else {
                    str2 = str3;
                }
            }
        }
        oj4 oj4Var = this.a;
        oj4Var.a();
        String str4 = oj4Var.c.a;
        oj4Var.a();
        String str5 = oj4Var.c.h;
        oj4Var.a();
        String str6 = oj4Var.c.b;
        uj4 uj4Var = this.b;
        se1 se1Var = uj4Var.c;
        if (!se1Var.c()) {
            throw new yj4("Firebase Installations Service is unavailable. Please try again later.");
        }
        URL a = uj4.a("projects/" + str5 + "/installations");
        for (int i2 = 0; i2 <= 1; i2++) {
            TrafficStats.setThreadStatsTag(32769);
            HttpURLConnection c = uj4Var.c(a, str4);
            try {
                try {
                    c.setRequestMethod("POST");
                    c.setDoOutput(true);
                    if (str2 != null) {
                        c.addRequestProperty("x-goog-fis-android-iid-migration-auth", str2);
                    }
                    uj4.g(c, str, str6);
                    responseCode = c.getResponseCode();
                    se1Var.e(responseCode);
                } finally {
                    c.disconnect();
                    TrafficStats.clearThreadStatsTag();
                }
            } catch (IOException | AssertionError unused2) {
            }
            if (responseCode >= 200 && responseCode < 300) {
                e = uj4.e(c);
            } else {
                uj4.b(c, str6, str4, str5);
                if (responseCode == 429) {
                    throw new yj4("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");
                }
                if (responseCode < 500 || responseCode >= 600) {
                    Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
                    ya0 ya0Var = new ya0(null, null, null, null, 2);
                    c.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    e = ya0Var;
                } else {
                    c.disconnect();
                    TrafficStats.clearThreadStatsTag();
                }
            }
            int F = um8.F(e.e);
            if (F != 0) {
                if (F != 1) {
                    throw new yj4("Firebase Installations Service is unavailable. Please try again later.");
                }
                hb0 a2 = ib0Var.a();
                a2.g = "BAD CONFIG";
                a2.b = 5;
                return a2.a();
            }
            String str7 = e.b;
            String str8 = e.c;
            this.d.a.getClass();
            long currentTimeMillis = System.currentTimeMillis() / 1000;
            sb0 sb0Var = e.d;
            String str9 = sb0Var.a;
            long j = sb0Var.b;
            hb0 a3 = ib0Var.a();
            a3.a = str7;
            a3.b = 4;
            a3.c = str9;
            a3.d = str8;
            a3.e = j;
            byte b = (byte) (a3.h | 1);
            a3.f = currentTimeMillis;
            a3.h = (byte) (b | 2);
            return a3.a();
        }
        throw new yj4("Firebase Installations Service is unavailable. Please try again later.");
    }

    public final void k(Exception exc) {
        synchronized (this.f) {
            Iterator it = this.k.iterator();
            while (it.hasNext()) {
                if (((g3b) it.next()).a(exc)) {
                    it.remove();
                }
            }
        }
    }

    public final void l(ib0 ib0Var) {
        synchronized (this.f) {
            Iterator it = this.k.iterator();
            while (it.hasNext()) {
                if (((g3b) it.next()).b(ib0Var)) {
                    it.remove();
                }
            }
        }
    }

    public final synchronized void m(String str) {
        this.i = str;
    }
}
