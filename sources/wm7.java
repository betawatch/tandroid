// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wm7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ wm7(Object obj, int i, int i2, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = i2;
        this.e = obj2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                kq7 kq7Var = (kq7) obj2;
                il7 il7Var = (il7) obj;
                if (tL_error == null) {
                    TLRPC.messages_Dialogs messages_dialogs = (TLRPC.messages_Dialogs) tLObject;
                    kq7Var.a4(messages_dialogs, null, null, this.b, 0, this.c, 0, false, false, false);
                    if (il7Var != null && messages_dialogs.dialogs.isEmpty()) {
                        an.h3(il7Var);
                        break;
                    }
                }
                break;
            case 1:
                p0b p0bVar = (p0b) obj2;
                String str = (String) obj;
                ArrayList arrayList = new ArrayList();
                if (tL_error == null) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    for (int i = 0; i < messages_messages.messages.size(); i++) {
                        TLRPC.Message message = messages_messages.messages.get(i);
                        int i2 = this.b;
                        if (i2 == 0 || message.id <= i2) {
                            arrayList.add(new vh7(p0bVar.w.k1.getCurrentAccount(), message, false, true));
                        }
                    }
                }
                an.h3(new ixa((Object) p0bVar, this.c, (Object) arrayList, (Object) str, (byte) 4));
                break;
            default:
                an.h3(new a21(tLObject, (pu9) obj2, this.b, this.c, (String) obj));
                break;
        }
    }
}
