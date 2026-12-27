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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class xf3 extends Handler {
    public final /* synthetic */ byte a = 1;
    public boolean b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xf3(b87 b87Var, Looper looper) {
        super(looper);
        this.c = b87Var;
        this.b = false;
    }

    public final boolean a(Message message, v57 v57Var) {
        long min;
        yf3 yf3Var = (yf3) message.obj;
        if (yf3Var.b) {
            int i = yf3Var.e + 1;
            yf3Var.e = i;
            ((zf3) this.c).i.getClass();
            if (i <= 3) {
                jn6 jn6Var = new jn6(yf3Var.a, v57Var.a, SystemClock.elapsedRealtime());
                jn6Var.d = v57Var.b;
                jn6Var.e = v57Var.c;
                jn6Var.f = SystemClock.elapsedRealtime() - yf3Var.c;
                jn6Var.g = v57Var.d;
                kn6 kn6Var = new kn6(jn6Var);
                yhg yhgVar = ((zf3) this.c).i;
                int i2 = yf3Var.e;
                yhgVar.getClass();
                for (Throwable fp2Var = v57Var.getCause() instanceof IOException ? (IOException) v57Var.getCause() : new fp2(v57Var.getCause()); fp2Var != null; fp2Var = fp2Var.getCause()) {
                    if ((fp2Var instanceof we8) || (fp2Var instanceof FileNotFoundException) || (fp2Var instanceof mu5) || (fp2Var instanceof rn6) || ((fp2Var instanceof hc3) && ((hc3) fp2Var).a == 2008)) {
                        min = -9223372036854775807L;
                        break;
                    }
                }
                min = Math.min((i2 - 1) * 1000, 5000);
                if (min != -9223372036854775807L) {
                    synchronized (((zf3) this.c).o) {
                        zo4 zo4Var = ((zf3) this.c).y;
                        if (zo4Var != null) {
                            ((r06) zo4Var.b).c(kn6Var);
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
        kn6 kn6Var;
        switch (this.a) {
            case 0:
                yf3 yf3Var = (yf3) message.obj;
                try {
                    int i = message.what;
                    if (i == 1) {
                        obj = ((zf3) this.c).k.n((ad4) yf3Var.d);
                    } else {
                        if (i != 2) {
                            throw new RuntimeException();
                        }
                        zf3 zf3Var = (zf3) this.c;
                        u57 m = zf3Var.k.m(zf3Var.l, (zc4) yf3Var.d);
                        synchronized (((zf3) this.c).o) {
                            try {
                                zo4 zo4Var = ((zf3) this.c).y;
                                if (zo4Var != null && (kn6Var = m.b) != null) {
                                    jn6 a = kn6Var.a();
                                    a.a = yf3Var.a;
                                    a.f = SystemClock.elapsedRealtime() - yf3Var.c;
                                    ((r06) zo4Var.b).c(new kn6(a));
                                }
                            } finally {
                            }
                        }
                    }
                } catch (v57 e) {
                    boolean a2 = a(message, e);
                    obj = e;
                    if (a2) {
                        return;
                    }
                } catch (Exception e2) {
                    rmf.h("DefaultDrmSession", "Key/provisioning request produced an unexpected exception. Not retrying.", e2);
                    obj = e2;
                }
                yhg yhgVar = ((zf3) this.c).i;
                long j = yf3Var.a;
                yhgVar.getClass();
                synchronized (this) {
                    if (!this.b) {
                        ((zf3) this.c).n.obtainMessage(message.what, Pair.create(yf3Var.d, obj)).sendToTarget();
                    }
                }
                return;
            default:
                b87 b87Var = (b87) this.c;
                if (this.b) {
                    switch (message.what) {
                        case 1:
                            ta7.B(message.getData());
                            return;
                        case 2:
                            b87Var.b((PlaybackStateCompat) message.obj);
                            return;
                        case 3:
                            b87Var.a((MediaMetadataCompat) message.obj);
                            return;
                        case 4:
                            return;
                        case 5:
                            return;
                        case 6:
                            return;
                        case 7:
                            ta7.B((Bundle) message.obj);
                            return;
                        case 8:
                            b87Var.d();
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
    public xf3(zf3 zf3Var, Looper looper) {
        super(looper);
        this.c = zf3Var;
    }
}
