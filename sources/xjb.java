// default package

import android.os.Handler;
import android.os.Looper;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class xjb {
    public static final xjb a = new xjb();

    public final zjb a(Looper looper, Handler.Callback callback) {
        return new zjb(new Handler(looper, callback));
    }
}
