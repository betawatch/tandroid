// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class v59 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e69 b;
    public final /* synthetic */ TLObject c;

    public /* synthetic */ v59(e69 e69Var, TLObject tLObject, byte b) {
        this.a = b;
        this.b = e69Var;
        this.c = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.c;
        e69 e69Var = this.b;
        switch (b) {
            case 0:
                op7.f(e69Var.b).d(new v59(e69Var, tLObject, (byte) 1));
                break;
            default:
                e69Var.b(tLObject);
                break;
        }
    }
}
