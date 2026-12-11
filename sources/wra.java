// default package

import android.util.Log;
import j$.util.Objects;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class wra {
    public final uia a;
    public final rha b;
    public final qha c;
    public final b0c d;
    public final v93 e;
    public final dw8 f;
    public final qz2 g;
    public gha h;
    public boolean i;
    public boolean j;
    public String k;

    public wra(uia uiaVar, rha rhaVar, qha qhaVar, b0c b0cVar, v93 v93Var, dw8 dw8Var, qz2 qz2Var) {
        uiaVar.getClass();
        rhaVar.getClass();
        qhaVar.getClass();
        b0cVar.getClass();
        v93Var.getClass();
        dw8Var.getClass();
        qz2Var.getClass();
        this.a = uiaVar;
        this.b = rhaVar;
        this.c = qhaVar;
        this.d = b0cVar;
        this.e = v93Var;
        this.f = dw8Var;
        this.g = qz2Var;
        this.k = "";
        q3e.b(nne.a(qz2Var), new sra(this, null, (byte) 0));
    }

    public final void a() {
        this.i = false;
        if (this.h == null) {
            Log.d("FirebaseSessions", "App backgrounded, but local SessionData not initialized");
            return;
        }
        Log.d("FirebaseSessions", "App backgrounded on " + this.f.a());
        q3e.b(nne.a(this.g), new sra(this, null, (byte) 1));
    }

    public final void b() {
        byte b = 1;
        this.i = true;
        gha ghaVar = this.h;
        if (ghaVar == null) {
            this.j = true;
            Log.d("FirebaseSessions", "App foregrounded, but local SessionData not initialized");
            return;
        }
        dz2 dz2Var = null;
        if (ghaVar == null) {
            fx5.e("localSessionData");
            throw null;
        }
        Log.d("FirebaseSessions", "App foregrounded on " + this.f.a());
        if (d(ghaVar) || c(ghaVar)) {
            q3e.b(nne.a(this.g), new om4(this, ghaVar, dz2Var, b));
        }
    }

    public final boolean c(gha ghaVar) {
        Map map = ghaVar.c;
        boolean z = true;
        dw8 dw8Var = this.f;
        if (map == null) {
            Log.d("FirebaseSessions", "No process data for " + dw8Var.a());
            return true;
        }
        dw8Var.getClass();
        bw8 bw8Var = (bw8) map.get(dw8Var.a());
        if (bw8Var != null && bw8Var.a == dw8Var.c && fx5.a(bw8Var.b, (String) dw8Var.d.getValue())) {
            z = false;
        }
        if (z) {
            Log.d("FirebaseSessions", "Process " + dw8Var.a() + " is stale");
        }
        return z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x004b, code lost:
    
        if (lu3.c(r8) == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0037, code lost:
    
        if (lu3.c(r8) == false) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(gha ghaVar) {
        long c;
        xzb xzbVar = ghaVar.b;
        kha khaVar = ghaVar.a;
        if (xzbVar == null) {
            Log.d("FirebaseSessions", "Session " + khaVar.a + " has not backgrounded yet");
            return false;
        }
        this.d.getClass();
        xzb a = b0c.a();
        int i = lu3.d;
        long d = rse.d(a.a - xzbVar.a, pu3.c);
        uia uiaVar = this.a;
        lu3 c2 = uiaVar.a.c();
        if (c2 != null) {
            c = c2.a;
            if (c > 0) {
            }
        }
        lu3 c3 = uiaVar.b.c();
        if (c3 != null) {
            c = c3.a;
            if (c > 0) {
            }
        }
        c = rse.c(30, pu3.e);
        boolean z = lu3.b(d, c) > 0;
        if (z) {
            Log.d("FirebaseSessions", "Session " + khaVar.a + " is expired");
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(String str, tra traVar, dz2 dz2Var) {
        vra vraVar;
        int i;
        String str2;
        if (dz2Var instanceof vra) {
            vraVar = (vra) dz2Var;
            int i2 = vraVar.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                vraVar.e = i2 - TLObject.FLAG_31;
                Object obj = vraVar.c;
                zz2 zz2Var = zz2.a;
                i = vraVar.e;
                if (i != 0) {
                    w6f.b(obj);
                    if (fx5.a(this.k, str)) {
                        return mhc.a;
                    }
                    this.k = str;
                    vm4 vm4Var = vm4.a;
                    vraVar.a = str;
                    vraVar.b = traVar;
                    vraVar.e = 1;
                    obj = vm4Var.b(vraVar);
                    if (obj == zz2Var) {
                        return zz2Var;
                    }
                } else {
                    if (i != 1) {
                        xpb.d("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    traVar = vraVar.b;
                    str = vraVar.a;
                    w6f.b(obj);
                }
                for (x03 x03Var : ((Map) obj).values()) {
                    bia biaVar = new bia(str);
                    x03Var.getClass();
                    String str3 = "App Quality Sessions session changed: " + biaVar;
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", str3, null);
                    }
                    x27 x27Var = x03Var.b;
                    synchronized (x27Var) {
                        if (!Objects.equals((String) x27Var.d, str)) {
                            x27.d0((qg4) x27Var.b, (String) x27Var.c, str);
                            x27Var.d = str;
                        }
                    }
                    int ordinal = traVar.ordinal();
                    if (ordinal == 0) {
                        str2 = "Notified " + aia.a + " of new session " + str;
                    } else {
                        if (ordinal != 1) {
                            throw new yr2();
                        }
                        str2 = "Notified " + aia.a + " of new fallback session " + str;
                    }
                    Log.d("FirebaseSessions", str2);
                }
                return mhc.a;
            }
        }
        vraVar = new vra(this, dz2Var);
        Object obj2 = vraVar.c;
        zz2 zz2Var2 = zz2.a;
        i = vraVar.e;
        if (i != 0) {
        }
        while (r5.hasNext()) {
        }
        return mhc.a;
    }
}
