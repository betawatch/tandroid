// default package

import android.graphics.RectF;
import android.widget.TextView;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yq8 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ yq8(boolean[] zArr, yt0 yt0Var, TLRPC.UserFull userFull) {
        this.a = (byte) 14;
        this.b = zArr;
        this.d = yt0Var;
        this.c = userFull;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        a77 a77Var = null;
        r1 = null;
        r1 = null;
        qk1 qk1Var = null;
        a77Var = null;
        byte b = 1;
        switch (this.a) {
            case 0:
                hl.d3(new fs7((zq8) this.b, tLObject, (TLRPC.UserFull) this.c, (TL_account.TL_birthday) this.d, tL_error, (byte) 9));
                break;
            case 1:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
                id idVar = (id) this.c;
                TL_account.setAccountTTL setaccountttl = (TL_account.setAccountTTL) this.d;
                privacySettingsActivity.getClass();
                hl.d3(new t07(privacySettingsActivity, idVar, tLObject, setaccountttl, (byte) 27));
                break;
            case 2:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) this.c;
                ju8 ju8Var = (ju8) this.d;
                RectF rectF = ProfileActivity.Z6;
                hl.d3(new fs7(profileActivity, tLObject, tL_username, ju8Var, tL_error, (byte) 11));
                break;
            case 3:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                String str = (String) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                RectF rectF2 = ProfileActivity.Z6;
                hl.d3(new fs7(profileActivity2, tLObject, str, user, tL_error, (byte) 12));
                break;
            case 4:
                ProfileActivity profileActivity3 = (ProfileActivity) this.b;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.c;
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) this.d;
                RectF rectF3 = ProfileActivity.Z6;
                hl.d3(new fs7(profileActivity3, tLObject, userFull, tL_birthday, tL_error, (byte) 13));
                break;
            case 5:
                hl.d3(new at8(this.b, (Object) tLObject, this.c, this.d, (byte) 3));
                break;
            case 6:
                hl.d3(new fs7((p49) this.b, tLObject, (ArrayList) this.c, (TLRPC.TL_messages_sendQuickReplyMessages) this.d, tL_error));
                break;
            case 7:
                hl.d3(new fs7((u5a) this.b, tL_error, tLObject, (TwoStepVerificationActivity) this.c, (TLRPC.User) this.d, (byte) 19));
                break;
            case 8:
                hl.d3(new fs7((s8a) this.b, tLObject, (TLRPC.TL_inputStorePaymentGiftPremium) this.c, tL_error, (TLRPC.TL_payments_canPurchaseStore) this.d, (byte) 21));
                break;
            case 9:
                hl.d3(new at8(this.b, (Object) tLObject, this.c, this.d, (byte) 17));
                break;
            case 10:
                kba kbaVar = (kba) this.b;
                e eVar = (e) this.c;
                TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) this.d;
                if (tL_error != null) {
                    hl.d3(new raa(kbaVar, tL_error, eVar, tL_messages_editMessage, (byte) 1));
                    break;
                } else {
                    kbaVar.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
                    break;
                }
            case 11:
                hl.d3(new p9a((kba) this.b, (String) this.c, (List) this.d, b));
                break;
            case 12:
                SessionsActivity sessionsActivity = (SessionsActivity) this.b;
                id idVar2 = (id) this.c;
                TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) this.d;
                sessionsActivity.getClass();
                hl.d3(new at8((Object) sessionsActivity, (Object) idVar2, (Object) tL_error, (Object) tL_authorization, (byte) 21));
                break;
            case 13:
                SessionsActivity sessionsActivity2 = (SessionsActivity) this.b;
                id idVar3 = (id) this.c;
                TLRPC.TL_webAuthorization tL_webAuthorization = (TLRPC.TL_webAuthorization) this.d;
                sessionsActivity2.getClass();
                hl.d3(new at8((Object) sessionsActivity2, (Object) idVar3, (Object) tL_error, (Object) tL_webAuthorization, (byte) 20));
                break;
            case 14:
                hl.d3(new at8(tLObject, (boolean[]) this.b, (yt0) this.d, (TLRPC.UserFull) this.c));
                break;
            case 15:
                sya syaVar = (sya) this.b;
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) this.c;
                id idVar4 = (id) this.d;
                if (tLObject instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    ef7.s1(syaVar.a).j4(messages_messages.users, false);
                    ef7.s1(syaVar.a).c4(messages_messages.chats, false);
                    int i = 0;
                    while (true) {
                        if (i < messages_messages.messages.size()) {
                            TLRPC.Message message = messages_messages.messages.get(i);
                            if (message == null || (message instanceof TLRPC.TL_messageEmpty) || message.id != tL_messageActionStarGift.upgrade_msg_id) {
                                i++;
                            } else {
                                a77Var = new a77(syaVar.a, message, false, false);
                                a77Var.K5();
                            }
                        }
                    }
                }
                if (a77Var == null) {
                    hl.d3(new uc(idVar4, (byte) 6));
                    break;
                } else {
                    hl.d3(new lwa((Object) syaVar, (Object) idVar4, (Object) a77Var, (byte) 2));
                    break;
                }
                break;
            case 16:
                sya syaVar2 = (sya) this.b;
                m01 m01Var = (m01) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                if (!(tLObject instanceof TLRPC.Updates)) {
                    if (tL_error != null) {
                        if (!tL_error.text.startsWith("STARGIFT_RESELL_TOO_EARLY_")) {
                            hl.d3(new oq9((Object) syaVar2, (Object) m01Var, (Object) tL_error, (byte) 29));
                            break;
                        } else {
                            hl.d3(new is6((Object) syaVar2, (Object) m01Var, Long.parseLong(tL_error.text.substring(26)), (byte) 27));
                            break;
                        }
                    }
                } else {
                    ef7.s1(syaVar2.a).Y3((TLRPC.Updates) tLObject, false);
                    hl.d3(new oq9((Object) syaVar2, (Object) m01Var, (Object) tL_starGiftUnique, (byte) 28));
                    break;
                }
                break;
            case 17:
                hl.d3(new at8(this.b, (Object) tLObject, this.c, this.d, (byte) 27));
                break;
            case 18:
                hl.d3(new fs7((e1b) this.b, tL_error, (ggc) this.c, tLObject, (TLRPC.TL_inputInvoiceStars) this.d, (byte) 29));
                break;
            case 19:
                hl.d3(new fs7((e1b) this.b, tL_error, (ax4) this.c, tLObject, (TLRPC.TL_inputInvoiceStars) this.d, (byte) 26));
                break;
            case 20:
                hl.d3(new fs7((e1b) this.b, tL_error, (af2) this.c, tLObject, (TLRPC.TL_inputInvoiceStars) this.d, (byte) 25));
                break;
            case 21:
                b5b b5bVar = (b5b) this.b;
                String str2 = (String) this.c;
                p5b p5bVar = (p5b) this.d;
                if (tLObject instanceof TL_stats.TL_statsGraph) {
                    try {
                        JSONObject jSONObject = new JSONObject(((TL_stats.TL_statsGraph) tLObject).json.data);
                        c5b c5bVar = b5bVar.r;
                        qk1Var = q5b.e0(jSONObject, c5bVar.i, c5bVar == b5bVar.x.x);
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                } else if (tLObject instanceof TL_stats.TL_statsGraphError) {
                    Toast.makeText(b5bVar.getContext(), ((TL_stats.TL_statsGraphError) tLObject).error, 1).show();
                }
                hl.d3(new cwa((Object) b5bVar, (Object) qk1Var, (Object) str2, (Object) p5bVar, (byte) 2));
                break;
            case 22:
                hl.d3(new o0b((p8b) this.b, (String) this.c, tL_error, tLObject, (TextView) this.d, (byte) 2));
                break;
            case 23:
                hl.d3(new o0b((pdb) this.b, (id) this.c, tLObject, (TL_phone.getGroupCallStreamRtmpUrl) this.d, tL_error, (byte) 4));
                break;
            case 24:
                hl.d3(new o0b((sib) this.b, tLObject, (TLRPC.UserFull) this.c, (TL_account.TL_birthday) this.d, tL_error, (byte) 5));
                break;
            case 25:
                hl.d3(new cwa(tLObject, (vrb) this.b, (wrb) this.c, (TLRPC.TL_theme) this.d));
                break;
            case 26:
                hl.d3(new cwa(this.b, tLObject, this.c, this.d, (byte) 14));
                break;
            case 27:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.b;
                byte[] bArr = (byte[]) this.c;
                byte[] bArr2 = (byte[]) this.d;
                if (tL_error != null) {
                    hl.d3(new sac(twoStepVerificationActivity, tL_error, b));
                    break;
                } else {
                    Utilities.e.c(new cwa((Object) twoStepVerificationActivity, (Object) bArr, (Object) tLObject, (Object) bArr2, (byte) 19));
                    break;
                }
            case 28:
                ((VoIPService) this.b).lambda$startConferenceGroupCall$48((TL_phone.PhoneCall) this.c, (TL_phone.exportGroupCallInvite) this.d, tLObject, tL_error);
                break;
            default:
                VoIPService.lambda$startConferenceGroupCall$52((ArrayList) this.b, (ArrayList) this.c, (rpc) this.d, tLObject, tL_error);
                break;
        }
    }

    public /* synthetic */ yq8(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
