// default package

import android.graphics.RectF;
import android.widget.TextView;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class zv8 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ zv8(boolean[] zArr, pv0 pv0Var, rzc rzcVar) {
        this.a = (byte) 14;
        this.b = zArr;
        this.d = pv0Var;
        this.c = rzcVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        xa7 xa7Var = null;
        r1 = null;
        r1 = null;
        dm1 dm1Var = null;
        xa7Var = null;
        char c = 1;
        switch (this.a) {
            case 0:
                nm.h3(new ml7((aw8) this.b, tLObject, (rzc) this.c, (gqb) this.d, tL_error, (byte) 11));
                break;
            case 1:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
                ze zeVar = (ze) this.c;
                kmd kmdVar = (kmd) this.d;
                privacySettingsActivity.getClass();
                nm.h3(new t47(privacySettingsActivity, zeVar, tLObject, kmdVar, (byte) 27));
                break;
            case 2:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                g1d g1dVar = (g1d) this.c;
                iz8 iz8Var = (iz8) this.d;
                RectF rectF = ProfileActivity.o7;
                nm.h3(new ml7(profileActivity, tLObject, g1dVar, iz8Var, tL_error, (byte) 13));
                break;
            case 3:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                String str = (String) this.c;
                qzc qzcVar = (qzc) this.d;
                RectF rectF2 = ProfileActivity.o7;
                nm.h3(new ml7(profileActivity2, tLObject, str, qzcVar, tL_error, (byte) 14));
                break;
            case 4:
                ProfileActivity profileActivity3 = (ProfileActivity) this.b;
                rzc rzcVar = (rzc) this.c;
                gqb gqbVar = (gqb) this.d;
                RectF rectF3 = ProfileActivity.o7;
                nm.h3(new ml7(profileActivity3, tLObject, rzcVar, gqbVar, tL_error, (byte) 15));
                break;
            case 5:
                nm.h3(new xx8(this.b, (Object) tLObject, this.c, this.d, (byte) 3));
                break;
            case 6:
                nm.h3(new ml7((q99) this.b, tLObject, (ArrayList) this.c, (a3e) this.d, tL_error, (byte) 18));
                break;
            case 7:
                nm.h3(new ml7((daa) this.b, tL_error, tLObject, (TwoStepVerificationActivity) this.c, (qzc) this.d, (byte) 21));
                break;
            case 8:
                nm.h3(new ml7((dda) this.b, tLObject, (o8c) this.c, tL_error, (r4e) this.d, (byte) 23));
                break;
            case 9:
                nm.h3(new xx8((uv7) this.b, tLObject, this.c, (String) this.d, (byte) 16));
                break;
            case 10:
                vfa vfaVar = (vfa) this.b;
                e eVar = (e) this.c;
                cxd cxdVar = (cxd) this.d;
                if (tL_error != null) {
                    nm.h3(new dfa(vfaVar, tL_error, eVar, cxdVar, (byte) 1));
                    break;
                } else {
                    vfaVar.getMessagesController().f4((ezc) tLObject, false);
                    break;
                }
            case 11:
                nm.h3(new aea((vfa) this.b, (String) this.c, (List) this.d, c == true ? 1 : 0));
                break;
            case 12:
                SessionsActivity sessionsActivity = (SessionsActivity) this.b;
                ze zeVar2 = (ze) this.c;
                aqb aqbVar = (aqb) this.d;
                sessionsActivity.getClass();
                nm.h3(new xx8((Object) sessionsActivity, (Object) zeVar2, (Object) tL_error, (Object) aqbVar, (byte) 20));
                break;
            case 13:
                SessionsActivity sessionsActivity2 = (SessionsActivity) this.b;
                ze zeVar3 = (ze) this.c;
                e2d e2dVar = (e2d) this.d;
                sessionsActivity2.getClass();
                nm.h3(new xx8((Object) sessionsActivity2, (Object) zeVar3, (Object) tL_error, (Object) e2dVar, (byte) 19));
                break;
            case 14:
                nm.h3(new xx8((Object) tLObject, this.b, this.d, this.c, (byte) 23));
                break;
            case 15:
                Utilities.d.b(new ml7((gta) this.b, tLObject, tL_error, (HashSet) this.c, (xna) this.d, (byte) 27));
                break;
            case 16:
                c3b c3bVar = (c3b) this.b;
                d21 d21Var = (d21) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                if (!(tLObject instanceof ezc)) {
                    if (tL_error != null) {
                        if (!tL_error.text.startsWith("STARGIFT_RESELL_TOO_EARLY_")) {
                            nm.h3(new xna((Object) c3bVar, (Object) d21Var, (Object) tL_error, (byte) 13));
                            break;
                        } else {
                            nm.h3(new eoa(c3bVar, d21Var, Long.parseLong(tL_error.text.substring(26)), (byte) 1));
                            break;
                        }
                    }
                } else {
                    gj7.w1(c3bVar.a).f4((ezc) tLObject, false);
                    nm.h3(new xna((Object) c3bVar, (Object) d21Var, (Object) tL_starGiftUnique, (byte) 12));
                    break;
                }
                break;
            case 17:
                c3b c3bVar2 = (c3b) this.b;
                cec cecVar = (cec) this.c;
                ze zeVar4 = (ze) this.d;
                if (tLObject instanceof pcd) {
                    pcd pcdVar = (pcd) tLObject;
                    gj7.w1(c3bVar2.a).q4(pcdVar.users, false);
                    gj7.w1(c3bVar2.a).j4(pcdVar.chats, false);
                    int i = 0;
                    while (true) {
                        if (i < pcdVar.messages.size()) {
                            TLRPC.Message message = pcdVar.messages.get(i);
                            if (message == null || (message instanceof TLRPC.TL_messageEmpty) || message.id != cecVar.upgrade_msg_id) {
                                i++;
                            } else {
                                xa7Var = new xa7(c3bVar2.a, message, false, false);
                                xa7Var.a6();
                            }
                        }
                    }
                }
                if (xa7Var == null) {
                    nm.h3(new ce(zeVar4, (byte) 7));
                    break;
                } else {
                    nm.h3(new xna((Object) c3bVar2, (Object) zeVar4, (Object) xa7Var, (byte) 17));
                    break;
                }
                break;
            case 18:
                nm.h3(new xx8((uv7) this.b, tLObject, this.c, (String) this.d, (byte) 28));
                break;
            case 19:
                nm.h3(new ml7((o5b) this.b, tL_error, (jg2) this.c, tLObject, (z4c) this.d, (byte) 29));
                break;
            case 20:
                nm.h3(new n4b((o5b) this.b, tL_error, (w7f) this.c, tLObject, (z4c) this.d));
                break;
            case 21:
                nm.h3(new ml7((o5b) this.b, tL_error, (a15) this.c, tLObject, (z4c) this.d, (byte) 28));
                break;
            case 22:
                l9b l9bVar = (l9b) this.b;
                String str2 = (String) this.c;
                uy uyVar = (uy) this.d;
                if (tLObject instanceof hrc) {
                    try {
                        JSONObject jSONObject = new JSONObject(((hrc) tLObject).json.data);
                        m9b m9bVar = l9bVar.r;
                        dm1Var = z9b.n0(jSONObject, m9bVar.i, m9bVar == l9bVar.x.x);
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                } else if (tLObject instanceof jrc) {
                    Toast.makeText(l9bVar.getContext(), ((jrc) tLObject).error, 1).show();
                }
                nm.h3(new k0b((Object) l9bVar, (Object) dm1Var, (Object) str2, (Object) uyVar, (byte) 4));
                break;
            case 23:
                nm.h3(new n4b((tcb) this.b, (String) this.c, tL_error, tLObject, (TextView) this.d));
                break;
            case 24:
                nm.h3(new n4b((xhb) this.b, (ze) this.c, tLObject, (d8e) this.d, tL_error, (byte) 7));
                break;
            case 25:
                nm.h3(new n4b((anb) this.b, tLObject, (rzc) this.c, (gqb) this.d, tL_error, (byte) 8));
                break;
            case 26:
                nm.h3(new k0b(tLObject, (yie) this.b, (zie) this.c, (TLRPC.TL_theme) this.d));
                break;
            case 27:
                nm.h3(new k0b(this.b, (Object) tLObject, this.c, this.d, (byte) 16));
                break;
            case 28:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.b;
                byte[] bArr = (byte[]) this.c;
                byte[] bArr2 = (byte[]) this.d;
                if (tL_error != null) {
                    nm.h3(new joe((Object) twoStepVerificationActivity, (Object) tL_error, (byte) 15));
                    break;
                } else {
                    Utilities.e.b(new k0b((Object) twoStepVerificationActivity, (Object) bArr, tLObject, (Object) bArr2, (byte) 20));
                    break;
                }
            default:
                ((VoIPService) this.b).lambda$startConferenceGroupCall$48((wic) this.c, (x7e) this.d, tLObject, tL_error);
                break;
        }
    }

    public /* synthetic */ zv8(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
