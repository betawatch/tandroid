// default package

import android.os.Build;
import android.util.Log;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class zi9 implements gla {
    public static final int g;
    public static final th9 h;
    public final z1c a;
    public final rm4 b;
    public final rs c;
    public final bj9 d;
    public final dla e;
    public final jq7 f;

    static {
        int i = bv3.d;
        g = (int) bv3.d(ave.c(24, fv3.f), fv3.d);
        h = new th9("com/google/firebase/sessions//");
    }

    public zi9(z1c z1cVar, rm4 rm4Var, rs rsVar, bj9 bj9Var, dla dlaVar) {
        z1cVar.getClass();
        rm4Var.getClass();
        rsVar.getClass();
        bj9Var.getClass();
        dlaVar.getClass();
        this.a = z1cVar;
        this.b = rm4Var;
        this.c = rsVar;
        this.d = bj9Var;
        this.e = dlaVar;
        this.f = new jq7();
    }

    public static String e(String str) {
        th9 th9Var = h;
        th9Var.getClass();
        String replaceAll = th9Var.a.matcher(str).replaceAll("");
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
    @Override // gla
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(qz2 qz2Var) {
        yi9 yi9Var;
        int i;
        dla dlaVar;
        jq7 jq7Var;
        jq7 jq7Var2;
        jq7 jq7Var3;
        String str;
        if (qz2Var instanceof yi9) {
            yi9Var = (yi9) qz2Var;
            int i2 = yi9Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                yi9Var.d = i2 - TLObject.FLAG_31;
                Object obj = yi9Var.b;
                i = yi9Var.d;
                dlaVar = this.e;
                mjc mjcVar = mjc.a;
                qz2 qz2Var2 = null;
                m03 m03Var = m03.a;
                if (i != 0) {
                    a9f.b(obj);
                    jq7Var = this.f;
                    if (!jq7Var.c() && !dlaVar.b()) {
                        return mjcVar;
                    }
                    yi9Var.a = jq7Var;
                    yi9Var.d = 1;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            jq7Var3 = yi9Var.a;
                            try {
                                a9f.b(obj);
                                str = ((ww5) obj).a;
                                if (!str.equals("")) {
                                    Log.w("FirebaseSessions", "Error getting Firebase Installation ID. Skipping this Session Event.");
                                    jq7Var3.f(null);
                                    return mjcVar;
                                }
                                f68 f68Var = new f68("X-Crashlytics-Installation-ID", str);
                                f68 f68Var2 = new f68("X-Crashlytics-Device-Model", e(Build.MANUFACTURER + Build.MODEL));
                                String str2 = Build.VERSION.INCREMENTAL;
                                str2.getClass();
                                f68 f68Var3 = new f68("X-Crashlytics-OS-Build-Version", e(str2));
                                String str3 = Build.VERSION.RELEASE;
                                str3.getClass();
                                f68 f68Var4 = new f68("X-Crashlytics-OS-Display-Version", e(str3));
                                this.c.getClass();
                                Map c = nr6.c(f68Var, f68Var2, f68Var3, f68Var4, new f68("X-Crashlytics-API-Client-Version", "3.0.8"));
                                Log.d("FirebaseSessions", "Fetching settings from server.");
                                bj9 bj9Var = this.d;
                                uj1 uj1Var = new uj1(this, qz2Var2, (byte) 7);
                                qa3 qa3Var = new qa3(2, null, (byte) 1);
                                yi9Var.a = jq7Var3;
                                yi9Var.d = 3;
                                Object c2 = s5e.c(bj9Var.b, new aj9(bj9Var, c, uj1Var, qa3Var, null), yi9Var);
                                if (c2 != m03Var) {
                                    c2 = mjcVar;
                                }
                                if (c2 != m03Var) {
                                    jq7Var2 = jq7Var3;
                                    jq7Var2.f(null);
                                    return mjcVar;
                                }
                                return m03Var;
                            } catch (Throwable th) {
                                th = th;
                                jq7Var2 = jq7Var3;
                            }
                        } else {
                            if (i != 3) {
                                prb.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            jq7Var2 = yi9Var.a;
                            try {
                                a9f.b(obj);
                                jq7Var2.f(null);
                                return mjcVar;
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        }
                        jq7Var2.f(null);
                        throw th;
                    }
                    jq7 jq7Var4 = yi9Var.a;
                    a9f.b(obj);
                    jq7Var = jq7Var4;
                }
                if (dlaVar.b()) {
                    Log.d("FirebaseSessions", "Remote settings cache not expired. Using cached values.");
                    jq7Var.f(null);
                    return mjcVar;
                }
                suf sufVar = ww5.c;
                rm4 rm4Var = this.b;
                yi9Var.a = jq7Var;
                yi9Var.d = 2;
                Object B = sufVar.B(rm4Var, yi9Var);
                if (B != m03Var) {
                    jq7Var3 = jq7Var;
                    obj = B;
                    str = ((ww5) obj).a;
                    if (!str.equals("")) {
                    }
                }
                return m03Var;
            }
        }
        yi9Var = new yi9(this, (rz2) qz2Var);
        Object obj2 = yi9Var.b;
        i = yi9Var.d;
        dlaVar = this.e;
        mjc mjcVar2 = mjc.a;
        qz2 qz2Var22 = null;
        m03 m03Var2 = m03.a;
        if (i != 0) {
        }
        if (dlaVar.b()) {
        }
    }

    @Override // gla
    public final Boolean b() {
        return this.e.a().a;
    }

    @Override // gla
    public final bv3 c() {
        Integer num = this.e.a().c;
        if (num == null) {
            return null;
        }
        int i = bv3.d;
        return new bv3(ave.c(num.intValue(), fv3.d));
    }

    @Override // gla
    public final Double d() {
        return this.e.a().b;
    }
}
