// default package

import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.PlaybackStateCompat;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class x67 implements IBinder.DeathRecipient {
    public final x07 a = new x07(this);
    public cf3 b;
    public y07 c;
    public final /* synthetic */ byte d;
    public final /* synthetic */ eq e;

    public x67(eq eqVar, byte b) {
        this.d = b;
        this.e = eqVar;
    }

    public final void a(MediaMetadataCompat mediaMetadataCompat) {
        byte b = this.d;
        eq eqVar = this.e;
        switch (b) {
            case 0:
                a77 a77Var = (a77) eqVar;
                a77Var.p0 = mediaMetadataCompat != null ? mediaMetadataCompat.a() : null;
                a77Var.r();
                a77Var.q(false);
                break;
            default:
                v77 v77Var = (v77) eqVar;
                v77Var.f0 = mediaMetadataCompat != null ? mediaMetadataCompat.a() : null;
                v77Var.f();
                v77Var.k();
                break;
        }
    }

    public final void b(PlaybackStateCompat playbackStateCompat) {
        switch (this.d) {
            case 0:
                a77 a77Var = (a77) this.e;
                a77Var.o0 = playbackStateCompat;
                a77Var.q(false);
                break;
        }
    }

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        e(8, null, null);
    }

    public final void d() {
        byte b = this.d;
        eq eqVar = this.e;
        switch (b) {
            case 0:
                a77 a77Var = (a77) eqVar;
                bb4 bb4Var = a77Var.m0;
                if (bb4Var != null) {
                    bb4Var.I(a77Var.n0);
                    a77Var.m0 = null;
                    break;
                }
                break;
            default:
                v77 v77Var = (v77) eqVar;
                bb4 bb4Var2 = v77Var.d0;
                if (bb4Var2 != null) {
                    bb4Var2.I(v77Var.e0);
                    v77Var.d0 = null;
                    break;
                }
                break;
        }
    }

    public final void e(int i, Object obj, Bundle bundle) {
        cf3 cf3Var = this.b;
        if (cf3Var != null) {
            Message obtainMessage = cf3Var.obtainMessage(i, obj);
            obtainMessage.setData(bundle);
            obtainMessage.sendToTarget();
        }
    }

    public final void f(Handler handler) {
        if (handler != null) {
            cf3 cf3Var = new cf3(this, handler.getLooper());
            this.b = cf3Var;
            cf3Var.b = true;
        } else {
            cf3 cf3Var2 = this.b;
            if (cf3Var2 != null) {
                cf3Var2.b = false;
                cf3Var2.removeCallbacksAndMessages(null);
                this.b = null;
            }
        }
    }

    public final void c(PlaybackStateCompat playbackStateCompat) {
    }
}
