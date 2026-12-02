// default package

import android.os.Handler;
import android.os.Looper;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class ylb {
    public static final ylb a = new ylb();

    public final amb a(Looper looper, Handler.Callback callback) {
        return new amb(new Handler(looper, callback));
    }
}
