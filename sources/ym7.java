// default package

import android.content.Context;
import android.graphics.RectF;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ym7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ym7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        byte b2 = 12;
        byte b3 = 1;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ep7 ep7Var = (ep7) obj2;
                ir2 ir2Var = (ir2) obj;
                if (tL_error == null) {
                    ep7Var.Z3((TLRPC.Updates) tLObject, false);
                    if (ir2Var != null) {
                        cm.f3(ir2Var);
                        break;
                    }
                }
                break;
            case 1:
                cm.f3(new ln7((jy7) obj2, tLObject, (cd5) obj, b2));
                break;
            case 2:
                pz7 pz7Var = (pz7) obj2;
                pz7Var.getClass();
                cm.f3(new ln7((Object) pz7Var, (Object) tLObject, obj, (byte) 13));
                break;
            case 3:
                ((pf8) obj2).a(tL_error, (TLRPC.TL_secureValue) tLObject, (TLRPC.TL_secureValue) obj);
                break;
            case 4:
                cm.f3(new yf8((hg8) obj2, tL_error, (TL_account.verifyPhone) obj, b3));
                break;
            case 5:
                p pVar = (p) obj2;
                TLObject tLObject2 = (TLObject) obj;
                pVar.getClass();
                if (!(tLObject instanceof TLRPC.TL_payments_validatedRequestedInfo)) {
                    cm.f3(new mh8(pVar, tL_error, tLObject2, b3));
                    break;
                } else {
                    cm.f3(new j18(pVar, (TLRPC.TL_payments_validatedRequestedInfo) tLObject, (byte) 26));
                    break;
                }
            case 6:
                p pVar2 = (p) obj2;
                TLRPC.TL_payments_sendPaymentForm tL_payments_sendPaymentForm = (TLRPC.TL_payments_sendPaymentForm) obj;
                if (tLObject == null) {
                    f42 f42Var = pVar2.i1;
                    if (f42Var == null || !((Boolean) f42Var.a(tL_error)).booleanValue()) {
                        cm.f3(new yf8((Object) pVar2, (Object) tL_error, (Object) tL_payments_sendPaymentForm, (byte) 4));
                        break;
                    }
                } else if (!(tLObject instanceof TLRPC.TL_payments_paymentResult)) {
                    if (tLObject instanceof TLRPC.TL_payments_paymentVerificationNeeded) {
                        cm.f3(new j18(pVar2, (TLRPC.TL_payments_paymentVerificationNeeded) tLObject, (byte) 28));
                        break;
                    }
                } else {
                    yvc yvcVar = pVar2.g1;
                    if (yvcVar == null) {
                        TLRPC.Updates updates = ((TLRPC.TL_payments_paymentResult) tLObject).updates;
                        TLRPC.Message[] messageArr = new TLRPC.Message[1];
                        int size = updates.updates.size();
                        int i = 0;
                        while (true) {
                            if (i < size) {
                                TLRPC.Update update = updates.updates.get(i);
                                if (update instanceof TL_update.TL_updateNewMessage) {
                                    messageArr[0] = ((TL_update.TL_updateNewMessage) update).message;
                                } else if (update instanceof TL_update.TL_updateNewChannelMessage) {
                                    messageArr[0] = ((TL_update.TL_updateNewChannelMessage) update).message;
                                } else {
                                    i++;
                                }
                            }
                        }
                        pVar2.getMessagesController().Z3(updates, false);
                        cm.f3(new j18(pVar2, messageArr, (byte) 27));
                        break;
                    } else {
                        yvcVar.a((TLRPC.TL_payments_paymentResult) tLObject);
                        break;
                    }
                }
                break;
            case 7:
                cm.f3(new j37(obj2, (Object) tLObject, (Object) tL_error, obj, (byte) 19));
                break;
            case 8:
                sl8 sl8Var = (sl8) obj2;
                urb urbVar = (urb) obj;
                if (tLObject instanceof TLRPC.Updates) {
                    ep7.s1(sl8Var.x.g2).Z3((TLRPC.Updates) tLObject, false);
                }
                cm.f3(new ll8(urbVar, (byte) 0));
                break;
            case 9:
                cm.f3(new yf8(obj2, obj, (Object) tLObject, (byte) 16));
                break;
            case 10:
                wy8 wy8Var = (wy8) obj2;
                wy8Var.getClass();
                cm.f3(new j37((Object) wy8Var, (Object) tL_error, (Object) tLObject, obj, (byte) 26));
                break;
            case 11:
                cm.f3(new j37(obj2, (Object) tL_error, (Object) tLObject, obj, (byte) 28));
                break;
            case 12:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj2;
                privacySettingsActivity.getClass();
                cm.f3(new ik8(privacySettingsActivity, (f3c) obj, (byte) 29));
                break;
            case 13:
                RectF rectF = ProfileActivity.v7;
                cm.f3(new y49(obj2, tLObject, obj, tL_error, (byte) 1));
                break;
            case 14:
                ProfileActivity profileActivity = (ProfileActivity) obj2;
                RectF rectF2 = ProfileActivity.v7;
                profileActivity.getClass();
                cm.f3(new y49((Object) profileActivity, (Object) tLObject, (Object) tL_error, obj, (byte) 3, (byte) 0));
                break;
            case 15:
                ProfileActivity profileActivity2 = (ProfileActivity) obj2;
                RectF rectF3 = ProfileActivity.v7;
                profileActivity2.getClass();
                cm.f3(new y49((Object) profileActivity2, (Object) tL_error, (Object) tLObject, obj, (byte) 0));
                break;
            case 16:
                cm.f3(new y49(obj2, tLObject, obj, tL_error, (byte) 6));
                break;
            case 17:
                cm.f3(new yf8(obj2, (Object) tL_error, obj, (byte) 22));
                break;
            case 18:
                cm.f3(new es9((r7a) obj2, tLObject, (String) obj, (byte) 11));
                break;
            case 19:
                cm.f3(new es9((r7a) obj2, tLObject, (TLRPC.ChatFull) obj, b2));
                break;
            case 20:
                cm.f3(new y49(obj2, tLObject, obj, tL_error, (byte) 15));
                break;
            case 21:
                noa noaVar = (noa) obj2;
                as1 as1Var = (as1) obj;
                if (tLObject == null) {
                    noaVar.getClass();
                    break;
                } else {
                    noaVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    if (as1Var != null) {
                        cm.f3(as1Var);
                        break;
                    }
                }
                break;
            case 22:
                cm.f3(new es9((yra) obj2, tL_error, (TLRPC.TL_authorization) obj, (byte) 23));
                break;
            case 23:
                cm.f3(new es9((zra) obj2, tL_error, (TLRPC.TL_authorization) obj, (byte) 24));
                break;
            case 24:
                cm.f3(new y49(obj2, (Object) tLObject, (Object) tL_error, obj, (byte) 24, (byte) 0));
                break;
            case 25:
                ata ataVar = (ata) obj2;
                ataVar.getClass();
                cm.f3(new y49((Object) ataVar, (Object) tL_error, (Object) tLObject, obj, (byte) 25));
                break;
            case 26:
                cm.f3(new gka(obj2, obj, (byte) 9));
                break;
            case 27:
                cm.f3(new gka((tva) obj2, tLObject, (Context) obj));
                break;
            case 28:
                pcb pcbVar = (pcb) obj2;
                ee eeVar = (ee) obj;
                if (tLObject instanceof TL_stars.TL_payments_uniqueStarGift) {
                    TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift = (TL_stars.TL_payments_uniqueStarGift) tLObject;
                    ep7.s1(pcbVar.a).k4(tL_payments_uniqueStarGift.users, false);
                    ep7.s1(pcbVar.a).d4(tL_payments_uniqueStarGift.chats, false);
                    if (tL_payments_uniqueStarGift.gift instanceof TL_stars.TL_starGiftUnique) {
                        cm.f3(new gab((Object) pcbVar, (Object) tL_payments_uniqueStarGift, (byte) 2));
                        break;
                    }
                }
                cm.f3(new gab((Object) eeVar, (Object) tL_error, (byte) 3));
                break;
            default:
                cm.f3(new r9b(obj2, (Object) tLObject, obj, (Object) tL_error, (byte) 0));
                break;
        }
    }
}
