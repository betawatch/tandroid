// default package

import android.content.DialogInterface;
import java.util.Arrays;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yu0 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ yu0(cw0 cw0Var, boolean[] zArr, aw0 aw0Var, String str) {
        this.a = (byte) 0;
        this.c = cw0Var;
        this.b = zArr;
        this.d = aw0Var;
        this.e = str;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        boolean[] zArr = this.b;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                cw0 cw0Var = (cw0) obj3;
                aw0 aw0Var = (aw0) obj2;
                String str = (String) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    cw0Var.u(aw0Var, "requested_chat_failed", cw0.x(str, "req_id"));
                    break;
                }
                break;
            case 1:
                TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr = (TL_wallet.inputTonConnectOauthSession[]) obj3;
                yx0[] yx0VarArr = (yx0[]) obj2;
                yx0[] yx0VarArr2 = (yx0[]) obj;
                zArr[0] = true;
                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession = inputtonconnectoauthsessionArr[0];
                if (inputtonconnectoauthsession != null) {
                    Arrays.fill(inputtonconnectoauthsession.challenge_answer, (byte) 0);
                    inputtonconnectoauthsessionArr[0] = null;
                }
                yx0 yx0Var = yx0VarArr[0];
                if (yx0Var != null) {
                    yx0Var.dismiss();
                    yx0VarArr[0] = null;
                }
                bv7.a = null;
                yx0 yx0Var2 = yx0VarArr2[0];
                if (yx0Var2 != null) {
                    yx0Var2.dismiss();
                    yx0VarArr2[0] = null;
                    break;
                }
                break;
            case 2:
                shc shcVar = (shc) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                lhc lhcVar = (lhc) obj;
                if (shcVar != null && !zArr[0]) {
                    shcVar.a(Boolean.FALSE);
                    if (!zArr2[0]) {
                        lhcVar.a("cancelled", 0L);
                        zArr2[0] = true;
                        break;
                    }
                }
                break;
            default:
                shc shcVar2 = (shc) obj3;
                boolean[] zArr3 = (boolean[]) obj2;
                shc shcVar3 = (shc) obj;
                if (shcVar2 != null && !zArr[0]) {
                    shcVar2.a(Boolean.FALSE);
                    if (!zArr3[0] && shcVar3 != null) {
                        shcVar3.a("cancelled");
                        zArr3[0] = true;
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ yu0(i2b i2bVar, shc shcVar, boolean[] zArr, boolean[] zArr2, Object obj, byte b) {
        this.a = b;
        this.c = shcVar;
        this.b = zArr;
        this.d = zArr2;
        this.e = obj;
    }

    public /* synthetic */ yu0(boolean[] zArr, TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr, yx0[] yx0VarArr, yx0[] yx0VarArr2) {
        this.a = (byte) 1;
        this.b = zArr;
        this.c = inputtonconnectoauthsessionArr;
        this.d = yx0VarArr;
        this.e = yx0VarArr2;
    }
}
