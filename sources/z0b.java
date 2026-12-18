// default package

import android.util.Log;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class z0b extends gyb implements n05 {
    public boolean a;
    public /* synthetic */ eu4 b;
    public /* synthetic */ Throwable c;
    public final /* synthetic */ e1b d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0b(e1b e1bVar, v03 v03Var) {
        super(3, v03Var);
        this.d = e1bVar;
    }

    @Override // n05
    public final Object a(Object obj, Object obj2, Object obj3) {
        z0b z0bVar = new z0b(this.d, (v03) obj3);
        z0bVar.b = (eu4) obj;
        z0bVar.c = (Throwable) obj2;
        return z0bVar.invokeSuspend(fsc.a);
    }

    @Override // jh0
    public final Object invokeSuspend(Object obj) {
        boolean z = this.a;
        if (!z) {
            wjf.b(obj);
            eu4 eu4Var = this.b;
            Throwable th = this.c;
            xqa a = this.d.b.a(null);
            tqa tqaVar = new tqa(a, null, null);
            Log.d("FirebaseSessions", "Init session datastore failed with exception message: " + th.getMessage() + ". Emit fallback session " + a.a);
            this.b = null;
            this.a = true;
            Object c = eu4Var.c(tqaVar, this);
            r13 r13Var = r13.a;
            if (c == r13Var) {
                return r13Var;
            }
        } else {
            if (!z) {
                wzb.b("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            wjf.b(obj);
        }
        return fsc.a;
    }
}
