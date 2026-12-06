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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class w1e extends exd implements b0e {
    public b0e n;
    public ScheduledFuture r;

    public static Object e(Object obj) {
        if (obj instanceof mwd) {
            RuntimeException runtimeException = ((mwd) obj).b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(runtimeException);
            throw cancellationException;
        }
        if (!(obj instanceof pwd)) {
            if (obj == exd.d) {
                return null;
            }
            return obj;
        }
        Throwable th = ((pwd) obj).a;
        if (th != null) {
            throw new ExecutionException(th);
        }
        exd.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "getDoneValue", "Failure.exception is unexpectedly null.");
        throw new ExecutionException(pwd.c.a);
    }

    public static boolean g(Object obj) {
        return !(obj instanceof nwd);
    }

    public static Object h(b0e b0eVar) {
        Object obj;
        Throwable d;
        if (b0eVar instanceof w1e) {
            Object obj2 = ((w1e) b0eVar).a;
            if (obj2 instanceof mwd) {
                mwd mwdVar = (mwd) obj2;
                if (mwdVar.a) {
                    RuntimeException runtimeException = mwdVar.b;
                    obj2 = runtimeException != null ? new mwd(false, runtimeException) : mwd.d;
                }
            }
            Objects.requireNonNull(obj2);
            return obj2;
        }
        if ((b0eVar instanceof exd) && (d = ((exd) b0eVar).d()) != null) {
            return new pwd(d);
        }
        boolean isCancelled = b0eVar.isCancelled();
        boolean z = true;
        if ((!exd.f) && isCancelled) {
            mwd mwdVar2 = mwd.d;
            Objects.requireNonNull(mwdVar2);
            return mwdVar2;
        }
        boolean z2 = false;
        while (true) {
            try {
                try {
                    obj = b0eVar.get();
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
                return new pwd(e);
            } catch (CancellationException e2) {
                return !isCancelled ? new pwd(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: ".concat(String.valueOf(b0eVar)), e2)) : new mwd(false, e2);
            } catch (ExecutionException e3) {
                return isCancelled ? new mwd(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(b0eVar)), e3)) : new pwd(e3.getCause());
            } catch (Exception e4) {
                e = e4;
                return new pwd(e);
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        return isCancelled ? new mwd(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(b0eVar)))) : obj == null ? exd.d : obj;
    }

    public static void j(w1e w1eVar) {
        qwd qwdVar;
        qwd qwdVar2 = null;
        while (true) {
            w1eVar.getClass();
            for (ywd b = exd.h.b(w1eVar); b != null; b = b.b) {
                Thread thread = b.a;
                if (thread != null) {
                    b.a = null;
                    LockSupport.unpark(thread);
                }
            }
            b0e b0eVar = w1eVar.n;
            if ((b0eVar != null) & (w1eVar.a instanceof mwd)) {
                Object obj = w1eVar.a;
                b0eVar.cancel((obj instanceof mwd) && ((mwd) obj).a);
            }
            ScheduledFuture scheduledFuture = w1eVar.r;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            w1eVar.n = null;
            w1eVar.r = null;
            qwd qwdVar3 = qwdVar2;
            qwd a = exd.h.a(w1eVar);
            qwd qwdVar4 = qwdVar3;
            while (a != null) {
                qwd qwdVar5 = a.c;
                a.c = qwdVar4;
                qwdVar4 = a;
                a = qwdVar5;
            }
            while (qwdVar4 != null) {
                Runnable runnable = qwdVar4.a;
                qwdVar = qwdVar4.c;
                Objects.requireNonNull(runnable);
                if (runnable instanceof nwd) {
                    nwd nwdVar = (nwd) runnable;
                    w1eVar = nwdVar.a;
                    if (w1eVar.a == nwdVar) {
                        if (exd.h.f(w1eVar, nwdVar, h(nwdVar.b))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = qwdVar4.b;
                    Objects.requireNonNull(executor);
                    k(runnable, executor);
                }
                qwdVar4 = qwdVar;
            }
            return;
            qwdVar2 = qwdVar;
        }
    }

    public static void k(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            exd.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", xg4.q("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e);
        }
    }

    @Override // b0e
    public final void c(Runnable runnable, Executor executor) {
        qwd qwdVar;
        qwd qwdVar2 = qwd.d;
        if (executor == null) {
            i8d.i("Executor was null.");
            return;
        }
        if (!isDone() && (qwdVar = this.b) != qwdVar2) {
            qwd qwdVar3 = new qwd(runnable, executor);
            do {
                qwdVar3.c = qwdVar;
                if (exd.h.e(this, qwdVar, qwdVar3)) {
                    return;
                } else {
                    qwdVar = this.b;
                }
            } while (qwdVar != qwdVar2);
        }
        k(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        mwd mwdVar;
        Object obj = this.a;
        if (!(obj == null) && !(obj instanceof nwd)) {
            return false;
        }
        if (exd.f) {
            mwdVar = new mwd(z, new CancellationException("Future.cancel() was called."));
        } else {
            mwdVar = z ? mwd.c : mwd.d;
            Objects.requireNonNull(mwdVar);
        }
        boolean z2 = false;
        while (true) {
            if (exd.h.f(this, obj, mwdVar)) {
                j(this);
                if (!(obj instanceof nwd)) {
                    break;
                }
                b0e b0eVar = ((nwd) obj).b;
                if (!(b0eVar instanceof w1e)) {
                    b0eVar.cancel(z);
                    break;
                }
                this = (w1e) b0eVar;
                obj = this.a;
                if (!(obj == null) && !(obj instanceof nwd)) {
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

    @Override // exd
    public final Throwable d() {
        if (!(this instanceof w1e)) {
            return null;
        }
        Object obj = this.a;
        if (obj instanceof pwd) {
            return ((pwd) obj).a;
        }
        return null;
    }

    public final String f() {
        b0e b0eVar = this.n;
        ScheduledFuture scheduledFuture = this.r;
        if (b0eVar == null) {
            return null;
        }
        String y = xg4.y("inputFuture=[", b0eVar.toString(), "]");
        if (scheduledFuture != null) {
            long delay = scheduledFuture.getDelay(TimeUnit.MILLISECONDS);
            if (delay > 0) {
                return y + ", remaining delay=[" + delay + " ms]";
            }
        }
        return y;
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
        ywd ywdVar = ywd.c;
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
            ywd ywdVar2 = this.c;
            if (ywdVar2 != ywdVar) {
                ywd ywdVar3 = new ywd();
                while (true) {
                    jef jefVar = exd.h;
                    jefVar.c(ywdVar3, ywdVar2);
                    j2 = j3;
                    if (!jefVar.g(this, ywdVar2, ywdVar3)) {
                        ywdVar2 = this.c;
                        if (ywdVar2 == ywdVar) {
                            break;
                        }
                        j3 = j2;
                    } else {
                        while (true) {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                a(ywdVar3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.a;
                            if ((obj2 != null) && g(obj2)) {
                                return e(obj2);
                            }
                            nanoTime = nanoTime2 - System.nanoTime();
                            if (nanoTime < 1000) {
                                a(ywdVar3);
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
            String w1eVar = toString();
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
                    concat = er8.n(nanos2, concat, " nanoseconds ");
                }
                str = concat.concat("delay)");
            }
            if (isDone()) {
                throw new TimeoutException(str.concat(" but future completed as timeout expired"));
            }
            throw new TimeoutException(xg4.y(str, " for ", w1eVar));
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
        return this.a instanceof mwd;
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
        if (this.a instanceof mwd) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            i(sb);
        } else {
            int length = sb.length();
            sb.append("PENDING");
            Object obj = this.a;
            if (obj instanceof nwd) {
                sb.append(", setFuture=[");
                b0e b0eVar = ((nwd) obj).b;
                try {
                    if (b0eVar == this) {
                        sb.append("this future");
                    } else {
                        sb.append(b0eVar);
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
                    er8.z(", info=[", concat, "]", sb);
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
        ywd ywdVar = ywd.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if ((obj2 != null) & g(obj2)) {
                return e(obj2);
            }
            ywd ywdVar2 = this.c;
            if (ywdVar2 != ywdVar) {
                ywd ywdVar3 = new ywd();
                do {
                    jef jefVar = exd.h;
                    jefVar.c(ywdVar3, ywdVar2);
                    if (jefVar.g(this, ywdVar2, ywdVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                a(ywdVar3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & g(obj)));
                        return e(obj);
                    }
                    ywdVar2 = this.c;
                } while (ywdVar2 != ywdVar);
            }
            Object obj3 = this.a;
            Objects.requireNonNull(obj3);
            return e(obj3);
        }
        throw new InterruptedException();
    }
}
