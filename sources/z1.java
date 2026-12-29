// default package

import android.util.Log;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class z1 implements xw4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ z1(jm5 jm5Var, String str) {
        this.a = (byte) 5;
        this.b = str;
    }

    @Override // xw4
    public final Object invoke(Object obj) {
        byte b = this.a;
        byte b2 = 2;
        a8f a8fVar = a8f.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                return obj == ((y2) obj2) ? "(this Collection)" : String.valueOf(obj);
            case 1:
                n33 n33Var = (n33) obj2;
                t23 t23Var = (t23) obj;
                t23Var.getClass();
                Executor executor = n33Var.g;
                if (executor != null) {
                    executor.execute(new j33(n33Var, t23Var, (byte) 0));
                    return a8fVar;
                }
                vy5.f("executor");
                throw null;
            case 2:
                l43 l43Var = (l43) obj2;
                r05 r05Var = (r05) obj;
                r05Var.getClass();
                l43Var.f().execute(new k43(l43Var, r05Var, b2));
                return a8fVar;
            case 3:
                s43 s43Var = (s43) obj2;
                t23 t23Var2 = (t23) obj;
                t23Var2.getClass();
                Executor executor2 = s43Var.g;
                if (executor2 != null) {
                    executor2.execute(new r43(s43Var, t23Var2, b2));
                    return a8fVar;
                }
                vy5.f("executor");
                throw null;
            case 4:
                wz2 wz2Var = (wz2) obj;
                wz2Var.getClass();
                Log.w("FirebaseSessions", "CorruptionException in session data DataStore", wz2Var);
                return new oja(((pja) obj2).a.a(null), null, null);
            case 5:
                String str = (String) obj2;
                nr7 nr7Var = (nr7) obj;
                nr7Var.c(jm5.d, str);
                jm5.f(nr7Var, str);
                return null;
            case 6:
                ((tr7) obj2).f(null);
                return a8fVar;
            default:
                yq8 yq8Var = (yq8) obj2;
                int intValue = ((Integer) obj).intValue();
                return yq8Var.e[intValue] + ": " + yq8Var.i(intValue).a();
        }
    }

    public /* synthetic */ z1(tr7 tr7Var, sr7 sr7Var) {
        this.a = (byte) 6;
        this.b = tr7Var;
    }

    public /* synthetic */ z1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
