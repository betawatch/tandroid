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
import org.telegram.tlgen.TLMethod_messages_editMessage;
import org.telegram.tlgen.TLMethod_messages_hideChatJoinRequest;
import org.telegram.tlgen.TLMethod_messages_requestUrlAuth;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class xk2 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ xk2(j03 j03Var, ArrayList arrayList, ArrayList arrayList2, boolean z, String str) {
        this.a = (byte) 1;
        this.d = j03Var;
        this.b = arrayList;
        this.e = arrayList2;
        this.c = z;
        this.f = str;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        int indexOf;
        TL_iv.TL_inputRichMessage tL_inputRichMessage;
        byte b = 1;
        switch (this.a) {
            case 0:
                dl2 dl2Var = (dl2) this.d;
                int[] iArr = (int[]) this.e;
                ArrayList arrayList = (ArrayList) this.b;
                boolean z = this.c;
                TLRPC.User user = (TLRPC.User) this.f;
                dl2Var.getClass();
                cn.g3(new poa(dl2Var, tL_error, tLObject, iArr, arrayList, z, user));
                break;
            case 1:
                j03 j03Var = (j03) this.d;
                ArrayList arrayList2 = (ArrayList) this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                boolean z2 = this.c;
                String str = (String) this.f;
                if (tL_error == null) {
                    j03Var.getMessagesController().d4((TLRPC.Updates) tLObject, false);
                    et7 messagesStorage = j03Var.getMessagesStorage();
                    messagesStorage.getClass();
                    if (!arrayList2.isEmpty()) {
                        messagesStorage.a.b(new q71(messagesStorage, arrayList2, (byte) 22));
                    }
                    Utilities.h.b(new yz2(j03Var, arrayList3, b));
                    for (int i = 0; i < arrayList3.size(); i++) {
                        TLRPC.User user2 = (TLRPC.User) arrayList3.get(i);
                        if (!TextUtils.isEmpty(user2.phone)) {
                            j03Var.getMessagesStorage().e(user2.phone, "");
                            g03 g03Var = (g03) j03Var.d0.get(user2.phone);
                            if (g03Var != null && (indexOf = g03Var.g.indexOf(user2.phone)) != -1) {
                                g03Var.h.set(indexOf, 1);
                            }
                        }
                    }
                    cn.g3(new gi((Object) j03Var, (Object) arrayList3, z2, (Object) str, (byte) 14));
                    break;
                }
                break;
            case 2:
                qe7 qe7Var = (qe7) this.d;
                TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) this.e;
                boolean z3 = this.c;
                TLRPC.User user3 = (TLRPC.User) this.f;
                TLMethod_messages_hideChatJoinRequest tLMethod_messages_hideChatJoinRequest = (TLMethod_messages_hideChatJoinRequest) this.b;
                if (tL_error == null) {
                    pq7.v1(qe7Var.k).d4((TLRPC.TL_updates) tLObject, false);
                }
                cn.g3(new poa(qe7Var, tL_error, tLObject, tL_chatInviteImporter, z3, user3, tLMethod_messages_hideChatJoinRequest));
                break;
            case 3:
                cn.g3(new zoa(this.d, (Object) tLObject, this.e, this.b, (Serializable) this.f, this.c, (byte) 0));
                break;
            case 4:
                eqa eqaVar = (eqa) this.d;
                boolean z4 = this.c;
                fi7 fi7Var = (fi7) this.e;
                TLMethod_messages_editMessage tLMethod_messages_editMessage = (TLMethod_messages_editMessage) this.b;
                e eVar = (e) this.f;
                if (tL_error == null) {
                    if (z4 && fi7Var != null) {
                        fi7Var.B2 = true;
                    }
                    eqaVar.getMessagesController().d4((TLRPC.Updates) tLObject, false);
                    cn.g3(new yv1(eqaVar, fi7Var));
                    break;
                } else {
                    if (ql4.r(tL_error.text)) {
                        String str2 = tL_error.text;
                        oo7 oo7Var = new oo7(eqaVar, tLMethod_messages_editMessage, fi7Var, eVar, z4);
                        if (fi7Var != null && (tL_inputRichMessage = tLMethod_messages_editMessage.rich_message) != null) {
                            ArrayList arrayList4 = new ArrayList(tL_inputRichMessage.documents.size() + tL_inputRichMessage.photos.size());
                            arrayList4.addAll(tL_inputRichMessage.photos);
                            arrayList4.addAll(tL_inputRichMessage.documents);
                            if (!arrayList4.isEmpty()) {
                                int c = ql4.c(str2);
                                if (c < 0 || c >= arrayList4.size()) {
                                    c = 0;
                                }
                                eqaVar.getFileRefController().u(new Object[]{arrayList4.get(c), oo7Var}, fi7Var);
                                break;
                            }
                        }
                    }
                    cn.g3(new aha((Object) eqaVar, (Object) fi7Var, (byte) 6));
                    if (eVar != null) {
                        cn.g3(new lpa(eqaVar, tL_error, eVar, tLMethod_messages_editMessage, (byte) 0));
                        break;
                    }
                }
                break;
            case 5:
                Utilities.d.b(new poa((k4b) this.d, tLObject, (TL_account.inputSimStatus) this.e, (fz9) this.b, tL_error, this.c, (String) this.f));
                break;
            default:
                cn.g3(new poa((usc) this.d, tL_error, this.c, tLObject, (byte[]) this.e, (String) this.b, (TL_account.passwordInputSettings) this.f));
                break;
        }
    }

    public /* synthetic */ xk2(qe7 qe7Var, TLRPC.TL_chatInviteImporter tL_chatInviteImporter, boolean z, TLRPC.User user, TLMethod_messages_hideChatJoinRequest tLMethod_messages_hideChatJoinRequest) {
        this.a = (byte) 2;
        this.d = qe7Var;
        this.e = tL_chatInviteImporter;
        this.c = z;
        this.f = user;
        this.b = tLMethod_messages_hideChatJoinRequest;
    }

    public /* synthetic */ xk2(eqa eqaVar, TLMethod_messages_requestUrlAuth tLMethod_messages_requestUrlAuth, yx1 yx1Var, String str, boolean z) {
        this.a = (byte) 3;
        this.d = eqaVar;
        this.e = tLMethod_messages_requestUrlAuth;
        this.b = yx1Var;
        this.f = str;
        this.c = z;
    }

    public /* synthetic */ xk2(Object obj, Object obj2, Object obj3, boolean z, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = obj3;
        this.c = z;
        this.f = obj4;
    }

    public /* synthetic */ xk2(Object obj, boolean z, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.c = z;
        this.e = obj2;
        this.b = obj3;
        this.f = obj4;
    }
}
