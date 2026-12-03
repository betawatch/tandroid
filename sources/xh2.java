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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xh2 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ xh2(ci2 ci2Var, int[] iArr, ArrayList arrayList, boolean z, TLRPC.User user) {
        this.a = (byte) 0;
        this.d = ci2Var;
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
                ci2 ci2Var = (ci2) this.d;
                int[] iArr = (int[]) this.e;
                ArrayList arrayList = (ArrayList) this.b;
                boolean z = this.c;
                TLRPC.User user = (TLRPC.User) this.f;
                ci2Var.getClass();
                pl.e3(new oba(ci2Var, tL_error, tLObject, iArr, arrayList, z, user));
                break;
            case 1:
                jx2 jx2Var = (jx2) this.d;
                ArrayList arrayList2 = (ArrayList) this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                boolean z2 = this.c;
                String str = (String) this.f;
                if (tL_error == null) {
                    jx2Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    pj7 messagesStorage = jx2Var.getMessagesStorage();
                    messagesStorage.getClass();
                    if (!arrayList2.isEmpty()) {
                        messagesStorage.a.b(new p51(messagesStorage, arrayList2, (byte) 20));
                    }
                    Utilities.h.b(new xw2(jx2Var, arrayList3, b));
                    for (int i = 0; i < arrayList3.size(); i++) {
                        TLRPC.User user2 = (TLRPC.User) arrayList3.get(i);
                        if (!TextUtils.isEmpty(user2.phone)) {
                            jx2Var.getMessagesStorage().e(user2.phone, "");
                            gx2 gx2Var = (gx2) jx2Var.a0.get(user2.phone);
                            if (gx2Var != null && (indexOf = gx2Var.g.indexOf(user2.phone)) != -1) {
                                gx2Var.h.set(indexOf, 1);
                            }
                        }
                    }
                    pl.e3(new tg((Object) jx2Var, (Object) arrayList3, z2, (Object) str, (byte) 14));
                    break;
                }
                break;
            case 2:
                d57 d57Var = (d57) this.d;
                TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) this.e;
                boolean z3 = this.c;
                TLRPC.User user3 = (TLRPC.User) this.f;
                TLRPC.TL_messages_hideChatJoinRequest tL_messages_hideChatJoinRequest = (TLRPC.TL_messages_hideChatJoinRequest) this.b;
                if (tL_error == null) {
                    ah7.s1(d57Var.k).Z3((TLRPC.TL_updates) tLObject, false);
                }
                pl.e3(new oba(d57Var, tL_error, tLObject, tL_chatInviteImporter, z3, user3, tL_messages_hideChatJoinRequest));
                break;
            case 3:
                pl.e3(new jca(this.d, (Object) tLObject, this.e, this.b, (Serializable) this.f, this.c, (byte) 0));
                break;
            case 4:
                dda ddaVar = (dda) this.d;
                boolean z4 = this.c;
                u87 u87Var = (u87) this.e;
                TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) this.b;
                e eVar = (e) this.f;
                if (tL_error == null) {
                    if (z4 && u87Var != null) {
                        u87Var.A2 = true;
                    }
                    ddaVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    pl.e3(new eu1(ddaVar, u87Var));
                    break;
                } else {
                    if (rf4.r(tL_error.text)) {
                        String str2 = tL_error.text;
                        af7 af7Var = new af7(ddaVar, tL_messages_editMessage, u87Var, eVar, z4);
                        if (u87Var != null && (tL_inputRichMessage = tL_messages_editMessage.rich_message) != null) {
                            ArrayList arrayList4 = new ArrayList(tL_inputRichMessage.documents.size() + tL_inputRichMessage.photos.size());
                            arrayList4.addAll(tL_inputRichMessage.photos);
                            arrayList4.addAll(tL_inputRichMessage.documents);
                            if (!arrayList4.isEmpty()) {
                                int c = rf4.c(str2);
                                if (c < 0 || c >= arrayList4.size()) {
                                    c = 0;
                                }
                                ddaVar.getFileRefController().u(new Object[]{arrayList4.get(c), af7Var}, u87Var);
                                break;
                            }
                        }
                    }
                    pl.e3(new kca((Object) ddaVar, (Object) u87Var, (byte) (null == true ? 1 : 0)));
                    if (eVar != null) {
                        pl.e3(new lca(ddaVar, tL_error, eVar, tL_messages_editMessage, (byte) 0));
                        break;
                    }
                }
                break;
            default:
                pl.e3(new oba((pdc) this.d, tL_error, this.c, tLObject, (byte[]) this.e, (String) this.b, (TL_account.passwordInputSettings) this.f));
                break;
        }
    }

    public /* synthetic */ xh2(jx2 jx2Var, ArrayList arrayList, ArrayList arrayList2, boolean z, String str) {
        this.a = (byte) 1;
        this.d = jx2Var;
        this.b = arrayList;
        this.e = arrayList2;
        this.c = z;
        this.f = str;
    }

    public /* synthetic */ xh2(d57 d57Var, TLRPC.TL_chatInviteImporter tL_chatInviteImporter, boolean z, TLRPC.User user, TLRPC.TL_messages_hideChatJoinRequest tL_messages_hideChatJoinRequest) {
        this.a = (byte) 2;
        this.d = d57Var;
        this.e = tL_chatInviteImporter;
        this.c = z;
        this.f = user;
        this.b = tL_messages_hideChatJoinRequest;
    }

    public /* synthetic */ xh2(dda ddaVar, TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth, cw1 cw1Var, String str, boolean z) {
        this.a = (byte) 3;
        this.d = ddaVar;
        this.e = tL_messages_requestUrlAuth;
        this.b = cw1Var;
        this.f = str;
        this.c = z;
    }

    public /* synthetic */ xh2(Object obj, boolean z, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.c = z;
        this.e = obj2;
        this.b = obj3;
        this.f = obj4;
    }
}
