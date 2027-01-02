// default package

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.os.Trace;
import java.io.IOException;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class wb6 extends Handler implements Runnable {
    public final int a;
    public final xb6 b;
    public final long c;
    public ub6 d;
    public IOException e;
    public int f;
    public Thread h;
    public boolean n;
    public volatile boolean r;
    public final /* synthetic */ yy6 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wb6(yy6 yy6Var, Looper looper, xb6 xb6Var, ub6 ub6Var, int i, long j) {
        super(looper);
        this.s = yy6Var;
        this.b = xb6Var;
        this.d = ub6Var;
        this.a = i;
        this.c = j;
    }

    public final void a(boolean z) {
        this.r = z;
        this.e = null;
        if (hasMessages(1)) {
            this.n = true;
            removeMessages(1);
            if (!z) {
                sendEmptyMessage(2);
            }
        } else {
            synchronized (this) {
                this.n = true;
                this.b.b();
                Thread thread = this.h;
                if (thread != null) {
                    thread.interrupt();
                }
            }
        }
        if (z) {
            this.s.c = null;
            long elapsedRealtime = SystemClock.elapsedRealtime();
            ub6 ub6Var = this.d;
            ub6Var.getClass();
            ub6Var.v(this.b, elapsedRealtime, elapsedRealtime - this.c, true);
            this.d = null;
        }
    }

    public final void b() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = elapsedRealtime - this.c;
        ub6 ub6Var = this.d;
        ub6Var.getClass();
        ub6Var.S(this.b, elapsedRealtime, j, this.f);
        this.e = null;
        yy6 yy6Var = this.s;
        la9 la9Var = (la9) yy6Var.b;
        wb6 wb6Var = (wb6) yy6Var.c;
        wb6Var.getClass();
        la9Var.execute(wb6Var);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        if (this.r) {
            return;
        }
        int i = message.what;
        if (i == 1) {
            b();
            return;
        }
        if (i == 4) {
            throw ((Error) message.obj);
        }
        this.s.c = null;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = elapsedRealtime - this.c;
        ub6 ub6Var = this.d;
        ub6Var.getClass();
        if (this.n) {
            ub6Var.v(this.b, elapsedRealtime, j, false);
            return;
        }
        int i2 = message.what;
        if (i2 == 2) {
            try {
                ub6Var.H(this.b, elapsedRealtime, j);
                return;
            } catch (RuntimeException e) {
                dog.e("LoadTask", "Unexpected exception handling load completed", e);
                this.s.d = new zb6(e);
                return;
            }
        }
        if (i2 == 3) {
            IOException iOException = (IOException) message.obj;
            this.e = iOException;
            int i3 = this.f + 1;
            this.f = i3;
            vb6 h2 = ub6Var.h2(this.b, elapsedRealtime, j, iOException, i3);
            byte b = h2.a;
            if (b == 3) {
                this.s.d = this.e;
                return;
            }
            if (b != 2) {
                if (b == 1) {
                    this.f = 1;
                }
                long j2 = h2.b;
                if (j2 == -9223372036854775807L) {
                    j2 = Math.min((this.f - 1) * 1000, 5000);
                }
                yy6 yy6Var = this.s;
                d7i.q(((wb6) yy6Var.c) == null);
                yy6Var.c = this;
                if (j2 > 0) {
                    sendEmptyMessageDelayed(1, j2);
                } else {
                    b();
                }
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        try {
            synchronized (this) {
                z = this.n;
                this.h = Thread.currentThread();
            }
            if (!z) {
                Trace.beginSection("load:".concat(this.b.getClass().getSimpleName()));
                try {
                    this.b.a();
                    Trace.endSection();
                } catch (Throwable th) {
                    Trace.endSection();
                    throw th;
                }
            }
            synchronized (this) {
                this.h = null;
                Thread.interrupted();
            }
            if (this.r) {
                return;
            }
            sendEmptyMessage(2);
        } catch (IOException e) {
            if (this.r) {
                return;
            }
            obtainMessage(3, e).sendToTarget();
        } catch (Error e2) {
            if (!this.r) {
                dog.e("LoadTask", "Unexpected error loading stream", e2);
                obtainMessage(4, e2).sendToTarget();
            }
            throw e2;
        } catch (Exception e3) {
            if (this.r) {
                return;
            }
            dog.e("LoadTask", "Unexpected exception loading stream", e3);
            obtainMessage(3, new zb6(e3)).sendToTarget();
        } catch (OutOfMemoryError e4) {
            if (this.r) {
                return;
            }
            dog.e("LoadTask", "OutOfMemory error loading stream", e4);
            obtainMessage(3, new zb6(e4)).sendToTarget();
        }
    }
}
