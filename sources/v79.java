// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class v79 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f89 b;
    public final /* synthetic */ TLObject c;

    public /* synthetic */ v79(f89 f89Var, TLObject tLObject, byte b) {
        this.a = b;
        this.b = f89Var;
        this.c = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.c;
        f89 f89Var = this.b;
        switch (b) {
            case 0:
                nr7.f(f89Var.b).d(new v79(f89Var, tLObject, (byte) 1));
                break;
            default:
                f89Var.b(tLObject);
                break;
        }
    }
}
