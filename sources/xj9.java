// default package

import android.os.Build;
import android.util.Log;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class xj9 implements bma {
    public static final int g;
    public static final ri9 h;
    public final upe a;
    public final nn4 b;
    public final dt c;
    public final zj9 d;
    public final yla e;
    public final tr7 f;

    static {
        int i = rv3.d;
        g = (int) rv3.d(imh.c(24, vv3.f), vv3.d);
        h = new ri9("com/google/firebase/sessions//");
    }

    public xj9(upe upeVar, nn4 nn4Var, dt dtVar, zj9 zj9Var, yla ylaVar) {
        upeVar.getClass();
        nn4Var.getClass();
        dtVar.getClass();
        zj9Var.getClass();
        ylaVar.getClass();
        this.a = upeVar;
        this.b = nn4Var;
        this.c = dtVar;
        this.d = zj9Var;
        this.e = ylaVar;
        this.f = new tr7();
    }

    public static String e(String str) {
        ri9 ri9Var = h;
        ri9Var.getClass();
        String replaceAll = ri9Var.a.matcher(str).replaceAll("");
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
    @Override // bma
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(wy2 wy2Var) {
        wj9 wj9Var;
        int i;
        yla ylaVar;
        tr7 tr7Var;
        tr7 tr7Var2;
        tr7 tr7Var3;
        String str;
        if (wy2Var instanceof wj9) {
            wj9Var = (wj9) wy2Var;
            int i2 = wj9Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                wj9Var.d = i2 - TLObject.FLAG_31;
                Object obj = wj9Var.b;
                i = wj9Var.d;
                ylaVar = this.e;
                a8f a8fVar = a8f.a;
                wy2 wy2Var2 = null;
                sz2 sz2Var = sz2.a;
                if (i != 0) {
                    wzh.b(obj);
                    tr7Var = this.f;
                    if (!tr7Var.c() && !ylaVar.b()) {
                        return a8fVar;
                    }
                    wj9Var.a = tr7Var;
                    wj9Var.d = 1;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            tr7Var3 = wj9Var.a;
                            try {
                                wzh.b(obj);
                                str = ((gx5) obj).a;
                                if (!str.equals("")) {
                                    Log.w("FirebaseSessions", "Error getting Firebase Installation ID. Skipping this Session Event.");
                                    tr7Var3.f(null);
                                    return a8fVar;
                                }
                                e88 e88Var = new e88("X-Crashlytics-Installation-ID", str);
                                e88 e88Var2 = new e88("X-Crashlytics-Device-Model", e(Build.MANUFACTURER + Build.MODEL));
                                String str2 = Build.VERSION.INCREMENTAL;
                                str2.getClass();
                                e88 e88Var3 = new e88("X-Crashlytics-OS-Build-Version", e(str2));
                                String str3 = Build.VERSION.RELEASE;
                                str3.getClass();
                                e88 e88Var4 = new e88("X-Crashlytics-OS-Display-Version", e(str3));
                                this.c.getClass();
                                Map c = ws6.c(e88Var, e88Var2, e88Var3, e88Var4, new e88("X-Crashlytics-API-Client-Version", "3.0.8"));
                                Log.d("FirebaseSessions", "Fetching settings from server.");
                                zj9 zj9Var = this.d;
                                xj1 xj1Var = new xj1(this, wy2Var2, (byte) 7);
                                w93 w93Var = new w93(2, null, (byte) 1);
                                wj9Var.a = tr7Var3;
                                wj9Var.d = 3;
                                Object c2 = uwg.c(zj9Var.b, new yj9(zj9Var, c, xj1Var, w93Var, null), wj9Var);
                                if (c2 != sz2Var) {
                                    c2 = a8fVar;
                                }
                                if (c2 != sz2Var) {
                                    tr7Var2 = tr7Var3;
                                    tr7Var2.f(null);
                                    return a8fVar;
                                }
                                return sz2Var;
                            } catch (Throwable th) {
                                th = th;
                                tr7Var2 = tr7Var3;
                            }
                        } else {
                            if (i != 3) {
                                rfe.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            tr7Var2 = wj9Var.a;
                            try {
                                wzh.b(obj);
                                tr7Var2.f(null);
                                return a8fVar;
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        }
                        tr7Var2.f(null);
                        throw th;
                    }
                    tr7 tr7Var4 = wj9Var.a;
                    wzh.b(obj);
                    tr7Var = tr7Var4;
                }
                if (ylaVar.b()) {
                    Log.d("FirebaseSessions", "Remote settings cache not expired. Using cached values.");
                    tr7Var.f(null);
                    return a8fVar;
                }
                fm5 fm5Var = gx5.c;
                nn4 nn4Var = this.b;
                wj9Var.a = tr7Var;
                wj9Var.d = 2;
                Object d = fm5Var.d(nn4Var, wj9Var);
                if (d != sz2Var) {
                    tr7Var3 = tr7Var;
                    obj = d;
                    str = ((gx5) obj).a;
                    if (!str.equals("")) {
                    }
                }
                return sz2Var;
            }
        }
        wj9Var = new wj9(this, (xy2) wy2Var);
        Object obj2 = wj9Var.b;
        i = wj9Var.d;
        ylaVar = this.e;
        a8f a8fVar2 = a8f.a;
        wy2 wy2Var22 = null;
        sz2 sz2Var2 = sz2.a;
        if (i != 0) {
        }
        if (ylaVar.b()) {
        }
    }

    @Override // bma
    public final Boolean b() {
        return this.e.a().a;
    }

    @Override // bma
    public final rv3 c() {
        Integer num = this.e.a().c;
        if (num == null) {
            return null;
        }
        int i = rv3.d;
        return new rv3(imh.c(num.intValue(), vv3.d));
    }

    @Override // bma
    public final Double d() {
        return this.e.a().b;
    }
}
