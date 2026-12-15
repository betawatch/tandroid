// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xg7 implements RequestDelegate {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ kv7 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ xg7(ij7 ij7Var, int i, TLRPC.Chat chat, TLRPC.User user, boolean z) {
        this.d = ij7Var;
        this.b = i;
        this.e = chat;
        this.f = user;
        this.c = z;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        kv7 kv7Var = this.d;
        switch (b) {
            case 0:
                ij7 ij7Var = (ij7) kv7Var;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                ij7Var.getClass();
                if (tL_error == null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Integer.valueOf(this.b));
                    ij7Var.getMessagesStorage().h2(chat != null ? -chat.id : user.id, arrayList, !this.c, -1, 0, false, null);
                    ij7Var.Z3((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            case 1:
                bm.f3(new k85((jt7) kv7Var, tLObject, (ft7) obj2, this.b, (String) obj, this.c));
                break;
            default:
                bm.f3(new k85((wh8) kv7Var, (String) obj2, this.b, tLObject, this.c, (TLRPC.User) obj));
                break;
        }
    }

    public /* synthetic */ xg7(jt7 jt7Var, ft7 ft7Var, int i, String str, boolean z) {
        this.d = jt7Var;
        this.e = ft7Var;
        this.b = i;
        this.f = str;
        this.c = z;
    }

    public /* synthetic */ xg7(wh8 wh8Var, String str, int i, boolean z, TLRPC.User user) {
        this.d = wh8Var;
        this.e = str;
        this.b = i;
        this.c = z;
        this.f = user;
    }
}
