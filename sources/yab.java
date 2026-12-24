// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_account_getTmpPassword;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class yab implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ meb b;
    public final /* synthetic */ TLObject c;
    public final /* synthetic */ TwoStepVerificationActivity d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ TLRPC.TL_error f;

    public /* synthetic */ yab(meb mebVar, TLObject tLObject, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, TLRPC.TL_error tL_error) {
        this.b = mebVar;
        this.c = tLObject;
        this.d = twoStepVerificationActivity;
        this.e = z;
        this.f = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.f;
        boolean z = this.e;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        TLObject tLObject = this.c;
        meb mebVar = this.b;
        switch (b) {
            case 0:
                if (tL_error == null && twoStepVerificationActivity != null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    twoStepVerificationActivity.H = password;
                    TwoStepVerificationActivity.m0(password);
                    TLRPC.TL_inputCheckPasswordSRP l0 = twoStepVerificationActivity.l0();
                    TLMethod_account_getTmpPassword tLMethod_account_getTmpPassword = new TLMethod_account_getTmpPassword();
                    tLMethod_account_getTmpPassword.password = l0;
                    tLMethod_account_getTmpPassword.period = 600;
                    ConnectionsManager.getInstance(mebVar.a).sendRequest(tLMethod_account_getTmpPassword, new rab(mebVar, twoStepVerificationActivity, z, (byte) 1));
                    break;
                } else {
                    if (twoStepVerificationActivity != null) {
                        twoStepVerificationActivity.B0();
                    }
                    d61.c0(tL_error != null ? tL_error.text : "NULL_ERROR");
                    break;
                }
            default:
                if (!(tLObject instanceof TL_account.tmpPassword)) {
                    mebVar.P1(tL_error, twoStepVerificationActivity, z);
                    break;
                } else {
                    TL_account.tmpPassword tmppassword = (TL_account.tmpPassword) tLObject;
                    hwc.h(mebVar.a).y = tmppassword;
                    hwc.h(mebVar.a).u(false);
                    mebVar.C1(tmppassword.tmp_password, twoStepVerificationActivity, z, null);
                    break;
                }
        }
    }

    public /* synthetic */ yab(meb mebVar, TLRPC.TL_error tL_error, TwoStepVerificationActivity twoStepVerificationActivity, TLObject tLObject, boolean z) {
        this.b = mebVar;
        this.f = tL_error;
        this.d = twoStepVerificationActivity;
        this.c = tLObject;
        this.e = z;
    }
}
