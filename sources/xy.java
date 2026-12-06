// default package

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.ResultReceiver;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class xy extends ResultReceiver {
    public final WeakReference a;
    public final int b;

    public xy(cz czVar, int i) {
        super(new Handler(Looper.getMainLooper()));
        this.a = new WeakReference(czVar);
        this.b = i;
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i, Bundle bundle) {
        cz czVar = (cz) this.a.get();
        if (czVar == null || czVar.N) {
            return;
        }
        if (this.b != czVar.c0 || czVar.b0 < 0) {
            return;
        }
        if (i == 0) {
            czVar.u();
            return;
        }
        if ((i == 3 || i == 1) && !czVar.d0) {
            ty tyVar = czVar.e0;
            ul.r(tyVar);
            ul.f3(tyVar, 2500L);
        }
    }
}
