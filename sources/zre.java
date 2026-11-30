// default package

import java.util.concurrent.Future;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class zre {
    public static Object a(Future future) {
        Object obj;
        boolean z = false;
        if (!future.isDone()) {
            llb.g(y3f.a("Future was expected to be done: %s", future));
            return null;
        }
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

    public static fq5 b(RuntimeException runtimeException) {
        fq5 fq5Var = new fq5();
        fq5Var.m(runtimeException);
        return fq5Var;
    }

    public static gq5 c(Object obj) {
        return obj == null ? gq5.b : new gq5(obj);
    }
}
