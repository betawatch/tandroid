// default package

import android.util.Log;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class yra extends lob implements vv4 {
    public boolean a;
    public /* synthetic */ xp4 b;
    public /* synthetic */ Throwable c;
    public final /* synthetic */ dsa d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yra(dsa dsaVar, gz2 gz2Var) {
        super(3, gz2Var);
        this.d = dsaVar;
    }

    @Override // vv4
    public final Object a(Object obj, Object obj2, Object obj3) {
        yra yraVar = new yra(this.d, (gz2) obj3);
        yraVar.b = (xp4) obj;
        yraVar.c = (Throwable) obj2;
        return yraVar.invokeSuspend(whc.a);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        boolean z = this.a;
        if (!z) {
            f7f.b(obj);
            xp4 xp4Var = this.b;
            Throwable th = this.c;
            sha a = this.d.b.a(null);
            oha ohaVar = new oha(a, null, null);
            Log.d("FirebaseSessions", "Init session datastore failed with exception message: " + th.getMessage() + ". Emit fallback session " + a.a);
            this.b = null;
            this.a = true;
            Object c = xp4Var.c(ohaVar, this);
            c03 c03Var = c03.a;
            if (c == c03Var) {
                return c03Var;
            }
        } else {
            if (!z) {
                bqb.d("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            f7f.b(obj);
        }
        return whc.a;
    }
}
