// default package

import android.os.Build;
import android.util.Log;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class xk9 implements ina {
    public static final int g;
    public static final rj9 h;
    public final q4c a;
    public final lm4 b;
    public final rs c;
    public final zk9 d;
    public final fna e;
    public final or7 f;

    static {
        int i = dv3.d;
        g = (int) dv3.d(cye.c(24, hv3.f), hv3.d);
        h = new rj9("com/google/firebase/sessions//");
    }

    public xk9(q4c q4cVar, lm4 lm4Var, rs rsVar, zk9 zk9Var, fna fnaVar) {
        q4cVar.getClass();
        lm4Var.getClass();
        rsVar.getClass();
        zk9Var.getClass();
        fnaVar.getClass();
        this.a = q4cVar;
        this.b = lm4Var;
        this.c = rsVar;
        this.d = zk9Var;
        this.e = fnaVar;
        this.f = new or7();
    }

    public static String e(String str) {
        rj9 rj9Var = h;
        rj9Var.getClass();
        String replaceAll = rj9Var.a.matcher(str).replaceAll("");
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
    @Override // ina
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(nz2 nz2Var) {
        wk9 wk9Var;
        int i;
        fna fnaVar;
        or7 or7Var;
        or7 or7Var2;
        or7 or7Var3;
        String str;
        if (nz2Var instanceof wk9) {
            wk9Var = (wk9) nz2Var;
            int i2 = wk9Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                wk9Var.d = i2 - TLObject.FLAG_31;
                Object obj = wk9Var.b;
                i = wk9Var.d;
                fnaVar = this.e;
                emc emcVar = emc.a;
                nz2 nz2Var2 = null;
                j03 j03Var = j03.a;
                if (i != 0) {
                    jcf.b(obj);
                    or7Var = this.f;
                    if (!or7Var.c() && !fnaVar.b()) {
                        return emcVar;
                    }
                    wk9Var.a = or7Var;
                    wk9Var.d = 1;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            or7Var3 = wk9Var.a;
                            try {
                                jcf.b(obj);
                                str = ((jx5) obj).a;
                                if (!str.equals("")) {
                                    Log.w("FirebaseSessions", "Error getting Firebase Installation ID. Skipping this Session Event.");
                                    or7Var3.f(null);
                                    return emcVar;
                                }
                                z78 z78Var = new z78("X-Crashlytics-Installation-ID", str);
                                z78 z78Var2 = new z78("X-Crashlytics-Device-Model", e(Build.MANUFACTURER + Build.MODEL));
                                String str2 = Build.VERSION.INCREMENTAL;
                                str2.getClass();
                                z78 z78Var3 = new z78("X-Crashlytics-OS-Build-Version", e(str2));
                                String str3 = Build.VERSION.RELEASE;
                                str3.getClass();
                                z78 z78Var4 = new z78("X-Crashlytics-OS-Display-Version", e(str3));
                                this.c.getClass();
                                Map c = ss6.c(z78Var, z78Var2, z78Var3, z78Var4, new z78("X-Crashlytics-API-Client-Version", "3.0.8"));
                                Log.d("FirebaseSessions", "Fetching settings from server.");
                                zk9 zk9Var = this.d;
                                rj1 rj1Var = new rj1(this, nz2Var2, (byte) 7);
                                la3 la3Var = new la3(2, null, (byte) 1);
                                wk9Var.a = or7Var3;
                                wk9Var.d = 3;
                                Object c2 = y8e.c(zk9Var.b, new yk9(zk9Var, c, rj1Var, la3Var, null), wk9Var);
                                if (c2 != j03Var) {
                                    c2 = emcVar;
                                }
                                if (c2 != j03Var) {
                                    or7Var2 = or7Var3;
                                    or7Var2.f(null);
                                    return emcVar;
                                }
                                return j03Var;
                            } catch (Throwable th) {
                                th = th;
                                or7Var2 = or7Var3;
                            }
                        } else {
                            if (i != 3) {
                                cub.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            or7Var2 = wk9Var.a;
                            try {
                                jcf.b(obj);
                                or7Var2.f(null);
                                return emcVar;
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        }
                        or7Var2.f(null);
                        throw th;
                    }
                    or7 or7Var4 = wk9Var.a;
                    jcf.b(obj);
                    or7Var = or7Var4;
                }
                if (fnaVar.b()) {
                    Log.d("FirebaseSessions", "Remote settings cache not expired. Using cached values.");
                    or7Var.f(null);
                    return emcVar;
                }
                eyf eyfVar = jx5.c;
                lm4 lm4Var = this.b;
                wk9Var.a = or7Var;
                wk9Var.d = 2;
                Object B = eyfVar.B(lm4Var, wk9Var);
                if (B != j03Var) {
                    or7Var3 = or7Var;
                    obj = B;
                    str = ((jx5) obj).a;
                    if (!str.equals("")) {
                    }
                }
                return j03Var;
            }
        }
        wk9Var = new wk9(this, (oz2) nz2Var);
        Object obj2 = wk9Var.b;
        i = wk9Var.d;
        fnaVar = this.e;
        emc emcVar2 = emc.a;
        nz2 nz2Var22 = null;
        j03 j03Var2 = j03.a;
        if (i != 0) {
        }
        if (fnaVar.b()) {
        }
    }

    @Override // ina
    public final Boolean b() {
        return this.e.a().a;
    }

    @Override // ina
    public final dv3 c() {
        Integer num = this.e.a().c;
        if (num == null) {
            return null;
        }
        int i = dv3.d;
        return new dv3(cye.c(num.intValue(), hv3.d));
    }

    @Override // ina
    public final Double d() {
        return this.e.a().b;
    }
}
