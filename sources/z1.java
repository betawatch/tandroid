// default package

import android.util.Log;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class z1 implements ns4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ z1(jh5 jh5Var, String str) {
        this.a = (byte) 5;
        this.b = str;
    }

    @Override // ns4
    public final Object invoke(Object obj) {
        byte b = this.a;
        byte b2 = 2;
        egf egfVar = egf.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                return obj == ((z2) obj2) ? "(this Collection)" : String.valueOf(obj);
            case 1:
                w03 w03Var = (w03) obj2;
                c03 c03Var = (c03) obj;
                c03Var.getClass();
                Executor executor = w03Var.g;
                if (executor != null) {
                    executor.execute(new s03(w03Var, c03Var, (byte) 0));
                    return egfVar;
                }
                mt5.e("executor");
                throw null;
            case 2:
                t13 t13Var = (t13) obj2;
                hw4 hw4Var = (hw4) obj;
                hw4Var.getClass();
                t13Var.f().execute(new s13(t13Var, hw4Var, b2));
                return egfVar;
            case 3:
                a23 a23Var = (a23) obj2;
                c03 c03Var2 = (c03) obj;
                c03Var2.getClass();
                Executor executor2 = a23Var.g;
                if (executor2 != null) {
                    executor2.execute(new z13(a23Var, c03Var2, b2));
                    return egfVar;
                }
                mt5.e("executor");
                throw null;
            case 4:
                hx2 hx2Var = (hx2) obj;
                hx2Var.getClass();
                Log.w("FirebaseSessions", "CorruptionException in session data DataStore", hx2Var);
                return new t8a(((u8a) obj2).a.a(null), null, null);
            case 5:
                String str = (String) obj2;
                tk7 tk7Var = (tk7) obj;
                tk7Var.c(jh5.d, str);
                jh5.f(tk7Var, str);
                return null;
            case 6:
                ((zk7) obj2).f(null);
                return egfVar;
            default:
                kj8 kj8Var = (kj8) obj2;
                int intValue = ((Integer) obj).intValue();
                return kj8Var.e[intValue] + ": " + kj8Var.i(intValue).a();
        }
    }

    public /* synthetic */ z1(zk7 zk7Var, yk7 yk7Var) {
        this.a = (byte) 6;
        this.b = zk7Var;
    }

    public /* synthetic */ z1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
