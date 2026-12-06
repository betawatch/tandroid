// default package

import android.content.Context;
import android.util.Base64;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class yo1 implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ yo1(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    @Override // fkc
    public final void a(Object obj, Object obj2) {
        e S;
        byte b = this.a;
        byte b2 = 8;
        TLRPC.Updates updates = null;
        int i = this.b;
        byte b3 = 1;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                gw1 gw1Var = (gw1) obj4;
                gw1Var.getClass();
                ul.e3(new hc7((Object) gw1Var, this.b, obj, obj2, obj3, (byte) 8));
                break;
            case 1:
                LaunchActivity launchActivity = (LaunchActivity) obj4;
                uh5 uh5Var = (uh5) obj3;
                TLRPC.ChatInviteJoinResult chatInviteJoinResult = (TLRPC.ChatInviteJoinResult) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                String str = LaunchActivity.C1;
                if (chatInviteJoinResult instanceof TLRPC.TL_chatInviteJoinResultOk) {
                    updates = ((TLRPC.TL_chatInviteJoinResultOk) chatInviteJoinResult).updates;
                    qh7.s1(launchActivity.P).Z3(updates, false);
                } else if (chatInviteJoinResult instanceof TLRPC.TL_chatInviteJoinResultWebView) {
                    ul.e3(new uh5(launchActivity, (TLRPC.TL_chatInviteJoinResultWebView) chatInviteJoinResult, (byte) 20));
                }
                ul.e3(new hc7((Object) launchActivity, (Object) uh5Var, (Object) tL_error, (Object) updates, this.b, (byte) 18));
                break;
            case 2:
                PasskeysActivity passkeysActivity = (PasskeysActivity) obj4;
                TL_account.Passkey passkey = (TL_account.Passkey) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                ArrayList arrayList = passkeysActivity.b;
                if (((TLRPC.Bool) obj) instanceof TLRPC.TL_boolFalse) {
                    h41.b0(passkeysActivity).f0("FALSE", false);
                    arrayList.add(Utilities.j(i, arrayList.size(), 0), passkey);
                    passkeysActivity.a.h3.O(true);
                    break;
                } else if (tL_error2 != null) {
                    h41.b0(passkeysActivity).g0(tL_error2, false);
                    arrayList.add(Utilities.j(i, arrayList.size(), 0), passkey);
                    passkeysActivity.a.h3.O(true);
                    break;
                }
                break;
            case 3:
                fkc fkcVar = (fkc) obj4;
                Context context = (Context) obj3;
                f33 f33Var = (f33) obj;
                Throwable th = (Throwable) obj2;
                if ((th instanceof v23) || (th instanceof z23)) {
                    ul.e3(new f65(fkcVar, b3));
                    break;
                } else if (th instanceof a33) {
                    ul.e3(new f65(fkcVar, (byte) 2));
                    break;
                } else {
                    byte b4 = 3;
                    if (th != null) {
                        if4.g(th, true);
                        ul.e3(new b58(fkcVar, th, b4));
                        break;
                    } else {
                        TL_account.registerPasskey registerpasskey = new TL_account.registerPasskey();
                        try {
                            JSONObject jSONObject = new JSONObject(f33Var.a.getString("androidx.credentials.BUNDLE_KEY_REGISTRATION_RESPONSE_JSON"));
                            TL_account.inputPasskeyCredentialPublicKey inputpasskeycredentialpublickey = new TL_account.inputPasskeyCredentialPublicKey();
                            registerpasskey.credential = inputpasskeycredentialpublickey;
                            inputpasskeycredentialpublickey.id = jSONObject.getString("id");
                            registerpasskey.credential.raw_id = jSONObject.getString("rawId");
                            JSONObject jSONObject2 = jSONObject.getJSONObject("response");
                            TL_account.inputPasskeyResponseRegister inputpasskeyresponseregister = new TL_account.inputPasskeyResponseRegister();
                            TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                            inputpasskeyresponseregister.client_data = tL_dataJSON;
                            tL_dataJSON.data = new String(Base64.decode(jSONObject2.getString("clientDataJSON"), 8));
                            inputpasskeyresponseregister.attestation_object = Base64.decode(jSONObject2.getString("attestationObject"), 8);
                            StringBuilder sb = new StringBuilder();
                            sb.append("AAGUID: ");
                            byte[] copyOfRange = Arrays.copyOfRange(inputpasskeyresponseregister.attestation_object, 67, 83);
                            StringBuilder sb2 = new StringBuilder(copyOfRange.length << 1);
                            for (byte b5 : copyOfRange) {
                                sb2.append(String.format("%02x", Byte.valueOf(b5)));
                            }
                            sb.append(sb2.toString());
                            if4.b(sb.toString());
                            registerpasskey.credential.response = inputpasskeyresponseregister;
                            ul.e3(new l86((Object) context, this.b, (Object) registerpasskey, (Object) fkcVar, (byte) 19));
                            break;
                        } catch (Exception e) {
                            if4.g(e, true);
                            ul.e3(new g65(fkcVar, e, (byte) 3));
                            return;
                        }
                    }
                }
                break;
            case 4:
                mkc mkcVar = (mkc) obj3;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                HashSet hashSet = ((tcc) obj4).H;
                if (tL_textWithEntities != null) {
                    hashSet.remove(Integer.valueOf(i));
                    mkcVar.a(tL_textWithEntities);
                    break;
                } else if (tL_error3 != null) {
                    if ("SUMMARY_FLOOD_PREMIUM".equalsIgnoreCase(tL_error3.text) && (S = LaunchActivity.S()) != null) {
                        z31 K = h41.b0(S).K(R.raw.star_premium_2, fg6.M0(2131743926, null), fg6.M0(2131743925, null), new ez8(S, b2));
                        K.j = 5000;
                        K.k(true);
                    }
                    hashSet.remove(Integer.valueOf(i));
                    mkcVar.a(null);
                    break;
                }
                break;
            default:
                a1d a1dVar = (a1d) obj4;
                TL_wallet.card cardVar = (TL_wallet.card) obj3;
                TL_wallet.card cardVar2 = (TL_wallet.card) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                a1dVar.g1 = 0;
                if (cardVar2 != null) {
                    a1d.g0(i, cardVar2);
                    if (!a1dVar.b1) {
                        if (a1dVar.e1) {
                            a1dVar.c1 = cardVar2;
                            a1dVar.d1 = a1d.U(cardVar2);
                            a1dVar.R();
                            break;
                        } else {
                            a1dVar.d(cardVar2);
                            break;
                        }
                    }
                } else {
                    if (cardVar != null) {
                        a1d.g0(i, cardVar);
                    }
                    if (!a1dVar.b1) {
                        if (tL_error4 != null) {
                            h41.b0(a1dVar.a).g0(tL_error4, false);
                            if ("WALLET_NFT_NOT_OWNED".equals(tL_error4.text)) {
                                a1dVar.E1 = true;
                                c.D(i).B().d();
                            }
                        }
                        a1dVar.e1 = false;
                        TL_wallet.card cardVar3 = a1dVar.c1;
                        if (cardVar3 != null) {
                            a1dVar.d(cardVar3);
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ yo1(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
