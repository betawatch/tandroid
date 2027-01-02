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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class y1h extends hxg implements e0h {
    public e0h n;
    public ScheduledFuture r;

    public static Object e(Object obj) {
        if (obj instanceof qwg) {
            RuntimeException runtimeException = ((qwg) obj).b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(runtimeException);
            throw cancellationException;
        }
        if (!(obj instanceof swg)) {
            if (obj == hxg.d) {
                return null;
            }
            return obj;
        }
        Throwable th = ((swg) obj).a;
        if (th != null) {
            throw new ExecutionException(th);
        }
        hxg.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "getDoneValue", "Failure.exception is unexpectedly null.");
        throw new ExecutionException(swg.c.a);
    }

    public static boolean g(Object obj) {
        return !(obj instanceof rwg);
    }

    public static Object h(e0h e0hVar) {
        Object obj;
        Throwable d;
        if (e0hVar instanceof y1h) {
            Object obj2 = ((y1h) e0hVar).a;
            if (obj2 instanceof qwg) {
                qwg qwgVar = (qwg) obj2;
                if (qwgVar.a) {
                    RuntimeException runtimeException = qwgVar.b;
                    obj2 = runtimeException != null ? new qwg(false, runtimeException) : qwg.d;
                }
            }
            Objects.requireNonNull(obj2);
            return obj2;
        }
        if ((e0hVar instanceof hxg) && (d = ((hxg) e0hVar).d()) != null) {
            return new swg(d);
        }
        boolean isCancelled = e0hVar.isCancelled();
        boolean z = true;
        if ((!hxg.f) && isCancelled) {
            qwg qwgVar2 = qwg.d;
            Objects.requireNonNull(qwgVar2);
            return qwgVar2;
        }
        boolean z2 = false;
        while (true) {
            try {
                try {
                    obj = e0hVar.get();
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
                return new swg(e);
            } catch (CancellationException e2) {
                return !isCancelled ? new swg(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: ".concat(String.valueOf(e0hVar)), e2)) : new qwg(false, e2);
            } catch (ExecutionException e3) {
                return isCancelled ? new qwg(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(e0hVar)), e3)) : new swg(e3.getCause());
            } catch (Exception e4) {
                e = e4;
                return new swg(e);
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        return isCancelled ? new qwg(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(e0hVar)))) : obj == null ? hxg.d : obj;
    }

    public static void j(y1h y1hVar) {
        twg twgVar;
        twg twgVar2 = null;
        while (true) {
            y1hVar.getClass();
            for (bxg b = hxg.h.b(y1hVar); b != null; b = b.b) {
                Thread thread = b.a;
                if (thread != null) {
                    b.a = null;
                    LockSupport.unpark(thread);
                }
            }
            e0h e0hVar = y1hVar.n;
            if ((e0hVar != null) & (y1hVar.a instanceof qwg)) {
                Object obj = y1hVar.a;
                e0hVar.cancel((obj instanceof qwg) && ((qwg) obj).a);
            }
            ScheduledFuture scheduledFuture = y1hVar.r;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            y1hVar.n = null;
            y1hVar.r = null;
            twg twgVar3 = twgVar2;
            twg a = hxg.h.a(y1hVar);
            twg twgVar4 = twgVar3;
            while (a != null) {
                twg twgVar5 = a.c;
                a.c = twgVar4;
                twgVar4 = a;
                a = twgVar5;
            }
            while (twgVar4 != null) {
                Runnable runnable = twgVar4.a;
                twgVar = twgVar4.c;
                Objects.requireNonNull(runnable);
                if (runnable instanceof rwg) {
                    rwg rwgVar = (rwg) runnable;
                    y1hVar = rwgVar.a;
                    if (y1hVar.a == rwgVar) {
                        if (hxg.h.f(y1hVar, rwgVar, h(rwgVar.b))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = twgVar4.b;
                    Objects.requireNonNull(executor);
                    k(runnable, executor);
                }
                twgVar4 = twgVar;
            }
            return;
            twgVar2 = twgVar;
        }
    }

    public static void k(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            hxg.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", tm6.q("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e);
        }
    }

    @Override // e0h
    public final void c(Runnable runnable, Executor executor) {
        twg twgVar;
        twg twgVar2 = twg.d;
        if (executor == null) {
            tag.j("Executor was null.");
            return;
        }
        if (!isDone() && (twgVar = this.b) != twgVar2) {
            twg twgVar3 = new twg(runnable, executor);
            do {
                twgVar3.c = twgVar;
                if (hxg.h.e(this, twgVar, twgVar3)) {
                    return;
                } else {
                    twgVar = this.b;
                }
            } while (twgVar != twgVar2);
        }
        k(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        qwg qwgVar;
        Object obj = this.a;
        if (!(obj == null) && !(obj instanceof rwg)) {
            return false;
        }
        if (hxg.f) {
            qwgVar = new qwg(z, new CancellationException("Future.cancel() was called."));
        } else {
            qwgVar = z ? qwg.c : qwg.d;
            Objects.requireNonNull(qwgVar);
        }
        boolean z2 = false;
        while (true) {
            if (hxg.h.f(this, obj, qwgVar)) {
                j(this);
                if (!(obj instanceof rwg)) {
                    break;
                }
                e0h e0hVar = ((rwg) obj).b;
                if (!(e0hVar instanceof y1h)) {
                    e0hVar.cancel(z);
                    break;
                }
                this = (y1h) e0hVar;
                obj = this.a;
                if (!(obj == null) && !(obj instanceof rwg)) {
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

    @Override // hxg
    public final Throwable d() {
        if (!(this instanceof y1h)) {
            return null;
        }
        Object obj = this.a;
        if (obj instanceof swg) {
            return ((swg) obj).a;
        }
        return null;
    }

    public final String f() {
        e0h e0hVar = this.n;
        ScheduledFuture scheduledFuture = this.r;
        if (e0hVar == null) {
            return null;
        }
        String p = tm6.p("inputFuture=[", e0hVar.toString(), "]");
        if (scheduledFuture != null) {
            long delay = scheduledFuture.getDelay(TimeUnit.MILLISECONDS);
            if (delay > 0) {
                return p + ", remaining delay=[" + delay + " ms]";
            }
        }
        return p;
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
        bxg bxgVar = bxg.c;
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
            bxg bxgVar2 = this.c;
            if (bxgVar2 != bxgVar) {
                bxg bxgVar3 = new bxg();
                while (true) {
                    xji xjiVar = hxg.h;
                    xjiVar.c(bxgVar3, bxgVar2);
                    j2 = j3;
                    if (!xjiVar.g(this, bxgVar2, bxgVar3)) {
                        bxgVar2 = this.c;
                        if (bxgVar2 == bxgVar) {
                            break;
                        }
                        j3 = j2;
                    } else {
                        while (true) {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                a(bxgVar3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.a;
                            if ((obj2 != null) && g(obj2)) {
                                return e(obj2);
                            }
                            nanoTime = nanoTime2 - System.nanoTime();
                            if (nanoTime < 1000) {
                                a(bxgVar3);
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
            String y1hVar = toString();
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
                    concat = qm8.n(nanos2, concat, " nanoseconds ");
                }
                str = concat.concat("delay)");
            }
            if (isDone()) {
                throw new TimeoutException(str.concat(" but future completed as timeout expired"));
            }
            throw new TimeoutException(tm6.p(str, " for ", y1hVar));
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
        return this.a instanceof qwg;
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
        if (this.a instanceof qwg) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            i(sb);
        } else {
            int length = sb.length();
            sb.append("PENDING");
            Object obj = this.a;
            if (obj instanceof rwg) {
                sb.append(", setFuture=[");
                e0h e0hVar = ((rwg) obj).b;
                try {
                    if (e0hVar == this) {
                        sb.append("this future");
                    } else {
                        sb.append(e0hVar);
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
                    qm8.A(", info=[", concat, "]", sb);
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
        bxg bxgVar = bxg.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if ((obj2 != null) & g(obj2)) {
                return e(obj2);
            }
            bxg bxgVar2 = this.c;
            if (bxgVar2 != bxgVar) {
                bxg bxgVar3 = new bxg();
                do {
                    xji xjiVar = hxg.h;
                    xjiVar.c(bxgVar3, bxgVar2);
                    if (xjiVar.g(this, bxgVar2, bxgVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                a(bxgVar3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & g(obj)));
                        return e(obj);
                    }
                    bxgVar2 = this.c;
                } while (bxgVar2 != bxgVar);
            }
            Object obj3 = this.a;
            Objects.requireNonNull(obj3);
            return e(obj3);
        }
        throw new InterruptedException();
    }
}
