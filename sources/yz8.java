// default package

import android.os.Handler;
import android.os.Looper;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public abstract class yz8 {
    public static Handler a(Looper looper) {
        return Handler.createAsync(looper);
    }
}
