// default package

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class y00 extends BroadcastReceiver {
    public final v84 a;
    public final gpb b;
    public final /* synthetic */ hl4 c;

    public y00(hl4 hl4Var, gpb gpbVar, v84 v84Var) {
        this.c = hl4Var;
        this.b = gpbVar;
        this.a = v84Var;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
            this.b.e(new tz(this, (byte) 3));
        }
    }
}
