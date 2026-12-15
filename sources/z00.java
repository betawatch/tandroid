// default package

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class z00 extends BroadcastReceiver {
    public final j94 a;
    public final rqb b;
    public final /* synthetic */ tl4 c;

    public z00(tl4 tl4Var, rqb rqbVar, j94 j94Var) {
        this.c = tl4Var;
        this.b = rqbVar;
        this.a = j94Var;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
            this.b.e(new uz(this, (byte) 3));
        }
    }
}
