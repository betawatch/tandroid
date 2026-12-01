// default package

import org.telegram.messenger.voip.Instance;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class vu9 implements Instance.OnStateUpdatedListener {
    public final /* synthetic */ xu9 a;

    public vu9(xu9 xu9Var) {
        this.a = xu9Var;
    }

    @Override // org.telegram.messenger.voip.Instance.OnStateUpdatedListener
    public final void onStateUpdated(int i, boolean z) {
        zd4.b("[LivePlayer] connectionState = " + i);
        xu9 xu9Var = this.a;
        boolean z2 = true;
        if (i != 3 && i != 1 && i != 2) {
            z2 = false;
        }
        if (xu9Var.G == z2) {
            return;
        }
        xu9Var.G = z2;
        gl.d3(new ad6(xu9Var, (byte) 3));
    }
}
