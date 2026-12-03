// default package

import android.text.TextUtils;
import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class wh2 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ wh2(bi2 bi2Var, int[] iArr, ArrayList arrayList, boolean z, TLRPC.User user) {
        this.a = (byte) 0;
        this.d = bi2Var;
        this.e = iArr;
        this.b = arrayList;
        this.c = z;
        this.f = user;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        int indexOf;
        TL_iv.TL_inputRichMessage tL_inputRichMessage;
        byte b = 1;
        switch (this.a) {
            case 0:
                bi2 bi2Var = (bi2) this.d;
                int[] iArr = (int[]) this.e;
                ArrayList arrayList = (ArrayList) this.b;
                boolean z = this.c;
                TLRPC.User user = (TLRPC.User) this.f;
                bi2Var.getClass();
                ol.d3(new oba(bi2Var, tL_error, tLObject, iArr, arrayList, z, user));
                break;
            case 1:
                ix2 ix2Var = (ix2) this.d;
                ArrayList arrayList2 = (ArrayList) this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                boolean z2 = this.c;
                String str = (String) this.f;
                if (tL_error == null) {
                    ix2Var.getMessagesController().X3((TLRPC.Updates) tLObject, false);
                    pj7 messagesStorage = ix2Var.getMessagesStorage();
                    messagesStorage.getClass();
                    if (!arrayList2.isEmpty()) {
                        messagesStorage.a.c(new o51(messagesStorage, arrayList2, (byte) 20));
                    }
                    Utilities.h.c(new ww2(ix2Var, arrayList3, b));
                    for (int i = 0; i < arrayList3.size(); i++) {
                        TLRPC.User user2 = (TLRPC.User) arrayList3.get(i);
                        if (!TextUtils.isEmpty(user2.phone)) {
                            ix2Var.getMessagesStorage().e(user2.phone, "");
                            fx2 fx2Var = (fx2) ix2Var.a0.get(user2.phone);
                            if (fx2Var != null && (indexOf = fx2Var.g.indexOf(user2.phone)) != -1) {
                                fx2Var.h.set(indexOf, 1);
                            }
                        }
                    }
                    ol.d3(new sg((Object) ix2Var, (Object) arrayList3, z2, (Object) str, (byte) 14));
                    break;
                }
                break;
            case 2:
                c57 c57Var = (c57) this.d;
                TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) this.e;
                boolean z3 = this.c;
                TLRPC.User user3 = (TLRPC.User) this.f;
                TLRPC.TL_messages_hideChatJoinRequest tL_messages_hideChatJoinRequest = (TLRPC.TL_messages_hideChatJoinRequest) this.b;
                if (tL_error == null) {
                    zg7.s1(c57Var.k).X3((TLRPC.TL_updates) tLObject, false);
                }
                ol.d3(new oba(c57Var, tL_error, tLObject, tL_chatInviteImporter, z3, user3, tL_messages_hideChatJoinRequest));
                break;
            case 3:
                ol.d3(new jca(this.d, (Object) tLObject, this.e, this.b, (Serializable) this.f, this.c, (byte) 0));
                break;
            case 4:
                dda ddaVar = (dda) this.d;
                boolean z4 = this.c;
                t87 t87Var = (t87) this.e;
                TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) this.b;
                e eVar = (e) this.f;
                if (tL_error == null) {
                    if (z4 && t87Var != null) {
                        t87Var.A2 = true;
                    }
                    ddaVar.getMessagesController().X3((TLRPC.Updates) tLObject, false);
                    ol.d3(new du1(ddaVar, t87Var));
                    break;
                } else {
                    if (qf4.r(tL_error.text)) {
                        String str2 = tL_error.text;
                        ze7 ze7Var = new ze7(ddaVar, tL_messages_editMessage, t87Var, eVar, z4);
                        if (t87Var != null && (tL_inputRichMessage = tL_messages_editMessage.rich_message) != null) {
                            ArrayList arrayList4 = new ArrayList(tL_inputRichMessage.documents.size() + tL_inputRichMessage.photos.size());
                            arrayList4.addAll(tL_inputRichMessage.photos);
                            arrayList4.addAll(tL_inputRichMessage.documents);
                            if (!arrayList4.isEmpty()) {
                                int c = qf4.c(str2);
                                if (c < 0 || c >= arrayList4.size()) {
                                    c = 0;
                                }
                                ddaVar.getFileRefController().u(new Object[]{arrayList4.get(c), ze7Var}, t87Var);
                                break;
                            }
                        }
                    }
                    ol.d3(new kca((Object) ddaVar, (Object) t87Var, (byte) (null == true ? 1 : 0)));
                    if (eVar != null) {
                        ol.d3(new lca(ddaVar, tL_error, eVar, tL_messages_editMessage, (byte) 0));
                        break;
                    }
                }
                break;
            default:
                ol.d3(new oba((pdc) this.d, tL_error, this.c, tLObject, (byte[]) this.e, (String) this.b, (TL_account.passwordInputSettings) this.f));
                break;
        }
    }

    public /* synthetic */ wh2(ix2 ix2Var, ArrayList arrayList, ArrayList arrayList2, boolean z, String str) {
        this.a = (byte) 1;
        this.d = ix2Var;
        this.b = arrayList;
        this.e = arrayList2;
        this.c = z;
        this.f = str;
    }

    public /* synthetic */ wh2(c57 c57Var, TLRPC.TL_chatInviteImporter tL_chatInviteImporter, boolean z, TLRPC.User user, TLRPC.TL_messages_hideChatJoinRequest tL_messages_hideChatJoinRequest) {
        this.a = (byte) 2;
        this.d = c57Var;
        this.e = tL_chatInviteImporter;
        this.c = z;
        this.f = user;
        this.b = tL_messages_hideChatJoinRequest;
    }

    public /* synthetic */ wh2(dda ddaVar, TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth, bw1 bw1Var, String str, boolean z) {
        this.a = (byte) 3;
        this.d = ddaVar;
        this.e = tL_messages_requestUrlAuth;
        this.b = bw1Var;
        this.f = str;
        this.c = z;
    }

    public /* synthetic */ wh2(Object obj, boolean z, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.c = z;
        this.e = obj2;
        this.b = obj3;
        this.f = obj4;
    }
}
