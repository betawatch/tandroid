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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class wqg extends gmg implements dpg {
    public dpg n;
    public ScheduledFuture r;

    public static Object e(Object obj) {
        if (obj instanceof olg) {
            RuntimeException runtimeException = ((olg) obj).b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(runtimeException);
            throw cancellationException;
        }
        if (!(obj instanceof rlg)) {
            if (obj == gmg.d) {
                return null;
            }
            return obj;
        }
        Throwable th = ((rlg) obj).a;
        if (th != null) {
            throw new ExecutionException(th);
        }
        gmg.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "getDoneValue", "Failure.exception is unexpectedly null.");
        throw new ExecutionException(rlg.c.a);
    }

    public static boolean g(Object obj) {
        return !(obj instanceof plg);
    }

    public static Object h(dpg dpgVar) {
        Object obj;
        Throwable d;
        if (dpgVar instanceof wqg) {
            Object obj2 = ((wqg) dpgVar).a;
            if (obj2 instanceof olg) {
                olg olgVar = (olg) obj2;
                if (olgVar.a) {
                    RuntimeException runtimeException = olgVar.b;
                    obj2 = runtimeException != null ? new olg(false, runtimeException) : olg.d;
                }
            }
            Objects.requireNonNull(obj2);
            return obj2;
        }
        if ((dpgVar instanceof gmg) && (d = ((gmg) dpgVar).d()) != null) {
            return new rlg(d);
        }
        boolean isCancelled = dpgVar.isCancelled();
        boolean z = true;
        if ((!gmg.f) && isCancelled) {
            olg olgVar2 = olg.d;
            Objects.requireNonNull(olgVar2);
            return olgVar2;
        }
        boolean z2 = false;
        while (true) {
            try {
                try {
                    obj = dpgVar.get();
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
                return new rlg(e);
            } catch (CancellationException e2) {
                return !isCancelled ? new rlg(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: ".concat(String.valueOf(dpgVar)), e2)) : new olg(false, e2);
            } catch (ExecutionException e3) {
                return isCancelled ? new olg(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(dpgVar)), e3)) : new rlg(e3.getCause());
            } catch (Exception e4) {
                e = e4;
                return new rlg(e);
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        return isCancelled ? new olg(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(dpgVar)))) : obj == null ? gmg.d : obj;
    }

    public static void j(wqg wqgVar) {
        slg slgVar;
        slg slgVar2 = null;
        while (true) {
            wqgVar.getClass();
            for (amg b = gmg.h.b(wqgVar); b != null; b = b.b) {
                Thread thread = b.a;
                if (thread != null) {
                    b.a = null;
                    LockSupport.unpark(thread);
                }
            }
            dpg dpgVar = wqgVar.n;
            if ((dpgVar != null) & (wqgVar.a instanceof olg)) {
                Object obj = wqgVar.a;
                dpgVar.cancel((obj instanceof olg) && ((olg) obj).a);
            }
            ScheduledFuture scheduledFuture = wqgVar.r;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            wqgVar.n = null;
            wqgVar.r = null;
            slg slgVar3 = slgVar2;
            slg a = gmg.h.a(wqgVar);
            slg slgVar4 = slgVar3;
            while (a != null) {
                slg slgVar5 = a.c;
                a.c = slgVar4;
                slgVar4 = a;
                a = slgVar5;
            }
            while (slgVar4 != null) {
                Runnable runnable = slgVar4.a;
                slgVar = slgVar4.c;
                Objects.requireNonNull(runnable);
                if (runnable instanceof plg) {
                    plg plgVar = (plg) runnable;
                    wqgVar = plgVar.a;
                    if (wqgVar.a == plgVar) {
                        if (gmg.h.f(wqgVar, plgVar, h(plgVar.b))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = slgVar4.b;
                    Objects.requireNonNull(executor);
                    k(runnable, executor);
                }
                slgVar4 = slgVar;
            }
            return;
            slgVar2 = slgVar;
        }
    }

    public static void k(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            gmg.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", ss6.p("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e);
        }
    }

    @Override // dpg
    public final void c(Runnable runnable, Executor executor) {
        slg slgVar;
        slg slgVar2 = slg.d;
        if (executor == null) {
            i1g.h("Executor was null.");
            return;
        }
        if (!isDone() && (slgVar = this.b) != slgVar2) {
            slg slgVar3 = new slg(runnable, executor);
            do {
                slgVar3.c = slgVar;
                if (gmg.h.e(this, slgVar, slgVar3)) {
                    return;
                } else {
                    slgVar = this.b;
                }
            } while (slgVar != slgVar2);
        }
        k(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        olg olgVar;
        Object obj = this.a;
        if (!(obj == null) && !(obj instanceof plg)) {
            return false;
        }
        if (gmg.f) {
            olgVar = new olg(z, new CancellationException("Future.cancel() was called."));
        } else {
            olgVar = z ? olg.c : olg.d;
            Objects.requireNonNull(olgVar);
        }
        boolean z2 = false;
        while (true) {
            if (gmg.h.f(this, obj, olgVar)) {
                j(this);
                if (!(obj instanceof plg)) {
                    break;
                }
                dpg dpgVar = ((plg) obj).b;
                if (!(dpgVar instanceof wqg)) {
                    dpgVar.cancel(z);
                    break;
                }
                this = (wqg) dpgVar;
                obj = this.a;
                if (!(obj == null) && !(obj instanceof plg)) {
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

    @Override // gmg
    public final Throwable d() {
        if (!(this instanceof wqg)) {
            return null;
        }
        Object obj = this.a;
        if (obj instanceof rlg) {
            return ((rlg) obj).a;
        }
        return null;
    }

    public final String f() {
        dpg dpgVar = this.n;
        ScheduledFuture scheduledFuture = this.r;
        if (dpgVar == null) {
            return null;
        }
        String o = ss6.o("inputFuture=[", dpgVar.toString(), "]");
        if (scheduledFuture != null) {
            long delay = scheduledFuture.getDelay(TimeUnit.MILLISECONDS);
            if (delay > 0) {
                return o + ", remaining delay=[" + delay + " ms]";
            }
        }
        return o;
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
        amg amgVar = amg.c;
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
            amg amgVar2 = this.c;
            if (amgVar2 != amgVar) {
                amg amgVar3 = new amg();
                while (true) {
                    i4i i4iVar = gmg.h;
                    i4iVar.c(amgVar3, amgVar2);
                    j2 = j3;
                    if (!i4iVar.g(this, amgVar2, amgVar3)) {
                        amgVar2 = this.c;
                        if (amgVar2 == amgVar) {
                            break;
                        }
                        j3 = j2;
                    } else {
                        while (true) {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                a(amgVar3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.a;
                            if ((obj2 != null) && g(obj2)) {
                                return e(obj2);
                            }
                            nanoTime = nanoTime2 - System.nanoTime();
                            if (nanoTime < 1000) {
                                a(amgVar3);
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
            String wqgVar = toString();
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
                    concat = vs8.n(nanos2, concat, " nanoseconds ");
                }
                str = concat.concat("delay)");
            }
            if (isDone()) {
                throw new TimeoutException(str.concat(" but future completed as timeout expired"));
            }
            throw new TimeoutException(ss6.o(str, " for ", wqgVar));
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
        return this.a instanceof olg;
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
        if (this.a instanceof olg) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            i(sb);
        } else {
            int length = sb.length();
            sb.append("PENDING");
            Object obj = this.a;
            if (obj instanceof plg) {
                sb.append(", setFuture=[");
                dpg dpgVar = ((plg) obj).b;
                try {
                    if (dpgVar == this) {
                        sb.append("this future");
                    } else {
                        sb.append(dpgVar);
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
                    vs8.A(", info=[", concat, "]", sb);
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
        amg amgVar = amg.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if ((obj2 != null) & g(obj2)) {
                return e(obj2);
            }
            amg amgVar2 = this.c;
            if (amgVar2 != amgVar) {
                amg amgVar3 = new amg();
                do {
                    i4i i4iVar = gmg.h;
                    i4iVar.c(amgVar3, amgVar2);
                    if (i4iVar.g(this, amgVar2, amgVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                a(amgVar3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & g(obj)));
                        return e(obj);
                    }
                    amgVar2 = this.c;
                } while (amgVar2 != amgVar);
            }
            Object obj3 = this.a;
            Objects.requireNonNull(obj3);
            return e(obj3);
        }
        throw new InterruptedException();
    }
}
