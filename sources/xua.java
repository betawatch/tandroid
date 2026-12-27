// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class xua implements qhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pw0 b;
    public final /* synthetic */ TLRPC.Document c;

    public /* synthetic */ xua(pw0 pw0Var, TLRPC.Document document, byte b) {
        this.a = b;
        this.b = pw0Var;
        this.c = document;
    }

    @Override // qhe
    public final void a(Object obj) {
        byte b = this.a;
        TLRPC.Document document = this.c;
        pw0 pw0Var = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                pw0Var.a(str, document);
                break;
            default:
                pw0Var.a(str, document);
                break;
        }
    }
}
