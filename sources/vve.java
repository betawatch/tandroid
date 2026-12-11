// default package

import java.io.Serializable;
import java.util.concurrent.CancellationException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class vve {
    /* JADX WARN: Removed duplicated region for block: B:30:0x007c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Serializable a(up4 up4Var, vp4 vp4Var, dz2 dz2Var) {
        dq4 dq4Var;
        int i;
        jg9 jg9Var;
        Throwable th;
        t06 t06Var;
        CancellationException cancellationException;
        if (dz2Var instanceof dq4) {
            dq4Var = (dq4) dz2Var;
            int i2 = dq4Var.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                dq4Var.c = i2 - TLObject.FLAG_31;
                Object obj = dq4Var.b;
                i = dq4Var.c;
                if (i != 0) {
                    w6f.b(obj);
                    jg9 jg9Var2 = new jg9();
                    try {
                        vp4 fq4Var = new fq4(vp4Var, jg9Var2);
                        dq4Var.a = jg9Var2;
                        dq4Var.c = 1;
                        Object i3 = up4Var.i(fq4Var, dq4Var);
                        zz2 zz2Var = zz2.a;
                        if (i3 == zz2Var) {
                            return zz2Var;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        jg9Var = jg9Var2;
                        th = (Throwable) jg9Var.a;
                        if (th == null) {
                        }
                        if (th != null) {
                        }
                    }
                } else {
                    if (i != 1) {
                        xpb.d("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    jg9Var = dq4Var.a;
                    try {
                        w6f.b(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        th = (Throwable) jg9Var.a;
                        if ((th == null && th.equals(th)) || ((t06Var = (t06) dq4Var.getContext().get(cl5.c)) != null && t06Var.isCancelled() && (cancellationException = t06Var.getCancellationException()) != null && cancellationException.equals(th))) {
                            throw th;
                        }
                        if (th != null) {
                            return th;
                        }
                        if (th instanceof CancellationException) {
                            mte.a(th, th);
                            throw th;
                        }
                        mte.a(th, th);
                        throw th;
                    }
                }
                return null;
            }
        }
        dq4Var = new dq4(dz2Var);
        Object obj2 = dq4Var.b;
        i = dq4Var.c;
        if (i != 0) {
        }
        return null;
    }
}
