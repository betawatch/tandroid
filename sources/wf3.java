// default package

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.Pair;
import java.io.FileNotFoundException;
import java.io.IOException;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class wf3 extends Handler {
    public final /* synthetic */ byte a = 1;
    public boolean b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wf3(n77 n77Var, Looper looper) {
        super(looper);
        this.c = n77Var;
        this.b = false;
    }

    public final boolean a(Message message, h57 h57Var) {
        long min;
        xf3 xf3Var = (xf3) message.obj;
        if (xf3Var.b) {
            int i = xf3Var.e + 1;
            xf3Var.e = i;
            ((yf3) this.c).i.getClass();
            if (i <= 3) {
                hn6 hn6Var = new hn6(xf3Var.a, h57Var.a, SystemClock.elapsedRealtime());
                hn6Var.d = h57Var.b;
                hn6Var.e = h57Var.c;
                hn6Var.f = SystemClock.elapsedRealtime() - xf3Var.c;
                hn6Var.g = h57Var.d;
                in6 in6Var = new in6(hn6Var);
                jgg jggVar = ((yf3) this.c).i;
                int i2 = xf3Var.e;
                jggVar.getClass();
                for (Throwable ep2Var = h57Var.getCause() instanceof IOException ? (IOException) h57Var.getCause() : new ep2(h57Var.getCause()); ep2Var != null; ep2Var = ep2Var.getCause()) {
                    if ((ep2Var instanceof wd8) || (ep2Var instanceof FileNotFoundException) || (ep2Var instanceof ku5) || (ep2Var instanceof pn6) || ((ep2Var instanceof gc3) && ((gc3) ep2Var).a == 2008)) {
                        min = -9223372036854775807L;
                        break;
                    }
                }
                min = Math.min((i2 - 1) * 1000, 5000);
                if (min != -9223372036854775807L) {
                    synchronized (((yf3) this.c).o) {
                        yo4 yo4Var = ((yf3) this.c).y;
                        if (yo4Var != null) {
                            ((p06) yo4Var.b).c(in6Var);
                        }
                    }
                    synchronized (this) {
                        if (this.b) {
                            return false;
                        }
                        sendMessageDelayed(Message.obtain(message), min);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final synchronized void b() {
        removeCallbacksAndMessages(null);
        this.b = true;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        Object obj;
        in6 in6Var;
        switch (this.a) {
            case 0:
                xf3 xf3Var = (xf3) message.obj;
                try {
                    int i = message.what;
                    if (i == 1) {
                        obj = ((yf3) this.c).k.n((zc4) xf3Var.d);
                    } else {
                        if (i != 2) {
                            throw new RuntimeException();
                        }
                        yf3 yf3Var = (yf3) this.c;
                        g57 m = yf3Var.k.m(yf3Var.l, (yc4) xf3Var.d);
                        synchronized (((yf3) this.c).o) {
                            try {
                                yo4 yo4Var = ((yf3) this.c).y;
                                if (yo4Var != null && (in6Var = m.b) != null) {
                                    hn6 a = in6Var.a();
                                    a.a = xf3Var.a;
                                    a.f = SystemClock.elapsedRealtime() - xf3Var.c;
                                    ((p06) yo4Var.b).c(new in6(a));
                                }
                            } finally {
                            }
                        }
                    }
                } catch (h57 e) {
                    boolean a2 = a(message, e);
                    obj = e;
                    if (a2) {
                        return;
                    }
                } catch (Exception e2) {
                    flf.h("DefaultDrmSession", "Key/provisioning request produced an unexpected exception. Not retrying.", e2);
                    obj = e2;
                }
                jgg jggVar = ((yf3) this.c).i;
                long j = xf3Var.a;
                jggVar.getClass();
                synchronized (this) {
                    if (!this.b) {
                        ((yf3) this.c).n.obtainMessage(message.what, Pair.create(xf3Var.d, obj)).sendToTarget();
                    }
                }
                return;
            default:
                n77 n77Var = (n77) this.c;
                if (this.b) {
                    switch (message.what) {
                        case 1:
                            fa7.B(message.getData());
                            return;
                        case 2:
                            n77Var.b((PlaybackStateCompat) message.obj);
                            return;
                        case 3:
                            n77Var.a((MediaMetadataCompat) message.obj);
                            return;
                        case 4:
                            return;
                        case 5:
                            return;
                        case 6:
                            return;
                        case 7:
                            fa7.B((Bundle) message.obj);
                            return;
                        case 8:
                            n77Var.d();
                            return;
                        case 9:
                            ((Integer) message.obj).getClass();
                            return;
                        case 10:
                        default:
                            return;
                        case 11:
                            ((Boolean) message.obj).getClass();
                            return;
                        case 12:
                            ((Integer) message.obj).getClass();
                            return;
                    }
                }
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wf3(yf3 yf3Var, Looper looper) {
        super(looper);
        this.c = yf3Var;
    }
}
