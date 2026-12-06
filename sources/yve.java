// default package

import java.util.concurrent.Future;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class yve {
    public static Object a(Future future) {
        Object obj;
        boolean z = false;
        if (!future.isDone()) {
            fpb.c(y7f.a("Future was expected to be done: %s", future));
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

    public static ls5 b(RuntimeException runtimeException) {
        ls5 ls5Var = new ls5();
        ls5Var.m(runtimeException);
        return ls5Var;
    }

    public static ms5 c(Object obj) {
        return obj == null ? ms5.b : new ms5(obj);
    }
}
