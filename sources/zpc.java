// default package

import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zpc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TwoStepVerificationActivity b;

    public /* synthetic */ zpc(TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = twoStepVerificationActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        EditTextBoldCursor editTextBoldCursor;
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.b;
        switch (b) {
            case 0:
                twoStepVerificationActivity.L0();
                break;
            default:
                if (!twoStepVerificationActivity.isFinishing() && !twoStepVerificationActivity.y && (editTextBoldCursor = twoStepVerificationActivity.r) != null && twoStepVerificationActivity.U >= 0) {
                    editTextBoldCursor.requestFocus();
                    cm.H3(twoStepVerificationActivity.r);
                    break;
                }
                break;
        }
    }
}
