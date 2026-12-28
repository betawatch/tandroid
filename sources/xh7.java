// default package

import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class xh7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gj7 b;
    public final /* synthetic */ ezc c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ xh7(gj7 gj7Var, ezc ezcVar, boolean z, byte b) {
        this.a = b;
        this.b = gj7Var;
        this.c = ezcVar;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                Utilities.d.b(new xh7(this.b, this.c, this.d, (byte) 1));
                break;
            default:
                this.b.f4(this.c, this.d);
                break;
        }
    }
}
