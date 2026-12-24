// default package

import android.util.Log;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class xua extends lsb implements qw4 {
    public boolean a;
    public /* synthetic */ kq4 b;
    public /* synthetic */ Throwable c;
    public final /* synthetic */ cva d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xua(cva cvaVar, nz2 nz2Var) {
        super(3, nz2Var);
        this.d = cvaVar;
    }

    @Override // qw4
    public final Object a(Object obj, Object obj2, Object obj3) {
        xua xuaVar = new xua(this.d, (nz2) obj3);
        xuaVar.b = (kq4) obj;
        xuaVar.c = (Throwable) obj2;
        return xuaVar.invokeSuspend(emc.a);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        boolean z = this.a;
        if (!z) {
            jcf.b(obj);
            kq4 kq4Var = this.b;
            Throwable th = this.c;
            wka a = this.d.b.a(null);
            ska skaVar = new ska(a, null, null);
            Log.d("FirebaseSessions", "Init session datastore failed with exception message: " + th.getMessage() + ". Emit fallback session " + a.a);
            this.b = null;
            this.a = true;
            Object c = kq4Var.c(skaVar, this);
            j03 j03Var = j03.a;
            if (c == j03Var) {
                return j03Var;
            }
        } else {
            if (!z) {
                cub.b("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            jcf.b(obj);
        }
        return emc.a;
    }
}
