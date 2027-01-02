// default package

import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ydf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TwoStepVerificationActivity b;

    public /* synthetic */ ydf(TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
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
                    pm.J3(twoStepVerificationActivity.r);
                    break;
                }
                break;
        }
    }
}
