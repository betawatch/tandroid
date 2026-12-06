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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class vc3 extends Handler {
    public final /* synthetic */ byte a = 1;
    public boolean b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vc3(mz6 mz6Var, Looper looper) {
        super(looper);
        this.c = mz6Var;
        this.b = false;
    }

    public final boolean a(Message message, dx6 dx6Var) {
        long min;
        wc3 wc3Var = (wc3) message.obj;
        if (wc3Var.b) {
            int i = wc3Var.e + 1;
            wc3Var.e = i;
            ((xc3) this.c).i.getClass();
            if (i <= 3) {
                ye6 ye6Var = new ye6(wc3Var.a, dx6Var.a, SystemClock.elapsedRealtime());
                ye6Var.d = dx6Var.b;
                ye6Var.e = dx6Var.c;
                ye6Var.f = SystemClock.elapsedRealtime() - wc3Var.c;
                ye6Var.g = dx6Var.d;
                ze6 ze6Var = new ze6(ye6Var);
                lff lffVar = ((xc3) this.c).i;
                int i2 = wc3Var.e;
                lffVar.getClass();
                for (Throwable rm2Var = dx6Var.getCause() instanceof IOException ? (IOException) dx6Var.getCause() : new rm2(dx6Var.getCause()); rm2Var != null; rm2Var = rm2Var.getCause()) {
                    if ((rm2Var instanceof u48) || (rm2Var instanceof FileNotFoundException) || (rm2Var instanceof tm5) || (rm2Var instanceof gf6) || ((rm2Var instanceof o93) && ((o93) rm2Var).a == 2008)) {
                        min = -9223372036854775807L;
                        break;
                    }
                }
                min = Math.min((i2 - 1) * 1000, 5000);
                if (min != -9223372036854775807L) {
                    synchronized (((xc3) this.c).o) {
                        xu4 xu4Var = ((xc3) this.c).y;
                        if (xu4Var != null) {
                            ((vs5) xu4Var.b).c(ze6Var);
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
        ze6 ze6Var;
        switch (this.a) {
            case 0:
                wc3 wc3Var = (wc3) message.obj;
                try {
                    int i = message.what;
                    if (i == 1) {
                        obj = ((xc3) this.c).k.r((h84) wc3Var.d);
                    } else {
                        if (i != 2) {
                            throw new RuntimeException();
                        }
                        xc3 xc3Var = (xc3) this.c;
                        cx6 p = xc3Var.k.p(xc3Var.l, (g84) wc3Var.d);
                        synchronized (((xc3) this.c).o) {
                            try {
                                xu4 xu4Var = ((xc3) this.c).y;
                                if (xu4Var != null && (ze6Var = p.b) != null) {
                                    ye6 a = ze6Var.a();
                                    a.a = wc3Var.a;
                                    a.f = SystemClock.elapsedRealtime() - wc3Var.c;
                                    ((vs5) xu4Var.b).c(new ze6(a));
                                }
                            } finally {
                            }
                        }
                    }
                } catch (dx6 e) {
                    boolean a2 = a(message, e);
                    obj = e;
                    if (a2) {
                        return;
                    }
                } catch (Exception e2) {
                    vnd.g("DefaultDrmSession", "Key/provisioning request produced an unexpected exception. Not retrying.", e2);
                    obj = e2;
                }
                lff lffVar = ((xc3) this.c).i;
                long j = wc3Var.a;
                lffVar.getClass();
                synchronized (this) {
                    if (!this.b) {
                        ((xc3) this.c).n.obtainMessage(message.what, Pair.create(wc3Var.d, obj)).sendToTarget();
                    }
                }
                return;
            default:
                mz6 mz6Var = (mz6) this.c;
                if (this.b) {
                    switch (message.what) {
                        case 1:
                            f27.D(message.getData());
                            return;
                        case 2:
                            mz6Var.b((PlaybackStateCompat) message.obj);
                            return;
                        case 3:
                            mz6Var.a((MediaMetadataCompat) message.obj);
                            return;
                        case 4:
                            return;
                        case 5:
                            return;
                        case 6:
                            return;
                        case 7:
                            f27.D((Bundle) message.obj);
                            return;
                        case 8:
                            mz6Var.d();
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
    public vc3(xc3 xc3Var, Looper looper) {
        super(looper);
        this.c = xc3Var;
    }
}
