// default package

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class z00 extends BroadcastReceiver {
    public final m94 a;
    public final erb b;
    public final /* synthetic */ wl4 c;

    public z00(wl4 wl4Var, erb erbVar, m94 m94Var) {
        this.c = wl4Var;
        this.b = erbVar;
        this.a = m94Var;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
            this.b.e(new uz(this, (byte) 3));
        }
    }
}
