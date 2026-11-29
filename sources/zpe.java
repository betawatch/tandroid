// default package

import java.io.Serializable;
import java.util.concurrent.CancellationException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class zpe {
    /* JADX WARN: Removed duplicated region for block: B:30:0x007c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Serializable a(pn4 pn4Var, qn4 qn4Var, fy2 fy2Var) {
        xn4 xn4Var;
        int i;
        hb9 hb9Var;
        Throwable th;
        ax5 ax5Var;
        CancellationException cancellationException;
        if (fy2Var instanceof xn4) {
            xn4Var = (xn4) fy2Var;
            int i2 = xn4Var.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                xn4Var.c = i2 - TLObject.FLAG_31;
                Object obj = xn4Var.b;
                i = xn4Var.c;
                if (i != 0) {
                    w0f.b(obj);
                    hb9 hb9Var2 = new hb9();
                    try {
                        qn4 zn4Var = new zn4(qn4Var, hb9Var2);
                        xn4Var.a = hb9Var2;
                        xn4Var.c = 1;
                        Object j = pn4Var.j(zn4Var, xn4Var);
                        bz2 bz2Var = bz2.a;
                        if (j == bz2Var) {
                            return bz2Var;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        hb9Var = hb9Var2;
                        th = (Throwable) hb9Var.a;
                        if (th == null) {
                        }
                        if (th != null) {
                        }
                    }
                } else {
                    if (i != 1) {
                        okb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hb9Var = xn4Var.a;
                    try {
                        w0f.b(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        th = (Throwable) hb9Var.a;
                        if ((th == null && th.equals(th)) || ((ax5Var = (ax5) xn4Var.getContext().get(jh5.c)) != null && ax5Var.isCancelled() && (cancellationException = ax5Var.getCancellationException()) != null && cancellationException.equals(th))) {
                            throw th;
                        }
                        if (th != null) {
                            return th;
                        }
                        if (th instanceof CancellationException) {
                            une.a(th, th);
                            throw th;
                        }
                        une.a(th, th);
                        throw th;
                    }
                }
                return null;
            }
        }
        xn4Var = new xn4(fy2Var);
        Object obj2 = xn4Var.b;
        i = xn4Var.c;
        if (i != 0) {
        }
        return null;
    }
}
