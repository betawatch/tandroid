// default package

import android.app.Activity;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.concurrent.Executor;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yl implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ yl(String str, ArrayList arrayList) {
        this.a = (byte) 4;
        this.c = arrayList;
        this.b = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        int indexOf;
        byte b = 11;
        byte b2 = 10;
        byte b3 = 7;
        byte b4 = 2;
        byte b5 = 28;
        byte b6 = 18;
        switch (this.a) {
            case 0:
                am amVar = (am) this.b;
                es7.f(amVar.e).d(new zl(amVar, (ArrayList) this.c, tLObject, null == true ? 1 : 0));
                break;
            case 1:
                pl.e3(new bw6((g30) this.b, (qd) this.c, tLObject, b2));
                break;
            case 2:
                pl.e3(new bw6(tLObject, (ah7) this.b, (c8a) this.c));
                break;
            case 3:
                ah7 ah7Var = (ah7) this.b;
                v65 v65Var = (v65) this.c;
                if (tLObject instanceof TLRPC.TL_contacts_found) {
                    TLRPC.TL_contacts_found tL_contacts_found = (TLRPC.TL_contacts_found) tLObject;
                    ah7Var.k4(tL_contacts_found.users, false);
                    ArrayList arrayList = new ArrayList();
                    for (int i = 0; i < tL_contacts_found.users.size(); i++) {
                        TLRPC.User user = tL_contacts_found.users.get(i);
                        if (!user.self && !mhc.z(user) && !mhc.C(user.id)) {
                            arrayList.add(user);
                        }
                    }
                    pl.e3(new x30(v65Var, arrayList, b));
                    break;
                }
                break;
            case 4:
                pl.e3(new dd7(tLObject, (ArrayList) this.c, (String) this.b, tL_error, (byte) 12));
                break;
            case 5:
                pl.e3(new bw6((byte) 26, this.b, this.c, tLObject));
                break;
            case 6:
                pl.e3(new dd7((yt0) this.b, tLObject, (String) this.c, tL_error, (byte) 13));
                break;
            case 7:
                pl.e3(new bw6((byte) 27, this.b, this.c, tLObject));
                break;
            case 8:
                pl.e3(new sv0((q51) this.b, tLObject, (TL_account.TL_businessChatLink) this.c, b3));
                break;
            case 9:
                pl.e3(new dd7((k91) this.b, tL_error, tLObject, (Calendar) this.c, (byte) 19));
                break;
            case 10:
                ph1 ph1Var = (ph1) this.b;
                qd qdVar = (qd) this.c;
                ph1Var.getClass();
                pl.e3(new sv0(ph1Var, tLObject, qdVar, b6));
                break;
            case 11:
                pl.e3(new sv0((wi1) this.b, tLObject, (vtb) this.c, (byte) 19));
                break;
            case 12:
                pl.e3(new sv0((kk1) this.b, tLObject, (Activity) this.c, (byte) 22));
                break;
            case 13:
                cw1 cw1Var = (cw1) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                cw1Var.getClass();
                if (tLObject instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    pl.e3(new xm1(cw1Var, !messages_messages.messages.isEmpty() ? ((TLRPC.messages_Messages) tLObject2).offset_id_offset - messages_messages.offset_id_offset : ((TLRPC.messages_Messages) tLObject2).offset_id_offset, (byte) 4));
                    break;
                }
                break;
            case 14:
                pl.e3(new ko1((cw1) this.b, tLObject, (TLRPC.User) this.c, b4));
                break;
            case 15:
                pl.e3(new ep1((cw1) this.b, tLObject, tL_error, (pj7) this.c, (byte) 0));
                break;
            case 16:
                cw1 cw1Var2 = (cw1) this.b;
                TLRPC.TL_messages_sendScheduledMessages tL_messages_sendScheduledMessages = (TLRPC.TL_messages_sendScheduledMessages) this.c;
                cw1Var2.getClass();
                if (tL_error == null) {
                    cw1Var2.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    pl.e3(new lk1(cw1Var2, tL_messages_sendScheduledMessages, b2));
                    break;
                } else if (tL_error.text != null) {
                    pl.e3(new lk1(cw1Var2, tL_error, b));
                    break;
                }
                break;
            case 17:
                pl.e3(new ko1(this.b, (Object) tLObject, this.c, (byte) 5));
                break;
            case 18:
                pl.e3(new gz1((x22) this.b, (m22) this.c, b3));
                break;
            case 19:
                pl.e3(new gz1((x22) this.b, (TLRPC.TL_attachMenuBot) this.c, (byte) 8));
                break;
            case 20:
                va2 va2Var = (va2) this.b;
                TL_bots.setBotInfo setbotinfo = (TL_bots.setBotInfo) this.c;
                TLRPC.UserFull userFull = va2Var.E0;
                if (userFull != null) {
                    userFull.about = setbotinfo.about;
                    va2Var.getMessagesStorage().m2(va2Var.E0, false);
                }
                pl.e3(new qa2(va2Var, b4));
                break;
            case 21:
                pl.e3(new gz1((dc2) this.b, (qd[]) this.c, b5));
                break;
            case 22:
                hf2 hf2Var = (hf2) this.b;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.c;
                hf2Var.getClass();
                pl.e3(new ep1(hf2Var, tL_error, tLObject, twoStepVerificationActivity, false, (byte) 9));
                break;
            case 23:
                pl.e3(new ko1(this.b, (Object) tLObject, this.c, (byte) 21));
                break;
            case 24:
                pl.e3(new yb2((uh2) this.b, (oi7) this.c, (byte) 16));
                break;
            case 25:
                ConnectionsManager.lambda$sendRequestTyped$3((Executor) this.b, (jic) this.c, tLObject, tL_error);
                break;
            case 26:
                jx2 jx2Var = (jx2) this.b;
                ws8 ws8Var = (ws8) this.c;
                if (tL_error == null) {
                    jx2Var.a0.clear();
                    jx2Var.Z.clear();
                    jx2Var.n0 = 0;
                    jx2Var.s = false;
                    jx2Var.e = false;
                    jx2Var.h = false;
                    jx2Var.b = false;
                    jx2Var.r = false;
                    jx2Var.w = "";
                    pl.e3(new yb2(jx2Var, ws8Var, b5));
                    break;
                } else {
                    pl.e3(ws8Var);
                    break;
                }
            case 27:
                jx2 jx2Var2 = (jx2) this.b;
                TLRPC.User user2 = (TLRPC.User) this.c;
                if (tL_error == null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    TLRPC.UserProfilePhoto userProfilePhoto = user2.photo;
                    if (userProfilePhoto != null && userProfilePhoto.personal) {
                        for (int i2 = 0; i2 < updates.users.size(); i2++) {
                            if (updates.users.get(i2).id == user2.id) {
                                updates.users.get(i2).photo = user2.photo;
                            }
                        }
                    }
                    jx2Var2.getMessagesController().Z3(updates, false);
                    int i3 = 0;
                    while (true) {
                        byte b7 = 29;
                        if (i3 >= updates.users.size()) {
                            pl.e3(new ko1(jx2Var2, updates, user2, b7));
                            break;
                        } else {
                            TLRPC.User user3 = updates.users.get(i3);
                            if (user3.id == user2.id) {
                                Utilities.h.b(new yb2(jx2Var2, user3, b7));
                                TLRPC.TL_contact tL_contact = new TLRPC.TL_contact();
                                tL_contact.user_id = user3.id;
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(tL_contact);
                                jx2Var2.getMessagesStorage().e1(arrayList2, false);
                                if (!TextUtils.isEmpty(user3.phone)) {
                                    jx2.m(0, user3.first_name, user3.last_name);
                                    jx2Var2.getMessagesStorage().e(user3.phone, "");
                                    gx2 gx2Var = (gx2) jx2Var2.a0.get(user3.phone);
                                    if (gx2Var != null && (indexOf = gx2Var.g.indexOf(user3.phone)) != -1) {
                                        gx2Var.h.set(indexOf, 0);
                                    }
                                }
                            }
                            i3++;
                        }
                    }
                }
                break;
            case 28:
                jx2 jx2Var3 = (jx2) this.b;
                SharedPreferences.Editor editor = (SharedPreferences.Editor) this.c;
                if (tLObject instanceof Vector) {
                    pl.e3(new ex2(jx2Var3, editor, (Vector) tLObject, null == true ? 1 : 0));
                    break;
                }
                break;
            default:
                pl.e3(new ex2((xx3) this.b, tLObject, (u87) this.c, b6));
                break;
        }
    }

    public /* synthetic */ yl(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
