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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class vdi implements se6 {
    public static final boolean d;
    public static final Logger e;
    public static final e9i f;
    public static final Object h;
    public volatile Object a;
    public volatile pdi b;
    public volatile tdi c;

    static {
        boolean z;
        e9i rdiVar;
        Throwable th;
        Throwable th2;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z = false;
        }
        d = z;
        e = Logger.getLogger(vdi.class.getName());
        try {
            rdiVar = new sdi();
            th = null;
            th2 = null;
        } catch (Error | RuntimeException e2) {
            try {
                th2 = e2;
                rdiVar = new qdi(AtomicReferenceFieldUpdater.newUpdater(tdi.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(tdi.class, tdi.class, "b"), AtomicReferenceFieldUpdater.newUpdater(vdi.class, tdi.class, "c"), AtomicReferenceFieldUpdater.newUpdater(vdi.class, pdi.class, "b"), AtomicReferenceFieldUpdater.newUpdater(vdi.class, Object.class, "a"));
                th = null;
            } catch (Error | RuntimeException e3) {
                rdiVar = new rdi();
                th = e3;
                th2 = e2;
            }
        }
        f = rdiVar;
        if (th != null) {
            Logger logger = e;
            Level level = Level.SEVERE;
            logger.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            logger.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "SafeAtomicHelper is broken!", th);
        }
        h = new Object();
    }

    public static Object e(vdi vdiVar) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = vdiVar.get();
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

    public static void g(vdi vdiVar) {
        for (tdi b = f.b(vdiVar); b != null; b = b.b) {
            Thread thread = b.a;
            if (thread != null) {
                b.a = null;
                LockSupport.unpark(thread);
            }
        }
        vdiVar.d();
        pdi a = f.a(vdiVar);
        pdi pdiVar = null;
        while (a != null) {
            pdi pdiVar2 = a.c;
            a.c = pdiVar;
            pdiVar = a;
            a = pdiVar2;
        }
        while (pdiVar != null) {
            Runnable runnable = pdiVar.a;
            pdi pdiVar3 = pdiVar.c;
            runnable.getClass();
            Executor executor = pdiVar.b;
            executor.getClass();
            h(runnable, executor);
            pdiVar = pdiVar3;
        }
    }

    public static void h(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            e.logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", ss6.p("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e2);
        }
    }

    public static final Object j(Object obj) {
        if (obj instanceof ndi) {
            RuntimeException runtimeException = ((ndi) obj).b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(runtimeException);
            throw cancellationException;
        }
        if (obj instanceof odi) {
            throw new ExecutionException(((odi) obj).a);
        }
        if (obj == h) {
            return null;
        }
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String a() {
        if (this instanceof ScheduledFuture) {
            return vs8.n(((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS), "remaining delay=[", " ms]");
        }
        return null;
    }

    @Override // se6
    public final void b(Runnable runnable, Executor executor) {
        pdi pdiVar;
        pdi pdiVar2 = pdi.d;
        if (executor == null) {
            i1g.h("Executor was null.");
            return;
        }
        if (!isDone() && (pdiVar = this.b) != pdiVar2) {
            pdi pdiVar3 = new pdi(runnable, executor);
            do {
                pdiVar3.c = pdiVar;
                if (f.e(this, pdiVar, pdiVar3)) {
                    return;
                } else {
                    pdiVar = this.b;
                }
            } while (pdiVar != pdiVar2);
        }
        h(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        ndi ndiVar;
        Object obj = this.a;
        if (obj != null) {
            return false;
        }
        if (d) {
            ndiVar = new ndi(z, new CancellationException("Future.cancel() was called."));
        } else {
            ndiVar = z ? ndi.c : ndi.d;
            ndiVar.getClass();
        }
        if (!f.f(this, obj, ndiVar)) {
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
        tdi tdiVar = tdi.c;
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
            tdi tdiVar2 = this.c;
            if (tdiVar2 != tdiVar) {
                tdi tdiVar3 = new tdi();
                while (true) {
                    e9i e9iVar = f;
                    e9iVar.c(tdiVar3, tdiVar2);
                    boolean g = e9iVar.g(this, tdiVar2, tdiVar3);
                    j2 = j3;
                    if (!g) {
                        tdiVar2 = this.c;
                        if (tdiVar2 == tdiVar) {
                            break;
                        }
                        j3 = j2;
                    } else {
                        while (true) {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                i(tdiVar3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.a;
                            if (obj2 != null) {
                                return j(obj2);
                            }
                            nanoTime = nanoTime2 - System.nanoTime();
                            if (nanoTime < 1000) {
                                i(tdiVar3);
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
            String vdiVar = toString();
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
                    concat = vs8.n(nanos2, concat, " nanoseconds ");
                }
                str = concat.concat("delay)");
            }
            if (isDone()) {
                throw new TimeoutException(str.concat(" but future completed as timeout expired"));
            }
            throw new TimeoutException(ss6.o(str, " for ", vdiVar));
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

    public final void i(tdi tdiVar) {
        tdiVar.a = null;
        while (true) {
            tdi tdiVar2 = this.c;
            if (tdiVar2 != tdi.c) {
                tdi tdiVar3 = null;
                while (tdiVar2 != null) {
                    tdi tdiVar4 = tdiVar2.b;
                    if (tdiVar2.a != null) {
                        tdiVar3 = tdiVar2;
                    } else if (tdiVar3 != null) {
                        tdiVar3.b = tdiVar4;
                        if (tdiVar3.a == null) {
                            break;
                        }
                    } else if (f.g(this, tdiVar2, tdiVar4)) {
                    }
                    tdiVar2 = tdiVar4;
                }
                return;
            }
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.a instanceof ndi;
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
        if (this.a instanceof ndi) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            f(sb);
        } else {
            int length = sb.length();
            sb.append("PENDING");
            try {
                concat = a();
                int i = m0h.a;
                if (concat != null) {
                }
                concat = null;
            } catch (RuntimeException | StackOverflowError e2) {
                concat = "Exception thrown from implementation: ".concat(String.valueOf(e2.getClass()));
            }
            if (concat != null) {
                vs8.A(", info=[", concat, "]", sb);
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
        tdi tdiVar = tdi.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if (obj2 != null) {
                return j(obj2);
            }
            tdi tdiVar2 = this.c;
            if (tdiVar2 != tdiVar) {
                tdi tdiVar3 = new tdi();
                do {
                    e9i e9iVar = f;
                    e9iVar.c(tdiVar3, tdiVar2);
                    if (e9iVar.g(this, tdiVar2, tdiVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                i(tdiVar3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return j(obj);
                    }
                    tdiVar2 = this.c;
                } while (tdiVar2 != tdiVar);
            }
            Object obj3 = this.a;
            obj3.getClass();
            return j(obj3);
        }
        throw new InterruptedException();
    }
}
