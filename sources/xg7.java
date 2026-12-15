// default package

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class xg7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mj7 b;
    public final /* synthetic */ TLRPC.Updates c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ xg7(mj7 mj7Var, TLRPC.Updates updates, boolean z, byte b) {
        this.a = b;
        this.b = mj7Var;
        this.c = updates;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                Utilities.d.b(new xg7(this.b, this.c, this.d, (byte) 1));
                break;
            default:
                this.b.Z3(this.c, this.d);
                break;
        }
    }
}
