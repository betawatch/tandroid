// default package

import org.telegram.messenger.voip.Instance;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class wy9 implements Instance.OnStateUpdatedListener {
    public final /* synthetic */ yy9 a;

    public wy9(yy9 yy9Var) {
        this.a = yy9Var;
    }

    @Override // org.telegram.messenger.voip.Instance.OnStateUpdatedListener
    public final void onStateUpdated(int i, boolean z) {
        zf4.b("[LivePlayer] connectionState = " + i);
        yy9 yy9Var = this.a;
        boolean z2 = true;
        if (i != 3 && i != 1 && i != 2) {
            z2 = false;
        }
        if (yy9Var.G == z2) {
            return;
        }
        yy9Var.G = z2;
        bm.f3(new lg6(yy9Var, (byte) 3));
    }
}
