// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class x76 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yv1 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ bxb d;

    public /* synthetic */ x76(yv1 yv1Var, long j, bxb bxbVar, byte b) {
        this.a = b;
        this.b = yv1Var;
        this.c = j;
        this.d = bxbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bxb bxbVar = this.d;
        long j = this.c;
        yv1 yv1Var = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.I1;
                v41.b0(yv1Var).I(R.raw.stars_send, fj6.M0(2131744414, null), nm.X2(fj6.G((int) j, "StarsSubscriptionCompletedText", bxbVar.title))).k(true);
                break;
            default:
                v41.b0(yv1Var).I(R.raw.stars_send, fj6.M0(2131744414, null), nm.X2(fj6.G((int) j, "StarsSubscriptionCompletedText", bxbVar.title))).k(true);
                break;
        }
    }
}
