// default package

import android.util.Log;
import j$.util.Objects;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class yoa {
    public final zfa a;
    public final xea b;
    public final wea c;
    public final wwb d;
    public final u83 e;
    public final dt8 f;
    public final qy2 g;
    public mea h;
    public boolean i;
    public boolean j;
    public String k;

    public yoa(zfa zfaVar, xea xeaVar, wea weaVar, wwb wwbVar, u83 u83Var, dt8 dt8Var, qy2 qy2Var) {
        zfaVar.getClass();
        xeaVar.getClass();
        weaVar.getClass();
        wwbVar.getClass();
        u83Var.getClass();
        dt8Var.getClass();
        qy2Var.getClass();
        this.a = zfaVar;
        this.b = xeaVar;
        this.c = weaVar;
        this.d = wwbVar;
        this.e = u83Var;
        this.f = dt8Var;
        this.g = qy2Var;
        this.k = "";
        k0e.b(jke.a(qy2Var), new uoa(this, null, (byte) 0));
    }

    public final void a() {
        this.i = false;
        if (this.h == null) {
            Log.d("FirebaseSessions", "App backgrounded, but local SessionData not initialized");
            return;
        }
        Log.d("FirebaseSessions", "App backgrounded on " + this.f.a());
        k0e.b(jke.a(this.g), new uoa(this, null, (byte) 1));
    }

    public final void b() {
        byte b = 1;
        this.i = true;
        mea meaVar = this.h;
        if (meaVar == null) {
            this.j = true;
            Log.d("FirebaseSessions", "App foregrounded, but local SessionData not initialized");
            return;
        }
        dy2 dy2Var = null;
        if (meaVar == null) {
            uu5.e("localSessionData");
            throw null;
        }
        Log.d("FirebaseSessions", "App foregrounded on " + this.f.a());
        if (d(meaVar) || c(meaVar)) {
            k0e.b(jke.a(this.g), new el4(this, meaVar, dy2Var, b));
        }
    }

    public final boolean c(mea meaVar) {
        Map map = meaVar.c;
        boolean z = true;
        dt8 dt8Var = this.f;
        if (map == null) {
            Log.d("FirebaseSessions", "No process data for " + dt8Var.a());
            return true;
        }
        dt8Var.getClass();
        bt8 bt8Var = (bt8) map.get(dt8Var.a());
        if (bt8Var != null && bt8Var.a == dt8Var.c && uu5.a(bt8Var.b, (String) dt8Var.d.getValue())) {
            z = false;
        }
        if (z) {
            Log.d("FirebaseSessions", "Process " + dt8Var.a() + " is stale");
        }
        return z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x004b, code lost:
    
        if (jt3.c(r8) == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0037, code lost:
    
        if (jt3.c(r8) == false) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(mea meaVar) {
        long c;
        swb swbVar = meaVar.b;
        qea qeaVar = meaVar.a;
        if (swbVar == null) {
            Log.d("FirebaseSessions", "Session " + qeaVar.a + " has not backgrounded yet");
            return false;
        }
        this.d.getClass();
        swb a = wwb.a();
        int i = jt3.d;
        long d = npe.d(a.a - swbVar.a, nt3.c);
        zfa zfaVar = this.a;
        jt3 c2 = zfaVar.a.c();
        if (c2 != null) {
            c = c2.a;
            if (c > 0) {
            }
        }
        jt3 c3 = zfaVar.b.c();
        if (c3 != null) {
            c = c3.a;
            if (c > 0) {
            }
        }
        c = npe.c(30, nt3.e);
        boolean z = jt3.b(d, c) > 0;
        if (z) {
            Log.d("FirebaseSessions", "Session " + qeaVar.a + " is expired");
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(String str, voa voaVar, dy2 dy2Var) {
        xoa xoaVar;
        int i;
        String str2;
        if (dy2Var instanceof xoa) {
            xoaVar = (xoa) dy2Var;
            int i2 = xoaVar.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                xoaVar.e = i2 - TLObject.FLAG_31;
                Object obj = xoaVar.c;
                zy2 zy2Var = zy2.a;
                i = xoaVar.e;
                if (i != 0) {
                    m3f.b(obj);
                    if (uu5.a(this.k, str)) {
                        return lec.a;
                    }
                    this.k = str;
                    ml4 ml4Var = ml4.a;
                    xoaVar.a = str;
                    xoaVar.b = voaVar;
                    xoaVar.e = 1;
                    obj = ml4Var.b(xoaVar);
                    if (obj == zy2Var) {
                        return zy2Var;
                    }
                } else {
                    if (i != 1) {
                        rmb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    voaVar = xoaVar.b;
                    str = xoaVar.a;
                    m3f.b(obj);
                }
                for (xz2 xz2Var : ((Map) obj).values()) {
                    hfa hfaVar = new hfa(str);
                    xz2Var.getClass();
                    String str3 = "App Quality Sessions session changed: " + hfaVar;
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", str3, null);
                    }
                    u07 u07Var = xz2Var.b;
                    synchronized (u07Var) {
                        if (!Objects.equals((String) u07Var.d, str)) {
                            u07.e0((df4) u07Var.b, (String) u07Var.c, str);
                            u07Var.d = str;
                        }
                    }
                    int ordinal = voaVar.ordinal();
                    if (ordinal == 0) {
                        str2 = "Notified " + gfa.a + " of new session " + str;
                    } else {
                        if (ordinal != 1) {
                            throw new cr2();
                        }
                        str2 = "Notified " + gfa.a + " of new fallback session " + str;
                    }
                    Log.d("FirebaseSessions", str2);
                }
                return lec.a;
            }
        }
        xoaVar = new xoa(this, dy2Var);
        Object obj2 = xoaVar.c;
        zy2 zy2Var2 = zy2.a;
        i = xoaVar.e;
        if (i != 0) {
        }
        while (r5.hasNext()) {
        }
        return lec.a;
    }
}
