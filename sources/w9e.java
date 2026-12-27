// default package

import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w9e implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TwoStepVerificationActivity b;

    public /* synthetic */ w9e(TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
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
                    an.J3(twoStepVerificationActivity.r);
                    break;
                }
                break;
        }
    }
}
