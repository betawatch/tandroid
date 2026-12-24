// default package

import j$.util.Objects;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class w7e extends g3e implements d6e {
    public d6e n;
    public ScheduledFuture r;

    public static Object e(Object obj) {
        if (obj instanceof o2e) {
            RuntimeException runtimeException = ((o2e) obj).b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(runtimeException);
            throw cancellationException;
        }
        if (!(obj instanceof r2e)) {
            if (obj == g3e.d) {
                return null;
            }
            return obj;
        }
        Throwable th = ((r2e) obj).a;
        if (th != null) {
            throw new ExecutionException(th);
        }
        g3e.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "getDoneValue", "Failure.exception is unexpectedly null.");
        throw new ExecutionException(r2e.c.a);
    }

    public static boolean g(Object obj) {
        return !(obj instanceof p2e);
    }

    public static Object h(d6e d6eVar) {
        Object obj;
        Throwable d;
        if (d6eVar instanceof w7e) {
            Object obj2 = ((w7e) d6eVar).a;
            if (obj2 instanceof o2e) {
                o2e o2eVar = (o2e) obj2;
                if (o2eVar.a) {
                    RuntimeException runtimeException = o2eVar.b;
                    obj2 = runtimeException != null ? new o2e(false, runtimeException) : o2e.d;
                }
            }
            Objects.requireNonNull(obj2);
            return obj2;
        }
        if ((d6eVar instanceof g3e) && (d = ((g3e) d6eVar).d()) != null) {
            return new r2e(d);
        }
        boolean isCancelled = d6eVar.isCancelled();
        boolean z = true;
        if ((!g3e.f) && isCancelled) {
            o2e o2eVar2 = o2e.d;
            Objects.requireNonNull(o2eVar2);
            return o2eVar2;
        }
        boolean z2 = false;
        while (true) {
            try {
                try {
                    obj = d6eVar.get();
                    break;
                } catch (InterruptedException unused) {
                    z2 = z;
                } catch (Throwable th) {
                    if (z2) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            } catch (Error e) {
                e = e;
                return new r2e(e);
            } catch (CancellationException e2) {
                return !isCancelled ? new r2e(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: ".concat(String.valueOf(d6eVar)), e2)) : new o2e(false, e2);
            } catch (ExecutionException e3) {
                return isCancelled ? new o2e(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(d6eVar)), e3)) : new r2e(e3.getCause());
            } catch (Exception e4) {
                e = e4;
                return new r2e(e);
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        return isCancelled ? new o2e(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(d6eVar)))) : obj == null ? g3e.d : obj;
    }

    public static void j(w7e w7eVar) {
        s2e s2eVar;
        s2e s2eVar2 = null;
        while (true) {
            w7eVar.getClass();
            for (a3e b = g3e.h.b(w7eVar); b != null; b = b.b) {
                Thread thread = b.a;
                if (thread != null) {
                    b.a = null;
                    LockSupport.unpark(thread);
                }
            }
            d6e d6eVar = w7eVar.n;
            if ((d6eVar != null) & (w7eVar.a instanceof o2e)) {
                Object obj = w7eVar.a;
                d6eVar.cancel((obj instanceof o2e) && ((o2e) obj).a);
            }
            ScheduledFuture scheduledFuture = w7eVar.r;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            w7eVar.n = null;
            w7eVar.r = null;
            s2e s2eVar3 = s2eVar2;
            s2e a = g3e.h.a(w7eVar);
            s2e s2eVar4 = s2eVar3;
            while (a != null) {
                s2e s2eVar5 = a.c;
                a.c = s2eVar4;
                s2eVar4 = a;
                a = s2eVar5;
            }
            while (s2eVar4 != null) {
                Runnable runnable = s2eVar4.a;
                s2eVar = s2eVar4.c;
                Objects.requireNonNull(runnable);
                if (runnable instanceof p2e) {
                    p2e p2eVar = (p2e) runnable;
                    w7eVar = p2eVar.a;
                    if (w7eVar.a == p2eVar) {
                        if (g3e.h.f(w7eVar, p2eVar, h(p2eVar.b))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = s2eVar4.b;
                    Objects.requireNonNull(executor);
                    k(runnable, executor);
                }
                s2eVar4 = s2eVar;
            }
            return;
            s2eVar2 = s2eVar;
        }
    }

    public static void k(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            g3e.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", ho4.q("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e);
        }
    }

    @Override // d6e
    public final void c(Runnable runnable, Executor executor) {
        s2e s2eVar;
        s2e s2eVar2 = s2e.d;
        if (executor == null) {
            hed.e("Executor was null.");
            return;
        }
        if (!isDone() && (s2eVar = this.b) != s2eVar2) {
            s2e s2eVar3 = new s2e(runnable, executor);
            do {
                s2eVar3.c = s2eVar;
                if (g3e.h.e(this, s2eVar, s2eVar3)) {
                    return;
                } else {
                    s2eVar = this.b;
                }
            } while (s2eVar != s2eVar2);
        }
        k(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        o2e o2eVar;
        Object obj = this.a;
        if (!(obj == null) && !(obj instanceof p2e)) {
            return false;
        }
        if (g3e.f) {
            o2eVar = new o2e(z, new CancellationException("Future.cancel() was called."));
        } else {
            o2eVar = z ? o2e.c : o2e.d;
            Objects.requireNonNull(o2eVar);
        }
        boolean z2 = false;
        while (true) {
            if (g3e.h.f(this, obj, o2eVar)) {
                j(this);
                if (!(obj instanceof p2e)) {
                    break;
                }
                d6e d6eVar = ((p2e) obj).b;
                if (!(d6eVar instanceof w7e)) {
                    d6eVar.cancel(z);
                    break;
                }
                this = (w7e) d6eVar;
                obj = this.a;
                if (!(obj == null) && !(obj instanceof p2e)) {
                    break;
                }
                z2 = true;
            } else {
                obj = this.a;
                if (g(obj)) {
                    return z2;
                }
            }
        }
        return true;
    }

    @Override // g3e
    public final Throwable d() {
        if (!(this instanceof w7e)) {
            return null;
        }
        Object obj = this.a;
        if (obj instanceof r2e) {
            return ((r2e) obj).a;
        }
        return null;
    }

    public final String f() {
        d6e d6eVar = this.n;
        ScheduledFuture scheduledFuture = this.r;
        if (d6eVar == null) {
            return null;
        }
        String x = ho4.x("inputFuture=[", d6eVar.toString(), "]");
        if (scheduledFuture != null) {
            long delay = scheduledFuture.getDelay(TimeUnit.MILLISECONDS);
            if (delay > 0) {
                return x + ", remaining delay=[" + delay + " ms]";
            }
        }
        return x;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ca  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x00bd -> B:33:0x0080). Please report as a decompilation issue!!! */
    @Override // java.util.concurrent.Future
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object get(long j, TimeUnit timeUnit) {
        long j2;
        long nanoTime;
        a3e a3eVar = a3e.c;
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.a;
        if ((obj != null) && g(obj)) {
            return e(obj);
        }
        long j3 = 0;
        long nanoTime2 = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            a3e a3eVar2 = this.c;
            if (a3eVar2 != a3eVar) {
                a3e a3eVar3 = new a3e();
                while (true) {
                    jkf jkfVar = g3e.h;
                    jkfVar.c(a3eVar3, a3eVar2);
                    j2 = j3;
                    if (!jkfVar.g(this, a3eVar2, a3eVar3)) {
                        a3eVar2 = this.c;
                        if (a3eVar2 == a3eVar) {
                            break;
                        }
                        j3 = j2;
                    } else {
                        while (true) {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                a(a3eVar3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.a;
                            if ((obj2 != null) && g(obj2)) {
                                return e(obj2);
                            }
                            nanoTime = nanoTime2 - System.nanoTime();
                            if (nanoTime < 1000) {
                                a(a3eVar3);
                                break;
                            }
                            nanos = nanoTime;
                        }
                    }
                }
            }
            Object obj3 = this.a;
            Objects.requireNonNull(obj3);
            return e(obj3);
        }
        j2 = 0;
        if (nanos <= j2) {
            String w7eVar = toString();
            String obj4 = timeUnit.toString();
            Locale locale = Locale.ROOT;
            String lowerCase = obj4.toLowerCase(locale);
            String str = "Waited " + j + " " + timeUnit.toString().toLowerCase(locale);
            if (nanos + 1000 < j2) {
                String concat = str.concat(" (plus ");
                long j4 = -nanos;
                long convert = timeUnit.convert(j4, TimeUnit.NANOSECONDS);
                long nanos2 = j4 - timeUnit.toNanos(convert);
                boolean z = convert == j2 || nanos2 > 1000;
                if (convert > j2) {
                    String str2 = concat + convert + " " + lowerCase;
                    if (z) {
                        str2 = str2.concat(",");
                    }
                    concat = str2.concat(" ");
                }
                if (z) {
                    concat = vu8.n(nanos2, concat, " nanoseconds ");
                }
                str = concat.concat("delay)");
            }
            if (isDone()) {
                throw new TimeoutException(str.concat(" but future completed as timeout expired"));
            }
            throw new TimeoutException(ho4.x(str, " for ", w7eVar));
        }
        Object obj5 = this.a;
        if ((obj5 != null) && g(obj5)) {
            return e(obj5);
        }
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        nanoTime = nanoTime2 - System.nanoTime();
        nanos = nanoTime;
        if (nanos <= j2) {
        }
    }

    public final void i(StringBuilder sb) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                try {
                    obj = get();
                    break;
                } catch (InterruptedException unused) {
                    z = true;
                } catch (Throwable th) {
                    if (z) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            } catch (CancellationException unused2) {
                sb.append("CANCELLED");
                return;
            } catch (ExecutionException e) {
                sb.append("FAILURE, cause=[");
                sb.append(e.getCause());
                sb.append("]");
                return;
            } catch (Exception e2) {
                sb.append("UNKNOWN, cause=[");
                sb.append(e2.getClass());
                sb.append(" thrown from get()]");
                return;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        sb.append("SUCCESS, result=[");
        if (obj == null) {
            sb.append("null");
        } else if (obj == this) {
            sb.append("this future");
        } else {
            sb.append(obj.getClass().getName());
            sb.append("@");
            sb.append(Integer.toHexString(System.identityHashCode(obj)));
        }
        sb.append("]");
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.a instanceof o2e;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        Object obj = this.a;
        return (obj != null) & g(obj);
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x00a6, code lost:
    
        if (r3.isEmpty() != false) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String toString() {
        String concat;
        StringBuilder sb = new StringBuilder();
        if (getClass().getName().startsWith("com.google.common.util.concurrent.")) {
            sb.append(getClass().getSimpleName());
        } else {
            sb.append(getClass().getName());
        }
        sb.append('@');
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("[status=");
        if (this.a instanceof o2e) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            i(sb);
        } else {
            int length = sb.length();
            sb.append("PENDING");
            Object obj = this.a;
            if (obj instanceof p2e) {
                sb.append(", setFuture=[");
                d6e d6eVar = ((p2e) obj).b;
                try {
                    if (d6eVar == this) {
                        sb.append("this future");
                    } else {
                        sb.append(d6eVar);
                    }
                } catch (Throwable th) {
                    if ((th instanceof Error) && !(th instanceof StackOverflowError)) {
                        throw th;
                    }
                    sb.append("Exception thrown from implementation: ");
                    sb.append(th.getClass());
                }
                sb.append("]");
            } else {
                try {
                    concat = f();
                    if (concat != null) {
                    }
                    concat = null;
                } catch (Throwable th2) {
                    if ((th2 instanceof Error) && !(th2 instanceof StackOverflowError)) {
                        throw th2;
                    }
                    concat = "Exception thrown from implementation: ".concat(String.valueOf(th2.getClass()));
                }
                if (concat != null) {
                    vu8.A(", info=[", concat, "]", sb);
                }
            }
            if (isDone()) {
                sb.delete(length, sb.length());
                i(sb);
            }
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        Object obj;
        a3e a3eVar = a3e.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if ((obj2 != null) & g(obj2)) {
                return e(obj2);
            }
            a3e a3eVar2 = this.c;
            if (a3eVar2 != a3eVar) {
                a3e a3eVar3 = new a3e();
                do {
                    jkf jkfVar = g3e.h;
                    jkfVar.c(a3eVar3, a3eVar2);
                    if (jkfVar.g(this, a3eVar2, a3eVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                a(a3eVar3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & g(obj)));
                        return e(obj);
                    }
                    a3eVar2 = this.c;
                } while (a3eVar2 != a3eVar);
            }
            Object obj3 = this.a;
            Objects.requireNonNull(obj3);
            return e(obj3);
        }
        throw new InterruptedException();
    }
}
