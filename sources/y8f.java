// default package

import java.io.Serializable;
import java.util.concurrent.CancellationException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class y8f {
    /* JADX WARN: Removed duplicated region for block: B:30:0x007c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Serializable a(du4 du4Var, eu4 eu4Var, v03 v03Var) {
        mu4 mu4Var;
        int i;
        mo9 mo9Var;
        Throwable th;
        z66 z66Var;
        CancellationException cancellationException;
        if (v03Var instanceof mu4) {
            mu4Var = (mu4) v03Var;
            int i2 = mu4Var.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                mu4Var.c = i2 - TLObject.FLAG_31;
                Object obj = mu4Var.b;
                i = mu4Var.c;
                if (i != 0) {
                    wjf.b(obj);
                    mo9 mo9Var2 = new mo9();
                    try {
                        eu4 ou4Var = new ou4(eu4Var, mo9Var2);
                        mu4Var.a = mo9Var2;
                        mu4Var.c = 1;
                        Object d = du4Var.d(ou4Var, mu4Var);
                        r13 r13Var = r13.a;
                        if (d == r13Var) {
                            return r13Var;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        mo9Var = mo9Var2;
                        th = (Throwable) mo9Var.a;
                        if (th == null) {
                        }
                        if (th != null) {
                        }
                    }
                } else {
                    if (i != 1) {
                        wzb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mo9Var = mu4Var.a;
                    try {
                        wjf.b(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        th = (Throwable) mo9Var.a;
                        if ((th == null && th.equals(th)) || ((z66Var = (z66) mu4Var.getContext().get(bt7.b)) != null && z66Var.isCancelled() && (cancellationException = z66Var.getCancellationException()) != null && cancellationException.equals(th))) {
                            throw th;
                        }
                        if (th != null) {
                            return th;
                        }
                        if (th instanceof CancellationException) {
                            v6f.a(th, th);
                            throw th;
                        }
                        v6f.a(th, th);
                        throw th;
                    }
                }
                return null;
            }
        }
        mu4Var = new mu4(v03Var);
        Object obj2 = mu4Var.b;
        i = mu4Var.c;
        if (i != 0) {
        }
        return null;
    }
}
