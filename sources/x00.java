// default package

import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class x00 extends AudioDeviceCallback {
    public final /* synthetic */ z00 a;

    public x00(z00 z00Var) {
        this.a = z00Var;
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
        this.a.o();
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
        z00 z00Var = this.a;
        if (dkc.l(audioDeviceInfoArr, (AudioDeviceInfo) z00Var.s)) {
            z00Var.s = null;
        }
        z00Var.o();
    }
}
