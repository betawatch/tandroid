// default package

import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yjc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TwoStepVerificationActivity b;

    public /* synthetic */ yjc(TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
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
                twoStepVerificationActivity.E0();
                break;
            default:
                if (!twoStepVerificationActivity.isFinishing() && !twoStepVerificationActivity.y && (editTextBoldCursor = twoStepVerificationActivity.r) != null && twoStepVerificationActivity.R >= 0) {
                    editTextBoldCursor.requestFocus();
                    bm.I3(twoStepVerificationActivity.r);
                    break;
                }
                break;
        }
    }
}
