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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public class vhf implements xzd {
    public static final boolean d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    public static final Logger e = Logger.getLogger(vhf.class.getName());
    public static final jef f;
    public static final Object h;
    public volatile Object a;
    public volatile cpe b;
    public volatile vcf c;

    static {
        jef g9fVar;
        try {
            g9fVar = new pze(AtomicReferenceFieldUpdater.newUpdater(vcf.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(vcf.class, vcf.class, "b"), AtomicReferenceFieldUpdater.newUpdater(vhf.class, vcf.class, "c"), AtomicReferenceFieldUpdater.newUpdater(vhf.class, cpe.class, "b"), AtomicReferenceFieldUpdater.newUpdater(vhf.class, Object.class, "a"));
            th = null;
        } catch (Throwable th) {
            th = th;
            g9fVar = new g9f();
        }
        Throwable th2 = th;
        f = g9fVar;
        if (th2 != null) {
            e.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "<clinit>", "SafeAtomicHelper is broken!", th2);
        }
        h = new Object();
    }

    public static void d(vhf vhfVar) {
        vcf vcfVar;
        jef jefVar;
        cpe cpeVar;
        cpe cpeVar2;
        cpe cpeVar3;
        do {
            vcfVar = vhfVar.c;
            jefVar = f;
        } while (!jefVar.e(vhfVar, vcfVar, vcf.c));
        while (true) {
            cpeVar = null;
            if (vcfVar == null) {
                break;
            }
            Thread thread = vcfVar.a;
            if (thread != null) {
                vcfVar.a = null;
                LockSupport.unpark(thread);
            }
            vcfVar = vcfVar.b;
        }
        do {
            cpeVar2 = vhfVar.b;
        } while (!jefVar.c(vhfVar, cpeVar2, cpe.d));
        while (true) {
            cpeVar3 = cpeVar;
            cpeVar = cpeVar2;
            if (cpeVar == null) {
                break;
            }
            cpeVar2 = cpeVar.c;
            cpeVar.c = cpeVar3;
        }
        while (cpeVar3 != null) {
            Runnable runnable = cpeVar3.a;
            cpe cpeVar4 = cpeVar3.c;
            f(runnable, cpeVar3.b);
            cpeVar3 = cpeVar4;
        }
    }

    public static void f(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            e.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "executeListener", tg4.r("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e2);
        }
    }

    public static final Object h(Object obj) {
        if (obj instanceof f6e) {
            CancellationException cancellationException = ((f6e) obj).a;
            CancellationException cancellationException2 = new CancellationException("Task was cancelled.");
            cancellationException2.initCause(cancellationException);
            throw cancellationException2;
        }
        if (obj instanceof xie) {
            throw new ExecutionException(((xie) obj).a);
        }
        if (obj == h) {
            return null;
        }
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String a() {
        if (this instanceof ScheduledFuture) {
            return xq8.n(((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS), "remaining delay=[", " ms]");
        }
        return null;
    }

    @Override // xzd
    public final void c(Runnable runnable, Executor executor) {
        executor.getClass();
        cpe cpeVar = this.b;
        cpe cpeVar2 = cpe.d;
        if (cpeVar != cpeVar2) {
            cpe cpeVar3 = new cpe(runnable, executor);
            do {
                cpeVar3.c = cpeVar;
                if (f.c(this, cpeVar, cpeVar3)) {
                    return;
                } else {
                    cpeVar = this.b;
                }
            } while (cpeVar != cpeVar2);
        }
        f(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        Object obj = this.a;
        if (obj != null) {
            return false;
        }
        if (!f.d(this, obj, d ? new f6e(new CancellationException("Future.cancel() was called.")) : z ? f6e.b : f6e.c)) {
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

    public final void g(vcf vcfVar) {
        vcfVar.a = null;
        while (true) {
            vcf vcfVar2 = this.c;
            if (vcfVar2 != vcf.c) {
                vcf vcfVar3 = null;
                while (vcfVar2 != null) {
                    vcf vcfVar4 = vcfVar2.b;
                    if (vcfVar2.a != null) {
                        vcfVar3 = vcfVar2;
                    } else if (vcfVar3 != null) {
                        vcfVar3.b = vcfVar4;
                        if (vcfVar3.a == null) {
                            break;
                        }
                    } else if (f.e(this, vcfVar2, vcfVar4)) {
                    }
                    vcfVar2 = vcfVar4;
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
            vcf vcfVar = this.c;
            vcf vcfVar2 = vcf.c;
            if (vcfVar != vcfVar2) {
                vcf vcfVar3 = new vcf();
                do {
                    jef jefVar = f;
                    jefVar.a(vcfVar3, vcfVar);
                    if (jefVar.e(this, vcfVar, vcfVar3)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                g(vcfVar3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.a;
                            if (obj2 != null) {
                                return h(obj2);
                            }
                            nanos = nanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        g(vcfVar3);
                    } else {
                        vcfVar = this.c;
                    }
                } while (vcfVar != vcfVar2);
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
        String vhfVar = toString();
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
                concat = xq8.n(nanos2, concat, " nanoseconds ");
            }
            str = concat.concat("delay)");
        }
        if (isDone()) {
            throw new TimeoutException(str.concat(" but future completed as timeout expired"));
        }
        throw new TimeoutException(wx6.o(str, " for ", vhfVar));
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.a instanceof f6e;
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
        if (this.a instanceof f6e) {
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
                xq8.z("PENDING, info=[", concat, "]", sb);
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
            vcf vcfVar = this.c;
            vcf vcfVar2 = vcf.c;
            if (vcfVar != vcfVar2) {
                vcf vcfVar3 = new vcf();
                do {
                    jef jefVar = f;
                    jefVar.a(vcfVar3, vcfVar);
                    if (jefVar.e(this, vcfVar, vcfVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                g(vcfVar3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return h(obj);
                    }
                    vcfVar = this.c;
                } while (vcfVar != vcfVar2);
            }
            return h(this.a);
        }
        throw new InterruptedException();
    }
}
