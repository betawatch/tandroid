// default package

import android.media.AudioDeviceInfo;
import android.media.AudioRouting;
import android.media.AudioTrack;
import android.os.Handler;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class z60 {
    public final AudioTrack a;
    public final ew6 b;
    public final Handler c;
    public x60 d;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [android.media.AudioRouting$OnRoutingChangedListener, x60] */
    public z60(AudioTrack audioTrack, ew6 ew6Var) {
        this.a = audioTrack;
        this.b = ew6Var;
        Handler r = ayc.r(null);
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
