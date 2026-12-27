// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xg7 implements mn {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xg7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // mn
    public final void a(TLRPC.Document document) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                an.h3(new md7((hh7) obj, document, (byte) 1));
                break;
            case 1:
                an.h3(new hf9((sf9) obj, document));
                break;
            default:
                an.h3(new uab(obj, (Object) document, (byte) 17));
                break;
        }
    }
}
