// default package

import android.media.AudioDeviceInfo;
import android.media.AudioRouting;
import android.media.AudioTrack;
import android.os.Handler;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class z60 {
    public final AudioTrack a;
    public final bw6 b;
    public final Handler c;
    public x60 d;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [android.media.AudioRouting$OnRoutingChangedListener, x60] */
    public z60(AudioTrack audioTrack, bw6 bw6Var) {
        this.a = audioTrack;
        this.b = bw6Var;
        Handler r = swc.r(null);
        this.c = r;
        ?? r0 = new AudioRouting.OnRoutingChangedListener() { // from class: x60
            @Override // android.media.AudioRouting.OnRoutingChangedListener
            public final void onRoutingChanged(final AudioRouting audioRouting) {
                final z60 z60Var = z60.this;
                if (z60Var.d == null) {
                    return;
                }
                lg0.a().execute(new Runnable() { // from class: y60
                    @Override // java.lang.Runnable
                    public final void run() {
                        z60.this.a(audioRouting);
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
            this.c.post(new a30(this, routedDevice, (byte) 5));
        }
    }

    public final void b() {
        x60 x60Var = this.d;
        x60Var.getClass();
        this.a.removeOnRoutingChangedListener(x60Var);
        this.d = null;
    }
}
