// default package

import android.os.Build;
import android.util.Log;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class wi9 implements dla {
    public static final int g;
    public static final qh9 h;
    public final s1c a;
    public final pm4 b;
    public final rs c;
    public final yi9 d;
    public final ala e;
    public final gq7 f;

    static {
        int i = zu3.d;
        g = (int) zu3.d(que.c(24, dv3.f), dv3.d);
        h = new qh9("com/google/firebase/sessions//");
    }

    public wi9(s1c s1cVar, pm4 pm4Var, rs rsVar, yi9 yi9Var, ala alaVar) {
        s1cVar.getClass();
        pm4Var.getClass();
        rsVar.getClass();
        yi9Var.getClass();
        alaVar.getClass();
        this.a = s1cVar;
        this.b = pm4Var;
        this.c = rsVar;
        this.d = yi9Var;
        this.e = alaVar;
        this.f = new gq7();
    }

    public static String e(String str) {
        qh9 qh9Var = h;
        qh9Var.getClass();
        String replaceAll = qh9Var.a.matcher(str).replaceAll("");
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
    @Override // dla
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(qz2 qz2Var) {
        vi9 vi9Var;
        int i;
        ala alaVar;
        gq7 gq7Var;
        gq7 gq7Var2;
        gq7 gq7Var3;
        String str;
        if (qz2Var instanceof vi9) {
            vi9Var = (vi9) qz2Var;
            int i2 = vi9Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                vi9Var.d = i2 - TLObject.FLAG_31;
                Object obj = vi9Var.b;
                i = vi9Var.d;
                alaVar = this.e;
                fjc fjcVar = fjc.a;
                qz2 qz2Var2 = null;
                m03 m03Var = m03.a;
                if (i != 0) {
                    q8f.b(obj);
                    gq7Var = this.f;
                    if (!gq7Var.c() && !alaVar.b()) {
                        return fjcVar;
                    }
                    vi9Var.a = gq7Var;
                    vi9Var.d = 1;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            gq7Var3 = vi9Var.a;
                            try {
                                q8f.b(obj);
                                str = ((uw5) obj).a;
                                if (!str.equals("")) {
                                    Log.w("FirebaseSessions", "Error getting Firebase Installation ID. Skipping this Session Event.");
                                    gq7Var3.f(null);
                                    return fjcVar;
                                }
                                c68 c68Var = new c68("X-Crashlytics-Installation-ID", str);
                                c68 c68Var2 = new c68("X-Crashlytics-Device-Model", e(Build.MANUFACTURER + Build.MODEL));
                                String str2 = Build.VERSION.INCREMENTAL;
                                str2.getClass();
                                c68 c68Var3 = new c68("X-Crashlytics-OS-Build-Version", e(str2));
                                String str3 = Build.VERSION.RELEASE;
                                str3.getClass();
                                c68 c68Var4 = new c68("X-Crashlytics-OS-Display-Version", e(str3));
                                this.c.getClass();
                                Map c = lr6.c(c68Var, c68Var2, c68Var3, c68Var4, new c68("X-Crashlytics-API-Client-Version", "3.0.8"));
                                Log.d("FirebaseSessions", "Fetching settings from server.");
                                yi9 yi9Var = this.d;
                                uj1 uj1Var = new uj1(this, qz2Var2, (byte) 7);
                                qa3 qa3Var = new qa3(2, null, (byte) 1);
                                vi9Var.a = gq7Var3;
                                vi9Var.d = 3;
                                Object c2 = i5e.c(yi9Var.b, new xi9(yi9Var, c, uj1Var, qa3Var, null), vi9Var);
                                if (c2 != m03Var) {
                                    c2 = fjcVar;
                                }
                                if (c2 != m03Var) {
                                    gq7Var2 = gq7Var3;
                                    gq7Var2.f(null);
                                    return fjcVar;
                                }
                                return m03Var;
                            } catch (Throwable th) {
                                th = th;
                                gq7Var2 = gq7Var3;
                            }
                        } else {
                            if (i != 3) {
                                irb.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            gq7Var2 = vi9Var.a;
                            try {
                                q8f.b(obj);
                                gq7Var2.f(null);
                                return fjcVar;
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        }
                        gq7Var2.f(null);
                        throw th;
                    }
                    gq7 gq7Var4 = vi9Var.a;
                    q8f.b(obj);
                    gq7Var = gq7Var4;
                }
                if (alaVar.b()) {
                    Log.d("FirebaseSessions", "Remote settings cache not expired. Using cached values.");
                    gq7Var.f(null);
                    return fjcVar;
                }
                iuf iufVar = uw5.c;
                pm4 pm4Var = this.b;
                vi9Var.a = gq7Var;
                vi9Var.d = 2;
                Object B = iufVar.B(pm4Var, vi9Var);
                if (B != m03Var) {
                    gq7Var3 = gq7Var;
                    obj = B;
                    str = ((uw5) obj).a;
                    if (!str.equals("")) {
                    }
                }
                return m03Var;
            }
        }
        vi9Var = new vi9(this, (rz2) qz2Var);
        Object obj2 = vi9Var.b;
        i = vi9Var.d;
        alaVar = this.e;
        fjc fjcVar2 = fjc.a;
        qz2 qz2Var22 = null;
        m03 m03Var2 = m03.a;
        if (i != 0) {
        }
        if (alaVar.b()) {
        }
    }

    @Override // dla
    public final Boolean b() {
        return this.e.a().a;
    }

    @Override // dla
    public final zu3 c() {
        Integer num = this.e.a().c;
        if (num == null) {
            return null;
        }
        int i = zu3.d;
        return new zu3(que.c(num.intValue(), dv3.d));
    }

    @Override // dla
    public final Double d() {
        return this.e.a().b;
    }
}
