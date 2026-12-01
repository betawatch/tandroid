// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class w79 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g89 b;
    public final /* synthetic */ TLObject c;

    public /* synthetic */ w79(g89 g89Var, TLObject tLObject, byte b) {
        this.a = b;
        this.b = g89Var;
        this.c = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.c;
        g89 g89Var = this.b;
        switch (b) {
            case 0:
                or7.f(g89Var.b).d(new w79(g89Var, tLObject, (byte) 1));
                break;
            default:
                g89Var.b(tLObject);
                break;
        }
    }
}
