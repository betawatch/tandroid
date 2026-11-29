// default package

import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.PlaybackStateCompat;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ww6 implements IBinder.DeathRecipient {
    public final tq6 a = new tq6(this);
    public zb3 b;
    public uq6 c;
    public final /* synthetic */ byte d;
    public final /* synthetic */ dq e;

    public ww6(dq dqVar, byte b) {
        this.d = b;
        this.e = dqVar;
    }

    public final void a(MediaMetadataCompat mediaMetadataCompat) {
        byte b = this.d;
        dq dqVar = this.e;
        switch (b) {
            case 0:
                zw6 zw6Var = (zw6) dqVar;
                zw6Var.m0 = mediaMetadataCompat != null ? mediaMetadataCompat.a() : null;
                zw6Var.r();
                zw6Var.q(false);
                break;
            default:
                ux6 ux6Var = (ux6) dqVar;
                ux6Var.c0 = mediaMetadataCompat != null ? mediaMetadataCompat.a() : null;
                ux6Var.f();
                ux6Var.k();
                break;
        }
    }

    public final void b(PlaybackStateCompat playbackStateCompat) {
        switch (this.d) {
            case 0:
                zw6 zw6Var = (zw6) this.e;
                zw6Var.l0 = playbackStateCompat;
                zw6Var.q(false);
                break;
        }
    }

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        e(8, null, null);
    }

    public final void d() {
        byte b = this.d;
        dq dqVar = this.e;
        switch (b) {
            case 0:
                zw6 zw6Var = (zw6) dqVar;
                do4 do4Var = zw6Var.j0;
                if (do4Var != null) {
                    do4Var.g0(zw6Var.k0);
                    zw6Var.j0 = null;
                    break;
                }
                break;
            default:
                ux6 ux6Var = (ux6) dqVar;
                do4 do4Var2 = ux6Var.a0;
                if (do4Var2 != null) {
                    do4Var2.g0(ux6Var.b0);
                    ux6Var.a0 = null;
                    break;
                }
                break;
        }
    }

    public final void e(int i, Object obj, Bundle bundle) {
        zb3 zb3Var = this.b;
        if (zb3Var != null) {
            Message obtainMessage = zb3Var.obtainMessage(i, obj);
            obtainMessage.setData(bundle);
            obtainMessage.sendToTarget();
        }
    }

    public final void f(Handler handler) {
        if (handler != null) {
            zb3 zb3Var = new zb3(this, handler.getLooper());
            this.b = zb3Var;
            zb3Var.b = true;
        } else {
            zb3 zb3Var2 = this.b;
            if (zb3Var2 != null) {
                zb3Var2.b = false;
                zb3Var2.removeCallbacksAndMessages(null);
                this.b = null;
            }
        }
    }

    public final void c(PlaybackStateCompat playbackStateCompat) {
    }
}
