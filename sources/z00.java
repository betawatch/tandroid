// default package

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class z00 extends BroadcastReceiver {
    public final w84 a;
    public final kpb b;
    public final /* synthetic */ hl4 c;

    public z00(hl4 hl4Var, kpb kpbVar, w84 w84Var) {
        this.c = hl4Var;
        this.b = kpbVar;
        this.a = w84Var;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
            this.b.e(new bz(this, (byte) 4));
        }
    }
}
