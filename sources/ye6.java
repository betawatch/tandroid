// default package

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.os.Trace;
import java.io.IOException;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ye6 extends Handler implements Runnable {
    public final int a;
    public final ze6 b;
    public final long c;
    public we6 d;
    public IOException e;
    public int f;
    public Thread h;
    public boolean n;
    public volatile boolean r;
    public final /* synthetic */ z17 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ye6(z17 z17Var, Looper looper, ze6 ze6Var, we6 we6Var, int i, long j) {
        super(looper);
        this.s = z17Var;
        this.b = ze6Var;
        this.d = we6Var;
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
                this.b.e();
                Thread thread = this.h;
                if (thread != null) {
                    thread.interrupt();
                }
            }
        }
        if (z) {
            this.s.c = null;
            long elapsedRealtime = SystemClock.elapsedRealtime();
            we6 we6Var = this.d;
            we6Var.getClass();
            we6Var.v(this.b, elapsedRealtime, elapsedRealtime - this.c, true);
            this.d = null;
        }
    }

    public final void b() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = elapsedRealtime - this.c;
        we6 we6Var = this.d;
        we6Var.getClass();
        we6Var.S0(this.b, elapsedRealtime, j, this.f);
        this.e = null;
        z17 z17Var = this.s;
        gg9 gg9Var = (gg9) z17Var.b;
        ye6 ye6Var = (ye6) z17Var.c;
        ye6Var.getClass();
        gg9Var.execute(ye6Var);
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
        we6 we6Var = this.d;
        we6Var.getClass();
        if (this.n) {
            we6Var.v(this.b, elapsedRealtime, j, false);
            return;
        }
        int i2 = message.what;
        if (i2 == 2) {
            try {
                we6Var.f0(this.b, elapsedRealtime, j);
                return;
            } catch (RuntimeException e) {
                qnd.d("LoadTask", "Unexpected exception handling load completed", e);
                this.s.d = new bf6(e);
                return;
            }
        }
        if (i2 == 3) {
            IOException iOException = (IOException) message.obj;
            this.e = iOException;
            int i3 = this.f + 1;
            this.f = i3;
            xe6 d2 = we6Var.d2(this.b, elapsedRealtime, j, iOException, i3);
            byte b = d2.a;
            if (b == 3) {
                this.s.d = this.e;
                return;
            }
            if (b != 2) {
                if (b == 1) {
                    this.f = 1;
                }
                long j2 = d2.b;
                if (j2 == -9223372036854775807L) {
                    j2 = Math.min((this.f - 1) * 1000, 5000);
                }
                z17 z17Var = this.s;
                q4f.p(((ye6) z17Var.c) == null);
                z17Var.c = this;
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
                qnd.d("LoadTask", "Unexpected error loading stream", e2);
                obtainMessage(4, e2).sendToTarget();
            }
            throw e2;
        } catch (Exception e3) {
            if (this.r) {
                return;
            }
            qnd.d("LoadTask", "Unexpected exception loading stream", e3);
            obtainMessage(3, new bf6(e3)).sendToTarget();
        } catch (OutOfMemoryError e4) {
            if (this.r) {
                return;
            }
            qnd.d("LoadTask", "OutOfMemory error loading stream", e4);
            obtainMessage(3, new bf6(e4)).sendToTarget();
        }
    }
}
