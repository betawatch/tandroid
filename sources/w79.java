// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
