// default package

import org.telegram.messenger.a;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class z0f {
    public static void a(String str, w46 w46Var, v46 v46Var) {
        b(str, w46Var, v46Var, false);
    }

    public static void b(String str, w46 w46Var, v46 v46Var, boolean z) {
        if (z) {
            try {
                mm7.d(a.b);
            } catch (IllegalStateException e) {
                if (!z) {
                    b(str, w46Var, v46Var, true);
                    return;
                } else {
                    v46Var.l(e);
                    mf4.g(e, false);
                    return;
                }
            } catch (Exception e2) {
                v46Var.l(e2);
                mf4.g(e2, true);
                return;
            } catch (Throwable th) {
                v46Var.l(null);
                mf4.g(th, false);
                return;
            }
        }
        g1f.a().c(str).addOnSuccessListener(new c35((Object) w46Var, (byte) 21)).addOnFailureListener(new c35((Object) v46Var, (byte) 22));
    }
}
