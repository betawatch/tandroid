// default package

import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public class ycf implements yud {
    public static final boolean d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    public static final Logger e = Logger.getLogger(ycf.class.getName());
    public static final h9f f;
    public static final Object h;
    public volatile Object a;
    public volatile gke b;
    public volatile y7f c;

    static {
        h9f j4fVar;
        try {
            j4fVar = new rue(AtomicReferenceFieldUpdater.newUpdater(y7f.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(y7f.class, y7f.class, "b"), AtomicReferenceFieldUpdater.newUpdater(ycf.class, y7f.class, "c"), AtomicReferenceFieldUpdater.newUpdater(ycf.class, gke.class, "b"), AtomicReferenceFieldUpdater.newUpdater(ycf.class, Object.class, "a"));
            th = null;
        } catch (Throwable th) {
            th = th;
            j4fVar = new j4f();
        }
        Throwable th2 = th;
        f = j4fVar;
        if (th2 != null) {
            e.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "<clinit>", "SafeAtomicHelper is broken!", th2);
        }
        h = new Object();
    }

    public static void d(ycf ycfVar) {
        y7f y7fVar;
        h9f h9fVar;
        gke gkeVar;
        gke gkeVar2;
        gke gkeVar3;
        do {
            y7fVar = ycfVar.c;
            h9fVar = f;
        } while (!h9fVar.e(ycfVar, y7fVar, y7f.c));
        while (true) {
            gkeVar = null;
            if (y7fVar == null) {
                break;
            }
            Thread thread = y7fVar.a;
            if (thread != null) {
                y7fVar.a = null;
                LockSupport.unpark(thread);
            }
            y7fVar = y7fVar.b;
        }
        do {
            gkeVar2 = ycfVar.b;
        } while (!h9fVar.c(ycfVar, gkeVar2, gke.d));
        while (true) {
            gkeVar3 = gkeVar;
            gkeVar = gkeVar2;
            if (gkeVar == null) {
                break;
            }
            gkeVar2 = gkeVar.c;
            gkeVar.c = gkeVar3;
        }
        while (gkeVar3 != null) {
            Runnable runnable = gkeVar3.a;
            gke gkeVar4 = gkeVar3.c;
            f(runnable, gkeVar3.b);
            gkeVar3 = gkeVar4;
        }
    }

    public static void f(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            e.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "executeListener", te4.q("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e2);
        }
    }

    public static final Object h(Object obj) {
        if (obj instanceof h1e) {
            CancellationException cancellationException = ((h1e) obj).a;
            CancellationException cancellationException2 = new CancellationException("Task was cancelled.");
            cancellationException2.initCause(cancellationException);
            throw cancellationException2;
        }
        if (obj instanceof aee) {
            throw new ExecutionException(((aee) obj).a);
        }
        if (obj == h) {
            return null;
        }
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String a() {
        if (this instanceof ScheduledFuture) {
            return um8.n(((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS), "remaining delay=[", " ms]");
        }
        return null;
    }

    @Override // yud
    public final void c(Runnable runnable, Executor executor) {
        executor.getClass();
        gke gkeVar = this.b;
        gke gkeVar2 = gke.d;
        if (gkeVar != gkeVar2) {
            gke gkeVar3 = new gke(runnable, executor);
            do {
                gkeVar3.c = gkeVar;
                if (f.c(this, gkeVar, gkeVar3)) {
                    return;
                } else {
                    gkeVar = this.b;
                }
            } while (gkeVar != gkeVar2);
        }
        f(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        Object obj = this.a;
        if (obj != null) {
            return false;
        }
        if (!f.d(this, obj, d ? new h1e(new CancellationException("Future.cancel() was called.")) : z ? h1e.b : h1e.c)) {
            return false;
        }
        d(this);
        return true;
    }

    public final void e(StringBuilder sb) {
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
            } catch (RuntimeException e2) {
                sb.append("UNKNOWN, cause=[");
                sb.append(e2.getClass());
                sb.append(" thrown from get()]");
                return;
            } catch (ExecutionException e3) {
                sb.append("FAILURE, cause=[");
                sb.append(e3.getCause());
                sb.append("]");
                return;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        sb.append("SUCCESS, result=[");
        sb.append(obj == this ? "this future" : String.valueOf(obj));
        sb.append("]");
    }

    public final void g(y7f y7fVar) {
        y7fVar.a = null;
        while (true) {
            y7f y7fVar2 = this.c;
            if (y7fVar2 != y7f.c) {
                y7f y7fVar3 = null;
                while (y7fVar2 != null) {
                    y7f y7fVar4 = y7fVar2.b;
                    if (y7fVar2.a != null) {
                        y7fVar3 = y7fVar2;
                    } else if (y7fVar3 != null) {
                        y7fVar3.b = y7fVar4;
                        if (y7fVar3.a == null) {
                            break;
                        }
                    } else if (f.e(this, y7fVar2, y7fVar4)) {
                    }
                    y7fVar2 = y7fVar4;
                }
                return;
            }
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.a;
        if (obj != null) {
            return h(obj);
        }
        long nanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            y7f y7fVar = this.c;
            y7f y7fVar2 = y7f.c;
            if (y7fVar != y7fVar2) {
                y7f y7fVar3 = new y7f();
                do {
                    h9f h9fVar = f;
                    h9fVar.a(y7fVar3, y7fVar);
                    if (h9fVar.e(this, y7fVar, y7fVar3)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                g(y7fVar3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.a;
                            if (obj2 != null) {
                                return h(obj2);
                            }
                            nanos = nanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        g(y7fVar3);
                    } else {
                        y7fVar = this.c;
                    }
                } while (y7fVar != y7fVar2);
            }
            return h(this.a);
        }
        while (nanos > 0) {
            Object obj3 = this.a;
            if (obj3 != null) {
                return h(obj3);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = nanoTime - System.nanoTime();
        }
        String ycfVar = toString();
        String obj4 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = obj4.toLowerCase(locale);
        String str = "Waited " + j + " " + timeUnit.toString().toLowerCase(locale);
        if (nanos + 1000 < 0) {
            String concat = str.concat(" (plus ");
            long j2 = -nanos;
            long convert = timeUnit.convert(j2, TimeUnit.NANOSECONDS);
            long nanos2 = j2 - timeUnit.toNanos(convert);
            boolean z = true;
            if (convert != 0 && nanos2 <= 1000) {
                z = false;
            }
            if (convert > 0) {
                String str2 = concat + convert + " " + lowerCase;
                if (z) {
                    str2 = str2.concat(",");
                }
                concat = str2.concat(" ");
            }
            if (z) {
                concat = um8.n(nanos2, concat, " nanoseconds ");
            }
            str = concat.concat("delay)");
        }
        if (isDone()) {
            throw new TimeoutException(str.concat(" but future completed as timeout expired"));
        }
        throw new TimeoutException(te4.y(str, " for ", ycfVar));
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.a instanceof h1e;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.a != null;
    }

    public final String toString() {
        String concat;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (this.a instanceof h1e) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            e(sb);
        } else {
            try {
                concat = a();
            } catch (RuntimeException e2) {
                concat = "Exception thrown from implementation: ".concat(String.valueOf(e2.getClass()));
            }
            if (concat != null && !concat.isEmpty()) {
                um8.z("PENDING, info=[", concat, "]", sb);
            } else if (isDone()) {
                e(sb);
            } else {
                sb.append("PENDING");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if (obj2 != null) {
                return h(obj2);
            }
            y7f y7fVar = this.c;
            y7f y7fVar2 = y7f.c;
            if (y7fVar != y7fVar2) {
                y7f y7fVar3 = new y7f();
                do {
                    h9f h9fVar = f;
                    h9fVar.a(y7fVar3, y7fVar);
                    if (h9fVar.e(this, y7fVar, y7fVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                g(y7fVar3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return h(obj);
                    }
                    y7fVar = this.c;
                } while (y7fVar != y7fVar2);
            }
            return h(this.a);
        }
        throw new InterruptedException();
    }
}
