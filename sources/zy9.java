// default package

import org.telegram.messenger.voip.Instance;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class zy9 implements Instance.OnStateUpdatedListener {
    public final /* synthetic */ bz9 a;

    public zy9(bz9 bz9Var) {
        this.a = bz9Var;
    }

    @Override // org.telegram.messenger.voip.Instance.OnStateUpdatedListener
    public final void onStateUpdated(int i, boolean z) {
        bg4.b("[LivePlayer] connectionState = " + i);
        bz9 bz9Var = this.a;
        boolean z2 = true;
        if (i != 3 && i != 1 && i != 2) {
            z2 = false;
        }
        if (bz9Var.G == z2) {
            return;
        }
        bz9Var.G = z2;
        bm.f3(new ng6(bz9Var, (byte) 3));
    }
}
