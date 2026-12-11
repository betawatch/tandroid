// default package

import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class v75 extends PasscodeActivity {
    public final /* synthetic */ boolean[] X;
    public final /* synthetic */ xkc Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v75(boolean[] zArr, xkc xkcVar) {
        super(3);
        this.X = zArr;
        this.Y = xkcVar;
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
