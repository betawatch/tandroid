// default package

import android.os.Handler;
import android.os.Looper;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class ylb {
    public static final ylb a = new ylb();

    public final amb a(Looper looper, Handler.Callback callback) {
        return new amb(new Handler(looper, callback));
    }
}
