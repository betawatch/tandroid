// default package

import java.util.concurrent.Future;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class vaf {
    public static Object a(Future future) {
        Object obj;
        tjf.s(future.isDone(), "Future was expected to be done: %s", future);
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

    public static l06 b(Exception exc) {
        l06 l06Var = new l06();
        l06Var.m(exc);
        return l06Var;
    }

    public static m06 c(Object obj) {
        return obj == null ? m06.b : new m06(obj);
    }
}
