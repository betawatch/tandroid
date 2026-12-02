// default package

import android.os.Handler;
import android.os.Looper;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class ylb {
    public static final ylb a = new ylb();

    public final amb a(Looper looper, Handler.Callback callback) {
        return new amb(new Handler(looper, callback));
    }
}
