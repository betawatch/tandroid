// default package

import android.content.Context;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class wbf {
    public final ae4 a;
    public final AtomicLong b;

    public wbf(Context context, byte b) {
        switch (b) {
            case 1:
                this.b = new AtomicLong(-1L);
                this.a = new ae4(context, ae4.o, new xsb("mlkit:vision"), j55.c);
                break;
            default:
                this.b = new AtomicLong(-1L);
                this.a = new ae4(context, ae4.o, new xsb("mlkit:natural_language"), j55.c);
                break;
        }
    }
}
