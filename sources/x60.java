// default package

import android.media.AudioDeviceInfo;
import android.media.AudioRouting;
import android.media.AudioTrack;
import android.os.Handler;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class x60 {
    public final AudioTrack a;
    public final xv6 b;
    public final Handler c;
    public v60 d;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [android.media.AudioRouting$OnRoutingChangedListener, v60] */
    public x60(AudioTrack audioTrack, xv6 xv6Var) {
        this.a = audioTrack;
        this.b = xv6Var;
        Handler r = ghe.r(null);
        this.c = r;
        ?? r0 = new AudioRouting.OnRoutingChangedListener() { // from class: v60
            @Override // android.media.AudioRouting.OnRoutingChangedListener
            public final void onRoutingChanged(final AudioRouting audioRouting) {
                final x60 x60Var = x60.this;
                if (x60Var.d == null) {
                    return;
                }
                ig0.a().execute(new Runnable() { // from class: w60
                    @Override // java.lang.Runnable
                    public final void run() {
                        x60.this.a(audioRouting);
                    }
                });
            }
        };
        this.d = r0;
        audioTrack.addOnRoutingChangedListener((AudioRouting.OnRoutingChangedListener) r0, r);
    }

    public final /* synthetic */ void a(AudioRouting audioRouting) {
        AudioDeviceInfo routedDevice = audioRouting.getRoutedDevice();
        if (routedDevice != null) {
            this.c.post(new y20(this, routedDevice, (byte) 5));
        }
    }

    public final void b() {
        v60 v60Var = this.d;
        v60Var.getClass();
        this.a.removeOnRoutingChangedListener(v60Var);
        this.d = null;
    }
}
