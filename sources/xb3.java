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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class xb3 extends Handler {
    public final /* synthetic */ byte a = 1;
    public boolean b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xb3(cy6 cy6Var, Looper looper) {
        super(looper);
        this.c = cy6Var;
        this.b = false;
    }

    public final boolean a(Message message, tv6 tv6Var) {
        long min;
        yb3 yb3Var = (yb3) message.obj;
        if (yb3Var.b) {
            int i = yb3Var.e + 1;
            yb3Var.e = i;
            ((zb3) this.c).i.getClass();
            if (i <= 3) {
                od6 od6Var = new od6(yb3Var.a, tv6Var.a, SystemClock.elapsedRealtime());
                od6Var.d = tv6Var.b;
                od6Var.e = tv6Var.c;
                od6Var.f = SystemClock.elapsedRealtime() - yb3Var.c;
                od6Var.g = tv6Var.d;
                pd6 pd6Var = new pd6(od6Var);
                qcf qcfVar = ((zb3) this.c).i;
                int i2 = yb3Var.e;
                qcfVar.getClass();
                for (Throwable zl2Var = tv6Var.getCause() instanceof IOException ? (IOException) tv6Var.getCause() : new zl2(tv6Var.getCause()); zl2Var != null; zl2Var = zl2Var.getCause()) {
                    if ((zl2Var instanceof p28) || (zl2Var instanceof FileNotFoundException) || (zl2Var instanceof ll5) || (zl2Var instanceof wd6) || ((zl2Var instanceof q83) && ((q83) zl2Var).a == 2008)) {
                        min = -9223372036854775807L;
                        break;
                    }
                }
                min = Math.min((i2 - 1) * 1000, 5000);
                if (min != -9223372036854775807L) {
                    synchronized (((zb3) this.c).o) {
                        mi4 mi4Var = ((zb3) this.c).y;
                        if (mi4Var != null) {
                            ((mr5) mi4Var.b).c(pd6Var);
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
        pd6 pd6Var;
        switch (this.a) {
            case 0:
                yb3 yb3Var = (yb3) message.obj;
                try {
                    int i = message.what;
                    if (i == 1) {
                        obj = ((zb3) this.c).k.q((j74) yb3Var.d);
                    } else {
                        if (i != 2) {
                            throw new RuntimeException();
                        }
                        zb3 zb3Var = (zb3) this.c;
                        sv6 p = zb3Var.k.p(zb3Var.l, (i74) yb3Var.d);
                        synchronized (((zb3) this.c).o) {
                            try {
                                mi4 mi4Var = ((zb3) this.c).y;
                                if (mi4Var != null && (pd6Var = p.b) != null) {
                                    od6 a = pd6Var.a();
                                    a.a = yb3Var.a;
                                    a.f = SystemClock.elapsedRealtime() - yb3Var.c;
                                    ((mr5) mi4Var.b).c(new pd6(a));
                                }
                            } finally {
                            }
                        }
                    }
                } catch (tv6 e) {
                    boolean a2 = a(message, e);
                    obj = e;
                    if (a2) {
                        return;
                    }
                } catch (Exception e2) {
                    ald.g("DefaultDrmSession", "Key/provisioning request produced an unexpected exception. Not retrying.", e2);
                    obj = e2;
                }
                qcf qcfVar = ((zb3) this.c).i;
                long j = yb3Var.a;
                qcfVar.getClass();
                synchronized (this) {
                    if (!this.b) {
                        ((zb3) this.c).n.obtainMessage(message.what, Pair.create(yb3Var.d, obj)).sendToTarget();
                    }
                }
                return;
            default:
                cy6 cy6Var = (cy6) this.c;
                if (this.b) {
                    switch (message.what) {
                        case 1:
                            v07.E(message.getData());
                            return;
                        case 2:
                            cy6Var.b((PlaybackStateCompat) message.obj);
                            return;
                        case 3:
                            cy6Var.a((MediaMetadataCompat) message.obj);
                            return;
                        case 4:
                            return;
                        case 5:
                            return;
                        case 6:
                            return;
                        case 7:
                            v07.E((Bundle) message.obj);
                            return;
                        case 8:
                            cy6Var.d();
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
