// default package

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class z00 extends BroadcastReceiver {
    public final m94 a;
    public final crb b;
    public final /* synthetic */ wl4 c;

    public z00(wl4 wl4Var, crb crbVar, m94 m94Var) {
        this.c = wl4Var;
        this.b = crbVar;
        this.a = m94Var;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
            this.b.e(new uz(this, (byte) 3));
        }
    }
}
