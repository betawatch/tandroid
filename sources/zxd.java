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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class zxd extends gtd implements ewd {
    public ewd n;
    public ScheduledFuture r;

    public static Object e(Object obj) {
        if (obj instanceof osd) {
            RuntimeException runtimeException = ((osd) obj).b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(runtimeException);
            throw cancellationException;
        }
        if (!(obj instanceof rsd)) {
            if (obj == gtd.d) {
                return null;
            }
            return obj;
        }
        Throwable th = ((rsd) obj).a;
        if (th != null) {
            throw new ExecutionException(th);
        }
        gtd.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "getDoneValue", "Failure.exception is unexpectedly null.");
        throw new ExecutionException(rsd.c.a);
    }

    public static boolean g(Object obj) {
        return !(obj instanceof psd);
    }

    public static Object h(ewd ewdVar) {
        Object obj;
        Throwable d;
        if (ewdVar instanceof zxd) {
            Object obj2 = ((zxd) ewdVar).a;
            if (obj2 instanceof osd) {
                osd osdVar = (osd) obj2;
                if (osdVar.a) {
                    RuntimeException runtimeException = osdVar.b;
                    obj2 = runtimeException != null ? new osd(false, runtimeException) : osd.d;
                }
            }
            Objects.requireNonNull(obj2);
            return obj2;
        }
        if ((ewdVar instanceof gtd) && (d = ((gtd) ewdVar).d()) != null) {
            return new rsd(d);
        }
        boolean isCancelled = ewdVar.isCancelled();
        boolean z = true;
        if ((!gtd.f) && isCancelled) {
            osd osdVar2 = osd.d;
            Objects.requireNonNull(osdVar2);
            return osdVar2;
        }
        boolean z2 = false;
        while (true) {
            try {
                try {
                    obj = ewdVar.get();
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
                return new rsd(e);
            } catch (CancellationException e2) {
                return !isCancelled ? new rsd(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: ".concat(String.valueOf(ewdVar)), e2)) : new osd(false, e2);
            } catch (ExecutionException e3) {
                return isCancelled ? new osd(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(ewdVar)), e3)) : new rsd(e3.getCause());
            } catch (Exception e4) {
                e = e4;
                return new rsd(e);
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        return isCancelled ? new osd(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(ewdVar)))) : obj == null ? gtd.d : obj;
    }

    public static void j(zxd zxdVar) {
        ssd ssdVar;
        ssd ssdVar2 = null;
        while (true) {
            zxdVar.getClass();
            for (atd b = gtd.h.b(zxdVar); b != null; b = b.b) {
                Thread thread = b.a;
                if (thread != null) {
                    b.a = null;
                    LockSupport.unpark(thread);
                }
            }
            ewd ewdVar = zxdVar.n;
            if ((ewdVar != null) & (zxdVar.a instanceof osd)) {
                Object obj = zxdVar.a;
                ewdVar.cancel((obj instanceof osd) && ((osd) obj).a);
            }
            ScheduledFuture scheduledFuture = zxdVar.r;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            zxdVar.n = null;
            zxdVar.r = null;
            ssd ssdVar3 = ssdVar2;
            ssd a = gtd.h.a(zxdVar);
            ssd ssdVar4 = ssdVar3;
            while (a != null) {
                ssd ssdVar5 = a.c;
                a.c = ssdVar4;
                ssdVar4 = a;
                a = ssdVar5;
            }
            while (ssdVar4 != null) {
                Runnable runnable = ssdVar4.a;
                ssdVar = ssdVar4.c;
                Objects.requireNonNull(runnable);
                if (runnable instanceof psd) {
                    psd psdVar = (psd) runnable;
                    zxdVar = psdVar.a;
                    if (zxdVar.a == psdVar) {
                        if (gtd.h.f(zxdVar, psdVar, h(psdVar.b))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = ssdVar4.b;
                    Objects.requireNonNull(executor);
                    k(runnable, executor);
                }
                ssdVar4 = ssdVar;
            }
            return;
            ssdVar2 = ssdVar;
        }
    }

    public static void k(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            gtd.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", se4.r("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e);
        }
    }

    @Override // ewd
    public final void c(Runnable runnable, Executor executor) {
        ssd ssdVar;
        ssd ssdVar2 = ssd.d;
        if (executor == null) {
            p4d.j("Executor was null.");
            return;
        }
        if (!isDone() && (ssdVar = this.b) != ssdVar2) {
            ssd ssdVar3 = new ssd(runnable, executor);
            do {
                ssdVar3.c = ssdVar;
                if (gtd.h.e(this, ssdVar, ssdVar3)) {
                    return;
                } else {
                    ssdVar = this.b;
                }
            } while (ssdVar != ssdVar2);
        }
        k(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        osd osdVar;
        Object obj = this.a;
        if (!(obj == null) && !(obj instanceof psd)) {
            return false;
        }
        if (gtd.f) {
            osdVar = new osd(z, new CancellationException("Future.cancel() was called."));
        } else {
            osdVar = z ? osd.c : osd.d;
            Objects.requireNonNull(osdVar);
        }
        boolean z2 = false;
        while (true) {
            if (gtd.h.f(this, obj, osdVar)) {
                j(this);
                if (!(obj instanceof psd)) {
                    break;
                }
                ewd ewdVar = ((psd) obj).b;
                if (!(ewdVar instanceof zxd)) {
                    ewdVar.cancel(z);
                    break;
                }
                this = (zxd) ewdVar;
                obj = this.a;
                if (!(obj == null) && !(obj instanceof psd)) {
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

    @Override // gtd
    public final Throwable d() {
        if (!(this instanceof zxd)) {
            return null;
        }
        Object obj = this.a;
        if (obj instanceof rsd) {
            return ((rsd) obj).a;
        }
        return null;
    }

    public final String f() {
        ewd ewdVar = this.n;
        ScheduledFuture scheduledFuture = this.r;
        if (ewdVar == null) {
            return null;
        }
        String o = uv6.o("inputFuture=[", ewdVar.toString(), "]");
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
        atd atdVar = atd.c;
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
            atd atdVar2 = this.c;
            if (atdVar2 != atdVar) {
                atd atdVar3 = new atd();
                while (true) {
                    gaf gafVar = gtd.h;
                    gafVar.c(atdVar3, atdVar2);
                    j2 = j3;
                    if (!gafVar.g(this, atdVar2, atdVar3)) {
                        atdVar2 = this.c;
                        if (atdVar2 == atdVar) {
                            break;
                        }
                        j3 = j2;
                    } else {
                        while (true) {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                a(atdVar3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.a;
                            if ((obj2 != null) && g(obj2)) {
                                return e(obj2);
                            }
                            nanoTime = nanoTime2 - System.nanoTime();
                            if (nanoTime < 1000) {
                                a(atdVar3);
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
            String zxdVar = toString();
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
                    concat = tn8.n(nanos2, concat, " nanoseconds ");
                }
                str = concat.concat("delay)");
            }
            if (isDone()) {
                throw new TimeoutException(str.concat(" but future completed as timeout expired"));
            }
            throw new TimeoutException(uv6.o(str, " for ", zxdVar));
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
        return this.a instanceof osd;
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
        if (this.a instanceof osd) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            i(sb);
        } else {
            int length = sb.length();
            sb.append("PENDING");
            Object obj = this.a;
            if (obj instanceof psd) {
                sb.append(", setFuture=[");
                ewd ewdVar = ((psd) obj).b;
                try {
                    if (ewdVar == this) {
                        sb.append("this future");
                    } else {
                        sb.append(ewdVar);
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
                    tn8.z(", info=[", concat, "]", sb);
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
        atd atdVar = atd.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if ((obj2 != null) & g(obj2)) {
                return e(obj2);
            }
            atd atdVar2 = this.c;
            if (atdVar2 != atdVar) {
                atd atdVar3 = new atd();
                do {
                    gaf gafVar = gtd.h;
                    gafVar.c(atdVar3, atdVar2);
                    if (gafVar.g(this, atdVar2, atdVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                a(atdVar3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & g(obj)));
                        return e(obj);
                    }
                    atdVar2 = this.c;
                } while (atdVar2 != atdVar);
            }
            Object obj3 = this.a;
            Objects.requireNonNull(obj3);
            return e(obj3);
        }
        throw new InterruptedException();
    }
}
