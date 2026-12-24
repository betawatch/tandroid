// default package

import java.util.Arrays;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_wallet_tonConnectClaimRequest;
import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xg5 implements kyc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ xg5(fh5 fh5Var, bh5 bh5Var, je5 je5Var, boolean z, ye5 ye5Var) {
        this.c = fh5Var;
        this.d = bh5Var;
        this.e = je5Var;
        this.b = z;
        this.f = ye5Var;
    }

    @Override // kyc
    public final void a(Object obj) {
        byte b = this.a;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        Object obj5 = this.c;
        switch (b) {
            case 0:
                final fh5 fh5Var = (fh5) obj5;
                final bh5 bh5Var = (bh5) obj4;
                final je5 je5Var = (je5) obj3;
                final ye5 ye5Var = (ye5) obj2;
                final byte[] bArr = (byte[]) obj;
                if (!fh5Var.i(bh5Var) && fh5Var.A(bh5Var)) {
                    TLMethod_wallet_tonConnectClaimRequest tLMethod_wallet_tonConnectClaimRequest = new TLMethod_wallet_tonConnectClaimRequest();
                    tLMethod_wallet_tonConnectClaimRequest.session_id = bh5Var.a.id;
                    tLMethod_wallet_tonConnectClaimRequest.msg_id = bh5Var.b;
                    tLMethod_wallet_tonConnectClaimRequest.app_request_id = bh5Var.d;
                    final boolean z = this.b;
                    tLMethod_wallet_tonConnectClaimRequest.declined = z;
                    tLMethod_wallet_tonConnectClaimRequest.challenge_answer = bArr;
                    fh5Var.f.sendRequestTyped(tLMethod_wallet_tonConnectClaimRequest, new oc((byte) 0), new dyc() { // from class: wg5
                        @Override // dyc
                        public final void a(Object obj6, Object obj7) {
                            int i;
                            String str;
                            fh5 fh5Var2 = fh5.this;
                            byte[] bArr2 = bArr;
                            bh5 bh5Var2 = bh5Var;
                            je5 je5Var2 = je5Var;
                            boolean z2 = z;
                            ye5 ye5Var2 = ye5Var;
                            TLRPC.Bool bool = (TLRPC.Bool) obj6;
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj7;
                            if (bArr2 != null) {
                                Arrays.fill(bArr2, (byte) 0);
                            }
                            if (tL_error == null) {
                                if (bool instanceof TLRPC.TL_boolTrue) {
                                    bh5Var2.o = true;
                                    if (z2 || bh5Var2.l >= 0) {
                                        if (z2) {
                                            i = j38.W4;
                                            str = "User declined the request";
                                        } else {
                                            i = bh5Var2.l;
                                            str = bh5Var2.j;
                                        }
                                        fh5Var2.y(bh5Var2, ye5Var2, null, i, str, je5Var2);
                                        return;
                                    }
                                    if ("disconnect".equals(bh5Var2.e)) {
                                        fh5Var2.y(bh5Var2, ye5Var2, new JSONObject(), -1, null, je5Var2);
                                        return;
                                    }
                                    if ("signData".equals(bh5Var2.e)) {
                                        if (!fh5Var2.A(bh5Var2) || fh5Var2.i(bh5Var2)) {
                                            fh5Var2.y(bh5Var2, ye5Var2, null, 0, "Request expired or wallet changed", je5Var2);
                                            return;
                                        } else {
                                            Utilities.e.b(new dr1(fh5Var2, ye5Var2, bh5Var2, je5Var2, (byte) 24));
                                            return;
                                        }
                                    }
                                    if (!"signMessage".equals(bh5Var2.e)) {
                                        fh5Var2.B(bh5Var2, ye5Var2, je5Var2);
                                        return;
                                    }
                                    WalletEngine2 walletEngine2 = fh5Var2.b.b;
                                    if (walletEngine2 == null || !fh5Var2.A(bh5Var2) || fh5Var2.i(bh5Var2)) {
                                        fh5Var2.y(bh5Var2, ye5Var2, null, 0, "Wallet unavailable or request expired", je5Var2);
                                        return;
                                    }
                                    walletEngine2.signMessage(ye5Var2, bh5Var2.f, "ton-connect:" + bh5Var2.a.id + ":" + bh5Var2.b, new jx0(fh5Var2, bh5Var2, ye5Var2, je5Var2, (byte) 8));
                                    return;
                                }
                            } else if ("TONCONNECT_REQUEST_ALREADY_CLAIMED".equals(tL_error.text) || "TONCONNECT_REQUEST_EXPIRED".equals(tL_error.text) || "TONCONNECT_REQUEST_NOT_FOUND".equals(tL_error.text)) {
                                bh5Var2.n = true;
                            }
                            je5Var2.a(fh5.z(tL_error, "claimRequest"));
                        }
                    });
                    break;
                } else {
                    if (bArr != null) {
                        Arrays.fill(bArr, (byte) 0);
                    }
                    je5Var.a("Request expired or wallet changed");
                    break;
                }
            default:
                meb mebVar = (meb) obj5;
                l31 l31Var = (l31) obj4;
                Runnable runnable = (Runnable) obj3;
                ef efVar = (ef) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    l31Var.c(false);
                    efVar.dismiss();
                    runnable.run();
                    break;
                } else {
                    hwc h = hwc.h(mebVar.a);
                    h.y = null;
                    h.u(false);
                    mebVar.Z1(this.b, l31Var, runnable);
                    break;
                }
        }
    }

    public /* synthetic */ xg5(meb mebVar, boolean z, l31 l31Var, Runnable runnable, ef efVar) {
        this.c = mebVar;
        this.b = z;
        this.d = l31Var;
        this.e = runnable;
        this.f = efVar;
    }
}
