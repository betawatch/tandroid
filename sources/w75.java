// default package

import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class w75 extends PasscodeActivity {
    public final /* synthetic */ boolean[] X;
    public final /* synthetic */ glc Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w75(boolean[] zArr, glc glcVar) {
        super(3);
        this.X = zArr;
        this.Y = glcVar;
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
