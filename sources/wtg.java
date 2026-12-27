// default package

import java.util.concurrent.Future;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class wtg {
    public static Object a(Future future) {
        Object obj;
        v2h.s(future.isDone(), "Future was expected to be done: %s", future);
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

    public static f06 b(Exception exc) {
        f06 f06Var = new f06();
        f06Var.m(exc);
        return f06Var;
    }

    public static g06 c(Object obj) {
        return obj == null ? g06.b : new g06(obj);
    }
}
