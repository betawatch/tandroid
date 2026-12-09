// default package

import android.util.Log;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class zra extends lob implements tv4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ dsa c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zra(dsa dsaVar, gz2 gz2Var, byte b) {
        super(2, gz2Var);
        this.a = b;
        this.c = dsaVar;
    }

    @Override // yg0
    public final gz2 create(Object obj, gz2 gz2Var) {
        byte b = this.a;
        dsa dsaVar = this.c;
        switch (b) {
            case 0:
                return new zra(dsaVar, gz2Var, (byte) 0);
            default:
                return new zra(dsaVar, gz2Var, (byte) 1);
        }
    }

    @Override // tv4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        whc whcVar = whc.a;
        b03 b03Var = (b03) obj;
        gz2 gz2Var = (gz2) obj2;
        switch (b) {
        }
        return ((zra) create(b03Var, gz2Var)).invokeSuspend(whcVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r4v0, types: [c03, java.lang.Object] */
    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        whc whcVar = whc.a;
        byte b2 = 0;
        ?? r2 = 0;
        ?? r4 = c03.a;
        dsa dsaVar = this.c;
        gz2 gz2Var = null;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        f7f.b(obj);
                        return whcVar;
                    }
                    bqb.d("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                f7f.b(obj);
                i37 i37Var = new i37(dsaVar.e.getData(), new yra(dsaVar, null), r2 == true ? 1 : 0, (byte) 28);
                ia3 ia3Var = new ia3(dsaVar, (byte) 2);
                this.b = true;
                return i37Var.i(ia3Var, this) == r4 ? r4 : whcVar;
            default:
                boolean z2 = this.b;
                try {
                    if (!z2) {
                        f7f.b(obj);
                        x93 x93Var = dsaVar.e;
                        bsa bsaVar = new bsa(dsaVar, gz2Var, b2);
                        this.b = true;
                        if (x93Var.a(bsaVar, this) == r4) {
                            whcVar = r4;
                        }
                    } else {
                        if (!z2) {
                            bqb.d("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        f7f.b(obj);
                    }
                    return whcVar;
                } catch (Exception e) {
                    Log.d("FirebaseSessions", "App backgrounded, failed to update data. Message: " + e.getMessage());
                    oha ohaVar = dsaVar.h;
                    if (ohaVar == null) {
                        hx5.e("localSessionData");
                        throw null;
                    }
                    dsaVar.d.getClass();
                    dsaVar.h = oha.a(ohaVar, null, g0c.a(), null, 5);
                    return whcVar;
                }
        }
    }
}
