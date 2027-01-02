// default package

import org.telegram.messenger.voip.Instance;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class yp9 implements Instance.OnStateUpdatedListener {
    public final /* synthetic */ zp9 a;

    public yp9(zp9 zp9Var) {
        this.a = zp9Var;
    }

    @Override // org.telegram.messenger.voip.Instance.OnStateUpdatedListener
    public final void onStateUpdated(int i, boolean z) {
        xc4.b("[LivePlayer] connectionState = " + i);
        zp9 zp9Var = this.a;
        boolean z2 = true;
        if (i != 3 && i != 1 && i != 2) {
            z2 = false;
        }
        if (zp9Var.J == z2) {
            return;
        }
        zp9Var.J = z2;
        pm.h3(new eb6(zp9Var, (byte) 3));
    }
}
