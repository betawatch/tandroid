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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class vk2 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ vk2(h03 h03Var, ArrayList arrayList, ArrayList arrayList2, boolean z, String str) {
        this.a = (byte) 1;
        this.d = h03Var;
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
                bl2 bl2Var = (bl2) this.d;
                int[] iArr = (int[]) this.e;
                ArrayList arrayList = (ArrayList) this.b;
                boolean z = this.c;
                TLRPC.User user = (TLRPC.User) this.f;
                bl2Var.getClass();
                cn.g3(new pna(bl2Var, tL_error, tLObject, iArr, arrayList, z, user));
                break;
            case 1:
                h03 h03Var = (h03) this.d;
                ArrayList arrayList2 = (ArrayList) this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                boolean z2 = this.c;
                String str = (String) this.f;
                if (tL_error == null) {
                    h03Var.getMessagesController().e4((TLRPC.Updates) tLObject, false);
                    qs7 messagesStorage = h03Var.getMessagesStorage();
                    messagesStorage.getClass();
                    if (!arrayList2.isEmpty()) {
                        messagesStorage.a.b(new o71(messagesStorage, arrayList2, (byte) 22));
                    }
                    Utilities.h.b(new wz2(h03Var, arrayList3, b));
                    for (int i = 0; i < arrayList3.size(); i++) {
                        TLRPC.User user2 = (TLRPC.User) arrayList3.get(i);
                        if (!TextUtils.isEmpty(user2.phone)) {
                            h03Var.getMessagesStorage().e(user2.phone, "");
                            e03 e03Var = (e03) h03Var.d0.get(user2.phone);
                            if (e03Var != null && (indexOf = e03Var.g.indexOf(user2.phone)) != -1) {
                                e03Var.h.set(indexOf, 1);
                            }
                        }
                    }
                    cn.g3(new gi((Object) h03Var, (Object) arrayList3, z2, (Object) str, (byte) 14));
                    break;
                }
                break;
            case 2:
                be7 be7Var = (be7) this.d;
                TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) this.e;
                boolean z3 = this.c;
                TLRPC.User user3 = (TLRPC.User) this.f;
                TLMethod_messages_hideChatJoinRequest tLMethod_messages_hideChatJoinRequest = (TLMethod_messages_hideChatJoinRequest) this.b;
                if (tL_error == null) {
                    cq7.w1(be7Var.k).e4((TLRPC.TL_updates) tLObject, false);
                }
                cn.g3(new pna(be7Var, tL_error, tLObject, tL_chatInviteImporter, z3, user3, tLMethod_messages_hideChatJoinRequest));
                break;
            case 3:
                cn.g3(new zna(this.d, (Object) tLObject, this.e, this.b, (Serializable) this.f, this.c, (byte) 0));
                break;
            case 4:
                epa epaVar = (epa) this.d;
                boolean z4 = this.c;
                qh7 qh7Var = (qh7) this.e;
                TLMethod_messages_editMessage tLMethod_messages_editMessage = (TLMethod_messages_editMessage) this.b;
                e eVar = (e) this.f;
                if (tL_error == null) {
                    if (z4 && qh7Var != null) {
                        qh7Var.B2 = true;
                    }
                    epaVar.getMessagesController().e4((TLRPC.Updates) tLObject, false);
                    cn.g3(new wv1(epaVar, qh7Var));
                    break;
                } else {
                    byte b2 = 2;
                    if (ol4.r(tL_error.text)) {
                        String str2 = tL_error.text;
                        bo7 bo7Var = new bo7(epaVar, tLMethod_messages_editMessage, qh7Var, eVar, z4);
                        if (qh7Var != null && (tL_inputRichMessage = tLMethod_messages_editMessage.rich_message) != null) {
                            ArrayList arrayList4 = new ArrayList(tL_inputRichMessage.documents.size() + tL_inputRichMessage.photos.size());
                            arrayList4.addAll(tL_inputRichMessage.photos);
                            arrayList4.addAll(tL_inputRichMessage.documents);
                            if (!arrayList4.isEmpty()) {
                                int c = ol4.c(str2);
                                if (c < 0 || c >= arrayList4.size()) {
                                    c = 0;
                                }
                                epaVar.getFileRefController().u(new Object[]{arrayList4.get(c), bo7Var}, qh7Var);
                                break;
                            }
                        }
                    }
                    cn.g3(new yka(epaVar, qh7Var, b2));
                    if (eVar != null) {
                        cn.g3(new loa(epaVar, tL_error, eVar, tLMethod_messages_editMessage, (byte) 0));
                        break;
                    }
                }
                break;
            case 5:
                Utilities.d.b(new pna((k3b) this.d, tLObject, (TL_account.inputSimStatus) this.e, (yw9) this.b, tL_error, this.c, (String) this.f));
                break;
            default:
                cn.g3(new pna((lrc) this.d, tL_error, this.c, tLObject, (byte[]) this.e, (String) this.b, (TL_account.passwordInputSettings) this.f));
                break;
        }
    }

    public /* synthetic */ vk2(be7 be7Var, TLRPC.TL_chatInviteImporter tL_chatInviteImporter, boolean z, TLRPC.User user, TLMethod_messages_hideChatJoinRequest tLMethod_messages_hideChatJoinRequest) {
        this.a = (byte) 2;
        this.d = be7Var;
        this.e = tL_chatInviteImporter;
        this.c = z;
        this.f = user;
        this.b = tLMethod_messages_hideChatJoinRequest;
    }

    public /* synthetic */ vk2(epa epaVar, TLMethod_messages_requestUrlAuth tLMethod_messages_requestUrlAuth, wx1 wx1Var, String str, boolean z) {
        this.a = (byte) 3;
        this.d = epaVar;
        this.e = tLMethod_messages_requestUrlAuth;
        this.b = wx1Var;
        this.f = str;
        this.c = z;
    }

    public /* synthetic */ vk2(Object obj, Object obj2, Object obj3, boolean z, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = obj3;
        this.c = z;
        this.f = obj4;
    }

    public /* synthetic */ vk2(Object obj, boolean z, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.c = z;
        this.e = obj2;
        this.b = obj3;
        this.f = obj4;
    }
}
