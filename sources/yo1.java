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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yo1 implements smc {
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

    @Override // smc
    public final void a(Object obj, Object obj2) {
        e S;
        byte b = this.a;
        TLRPC.Updates updates = null;
        int i = this.b;
        byte b2 = 1;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                gw1 gw1Var = (gw1) obj4;
                gw1Var.getClass();
                bm.f3(new be7((Object) gw1Var, this.b, obj, obj2, obj3, (byte) 8));
                break;
            case 1:
                LaunchActivity launchActivity = (LaunchActivity) obj4;
                a86 a86Var = (a86) obj3;
                TLRPC.ChatInviteJoinResult chatInviteJoinResult = (TLRPC.ChatInviteJoinResult) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                String str = LaunchActivity.D1;
                if (chatInviteJoinResult instanceof TLRPC.TL_chatInviteJoinResultOk) {
                    updates = ((TLRPC.TL_chatInviteJoinResultOk) chatInviteJoinResult).updates;
                    mj7.s1(launchActivity.P).Z3(updates, false);
                } else if (chatInviteJoinResult instanceof TLRPC.TL_chatInviteJoinResultWebView) {
                    bm.f3(new sj5(launchActivity, (TLRPC.TL_chatInviteJoinResultWebView) chatInviteJoinResult, (byte) 22));
                }
                bm.f3(new be7((Object) launchActivity, (Object) a86Var, (Object) tL_error, (Object) updates, this.b, (byte) 19));
                break;
            case 2:
                PasskeysActivity passkeysActivity = (PasskeysActivity) obj4;
                TL_account.Passkey passkey = (TL_account.Passkey) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                ArrayList arrayList = passkeysActivity.b;
                if (((TLRPC.Bool) obj) instanceof TLRPC.TL_boolFalse) {
                    m41.b0(passkeysActivity).f0("FALSE", false);
                    arrayList.add(Utilities.j(i, arrayList.size(), 0), passkey);
                    passkeysActivity.a.h3.O(true);
                    break;
                } else if (tL_error2 != null) {
                    m41.b0(passkeysActivity).g0(tL_error2, false);
                    arrayList.add(Utilities.j(i, arrayList.size(), 0), passkey);
                    passkeysActivity.a.h3.O(true);
                    break;
                }
                break;
            case 3:
                smc smcVar = (smc) obj4;
                Context context = (Context) obj3;
                w33 w33Var = (w33) obj;
                Throwable th = (Throwable) obj2;
                if ((th instanceof m33) || (th instanceof q33)) {
                    bm.f3(new c85(smcVar, b2));
                    break;
                } else if (th instanceof r33) {
                    bm.f3(new c85(smcVar, (byte) 2));
                    break;
                } else if (th != null) {
                    cg4.g(th, true);
                    bm.f3(new h28(smcVar, th, (byte) 7));
                    break;
                } else {
                    TL_account.registerPasskey registerpasskey = new TL_account.registerPasskey();
                    try {
                        JSONObject jSONObject = new JSONObject(w33Var.a.getString("androidx.credentials.BUNDLE_KEY_REGISTRATION_RESPONSE_JSON"));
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
                        for (byte b3 : copyOfRange) {
                            sb2.append(String.format("%02x", Byte.valueOf(b3)));
                        }
                        sb.append(sb2.toString());
                        cg4.b(sb.toString());
                        registerpasskey.credential.response = inputpasskeyresponseregister;
                        bm.f3(new oa6((Object) context, this.b, (Object) registerpasskey, (Object) smcVar, (byte) 20));
                        break;
                    } catch (Exception e) {
                        cg4.g(e, true);
                        bm.f3(new d85(smcVar, e, (byte) 3));
                        return;
                    }
                }
                break;
            case 4:
                zmc zmcVar = (zmc) obj3;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                HashSet hashSet = ((jfc) obj4).H;
                if (tL_textWithEntities != null) {
                    hashSet.remove(Integer.valueOf(i));
                    zmcVar.a(tL_textWithEntities);
                    break;
                } else if (tL_error3 != null) {
                    if ("SUMMARY_FLOOD_PREMIUM".equalsIgnoreCase(tL_error3.text) && (S = LaunchActivity.S()) != null) {
                        e41 K = m41.b0(S).K(R.raw.star_premium_2, ii6.M0(2131743887, null), ii6.M0(2131743886, null), new i19(S, (byte) 9));
                        K.j = 5000;
                        K.k(true);
                    }
                    hashSet.remove(Integer.valueOf(i));
                    zmcVar.a(null);
                    break;
                }
                break;
            default:
                p3d p3dVar = (p3d) obj4;
                TL_wallet.card cardVar = (TL_wallet.card) obj3;
                TL_wallet.card cardVar2 = (TL_wallet.card) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                p3dVar.g1 = 0;
                if (cardVar2 != null) {
                    p3d.g0(i, cardVar2);
                    if (!p3dVar.b1) {
                        if (p3dVar.e1) {
                            p3dVar.c1 = cardVar2;
                            p3dVar.d1 = p3d.U(cardVar2);
                            p3dVar.R();
                            break;
                        } else {
                            p3dVar.d(cardVar2);
                            break;
                        }
                    }
                } else {
                    if (cardVar != null) {
                        p3d.g0(i, cardVar);
                    }
                    if (!p3dVar.b1) {
                        if (tL_error4 != null) {
                            m41.b0(p3dVar.a).g0(tL_error4, false);
                            if ("WALLET_NFT_NOT_OWNED".equals(tL_error4.text)) {
                                p3dVar.E1 = true;
                                c.D(i).B().d();
                            }
                        }
                        p3dVar.e1 = false;
                        TL_wallet.card cardVar3 = p3dVar.c1;
                        if (cardVar3 != null) {
                            p3dVar.d(cardVar3);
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
