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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class zuf implements zce {
    public static final boolean d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    public static final Logger e = Logger.getLogger(zuf.class.getName());
    public static final yrf f;
    public static final Object h;
    public volatile Object a;
    public volatile g2f b;
    public volatile ypf c;

    static {
        yrf jmfVar;
        try {
            jmfVar = new scf(AtomicReferenceFieldUpdater.newUpdater(ypf.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(ypf.class, ypf.class, "b"), AtomicReferenceFieldUpdater.newUpdater(zuf.class, ypf.class, "c"), AtomicReferenceFieldUpdater.newUpdater(zuf.class, g2f.class, "b"), AtomicReferenceFieldUpdater.newUpdater(zuf.class, Object.class, "a"));
            th = null;
        } catch (Throwable th) {
            th = th;
            jmfVar = new jmf();
        }
        Throwable th2 = th;
        f = jmfVar;
        if (th2 != null) {
            e.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "<clinit>", "SafeAtomicHelper is broken!", th2);
        }
        h = new Object();
    }

    public static void d(zuf zufVar) {
        ypf ypfVar;
        yrf yrfVar;
        g2f g2fVar;
        g2f g2fVar2;
        g2f g2fVar3;
        do {
            ypfVar = zufVar.c;
            yrfVar = f;
        } while (!yrfVar.e(zufVar, ypfVar, ypf.c));
        while (true) {
            g2fVar = null;
            if (ypfVar == null) {
                break;
            }
            Thread thread = ypfVar.a;
            if (thread != null) {
                ypfVar.a = null;
                LockSupport.unpark(thread);
            }
            ypfVar = ypfVar.b;
        }
        do {
            g2fVar2 = zufVar.b;
        } while (!yrfVar.c(zufVar, g2fVar2, g2f.d));
        while (true) {
            g2fVar3 = g2fVar;
            g2fVar = g2fVar2;
            if (g2fVar == null) {
                break;
            }
            g2fVar2 = g2fVar.c;
            g2fVar.c = g2fVar3;
        }
        while (g2fVar3 != null) {
            Runnable runnable = g2fVar3.a;
            g2f g2fVar4 = g2fVar3.c;
            f(runnable, g2fVar3.b);
            g2fVar3 = g2fVar4;
        }
    }

    public static void f(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            e.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "executeListener", ny6.n("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e2);
        }
    }

    public static final Object h(Object obj) {
        if (obj instanceof ije) {
            CancellationException cancellationException = ((ije) obj).a;
            CancellationException cancellationException2 = new CancellationException("Task was cancelled.");
            cancellationException2.initCause(cancellationException);
            throw cancellationException2;
        }
        if (obj instanceof bwe) {
            throw new ExecutionException(((bwe) obj).a);
        }
        if (obj == h) {
            return null;
        }
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String a() {
        if (this instanceof ScheduledFuture) {
            return wz8.n(((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS), "remaining delay=[", " ms]");
        }
        return null;
    }

    @Override // zce
    public final void c(Runnable runnable, Executor executor) {
        executor.getClass();
        g2f g2fVar = this.b;
        g2f g2fVar2 = g2f.d;
        if (g2fVar != g2fVar2) {
            g2f g2fVar3 = new g2f(runnable, executor);
            do {
                g2fVar3.c = g2fVar;
                if (f.c(this, g2fVar, g2fVar3)) {
                    return;
                } else {
                    g2fVar = this.b;
                }
            } while (g2fVar != g2fVar2);
        }
        f(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        Object obj = this.a;
        if (obj != null) {
            return false;
        }
        if (!f.d(this, obj, d ? new ije(new CancellationException("Future.cancel() was called.")) : z ? ije.b : ije.c)) {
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

    public final void g(ypf ypfVar) {
        ypfVar.a = null;
        while (true) {
            ypf ypfVar2 = this.c;
            if (ypfVar2 != ypf.c) {
                ypf ypfVar3 = null;
                while (ypfVar2 != null) {
                    ypf ypfVar4 = ypfVar2.b;
                    if (ypfVar2.a != null) {
                        ypfVar3 = ypfVar2;
                    } else if (ypfVar3 != null) {
                        ypfVar3.b = ypfVar4;
                        if (ypfVar3.a == null) {
                            break;
                        }
                    } else if (f.e(this, ypfVar2, ypfVar4)) {
                    }
                    ypfVar2 = ypfVar4;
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
            ypf ypfVar = this.c;
            ypf ypfVar2 = ypf.c;
            if (ypfVar != ypfVar2) {
                ypf ypfVar3 = new ypf();
                do {
                    yrf yrfVar = f;
                    yrfVar.a(ypfVar3, ypfVar);
                    if (yrfVar.e(this, ypfVar, ypfVar3)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                g(ypfVar3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.a;
                            if (obj2 != null) {
                                return h(obj2);
                            }
                            nanos = nanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        g(ypfVar3);
                    } else {
                        ypfVar = this.c;
                    }
                } while (ypfVar != ypfVar2);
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
        String zufVar = toString();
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
                concat = wz8.n(nanos2, concat, " nanoseconds ");
            }
            str = concat.concat("delay)");
        }
        if (isDone()) {
            throw new TimeoutException(str.concat(" but future completed as timeout expired"));
        }
        throw new TimeoutException(ny6.m(str, " for ", zufVar));
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.a instanceof ije;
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
        if (this.a instanceof ije) {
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
                wz8.A("PENDING, info=[", concat, "]", sb);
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
            ypf ypfVar = this.c;
            ypf ypfVar2 = ypf.c;
            if (ypfVar != ypfVar2) {
                ypf ypfVar3 = new ypf();
                do {
                    yrf yrfVar = f;
                    yrfVar.a(ypfVar3, ypfVar);
                    if (yrfVar.e(this, ypfVar, ypfVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                g(ypfVar3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return h(obj);
                    }
                    ypfVar = this.c;
                } while (ypfVar != ypfVar2);
            }
            return h(this.a);
        }
        throw new InterruptedException();
    }
}
