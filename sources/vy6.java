// default package

import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.PlaybackStateCompat;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class vy6 implements IBinder.DeathRecipient {
    public final ts6 a = new ts6(this);
    public qc3 b;
    public us6 c;
    public final /* synthetic */ byte d;
    public final /* synthetic */ pp e;

    public vy6(pp ppVar, byte b) {
        this.d = b;
        this.e = ppVar;
    }

    public final void a(MediaMetadataCompat mediaMetadataCompat) {
        byte b = this.d;
        pp ppVar = this.e;
        switch (b) {
            case 0:
                yy6 yy6Var = (yy6) ppVar;
                yy6Var.m0 = mediaMetadataCompat != null ? mediaMetadataCompat.a() : null;
                yy6Var.r();
                yy6Var.q(false);
                break;
            default:
                tz6 tz6Var = (tz6) ppVar;
                tz6Var.c0 = mediaMetadataCompat != null ? mediaMetadataCompat.a() : null;
                tz6Var.f();
                tz6Var.k();
                break;
        }
    }

    public final void b(PlaybackStateCompat playbackStateCompat) {
        switch (this.d) {
            case 0:
                yy6 yy6Var = (yy6) this.e;
                yy6Var.l0 = playbackStateCompat;
                yy6Var.q(false);
                break;
        }
    }

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        e(8, null, null);
    }

    public final void d() {
        byte b = this.d;
        pp ppVar = this.e;
        switch (b) {
            case 0:
                yy6 yy6Var = (yy6) ppVar;
                tp4 tp4Var = yy6Var.j0;
                if (tp4Var != null) {
                    tp4Var.g0(yy6Var.k0);
                    yy6Var.j0 = null;
                    break;
                }
                break;
            default:
                tz6 tz6Var = (tz6) ppVar;
                tp4 tp4Var2 = tz6Var.a0;
                if (tp4Var2 != null) {
                    tp4Var2.g0(tz6Var.b0);
                    tz6Var.a0 = null;
                    break;
                }
                break;
        }
    }

    public final void e(int i, Object obj, Bundle bundle) {
        qc3 qc3Var = this.b;
        if (qc3Var != null) {
            Message obtainMessage = qc3Var.obtainMessage(i, obj);
            obtainMessage.setData(bundle);
            obtainMessage.sendToTarget();
        }
    }

    public final void f(Handler handler) {
        if (handler != null) {
            qc3 qc3Var = new qc3(this, handler.getLooper());
            this.b = qc3Var;
            qc3Var.b = true;
        } else {
            qc3 qc3Var2 = this.b;
            if (qc3Var2 != null) {
                qc3Var2.b = false;
                qc3Var2.removeCallbacksAndMessages(null);
                this.b = null;
            }
        }
    }

    public final void c(PlaybackStateCompat playbackStateCompat) {
    }
}
