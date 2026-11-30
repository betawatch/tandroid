// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yb7 implements RequestDelegate {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ ap7 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ yb7(ce7 ce7Var, int i, TLRPC.Chat chat, TLRPC.User user, boolean z) {
        this.d = ce7Var;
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
        ap7 ap7Var = this.d;
        switch (b) {
            case 0:
                ce7 ce7Var = (ce7) ap7Var;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                ce7Var.getClass();
                if (tL_error == null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Integer.valueOf(this.b));
                    ce7Var.getMessagesStorage().e2(chat != null ? -chat.id : user.id, arrayList, !this.c, -1, 0, false, null);
                    ce7Var.Y3((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            case 1:
                gl.d3(new n35((e) ap7Var, obj2, this.b, obj, this.c, tLObject, (byte) 1));
                break;
            default:
                gl.d3(new n35((e) ap7Var, obj2, this.b, (Object) tLObject, this.c, (TLObject) obj, (byte) 2));
                break;
        }
    }

    public /* synthetic */ yb7(zn7 zn7Var, wn7 wn7Var, int i, String str, boolean z) {
        this.d = zn7Var;
        this.e = wn7Var;
        this.b = i;
        this.f = str;
        this.c = z;
    }

    public /* synthetic */ yb7(jb8 jb8Var, String str, int i, boolean z, TLRPC.User user) {
        this.d = jb8Var;
        this.e = str;
        this.b = i;
        this.c = z;
        this.f = user;
    }
}
