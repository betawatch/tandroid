// default package

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class z00 extends BroadcastReceiver {
    public final l94 a;
    public final yqb b;
    public final /* synthetic */ vl4 c;

    public z00(vl4 vl4Var, yqb yqbVar, l94 l94Var) {
        this.c = vl4Var;
        this.b = yqbVar;
        this.a = l94Var;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
            this.b.e(new uz(this, (byte) 3));
        }
    }
}
