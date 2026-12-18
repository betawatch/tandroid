// default package

import android.graphics.Bitmap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xid implements yvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ TLObject c;

    public /* synthetic */ xid(Object obj, TLObject tLObject, byte b) {
        this.a = b;
        this.b = obj;
        this.c = tLObject;
    }

    @Override // yvc
    public final void a(Object obj) {
        byte b = this.a;
        TLObject tLObject = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                fjd fjdVar = (fjd) obj2;
                fjdVar.getClass();
                cm.f3(new i4d(fjdVar, (ejd) tLObject, (Bitmap) obj, (byte) 17));
                break;
            default:
                TLRPC.Message message = (TLRPC.Message) tLObject;
                ep7 messagesController = ((jw1) obj2).a.getMessagesController();
                long n = gl3.n(message.peer_id);
                messagesController.t(message.id, -1, n, (String) obj, true);
                break;
        }
    }
}
