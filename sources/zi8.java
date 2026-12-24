// default package

import android.graphics.RectF;
import android.widget.TextView;
import android.widget.Toast;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_account_getPassword;
import org.telegram.tlgen.TLMethod_account_setAccountTTL;
import org.telegram.tlgen.TLMethod_messages_editMessage;
import org.telegram.tlgen.TLMethod_phone_getGroupCallStreamRtmpUrl;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zi8 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ zi8(f38 f38Var, Object obj, String str, byte b) {
        this.a = b;
        this.b = f38Var;
        this.d = obj;
        this.c = str;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        fi7 fi7Var = null;
        r1 = null;
        r1 = null;
        un1 un1Var = null;
        fi7Var = null;
        char c = 1;
        switch (this.a) {
            case 0:
                p pVar = (p) this.b;
                String str = (String) this.c;
                TLMethod_account_getPassword tLMethod_account_getPassword = (TLMethod_account_getPassword) this.d;
                pVar.getClass();
                cn.g3(new tz7((Object) pVar, tL_error, (Object) tLObject, (Object) str, (TLObject) tLMethod_account_getPassword, (byte) 4));
                break;
            case 1:
                cn.g3(new yb7((en8) this.b, tLObject, (TL_stories.StoryItem) this.c, (kyc) this.d, (byte) 19));
                break;
            case 2:
                cn.g3(new yb7((ds8) this.b, tLObject, (hwc) this.c, (TLRPC.Photo) this.d, (byte) 23));
                break;
            case 3:
                cn.g3(new tz7(this.b, tLObject, this.c, this.d, tL_error, (byte) 10));
                break;
            case 4:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
                ef efVar = (ef) this.c;
                TLMethod_account_setAccountTTL tLMethod_account_setAccountTTL = (TLMethod_account_setAccountTTL) this.d;
                privacySettingsActivity.getClass();
                cn.g3(new yb7(privacySettingsActivity, efVar, tLObject, tLMethod_account_setAccountTTL, (byte) 27));
                break;
            case 5:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) this.c;
                c89 c89Var = (c89) this.d;
                RectF rectF = ProfileActivity.o7;
                cn.g3(new tz7((Object) profileActivity, tLObject, (Object) tL_username, (Object) c89Var, tL_error, (byte) 13));
                break;
            case 6:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                String str2 = (String) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                RectF rectF2 = ProfileActivity.o7;
                cn.g3(new tz7((Object) profileActivity2, tLObject, (Object) str2, (Object) user, tL_error, (byte) 12));
                break;
            case 7:
                ProfileActivity profileActivity3 = (ProfileActivity) this.b;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.c;
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) this.d;
                RectF rectF3 = ProfileActivity.o7;
                cn.g3(new tz7((Object) profileActivity3, tLObject, (Object) userFull, (Object) tL_birthday, tL_error, (byte) 14));
                break;
            case 8:
                cn.g3(new q69(this.b, (Object) tLObject, this.c, this.d, (byte) 3));
                break;
            case 9:
                cn.g3(new tz7(this.b, tLObject, this.c, this.d, tL_error, (byte) 17));
                break;
            case 10:
                cn.g3(new q69((Object) tLObject, this.b, this.c, this.d, (byte) 11));
                break;
            case 11:
                cn.g3(new tz7(this.b, tL_error, (Object) tLObject, this.c, (TLObject) this.d, (byte) 21));
                break;
            case 12:
                cn.g3(new tz7(this.b, (Object) tLObject, this.c, (Object) tL_error, this.d, (byte) 23));
                break;
            case 13:
                cn.g3(new q69((f38) this.b, tLObject, this.d, (String) this.c, (byte) 17));
                break;
            case 14:
                eqa eqaVar = (eqa) this.b;
                e eVar = (e) this.c;
                TLMethod_messages_editMessage tLMethod_messages_editMessage = (TLMethod_messages_editMessage) this.d;
                if (tL_error != null) {
                    cn.g3(new lpa(eqaVar, tL_error, eVar, tLMethod_messages_editMessage, (byte) 1));
                    break;
                } else {
                    eqaVar.getMessagesController().d4((TLRPC.Updates) tLObject, false);
                    break;
                }
            case 15:
                cn.g3(new joa((eqa) this.b, (String) this.c, (List) this.d, c == true ? 1 : 0));
                break;
            case 16:
                SessionsActivity sessionsActivity = (SessionsActivity) this.b;
                ef efVar2 = (ef) this.c;
                TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) this.d;
                sessionsActivity.getClass();
                cn.g3(new q69((Object) sessionsActivity, (Object) efVar2, (Object) tL_error, (Object) tL_authorization, (byte) 21));
                break;
            case 17:
                SessionsActivity sessionsActivity2 = (SessionsActivity) this.b;
                ef efVar3 = (ef) this.c;
                TLRPC.TL_webAuthorization tL_webAuthorization = (TLRPC.TL_webAuthorization) this.d;
                sessionsActivity2.getClass();
                cn.g3(new q69((Object) sessionsActivity2, (Object) efVar3, (Object) tL_error, (Object) tL_webAuthorization, (byte) 20));
                break;
            case 18:
                cn.g3(new q69((Object) tLObject, this.b, this.c, this.d, (byte) 24));
                break;
            case 19:
                Utilities.d.b(new tz7((byte) 27, this.b, (Object) tLObject, this.c, this.d, tL_error));
                break;
            case 20:
                meb mebVar = (meb) this.b;
                l31 l31Var = (l31) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                if (!(tLObject instanceof TLRPC.Updates)) {
                    if (tL_error != null) {
                        if (!tL_error.text.startsWith("STARGIFT_RESELL_TOO_EARLY_")) {
                            cn.g3(new sta((Object) mebVar, (Object) l31Var, (Object) tL_error, (byte) 14));
                            break;
                        } else {
                            cn.g3(new wya(mebVar, l31Var, Long.parseLong(tL_error.text.substring(26)), (byte) 1));
                            break;
                        }
                    }
                } else {
                    pq7.v1(mebVar.a).d4((TLRPC.Updates) tLObject, false);
                    cn.g3(new sta((Object) mebVar, (Object) l31Var, (Object) tL_starGiftUnique, (byte) 13));
                    break;
                }
                break;
            case 21:
                meb mebVar2 = (meb) this.b;
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) this.c;
                ef efVar4 = (ef) this.d;
                if (tLObject instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    pq7.v1(mebVar2.a).o4(messages_messages.users, false);
                    pq7.v1(mebVar2.a).h4(messages_messages.chats, false);
                    int i = 0;
                    while (true) {
                        if (i < messages_messages.messages.size()) {
                            TLRPC.Message message = messages_messages.messages.get(i);
                            if (message == null || (message instanceof TLRPC.TL_messageEmpty) || message.id != tL_messageActionStarGift.upgrade_msg_id) {
                                i++;
                            } else {
                                fi7Var = new fi7(mebVar2.a, message, false, false);
                                fi7Var.Z5();
                            }
                        }
                    }
                }
                if (fi7Var == null) {
                    cn.g3(new ge(efVar4, (byte) 7));
                    break;
                } else {
                    cn.g3(new sta((Object) mebVar2, (Object) efVar4, (Object) fi7Var, (byte) 18));
                    break;
                }
            case 22:
                cn.g3(new q69((f38) this.b, tLObject, this.d, (String) this.c, (byte) 29));
                break;
            case 23:
                cn.g3(new vfb((ygb) this.b, tL_error, (dyc) this.c, tLObject, (TLRPC.TL_inputInvoiceStars) this.d));
                break;
            case 24:
                cn.g3(new tz7(this.b, tL_error, this.c, (Object) tLObject, (TLObject) this.d, (byte) 29));
                break;
            case 25:
                cn.g3(new tz7(this.b, tL_error, this.c, (Object) tLObject, (TLObject) this.d, (byte) 28));
                break;
            case 26:
                xkb xkbVar = (xkb) this.b;
                String str3 = (String) this.c;
                lz lzVar = (lz) this.d;
                if (tLObject instanceof TL_stats.TL_statsGraph) {
                    try {
                        JSONObject jSONObject = new JSONObject(((TL_stats.TL_statsGraph) tLObject).json.data);
                        ykb ykbVar = xkbVar.r;
                        un1Var = llb.m0(jSONObject, ykbVar.i, ykbVar == xkbVar.x.x);
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                } else if (tLObject instanceof TL_stats.TL_statsGraphError) {
                    Toast.makeText(xkbVar.getContext(), ((TL_stats.TL_statsGraphError) tLObject).error, 1).show();
                }
                cn.g3(new bbb(xkbVar, un1Var, str3, lzVar, (byte) 5));
                break;
            case 27:
                cn.g3(new vfb((iob) this.b, (String) this.c, tL_error, tLObject, (TextView) this.d));
                break;
            case 28:
                cn.g3(new vfb((rtb) this.b, (ef) this.c, tLObject, (TLMethod_phone_getGroupCallStreamRtmpUrl) this.d, tL_error, (byte) 7));
                break;
            default:
                cn.g3(new vfb((dzb) this.b, tLObject, (TLRPC.UserFull) this.c, (TL_account.TL_birthday) this.d, tL_error, (byte) 8));
                break;
        }
    }

    public /* synthetic */ zi8(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
