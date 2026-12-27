// default package

import android.media.AudioDeviceInfo;
import android.media.AudioRouting;
import android.media.AudioTrack;
import android.os.Handler;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class x60 {
    public final AudioTrack a;
    public final vv6 b;
    public final Handler c;
    public v60 d;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [android.media.AudioRouting$OnRoutingChangedListener, v60] */
    public x60(AudioTrack audioTrack, vv6 vv6Var) {
        this.a = audioTrack;
        this.b = vv6Var;
        Handler r = ufe.r(null);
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
