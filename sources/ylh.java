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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class ylh implements vk6 {
    public static final boolean d;
    public static final Logger e;
    public static final wgh f;
    public static final Object h;
    public volatile Object a;
    public volatile slh b;
    public volatile wlh c;

    static {
        boolean z;
        wgh ulhVar;
        Throwable th;
        Throwable th2;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z = false;
        }
        d = z;
        e = Logger.getLogger(ylh.class.getName());
        try {
            ulhVar = new vlh();
            th = null;
            th2 = null;
        } catch (Error | RuntimeException e2) {
            try {
                th2 = e2;
                ulhVar = new tlh(AtomicReferenceFieldUpdater.newUpdater(wlh.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(wlh.class, wlh.class, "b"), AtomicReferenceFieldUpdater.newUpdater(ylh.class, wlh.class, "c"), AtomicReferenceFieldUpdater.newUpdater(ylh.class, slh.class, "b"), AtomicReferenceFieldUpdater.newUpdater(ylh.class, Object.class, "a"));
                th = null;
            } catch (Error | RuntimeException e3) {
                ulhVar = new ulh();
                th = e3;
                th2 = e2;
            }
        }
        f = ulhVar;
        if (th != null) {
            Logger logger = e;
            Level level = Level.SEVERE;
            logger.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            logger.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "SafeAtomicHelper is broken!", th);
        }
        h = new Object();
    }

    public static Object e(ylh ylhVar) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = ylhVar.get();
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

    public static void g(ylh ylhVar) {
        for (wlh b = f.b(ylhVar); b != null; b = b.b) {
            Thread thread = b.a;
            if (thread != null) {
                b.a = null;
                LockSupport.unpark(thread);
            }
        }
        ylhVar.d();
        slh a = f.a(ylhVar);
        slh slhVar = null;
        while (a != null) {
            slh slhVar2 = a.c;
            a.c = slhVar;
            slhVar = a;
            a = slhVar2;
        }
        while (slhVar != null) {
            Runnable runnable = slhVar.a;
            slh slhVar3 = slhVar.c;
            runnable.getClass();
            Executor executor = slhVar.b;
            executor.getClass();
            h(runnable, executor);
            slhVar = slhVar3;
        }
    }

    public static void h(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            e.logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", cz6.o("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e2);
        }
    }

    public static final Object j(Object obj) {
        if (obj instanceof qlh) {
            RuntimeException runtimeException = ((qlh) obj).b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(runtimeException);
            throw cancellationException;
        }
        if (obj instanceof rlh) {
            throw new ExecutionException(((rlh) obj).a);
        }
        if (obj == h) {
            return null;
        }
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String a() {
        if (this instanceof ScheduledFuture) {
            return g09.n(((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS), "remaining delay=[", " ms]");
        }
        return null;
    }

    @Override // vk6
    public final void b(Runnable runnable, Executor executor) {
        slh slhVar;
        slh slhVar2 = slh.d;
        if (executor == null) {
            j9f.i("Executor was null.");
            return;
        }
        if (!isDone() && (slhVar = this.b) != slhVar2) {
            slh slhVar3 = new slh(runnable, executor);
            do {
                slhVar3.c = slhVar;
                if (f.e(this, slhVar, slhVar3)) {
                    return;
                } else {
                    slhVar = this.b;
                }
            } while (slhVar != slhVar2);
        }
        h(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        qlh qlhVar;
        Object obj = this.a;
        if (obj != null) {
            return false;
        }
        if (d) {
            qlhVar = new qlh(z, new CancellationException("Future.cancel() was called."));
        } else {
            qlhVar = z ? qlh.c : qlh.d;
            qlhVar.getClass();
        }
        if (!f.f(this, obj, qlhVar)) {
            return false;
        }
        g(this);
        return true;
    }

    public final void f(StringBuilder sb) {
        try {
            Object e2 = e(this);
            sb.append("SUCCESS, result=[");
            if (e2 == null) {
                sb.append("null");
            } else if (e2 == this) {
                sb.append("this future");
            } else {
                sb.append(e2.getClass().getName());
                sb.append("@");
                sb.append(Integer.toHexString(System.identityHashCode(e2)));
            }
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (RuntimeException e3) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e3.getClass());
            sb.append(" thrown from get()]");
        } catch (ExecutionException e4) {
            sb.append("FAILURE, cause=[");
            sb.append(e4.getCause());
            sb.append("]");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a9  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x009c -> B:27:0x006b). Please report as a decompilation issue!!! */
    @Override // java.util.concurrent.Future
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object get(long j, TimeUnit timeUnit) {
        long j2;
        long nanoTime;
        wlh wlhVar = wlh.c;
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.a;
        if (obj != null) {
            return j(obj);
        }
        long j3 = 0;
        long nanoTime2 = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            wlh wlhVar2 = this.c;
            if (wlhVar2 != wlhVar) {
                wlh wlhVar3 = new wlh();
                while (true) {
                    wgh wghVar = f;
                    wghVar.c(wlhVar3, wlhVar2);
                    boolean g = wghVar.g(this, wlhVar2, wlhVar3);
                    j2 = j3;
                    if (!g) {
                        wlhVar2 = this.c;
                        if (wlhVar2 == wlhVar) {
                            break;
                        }
                        j3 = j2;
                    } else {
                        while (true) {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                i(wlhVar3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.a;
                            if (obj2 != null) {
                                return j(obj2);
                            }
                            nanoTime = nanoTime2 - System.nanoTime();
                            if (nanoTime < 1000) {
                                i(wlhVar3);
                                break;
                            }
                            nanos = nanoTime;
                        }
                    }
                }
            }
            Object obj3 = this.a;
            obj3.getClass();
            return j(obj3);
        }
        j2 = 0;
        if (nanos <= j2) {
            String ylhVar = toString();
            String obj4 = timeUnit.toString();
            Locale locale = Locale.ROOT;
            String lowerCase = obj4.toLowerCase(locale);
            String str = "Waited " + j + " " + timeUnit.toString().toLowerCase(locale);
            if (nanos + 1000 < j2) {
                String concat = str.concat(" (plus ");
                long j4 = -nanos;
                long convert = timeUnit.convert(j4, TimeUnit.NANOSECONDS);
                long nanos2 = j4 - timeUnit.toNanos(convert);
                boolean z = true;
                if (convert != j2 && nanos2 <= 1000) {
                    z = false;
                }
                if (convert > j2) {
                    String str2 = concat + convert + " " + lowerCase;
                    if (z) {
                        str2 = str2.concat(",");
                    }
                    concat = str2.concat(" ");
                }
                if (z) {
                    concat = g09.n(nanos2, concat, " nanoseconds ");
                }
                str = concat.concat("delay)");
            }
            if (isDone()) {
                throw new TimeoutException(str.concat(" but future completed as timeout expired"));
            }
            throw new TimeoutException(cz6.n(str, " for ", ylhVar));
        }
        Object obj5 = this.a;
        if (obj5 != null) {
            return j(obj5);
        }
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        nanoTime = nanoTime2 - System.nanoTime();
        nanos = nanoTime;
        if (nanos <= j2) {
        }
    }

    public final void i(wlh wlhVar) {
        wlhVar.a = null;
        while (true) {
            wlh wlhVar2 = this.c;
            if (wlhVar2 != wlh.c) {
                wlh wlhVar3 = null;
                while (wlhVar2 != null) {
                    wlh wlhVar4 = wlhVar2.b;
                    if (wlhVar2.a != null) {
                        wlhVar3 = wlhVar2;
                    } else if (wlhVar3 != null) {
                        wlhVar3.b = wlhVar4;
                        if (wlhVar3.a == null) {
                            break;
                        }
                    } else if (f.g(this, wlhVar2, wlhVar4)) {
                    }
                    wlhVar2 = wlhVar4;
                }
                return;
            }
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.a instanceof qlh;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.a != null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x006e, code lost:
    
        if (r3.isEmpty() != false) goto L17;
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
        if (this.a instanceof qlh) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            f(sb);
        } else {
            int length = sb.length();
            sb.append("PENDING");
            try {
                concat = a();
                int i = q8g.a;
                if (concat != null) {
                }
                concat = null;
            } catch (RuntimeException | StackOverflowError e2) {
                concat = "Exception thrown from implementation: ".concat(String.valueOf(e2.getClass()));
            }
            if (concat != null) {
                g09.A(", info=[", concat, "]", sb);
            }
            if (isDone()) {
                sb.delete(length, sb.length());
                f(sb);
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public void d() {
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        Object obj;
        wlh wlhVar = wlh.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if (obj2 != null) {
                return j(obj2);
            }
            wlh wlhVar2 = this.c;
            if (wlhVar2 != wlhVar) {
                wlh wlhVar3 = new wlh();
                do {
                    wgh wghVar = f;
                    wghVar.c(wlhVar3, wlhVar2);
                    if (wghVar.g(this, wlhVar2, wlhVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                i(wlhVar3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return j(obj);
                    }
                    wlhVar2 = this.c;
                } while (wlhVar2 != wlhVar);
            }
            Object obj3 = this.a;
            obj3.getClass();
            return j(obj3);
        }
        throw new InterruptedException();
    }
}
