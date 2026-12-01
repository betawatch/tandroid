// default package

import android.os.Handler;
import android.os.Looper;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class xlb {
    public static final xlb a = new xlb();

    public final zlb a(Looper looper, Handler.Callback callback) {
        return new zlb(new Handler(looper, callback));
    }
}
