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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class y2g implements bl6 {
    public static final boolean d;
    public static final Logger e;
    public static final pxf f;
    public static final Object h;
    public volatile Object a;
    public volatile s2g b;
    public volatile w2g c;

    static {
        boolean z;
        pxf u2gVar;
        Throwable th;
        Throwable th2;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z = false;
        }
        d = z;
        e = Logger.getLogger(y2g.class.getName());
        try {
            u2gVar = new v2g();
            th = null;
            th2 = null;
        } catch (Error | RuntimeException e2) {
            try {
                th2 = e2;
                u2gVar = new t2g(AtomicReferenceFieldUpdater.newUpdater(w2g.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(w2g.class, w2g.class, "b"), AtomicReferenceFieldUpdater.newUpdater(y2g.class, w2g.class, "c"), AtomicReferenceFieldUpdater.newUpdater(y2g.class, s2g.class, "b"), AtomicReferenceFieldUpdater.newUpdater(y2g.class, Object.class, "a"));
                th = null;
            } catch (Error | RuntimeException e3) {
                u2gVar = new u2g();
                th = e3;
                th2 = e2;
            }
        }
        f = u2gVar;
        if (th != null) {
            Logger logger = e;
            Level level = Level.SEVERE;
            logger.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            logger.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "SafeAtomicHelper is broken!", th);
        }
        h = new Object();
    }

    public static Object e(y2g y2gVar) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = y2gVar.get();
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

    public static void g(y2g y2gVar) {
        for (w2g b = f.b(y2gVar); b != null; b = b.b) {
            Thread thread = b.a;
            if (thread != null) {
                b.a = null;
                LockSupport.unpark(thread);
            }
        }
        y2gVar.d();
        s2g a = f.a(y2gVar);
        s2g s2gVar = null;
        while (a != null) {
            s2g s2gVar2 = a.c;
            a.c = s2gVar;
            s2gVar = a;
            a = s2gVar2;
        }
        while (s2gVar != null) {
            Runnable runnable = s2gVar.a;
            s2g s2gVar3 = s2gVar.c;
            runnable.getClass();
            Executor executor = s2gVar.b;
            executor.getClass();
            h(runnable, executor);
            s2gVar = s2gVar3;
        }
    }

    public static void h(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            e.logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", jz6.o("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e2);
        }
    }

    public static final Object j(Object obj) {
        if (obj instanceof q2g) {
            RuntimeException runtimeException = ((q2g) obj).b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(runtimeException);
            throw cancellationException;
        }
        if (obj instanceof r2g) {
            throw new ExecutionException(((r2g) obj).a);
        }
        if (obj == h) {
            return null;
        }
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String a() {
        if (this instanceof ScheduledFuture) {
            return k09.n(((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS), "remaining delay=[", " ms]");
        }
        return null;
    }

    @Override // bl6
    public final void b(Runnable runnable, Executor executor) {
        s2g s2gVar;
        s2g s2gVar2 = s2g.d;
        if (executor == null) {
            pod.j("Executor was null.");
            return;
        }
        if (!isDone() && (s2gVar = this.b) != s2gVar2) {
            s2g s2gVar3 = new s2g(runnable, executor);
            do {
                s2gVar3.c = s2gVar;
                if (f.e(this, s2gVar, s2gVar3)) {
                    return;
                } else {
                    s2gVar = this.b;
                }
            } while (s2gVar != s2gVar2);
        }
        h(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        q2g q2gVar;
        Object obj = this.a;
        if (obj != null) {
            return false;
        }
        if (d) {
            q2gVar = new q2g(z, new CancellationException("Future.cancel() was called."));
        } else {
            q2gVar = z ? q2g.c : q2g.d;
            q2gVar.getClass();
        }
        if (!f.f(this, obj, q2gVar)) {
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
        w2g w2gVar = w2g.c;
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
            w2g w2gVar2 = this.c;
            if (w2gVar2 != w2gVar) {
                w2g w2gVar3 = new w2g();
                while (true) {
                    pxf pxfVar = f;
                    pxfVar.c(w2gVar3, w2gVar2);
                    boolean g = pxfVar.g(this, w2gVar2, w2gVar3);
                    j2 = j3;
                    if (!g) {
                        w2gVar2 = this.c;
                        if (w2gVar2 == w2gVar) {
                            break;
                        }
                        j3 = j2;
                    } else {
                        while (true) {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                i(w2gVar3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.a;
                            if (obj2 != null) {
                                return j(obj2);
                            }
                            nanoTime = nanoTime2 - System.nanoTime();
                            if (nanoTime < 1000) {
                                i(w2gVar3);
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
            String y2gVar = toString();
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
                    concat = k09.n(nanos2, concat, " nanoseconds ");
                }
                str = concat.concat("delay)");
            }
            if (isDone()) {
                throw new TimeoutException(str.concat(" but future completed as timeout expired"));
            }
            throw new TimeoutException(jz6.n(str, " for ", y2gVar));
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

    public final void i(w2g w2gVar) {
        w2gVar.a = null;
        while (true) {
            w2g w2gVar2 = this.c;
            if (w2gVar2 != w2g.c) {
                w2g w2gVar3 = null;
                while (w2gVar2 != null) {
                    w2g w2gVar4 = w2gVar2.b;
                    if (w2gVar2.a != null) {
                        w2gVar3 = w2gVar2;
                    } else if (w2gVar3 != null) {
                        w2gVar3.b = w2gVar4;
                        if (w2gVar3.a == null) {
                            break;
                        }
                    } else if (f.g(this, w2gVar2, w2gVar4)) {
                    }
                    w2gVar2 = w2gVar4;
                }
                return;
            }
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.a instanceof q2g;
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
        if (this.a instanceof q2g) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            f(sb);
        } else {
            int length = sb.length();
            sb.append("PENDING");
            try {
                concat = a();
                int i = ppe.a;
                if (concat != null) {
                }
                concat = null;
            } catch (RuntimeException | StackOverflowError e2) {
                concat = "Exception thrown from implementation: ".concat(String.valueOf(e2.getClass()));
            }
            if (concat != null) {
                k09.A(", info=[", concat, "]", sb);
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
        w2g w2gVar = w2g.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if (obj2 != null) {
                return j(obj2);
            }
            w2g w2gVar2 = this.c;
            if (w2gVar2 != w2gVar) {
                w2g w2gVar3 = new w2g();
                do {
                    pxf pxfVar = f;
                    pxfVar.c(w2gVar3, w2gVar2);
                    if (pxfVar.g(this, w2gVar2, w2gVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                i(w2gVar3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return j(obj);
                    }
                    w2gVar2 = this.c;
                } while (w2gVar2 != w2gVar);
            }
            Object obj3 = this.a;
            obj3.getClass();
            return j(obj3);
        }
        throw new InterruptedException();
    }
}
