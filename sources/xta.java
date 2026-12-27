// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class xta implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pw0 b;
    public final /* synthetic */ TLRPC.Document c;

    public /* synthetic */ xta(pw0 pw0Var, TLRPC.Document document, byte b) {
        this.a = b;
        this.b = pw0Var;
        this.c = document;
    }

    @Override // ege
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
