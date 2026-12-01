// default package

import android.util.Log;
import j$.util.Objects;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class xoa {
    public final yfa a;
    public final wea b;
    public final vea c;
    public final uwb d;
    public final u83 e;
    public final ct8 f;
    public final qy2 g;
    public lea h;
    public boolean i;
    public boolean j;
    public String k;

    public xoa(yfa yfaVar, wea weaVar, vea veaVar, uwb uwbVar, u83 u83Var, ct8 ct8Var, qy2 qy2Var) {
        yfaVar.getClass();
        weaVar.getClass();
        veaVar.getClass();
        uwbVar.getClass();
        u83Var.getClass();
        ct8Var.getClass();
        qy2Var.getClass();
        this.a = yfaVar;
        this.b = weaVar;
        this.c = veaVar;
        this.d = uwbVar;
        this.e = u83Var;
        this.f = ct8Var;
        this.g = qy2Var;
        this.k = "";
        j0e.b(ike.a(qy2Var), new toa(this, null, (byte) 0));
    }

    public final void a() {
        this.i = false;
        if (this.h == null) {
            Log.d("FirebaseSessions", "App backgrounded, but local SessionData not initialized");
            return;
        }
        Log.d("FirebaseSessions", "App backgrounded on " + this.f.a());
        j0e.b(ike.a(this.g), new toa(this, null, (byte) 1));
    }

    public final void b() {
        byte b = 1;
        this.i = true;
        lea leaVar = this.h;
        if (leaVar == null) {
            this.j = true;
            Log.d("FirebaseSessions", "App foregrounded, but local SessionData not initialized");
            return;
        }
        dy2 dy2Var = null;
        if (leaVar == null) {
            vu5.e("localSessionData");
            throw null;
        }
        Log.d("FirebaseSessions", "App foregrounded on " + this.f.a());
        if (d(leaVar) || c(leaVar)) {
            j0e.b(ike.a(this.g), new el4(this, leaVar, dy2Var, b));
        }
    }

    public final boolean c(lea leaVar) {
        Map map = leaVar.c;
        boolean z = true;
        ct8 ct8Var = this.f;
        if (map == null) {
            Log.d("FirebaseSessions", "No process data for " + ct8Var.a());
            return true;
        }
        ct8Var.getClass();
        at8 at8Var = (at8) map.get(ct8Var.a());
        if (at8Var != null && at8Var.a == ct8Var.c && vu5.a(at8Var.b, (String) ct8Var.d.getValue())) {
            z = false;
        }
        if (z) {
            Log.d("FirebaseSessions", "Process " + ct8Var.a() + " is stale");
        }
        return z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x004b, code lost:
    
        if (kt3.c(r8) == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0037, code lost:
    
        if (kt3.c(r8) == false) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(lea leaVar) {
        long c;
        qwb qwbVar = leaVar.b;
        pea peaVar = leaVar.a;
        if (qwbVar == null) {
            Log.d("FirebaseSessions", "Session " + peaVar.a + " has not backgrounded yet");
            return false;
        }
        this.d.getClass();
        qwb a = uwb.a();
        int i = kt3.d;
        long d = mpe.d(a.a - qwbVar.a, ot3.c);
        yfa yfaVar = this.a;
        kt3 c2 = yfaVar.a.c();
        if (c2 != null) {
            c = c2.a;
            if (c > 0) {
            }
        }
        kt3 c3 = yfaVar.b.c();
        if (c3 != null) {
            c = c3.a;
            if (c > 0) {
            }
        }
        c = mpe.c(30, ot3.e);
        boolean z = kt3.b(d, c) > 0;
        if (z) {
            Log.d("FirebaseSessions", "Session " + peaVar.a + " is expired");
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(String str, uoa uoaVar, dy2 dy2Var) {
        woa woaVar;
        int i;
        String str2;
        if (dy2Var instanceof woa) {
            woaVar = (woa) dy2Var;
            int i2 = woaVar.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                woaVar.e = i2 - TLObject.FLAG_31;
                Object obj = woaVar.c;
                zy2 zy2Var = zy2.a;
                i = woaVar.e;
                if (i != 0) {
                    l3f.b(obj);
                    if (vu5.a(this.k, str)) {
                        return jec.a;
                    }
                    this.k = str;
                    ml4 ml4Var = ml4.a;
                    woaVar.a = str;
                    woaVar.b = uoaVar;
                    woaVar.e = 1;
                    obj = ml4Var.b(woaVar);
                    if (obj == zy2Var) {
                        return zy2Var;
                    }
                } else {
                    if (i != 1) {
                        qmb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    uoaVar = woaVar.b;
                    str = woaVar.a;
                    l3f.b(obj);
                }
                for (xz2 xz2Var : ((Map) obj).values()) {
                    gfa gfaVar = new gfa(str);
                    xz2Var.getClass();
                    String str3 = "App Quality Sessions session changed: " + gfaVar;
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", str3, null);
                    }
                    v07 v07Var = xz2Var.b;
                    synchronized (v07Var) {
                        if (!Objects.equals((String) v07Var.d, str)) {
                            v07.e0((ef4) v07Var.b, (String) v07Var.c, str);
                            v07Var.d = str;
                        }
                    }
                    int ordinal = uoaVar.ordinal();
                    if (ordinal == 0) {
                        str2 = "Notified " + ffa.a + " of new session " + str;
                    } else {
                        if (ordinal != 1) {
                            throw new cr2();
                        }
                        str2 = "Notified " + ffa.a + " of new fallback session " + str;
                    }
                    Log.d("FirebaseSessions", str2);
                }
                return jec.a;
            }
        }
        woaVar = new woa(this, dy2Var);
        Object obj2 = woaVar.c;
        zy2 zy2Var2 = zy2.a;
        i = woaVar.e;
        if (i != 0) {
        }
        while (r5.hasNext()) {
        }
        return jec.a;
    }
}
