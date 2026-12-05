// default package

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.util.Base64;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class x58 implements f43 {
    public final /* synthetic */ vl6 a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ int c;

    public x58(vl6 vl6Var, Context context, int i) {
        this.a = vl6Var;
        this.b = context;
        this.c = i;
    }

    @Override // f43
    public final void a(Object obj) {
        qy4 qy4Var = (qy4) obj;
        boolean z = qy4Var instanceof ws7;
        vl6 vl6Var = this.a;
        if (z) {
            vl6Var.a(0L, null, "EMPTY");
            return;
        }
        if (qy4Var instanceof ny4) {
            vl6Var.a(0L, null, "CANCELLED");
        } else if (qy4Var instanceof ry4) {
            vl6Var.a(0L, null, "CANCELLED");
        } else if (qy4Var != null) {
            vl6Var.a(0L, null, qy4Var.getMessage());
        }
    }

    @Override // f43
    public final void onResult(Object obj) {
        final vl6 vl6Var = this.a;
        b43 b43Var = ((ty4) obj).a;
        TL_account.finishPasskeyLogin finishpasskeylogin = new TL_account.finishPasskeyLogin();
        finishpasskeylogin.credential = new TL_account.inputPasskeyCredentialPublicKey();
        try {
            JSONObject jSONObject = new JSONObject(((Bundle) b43Var.a).getString("androidx.credentials.BUNDLE_KEY_AUTHENTICATION_RESPONSE_JSON"));
            finishpasskeylogin.credential.id = jSONObject.getString("id");
            finishpasskeylogin.credential.raw_id = jSONObject.getString("rawId");
            JSONObject jSONObject2 = jSONObject.getJSONObject("response");
            TL_account.inputPasskeyResponseLogin inputpasskeyresponselogin = new TL_account.inputPasskeyResponseLogin();
            TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
            inputpasskeyresponselogin.client_data = tL_dataJSON;
            tL_dataJSON.data = new String(Base64.decode(jSONObject2.getString("clientDataJSON"), 8));
            inputpasskeyresponselogin.authenticator_data = Base64.decode(jSONObject2.getString("authenticatorData"), 8);
            inputpasskeyresponselogin.signature = Base64.decode(jSONObject2.getString("signature"), 8);
            String str = new String(Base64.decode(jSONObject2.getString("userHandle"), 8));
            inputpasskeyresponselogin.user_handle = str;
            int parseInt = Integer.parseInt(str.split(":")[0]);
            final long parseLong = Long.parseLong(inputpasskeyresponselogin.user_handle.split(":")[1]);
            finishpasskeylogin.credential.response = inputpasskeyresponselogin;
            qd qdVar = new qd(3, null, this.b);
            qdVar.q(500L);
            int i = this.c;
            if (parseInt != ConnectionsManager.getInstance(i).getCurrentDatacenterId()) {
                int currentDatacenterId = ConnectionsManager.getInstance(i).getCurrentDatacenterId();
                long currentAuthKeyId = ConnectionsManager.getInstance(i).getCurrentAuthKeyId();
                ConnectionsManager.getInstance(i).setDefaultDatacenterId(parseInt);
                finishpasskeylogin.flags |= 1;
                finishpasskeylogin.from_dc_id = currentDatacenterId;
                finishpasskeylogin.from_auth_key_id = currentAuthKeyId;
            }
            final int sendRequestTyped = ConnectionsManager.getInstance(i).sendRequestTyped(finishpasskeylogin, new qc((byte) 0), new az4(qdVar, vl6Var, parseLong, (byte) 4), parseInt, 72);
            final int i2 = this.c;
            qdVar.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: w58
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    ConnectionsManager.getInstance(i2).cancelRequest(sendRequestTyped, true);
                    vl6Var.a(Long.valueOf(parseLong), null, "CANCELLED");
                }
            });
        } catch (Exception e) {
            ef4.g(e, true);
            vl6Var.a(0L, null, e.getMessage());
        }
    }
}
