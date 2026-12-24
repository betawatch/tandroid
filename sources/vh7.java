// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vh7 implements on {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ vh7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // on
    public final void a(TLRPC.Document document) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                cn.g3(new fe7((fi7) obj, document, (byte) 2));
                break;
            case 1:
                cn.g3(new mg9((xg9) obj, document));
                break;
            default:
                cn.g3(new abb(obj, (Object) document, (byte) 22));
                break;
        }
    }
}
