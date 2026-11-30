// default package

import java.io.Serializable;
import java.util.concurrent.CancellationException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class yoe {
    /* JADX WARN: Removed duplicated region for block: B:30:0x007c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Serializable a(jn4 jn4Var, kn4 kn4Var, ix2 ix2Var) {
        sn4 sn4Var;
        int i;
        xa9 xa9Var;
        Throwable th;
        fw5 fw5Var;
        CancellationException cancellationException;
        if (ix2Var instanceof sn4) {
            sn4Var = (sn4) ix2Var;
            int i2 = sn4Var.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                sn4Var.c = i2 - TLObject.FLAG_31;
                Object obj = sn4Var.b;
                i = sn4Var.c;
                if (i != 0) {
                    k0f.b(obj);
                    xa9 xa9Var2 = new xa9();
                    try {
                        kn4 un4Var = new un4(kn4Var, xa9Var2);
                        sn4Var.a = xa9Var2;
                        sn4Var.c = 1;
                        Object k = jn4Var.k(un4Var, sn4Var);
                        ey2 ey2Var = ey2.a;
                        if (k == ey2Var) {
                            return ey2Var;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        xa9Var = xa9Var2;
                        th = (Throwable) xa9Var.a;
                        if (th == null) {
                        }
                        if (th != null) {
                        }
                    }
                } else {
                    if (i != 1) {
                        wtb.i("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    xa9Var = sn4Var.a;
                    try {
                        k0f.b(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        th = (Throwable) xa9Var.a;
                        if ((th == null && th.equals(th)) || ((fw5Var = (fw5) sn4Var.getContext().get(og5.c)) != null && fw5Var.isCancelled() && (cancellationException = fw5Var.getCancellationException()) != null && cancellationException.equals(th))) {
                            throw th;
                        }
                        if (th != null) {
                            return th;
                        }
                        if (th instanceof CancellationException) {
                            hne.a(th, th);
                            throw th;
                        }
                        hne.a(th, th);
                        throw th;
                    }
                }
                return null;
            }
        }
        sn4Var = new sn4(ix2Var);
        Object obj2 = sn4Var.b;
        i = sn4Var.c;
        if (i != 0) {
        }
        return null;
    }
}
