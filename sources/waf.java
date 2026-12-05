// default package

import android.content.Context;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class waf {
    public final sd4 a;
    public final AtomicLong b;

    public waf(Context context, byte b) {
        switch (b) {
            case 1:
                this.b = new AtomicLong(-1L);
                this.a = new sd4(context, sd4.o, new urb("mlkit:vision"), z35.c);
                break;
            default:
                this.b = new AtomicLong(-1L);
                this.a = new sd4(context, sd4.o, new urb("mlkit:natural_language"), z35.c);
                break;
        }
    }
}
