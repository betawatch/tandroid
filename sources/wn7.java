// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class wn7 implements RequestDelegate {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ TLRPC.User d;
    public final /* synthetic */ r28 e;
    public final /* synthetic */ Object f;

    public /* synthetic */ wn7(cq7 cq7Var, int i, TLRPC.Chat chat, TLRPC.User user, boolean z) {
        this.e = cq7Var;
        this.b = i;
        this.f = chat;
        this.d = user;
        this.c = z;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.f;
        r28 r28Var = this.e;
        switch (b) {
            case 0:
                cq7 cq7Var = (cq7) r28Var;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                cq7Var.getClass();
                if (tL_error == null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Integer.valueOf(this.b));
                    cq7Var.getMessagesStorage().i2(chat != null ? -chat.id : this.d.id, arrayList, !this.c, -1, 0, false, null);
                    cq7Var.e4((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            default:
                cn.g3(new ie5((gp8) r28Var, (String) obj, this.b, tLObject, this.c, this.d));
                break;
        }
    }

    public /* synthetic */ wn7(gp8 gp8Var, String str, int i, boolean z, TLRPC.User user) {
        this.e = gp8Var;
        this.f = str;
        this.b = i;
        this.c = z;
        this.d = user;
    }
}
