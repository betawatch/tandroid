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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class xb3 extends Handler {
    public final /* synthetic */ byte a = 1;
    public boolean b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xb3(by6 by6Var, Looper looper) {
        super(looper);
        this.c = by6Var;
        this.b = false;
    }

    public final boolean a(Message message, sv6 sv6Var) {
        long min;
        yb3 yb3Var = (yb3) message.obj;
        if (yb3Var.b) {
            int i = yb3Var.e + 1;
            yb3Var.e = i;
            ((zb3) this.c).i.getClass();
            if (i <= 3) {
                nd6 nd6Var = new nd6(yb3Var.a, sv6Var.a, SystemClock.elapsedRealtime());
                nd6Var.d = sv6Var.b;
                nd6Var.e = sv6Var.c;
                nd6Var.f = SystemClock.elapsedRealtime() - yb3Var.c;
                nd6Var.g = sv6Var.d;
                od6 od6Var = new od6(nd6Var);
                rcf rcfVar = ((zb3) this.c).i;
                int i2 = yb3Var.e;
                rcfVar.getClass();
                for (Throwable zl2Var = sv6Var.getCause() instanceof IOException ? (IOException) sv6Var.getCause() : new zl2(sv6Var.getCause()); zl2Var != null; zl2Var = zl2Var.getCause()) {
                    if ((zl2Var instanceof q28) || (zl2Var instanceof FileNotFoundException) || (zl2Var instanceof kl5) || (zl2Var instanceof vd6) || ((zl2Var instanceof q83) && ((q83) zl2Var).a == 2008)) {
                        min = -9223372036854775807L;
                        break;
                    }
                }
                min = Math.min((i2 - 1) * 1000, 5000);
                if (min != -9223372036854775807L) {
                    synchronized (((zb3) this.c).o) {
                        li4 li4Var = ((zb3) this.c).y;
                        if (li4Var != null) {
                            ((lr5) li4Var.b).c(od6Var);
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
        od6 od6Var;
        switch (this.a) {
            case 0:
                yb3 yb3Var = (yb3) message.obj;
                try {
                    int i = message.what;
                    if (i == 1) {
                        obj = ((zb3) this.c).k.q((i74) yb3Var.d);
                    } else {
                        if (i != 2) {
                            throw new RuntimeException();
                        }
                        zb3 zb3Var = (zb3) this.c;
                        rv6 p = zb3Var.k.p(zb3Var.l, (h74) yb3Var.d);
                        synchronized (((zb3) this.c).o) {
                            try {
                                li4 li4Var = ((zb3) this.c).y;
                                if (li4Var != null && (od6Var = p.b) != null) {
                                    nd6 a = od6Var.a();
                                    a.a = yb3Var.a;
                                    a.f = SystemClock.elapsedRealtime() - yb3Var.c;
                                    ((lr5) li4Var.b).c(new od6(a));
                                }
                            } finally {
                            }
                        }
                    }
                } catch (sv6 e) {
                    boolean a2 = a(message, e);
                    obj = e;
                    if (a2) {
                        return;
                    }
                } catch (Exception e2) {
                    bld.g("DefaultDrmSession", "Key/provisioning request produced an unexpected exception. Not retrying.", e2);
                    obj = e2;
                }
                rcf rcfVar = ((zb3) this.c).i;
                long j = yb3Var.a;
                rcfVar.getClass();
                synchronized (this) {
                    if (!this.b) {
                        ((zb3) this.c).n.obtainMessage(message.what, Pair.create(yb3Var.d, obj)).sendToTarget();
                    }
                }
                return;
            default:
                by6 by6Var = (by6) this.c;
                if (this.b) {
                    switch (message.what) {
                        case 1:
                            u07.E(message.getData());
                            return;
                        case 2:
                            by6Var.b((PlaybackStateCompat) message.obj);
                            return;
                        case 3:
                            by6Var.a((MediaMetadataCompat) message.obj);
                            return;
                        case 4:
                            return;
                        case 5:
                            return;
                        case 6:
                            return;
                        case 7:
                            u07.E((Bundle) message.obj);
                            return;
                        case 8:
                            by6Var.d();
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
    public xb3(zb3 zb3Var, Looper looper) {
        super(looper);
        this.c = zb3Var;
    }
}
