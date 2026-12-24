// default package

import android.util.Log;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class yua extends lsb implements ow4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ cva c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yua(cva cvaVar, nz2 nz2Var, byte b) {
        super(2, nz2Var);
        this.a = b;
        this.c = cvaVar;
    }

    @Override // yg0
    public final nz2 create(Object obj, nz2 nz2Var) {
        byte b = this.a;
        cva cvaVar = this.c;
        switch (b) {
            case 0:
                return new yua(cvaVar, nz2Var, (byte) 0);
            default:
                return new yua(cvaVar, nz2Var, (byte) 1);
        }
    }

    @Override // ow4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        emc emcVar = emc.a;
        i03 i03Var = (i03) obj;
        nz2 nz2Var = (nz2) obj2;
        switch (b) {
        }
        return ((yua) create(i03Var, nz2Var)).invokeSuspend(emcVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r4v0, types: [j03, java.lang.Object] */
    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        emc emcVar = emc.a;
        byte b2 = 0;
        ?? r2 = 0;
        ?? r4 = j03.a;
        cva cvaVar = this.c;
        nz2 nz2Var = null;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        icf.b(obj);
                        return emcVar;
                    }
                    cub.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                icf.b(obj);
                a57 a57Var = new a57(cvaVar.e.getData(), new xua(cvaVar, null), r2 == true ? 1 : 0, (byte) 29);
                pa3 pa3Var = new pa3(cvaVar, (byte) 2);
                this.b = true;
                return a57Var.e(pa3Var, this) == r4 ? r4 : emcVar;
            default:
                boolean z2 = this.b;
                try {
                    if (!z2) {
                        icf.b(obj);
                        ea3 ea3Var = cvaVar.e;
                        ava avaVar = new ava(cvaVar, nz2Var, b2);
                        this.b = true;
                        if (ea3Var.a(avaVar, this) == r4) {
                            emcVar = r4;
                        }
                    } else {
                        if (!z2) {
                            cub.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        icf.b(obj);
                    }
                    return emcVar;
                } catch (Exception e) {
                    Log.d("FirebaseSessions", "App backgrounded, failed to update data. Message: " + e.getMessage());
                    ska skaVar = cvaVar.h;
                    if (skaVar == null) {
                        ry5.e("localSessionData");
                        throw null;
                    }
                    cvaVar.d.getClass();
                    cvaVar.h = ska.a(skaVar, null, q4c.a(), null, 5);
                    return emcVar;
                }
        }
    }
}
