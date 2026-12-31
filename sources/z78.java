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
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.m;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class z78 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ z78(ss7 ss7Var, Object obj, String str, byte b) {
        this.a = b;
        this.b = ss7Var;
        this.d = obj;
        this.c = str;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, jxb jxbVar) {
        z77 z77Var = null;
        r1 = null;
        r1 = null;
        ll1 ll1Var = null;
        z77Var = null;
        char c = 1;
        switch (this.a) {
            case 0:
                m mVar = (m) this.b;
                String str = (String) this.c;
                twd twdVar = (twd) this.d;
                mVar.getClass();
                pm.h3(new li7(mVar, jxbVar, tLObject, str, twdVar, (byte) 5));
                break;
            case 1:
                pm.h3(new h17((sb8) this.b, tLObject, (e0d) this.c, (yjf) this.d, (byte) 20));
                break;
            case 2:
                pm.h3(new h17((mg8) this.b, tLObject, (zhf) this.c, (TLRPC.Photo) this.d, (byte) 24));
                break;
            case 3:
                pm.h3(new li7((ts8) this.b, tLObject, (t8d) this.c, (elb) this.d, jxbVar, (byte) 11));
                break;
            case 4:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
                bf bfVar = (bf) this.c;
                hyd hydVar = (hyd) this.d;
                privacySettingsActivity.getClass();
                pm.h3(new h17(privacySettingsActivity, bfVar, tLObject, hydVar, (byte) 28));
                break;
            case 5:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                sad sadVar = (sad) this.c;
                v vVar = (v) this.d;
                RectF rectF = ProfileActivity.o7;
                pm.h3(new li7(profileActivity, tLObject, sadVar, vVar, jxbVar, (byte) 14));
                break;
            case 6:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                String str2 = (String) this.c;
                s8d s8dVar = (s8d) this.d;
                RectF rectF2 = ProfileActivity.o7;
                pm.h3(new li7(profileActivity2, tLObject, str2, s8dVar, jxbVar, (byte) 13));
                break;
            case 7:
                ProfileActivity profileActivity3 = (ProfileActivity) this.b;
                t8d t8dVar = (t8d) this.c;
                elb elbVar = (elb) this.d;
                RectF rectF3 = ProfileActivity.o7;
                pm.h3(new li7(profileActivity3, tLObject, t8dVar, elbVar, jxbVar, (byte) 15));
                break;
            case 8:
                pm.h3(new pu8(this.b, (Object) tLObject, this.c, this.d, (byte) 4));
                break;
            case 9:
                pm.h3(new li7((c69) this.b, tLObject, (ArrayList) this.c, (yee) this.d, jxbVar, (byte) 18));
                break;
            case 10:
                pm.h3(new li7((y5a) this.b, jxbVar, tLObject, (TwoStepVerificationActivity) this.c, (s8d) this.d, (byte) 21));
                break;
            case 11:
                pm.h3(new li7((t8a) this.b, tLObject, (j7c) this.c, jxbVar, (pge) this.d, (byte) 23));
                break;
            case 12:
                pm.h3(new pu8(this.b, (Object) tLObject, this.d, this.c, (byte) 17));
                break;
            case 13:
                hba hbaVar = (hba) this.b;
                e eVar = (e) this.c;
                y8e y8eVar = (y8e) this.d;
                if (jxbVar != null) {
                    pm.h3(new w8a(hbaVar, jxbVar, eVar, y8eVar, (byte) 0));
                    break;
                } else {
                    hbaVar.getMessagesController().d4((g8d) tLObject, false);
                    break;
                }
            case 14:
                pm.h3(new m9a((hba) this.b, (String) this.c, (List) this.d, c == true ? 1 : 0));
                break;
            case 15:
                SessionsActivity sessionsActivity = (SessionsActivity) this.b;
                bf bfVar2 = (bf) this.c;
                ykb ykbVar = (ykb) this.d;
                sessionsActivity.getClass();
                pm.h3(new pu8((Object) sessionsActivity, (Object) bfVar2, (Object) jxbVar, (Object) ykbVar, (byte) 21));
                break;
            case 16:
                SessionsActivity sessionsActivity2 = (SessionsActivity) this.b;
                bf bfVar3 = (bf) this.c;
                ncd ncdVar = (ncd) this.d;
                sessionsActivity2.getClass();
                pm.h3(new pu8((Object) sessionsActivity2, (Object) bfVar3, (Object) jxbVar, (Object) ncdVar, (byte) 20));
                break;
            case 17:
                pm.h3(new pu8(tLObject, (boolean[]) this.b, (ev0) this.c, (t8d) this.d));
                break;
            case 18:
                Utilities.d.b(new li7((joa) this.b, tLObject, jxbVar, (HashSet) this.c, (lea) this.d, (byte) 27));
                break;
            case 19:
                zxa zxaVar = (zxa) this.b;
                t11 t11Var = (t11) this.c;
                nxc nxcVar = (nxc) this.d;
                if (!(tLObject instanceof g8d)) {
                    if (jxbVar != null) {
                        if (!jxbVar.text.startsWith("STARGIFT_RESELL_TOO_EARLY_")) {
                            pm.h3(new lea(zxaVar, t11Var, jxbVar));
                            break;
                        } else {
                            pm.h3(new nx9(zxaVar, t11Var, Long.parseLong(jxbVar.text.substring(26)), (byte) 2));
                            break;
                        }
                    }
                } else {
                    gg7.w1(zxaVar.a).d4((g8d) tLObject, false);
                    pm.h3(new lea((Object) zxaVar, (Object) t11Var, (Object) nxcVar, (byte) 14));
                    break;
                }
                break;
            case 20:
                zxa zxaVar2 = (zxa) this.b;
                hdc hdcVar = (hdc) this.c;
                bf bfVar4 = (bf) this.d;
                if (tLObject instanceof pnd) {
                    pnd pndVar = (pnd) tLObject;
                    gg7.w1(zxaVar2.a).o4(pndVar.users, false);
                    gg7.w1(zxaVar2.a).h4(pndVar.chats, false);
                    int i = 0;
                    while (true) {
                        if (i < pndVar.messages.size()) {
                            fac facVar = pndVar.messages.get(i);
                            if (facVar == null || (facVar instanceof uhc) || facVar.id != hdcVar.upgrade_msg_id) {
                                i++;
                            } else {
                                z77Var = new z77(zxaVar2.a, facVar, false, false);
                                z77Var.b6();
                            }
                        }
                    }
                }
                if (z77Var == null) {
                    pm.h3(new ee(bfVar4, (byte) 7));
                    break;
                } else {
                    pm.h3(new lea((Object) zxaVar2, (Object) bfVar4, (Object) z77Var, (byte) 12));
                    break;
                }
            case 21:
                pm.h3(new cva(this.b, (Object) tLObject, this.d, this.c, (byte) 0));
                break;
            case 22:
                pm.h3(new li7((l0b) this.b, jxbVar, (ye2) this.c, tLObject, (u2c) this.d, (byte) 29));
                break;
            case 23:
                pm.h3(new iza((l0b) this.b, jxbVar, (rjf) this.c, tLObject, (u2c) this.d));
                break;
            case 24:
                pm.h3(new li7((l0b) this.b, jxbVar, (ly4) this.c, tLObject, (u2c) this.d, (byte) 28));
                break;
            case 25:
                x3b x3bVar = (x3b) this.b;
                String str3 = (String) this.c;
                qy qyVar = (qy) this.d;
                if (tLObject instanceof hzc) {
                    try {
                        JSONObject jSONObject = new JSONObject(((hzc) tLObject).json.data);
                        g4b g4bVar = x3bVar.r;
                        ll1Var = t4b.m0(jSONObject, g4bVar.i, g4bVar == x3bVar.x.x);
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                } else if (tLObject instanceof jzc) {
                    Toast.makeText(x3bVar.getContext(), ((jzc) tLObject).error, 1).show();
                }
                pm.h3(new cva((Object) x3bVar, (Object) ll1Var, str3, (Object) qyVar, (byte) 5));
                break;
            case 26:
                pm.h3(new iza((l7b) this.b, (String) this.c, jxbVar, tLObject, (TextView) this.d));
                break;
            case 27:
                pm.h3(new iza((ncb) this.b, (bf) this.c, tLObject, (bke) this.d, jxbVar, (byte) 7));
                break;
            case 28:
                pm.h3(new iza((ae) this.b, tLObject, (t8d) this.c, (elb) this.d, jxbVar, (byte) 8));
                break;
            default:
                pm.h3(new cva(tLObject, this.b, this.c, this.d, (byte) 15));
                break;
        }
    }

    public /* synthetic */ z78(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
