// default package

import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class y85 extends PasscodeActivity {
    public final /* synthetic */ boolean[] X;
    public final /* synthetic */ cqc Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y85(boolean[] zArr, cqc cqcVar) {
        super(3);
        this.X = zArr;
        this.Y = cqcVar;
    }

    @Override // org.telegram.ui.PasscodeActivity, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.X[0]) {
            return;
        }
        this.Y.a("PASSCODE_FAILED");
    }
}
