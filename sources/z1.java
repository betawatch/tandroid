// default package

import android.util.Log;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class z1 implements v05 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ z1(ur5 ur5Var, String str) {
        this.a = (byte) 5;
        this.b = str;
    }

    @Override // v05
    public final Object invoke(Object obj) {
        byte b = this.a;
        byte b2 = 2;
        fce fceVar = fce.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                return obj == ((y2) obj2) ? "(this Collection)" : String.valueOf(obj);
            case 1:
                i63 i63Var = (i63) obj2;
                m53 m53Var = (m53) obj;
                m53Var.getClass();
                Executor executor = i63Var.g;
                if (executor != null) {
                    executor.execute(new e63(i63Var, m53Var, (byte) 0));
                    return fceVar;
                }
                g46.f("executor");
                throw null;
            case 2:
                g73 g73Var = (g73) obj2;
                q45 q45Var = (q45) obj;
                q45Var.getClass();
                g73Var.f().execute(new f73(g73Var, q45Var, b2));
                return fceVar;
            case 3:
                n73 n73Var = (n73) obj2;
                m53 m53Var2 = (m53) obj;
                m53Var2.getClass();
                Executor executor2 = n73Var.g;
                if (executor2 != null) {
                    executor2.execute(new m73(n73Var, m53Var2, b2));
                    return fceVar;
                }
                g46.f("executor");
                throw null;
            case 4:
                o23 o23Var = (o23) obj;
                o23Var.getClass();
                Log.w("FirebaseSessions", "CorruptionException in session data DataStore", o23Var);
                return new dra(((era) obj2).a.a(null), null, null);
            case 5:
                String str = (String) obj2;
                yw7 yw7Var = (yw7) obj;
                yw7Var.c(ur5.d, str);
                ur5.f(yw7Var, str);
                return null;
            case 6:
                ((ex7) obj2).f(null);
                return fceVar;
            default:
                qw8 qw8Var = (qw8) obj2;
                int intValue = ((Integer) obj).intValue();
                return qw8Var.e[intValue] + ": " + qw8Var.i(intValue).a();
        }
    }

    public /* synthetic */ z1(ex7 ex7Var, dx7 dx7Var) {
        this.a = (byte) 6;
        this.b = ex7Var;
    }

    public /* synthetic */ z1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
