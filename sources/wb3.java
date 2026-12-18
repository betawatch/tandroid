// default package

import android.util.Log;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class wb3 extends gyb implements l05 {
    public final /* synthetic */ byte a;
    public /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wb3(qqa qqaVar, v03 v03Var) {
        super(2, v03Var);
        this.a = (byte) 2;
        this.b = qqaVar;
    }

    @Override // jh0
    public final v03 create(Object obj, v03 v03Var) {
        switch (this.a) {
            case 0:
                wb3 wb3Var = new wb3(2, v03Var, (byte) 0);
                wb3Var.b = obj;
                return wb3Var;
            case 1:
                wb3 wb3Var2 = new wb3(2, v03Var, (byte) 1);
                wb3Var2.b = obj;
                return wb3Var2;
            default:
                return new wb3((qqa) this.b, v03Var);
        }
    }

    @Override // l05
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        fsc fscVar = fsc.a;
        switch (b) {
            case 0:
                return ((wb3) create((aib) obj, (v03) obj2)).invokeSuspend(fscVar);
            case 1:
                ((wb3) create((String) obj, (v03) obj2)).invokeSuspend(fscVar);
                return fscVar;
            default:
                return ((wb3) create((qqa) obj, (v03) obj2)).invokeSuspend(fscVar);
        }
    }

    @Override // jh0
    public final Object invokeSuspend(Object obj) {
        switch (this.a) {
            case 0:
                wjf.b(obj);
                return Boolean.valueOf(!(((aib) this.b) instanceof kp4));
            case 1:
                wjf.b(obj);
                Log.e("FirebaseSessions", "Error failed to fetch the remote configs: " + ((String) this.b));
                return fsc.a;
            default:
                wjf.b(obj);
                return (qqa) this.b;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wb3(int i, v03 v03Var, byte b) {
        super(i, v03Var);
        this.a = b;
    }
}
