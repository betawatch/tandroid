// default package

import android.os.Build;
import android.util.Log;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class yp9 implements hta {
    public static final int g;
    public static final ro9 h;
    public final lac a;
    public final jq4 b;
    public final ss c;
    public final aq9 d;
    public final eta e;
    public final lw7 f;

    static {
        int i = px3.d;
        g = (int) px3.d(v5f.c(24, tx3.f), tx3.d);
        h = new ro9("com/google/firebase/sessions//");
    }

    public yp9(lac lacVar, jq4 jq4Var, ss ssVar, aq9 aq9Var, eta etaVar) {
        lacVar.getClass();
        jq4Var.getClass();
        ssVar.getClass();
        aq9Var.getClass();
        etaVar.getClass();
        this.a = lacVar;
        this.b = jq4Var;
        this.c = ssVar;
        this.d = aq9Var;
        this.e = etaVar;
        this.f = new lw7();
    }

    public static String e(String str) {
        ro9 ro9Var = h;
        ro9Var.getClass();
        String replaceAll = ro9Var.a.matcher(str).replaceAll("");
        replaceAll.getClass();
        return replaceAll;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:0|1|(2:3|(6:5|6|(1:(3:(1:(5:11|12|13|14|15)(2:21|22))(5:23|24|25|26|(3:28|29|30)(4:31|(1:33)|(3:36|14|15)|35))|19|20)(1:39))(2:51|(1:56)(1:55))|40|41|(3:43|44|45)(3:46|(3:48|26|(0)(0))|35)))|58|6|(0)(0)|40|41|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0144, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0145, code lost:
    
        r2 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x006d, code lost:
    
        if (r1.d(r2) != r11) goto L60;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009d A[Catch: all -> 0x0142, TRY_LEAVE, TryCatch #0 {all -> 0x0142, blocks: (B:25:0x0048, B:26:0x0091, B:28:0x009d, B:31:0x00a6), top: B:24:0x0048 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a6 A[Catch: all -> 0x0142, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0142, blocks: (B:25:0x0048, B:26:0x0091, B:28:0x009d, B:31:0x00a6), top: B:24:0x0048 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0075 A[Catch: all -> 0x0144, TRY_LEAVE, TryCatch #1 {all -> 0x0144, blocks: (B:41:0x006f, B:43:0x0075, B:46:0x007e), top: B:40:0x006f }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007e A[Catch: all -> 0x0144, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0144, blocks: (B:41:0x006f, B:43:0x0075, B:46:0x007e), top: B:40:0x006f }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0030  */
    @Override // hta
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(v03 v03Var) {
        xp9 xp9Var;
        int i;
        eta etaVar;
        lw7 lw7Var;
        lw7 lw7Var2;
        lw7 lw7Var3;
        String str;
        if (v03Var instanceof xp9) {
            xp9Var = (xp9) v03Var;
            int i2 = xp9Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                xp9Var.d = i2 - TLObject.FLAG_31;
                Object obj = xp9Var.b;
                i = xp9Var.d;
                etaVar = this.e;
                fsc fscVar = fsc.a;
                v03 v03Var2 = null;
                r13 r13Var = r13.a;
                if (i != 0) {
                    wjf.b(obj);
                    lw7Var = this.f;
                    if (!lw7Var.c() && !etaVar.b()) {
                        return fscVar;
                    }
                    xp9Var.a = lw7Var;
                    xp9Var.d = 1;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            lw7Var3 = xp9Var.a;
                            try {
                                wjf.b(obj);
                                str = ((w16) obj).a;
                                if (!str.equals("")) {
                                    Log.w("FirebaseSessions", "Error getting Firebase Installation ID. Skipping this Session Event.");
                                    lw7Var3.f(null);
                                    return fscVar;
                                }
                                wc8 wc8Var = new wc8("X-Crashlytics-Installation-ID", str);
                                wc8 wc8Var2 = new wc8("X-Crashlytics-Device-Model", e(Build.MANUFACTURER + Build.MODEL));
                                String str2 = Build.VERSION.INCREMENTAL;
                                str2.getClass();
                                wc8 wc8Var3 = new wc8("X-Crashlytics-OS-Build-Version", e(str2));
                                String str3 = Build.VERSION.RELEASE;
                                str3.getClass();
                                wc8 wc8Var4 = new wc8("X-Crashlytics-OS-Display-Version", e(str3));
                                this.c.getClass();
                                Map c = kx6.c(wc8Var, wc8Var2, wc8Var3, wc8Var4, new wc8("X-Crashlytics-API-Client-Version", "3.0.8"));
                                Log.d("FirebaseSessions", "Fetching settings from server.");
                                aq9 aq9Var = this.d;
                                ok1 ok1Var = new ok1(this, v03Var2, (byte) 7);
                                wb3 wb3Var = new wb3(2, null, (byte) 1);
                                xp9Var.a = lw7Var3;
                                xp9Var.d = 3;
                                Object c2 = lge.c(aq9Var.b, new zp9(aq9Var, c, ok1Var, wb3Var, null), xp9Var);
                                if (c2 != r13Var) {
                                    c2 = fscVar;
                                }
                                if (c2 != r13Var) {
                                    lw7Var2 = lw7Var3;
                                    lw7Var2.f(null);
                                    return fscVar;
                                }
                                return r13Var;
                            } catch (Throwable th) {
                                th = th;
                                lw7Var2 = lw7Var3;
                            }
                        } else {
                            if (i != 3) {
                                wzb.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            lw7Var2 = xp9Var.a;
                            try {
                                wjf.b(obj);
                                lw7Var2.f(null);
                                return fscVar;
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        }
                        lw7Var2.f(null);
                        throw th;
                    }
                    lw7 lw7Var4 = xp9Var.a;
                    wjf.b(obj);
                    lw7Var = lw7Var4;
                }
                if (etaVar.b()) {
                    Log.d("FirebaseSessions", "Remote settings cache not expired. Using cached values.");
                    lw7Var.f(null);
                    return fscVar;
                }
                e4g e4gVar = w16.c;
                jq4 jq4Var = this.b;
                xp9Var.a = lw7Var;
                xp9Var.d = 2;
                Object d = e4gVar.d(jq4Var, xp9Var);
                if (d != r13Var) {
                    lw7Var3 = lw7Var;
                    obj = d;
                    str = ((w16) obj).a;
                    if (!str.equals("")) {
                    }
                }
                return r13Var;
            }
        }
        xp9Var = new xp9(this, (w03) v03Var);
        Object obj2 = xp9Var.b;
        i = xp9Var.d;
        etaVar = this.e;
        fsc fscVar2 = fsc.a;
        v03 v03Var22 = null;
        r13 r13Var2 = r13.a;
        if (i != 0) {
        }
        if (etaVar.b()) {
        }
    }

    @Override // hta
    public final Boolean b() {
        return this.e.a().a;
    }

    @Override // hta
    public final px3 c() {
        Integer num = this.e.a().c;
        if (num == null) {
            return null;
        }
        int i = px3.d;
        return new px3(v5f.c(num.intValue(), tx3.d));
    }

    @Override // hta
    public final Double d() {
        return this.e.a().b;
    }
}
