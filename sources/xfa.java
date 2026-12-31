// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class xfa implements yjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ev0 b;
    public final /* synthetic */ TLRPC.Document c;

    public /* synthetic */ xfa(ev0 ev0Var, TLRPC.Document document, byte b) {
        this.a = b;
        this.b = ev0Var;
        this.c = document;
    }

    @Override // yjf
    public final void a(Object obj) {
        byte b = this.a;
        TLRPC.Document document = this.c;
        ev0 ev0Var = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                ev0Var.a(str, document);
                break;
            default:
                ev0Var.a(str, document);
                break;
        }
    }
}
