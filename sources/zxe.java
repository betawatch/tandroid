// default package

import java.io.Serializable;
import java.util.concurrent.CancellationException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class zxe {
    /* JADX WARN: Removed duplicated region for block: B:30:0x007c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Serializable a(jq4 jq4Var, kq4 kq4Var, qz2 qz2Var) {
        sq4 sq4Var;
        int i;
        oh9 oh9Var;
        Throwable th;
        r16 r16Var;
        CancellationException cancellationException;
        if (qz2Var instanceof sq4) {
            sq4Var = (sq4) qz2Var;
            int i2 = sq4Var.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                sq4Var.c = i2 - TLObject.FLAG_31;
                Object obj = sq4Var.b;
                i = sq4Var.c;
                if (i != 0) {
                    a9f.b(obj);
                    oh9 oh9Var2 = new oh9();
                    try {
                        kq4 uq4Var = new uq4(kq4Var, oh9Var2);
                        sq4Var.a = oh9Var2;
                        sq4Var.c = 1;
                        Object g = jq4Var.g(uq4Var, sq4Var);
                        m03 m03Var = m03.a;
                        if (g == m03Var) {
                            return m03Var;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        oh9Var = oh9Var2;
                        th = (Throwable) oh9Var.a;
                        if (th == null) {
                        }
                        if (th != null) {
                        }
                    }
                } else {
                    if (i != 1) {
                        prb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    oh9Var = sq4Var.a;
                    try {
                        a9f.b(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        th = (Throwable) oh9Var.a;
                        if ((th == null && th.equals(th)) || ((r16Var = (r16) sq4Var.getContext().get(zl5.c)) != null && r16Var.isCancelled() && (cancellationException = r16Var.getCancellationException()) != null && cancellationException.equals(th))) {
                            throw th;
                        }
                        if (th != null) {
                            return th;
                        }
                        if (th instanceof CancellationException) {
                            uve.a(th, th);
                            throw th;
                        }
                        uve.a(th, th);
                        throw th;
                    }
                }
                return null;
            }
        }
        sq4Var = new sq4(qz2Var);
        Object obj2 = sq4Var.b;
        i = sq4Var.c;
        if (i != 0) {
        }
        return null;
    }
}
