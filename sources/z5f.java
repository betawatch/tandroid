// default package

import android.content.Context;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class z5f {
    public final tb4 a;
    public final AtomicLong b;

    public z5f(Context context, byte b) {
        switch (b) {
            case 1:
                this.b = new AtomicLong(-1L);
                this.a = new tb4(context, tb4.o, new knb("mlkit:vision"), y15.c);
                break;
            default:
                this.b = new AtomicLong(-1L);
                this.a = new tb4(context, tb4.o, new knb("mlkit:natural_language"), y15.c);
                break;
        }
    }
}
