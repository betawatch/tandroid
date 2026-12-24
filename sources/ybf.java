// default package

import java.util.concurrent.Future;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class ybf {
    public static Object a(Future future) {
        Object obj;
        alf.s(future.isDone(), "Future was expected to be done: %s", future);
        boolean z = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    public static p06 b(Exception exc) {
        p06 p06Var = new p06();
        p06Var.m(exc);
        return p06Var;
    }

    public static q06 c(Object obj) {
        return obj == null ? q06.b : new q06(obj);
    }
}
