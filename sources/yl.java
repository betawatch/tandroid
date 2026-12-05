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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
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
        byte b2 = 5;
        byte b3 = 7;
        byte b4 = 2;
        byte b5 = 28;
        byte b6 = 18;
        switch (this.a) {
            case 0:
                am amVar = (am) this.b;
                rt7.f(amVar.e).d(new zl(amVar, (ArrayList) this.c, tLObject, null == true ? 1 : 0));
                break;
            case 1:
                pl.e3(new lw6(this.b, this.c, (Object) tLObject, (byte) 10));
                break;
            case 2:
                pl.e3(new lw6(tLObject, (kh7) this.b, (j9a) this.c));
                break;
            case 3:
                kh7 kh7Var = (kh7) this.b;
                d75 d75Var = (d75) this.c;
                if (tLObject instanceof TLRPC.TL_contacts_found) {
                    TLRPC.TL_contacts_found tL_contacts_found = (TLRPC.TL_contacts_found) tLObject;
                    kh7Var.k4(tL_contacts_found.users, false);
                    ArrayList arrayList = new ArrayList();
                    for (int i = 0; i < tL_contacts_found.users.size(); i++) {
                        TLRPC.User user = tL_contacts_found.users.get(i);
                        if (!user.self && !bjc.z(user) && !bjc.C(user.id)) {
                            arrayList.add(user);
                        }
                    }
                    pl.e3(new x30(d75Var, arrayList, b));
                    break;
                }
                break;
            case 4:
                pl.e3(new ed7(tLObject, (ArrayList) this.c, (String) this.b, tL_error, (byte) 12));
                break;
            case 5:
                pl.e3(new lw6(this.b, tLObject, this.c, (byte) 26));
                break;
            case 6:
                pl.e3(new ed7((yt0) this.b, tLObject, (String) this.c, tL_error, (byte) 13));
                break;
            case 7:
                pl.e3(new lw6(this.b, tLObject, this.c, (byte) 27));
                break;
            case 8:
                pl.e3(new sv0((q51) this.b, tLObject, (TL_account.TL_businessChatLink) this.c, b3));
                break;
            case 9:
                pl.e3(new ed7((k91) this.b, tL_error, tLObject, (Calendar) this.c, (byte) 19));
                break;
            case 10:
                oh1 oh1Var = (oh1) this.b;
                qd qdVar = (qd) this.c;
                oh1Var.getClass();
                pl.e3(new sv0(oh1Var, tLObject, qdVar, b6));
                break;
            case 11:
                pl.e3(new sv0((vi1) this.b, tLObject, (kvb) this.c, (byte) 19));
                break;
            case 12:
                pl.e3(new sv0((jk1) this.b, tLObject, (Activity) this.c, (byte) 22));
                break;
            case 13:
                bw1 bw1Var = (bw1) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                bw1Var.getClass();
                if (tLObject instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    pl.e3(new wm1(bw1Var, !messages_messages.messages.isEmpty() ? ((TLRPC.messages_Messages) tLObject2).offset_id_offset - messages_messages.offset_id_offset : ((TLRPC.messages_Messages) tLObject2).offset_id_offset, b2));
                    break;
                }
                break;
            case 14:
                pl.e3(new no1((bw1) this.b, tLObject, (TLRPC.User) this.c, b4));
                break;
            case 15:
                bw1 bw1Var2 = (bw1) this.b;
                TLRPC.TL_messages_sendScheduledMessages tL_messages_sendScheduledMessages = (TLRPC.TL_messages_sendScheduledMessages) this.c;
                bw1Var2.getClass();
                if (tL_error == null) {
                    bw1Var2.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    pl.e3(new kk1(bw1Var2, tL_messages_sendScheduledMessages, b));
                    break;
                } else if (tL_error.text != null) {
                    pl.e3(new kk1(bw1Var2, tL_error, (byte) 12));
                    break;
                }
                break;
            case 16:
                pl.e3(new dp1((bw1) this.b, tLObject, tL_error, (ak7) this.c, (byte) 0));
                break;
            case 17:
                pl.e3(new no1((eu1) this.b, tLObject, (e97) this.c, b2));
                break;
            case 18:
                pl.e3(new fz1((w22) this.b, (l22) this.c, b3));
                break;
            case 19:
                pl.e3(new fz1((w22) this.b, (TLRPC.TL_attachMenuBot) this.c, (byte) 8));
                break;
            case 20:
                ua2 ua2Var = (ua2) this.b;
                TL_bots.setBotInfo setbotinfo = (TL_bots.setBotInfo) this.c;
                TLRPC.UserFull userFull = ua2Var.E0;
                if (userFull != null) {
                    userFull.about = setbotinfo.about;
                    ua2Var.getMessagesStorage().m2(ua2Var.E0, false);
                }
                pl.e3(new pa2(ua2Var, b4));
                break;
            case 21:
                pl.e3(new fz1((cc2) this.b, (qd[]) this.c, b5));
                break;
            case 22:
                gf2 gf2Var = (gf2) this.b;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.c;
                gf2Var.getClass();
                pl.e3(new dp1(gf2Var, tL_error, tLObject, twoStepVerificationActivity, false, (byte) 9));
                break;
            case 23:
                pl.e3(new no1((cg2) this.b, tLObject, (kvb) this.c, (byte) 21));
                break;
            case 24:
                pl.e3(new xb2((th2) this.b, (yi7) this.c, (byte) 16));
                break;
            case 25:
                ConnectionsManager.lambda$sendRequestTyped$3((Executor) this.b, (yjc) this.c, tLObject, tL_error);
                break;
            case 26:
                ix2 ix2Var = (ix2) this.b;
                gu8 gu8Var = (gu8) this.c;
                if (tL_error == null) {
                    ix2Var.a0.clear();
                    ix2Var.Z.clear();
                    ix2Var.n0 = 0;
                    ix2Var.s = false;
                    ix2Var.e = false;
                    ix2Var.h = false;
                    ix2Var.b = false;
                    ix2Var.r = false;
                    ix2Var.w = "";
                    pl.e3(new xb2(ix2Var, gu8Var, b5));
                    break;
                } else {
                    pl.e3(gu8Var);
                    break;
                }
            case 27:
                ix2 ix2Var2 = (ix2) this.b;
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
                    ix2Var2.getMessagesController().Z3(updates, false);
                    int i3 = 0;
                    while (true) {
                        byte b7 = 29;
                        if (i3 >= updates.users.size()) {
                            pl.e3(new no1(ix2Var2, updates, user2, b7));
                            break;
                        } else {
                            TLRPC.User user3 = updates.users.get(i3);
                            if (user3.id == user2.id) {
                                Utilities.h.b(new xb2(ix2Var2, user3, b7));
                                TLRPC.TL_contact tL_contact = new TLRPC.TL_contact();
                                tL_contact.user_id = user3.id;
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(tL_contact);
                                ix2Var2.getMessagesStorage().e1(arrayList2, false);
                                if (!TextUtils.isEmpty(user3.phone)) {
                                    ix2.m(0, user3.first_name, user3.last_name);
                                    ix2Var2.getMessagesStorage().e(user3.phone, "");
                                    fx2 fx2Var = (fx2) ix2Var2.a0.get(user3.phone);
                                    if (fx2Var != null && (indexOf = fx2Var.g.indexOf(user3.phone)) != -1) {
                                        fx2Var.h.set(indexOf, 0);
                                    }
                                }
                            }
                            i3++;
                        }
                    }
                }
                break;
            case 28:
                ix2 ix2Var3 = (ix2) this.b;
                SharedPreferences.Editor editor = (SharedPreferences.Editor) this.c;
                if (tLObject instanceof Vector) {
                    pl.e3(new dx2(ix2Var3, editor, (Vector) tLObject, null == true ? 1 : 0));
                    break;
                }
                break;
            default:
                pl.e3(new dx2((yx3) this.b, tLObject, (e97) this.c, b6));
                break;
        }
    }

    public /* synthetic */ yl(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
