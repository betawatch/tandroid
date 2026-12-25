// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_account_getTmpPassword;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class z9b implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ ndb b;
    public final /* synthetic */ TLObject c;
    public final /* synthetic */ TwoStepVerificationActivity d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ TLRPC.TL_error f;

    public /* synthetic */ z9b(ndb ndbVar, TLObject tLObject, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, TLRPC.TL_error tL_error) {
        this.b = ndbVar;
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
        ndb ndbVar = this.b;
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
                    ConnectionsManager.getInstance(ndbVar.a).sendRequest(tLMethod_account_getTmpPassword, new s9b(ndbVar, twoStepVerificationActivity, z, (byte) 1));
                    break;
                } else {
                    if (twoStepVerificationActivity != null) {
                        twoStepVerificationActivity.B0();
                    }
                    b61.c0(tL_error != null ? tL_error.text : "NULL_ERROR");
                    break;
                }
            default:
                if (!(tLObject instanceof TL_account.tmpPassword)) {
                    ndbVar.P1(tL_error, twoStepVerificationActivity, z);
                    break;
                } else {
                    TL_account.tmpPassword tmppassword = (TL_account.tmpPassword) tLObject;
                    yuc.h(ndbVar.a).y = tmppassword;
                    yuc.h(ndbVar.a).u(false);
                    ndbVar.C1(tmppassword.tmp_password, twoStepVerificationActivity, z, null);
                    break;
                }
        }
    }

    public /* synthetic */ z9b(ndb ndbVar, TLRPC.TL_error tL_error, TwoStepVerificationActivity twoStepVerificationActivity, TLObject tLObject, boolean z) {
        this.b = ndbVar;
        this.f = tL_error;
        this.d = twoStepVerificationActivity;
        this.c = tLObject;
        this.e = z;
    }
}
