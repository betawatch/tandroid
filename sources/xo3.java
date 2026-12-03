// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xo3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dp3 b;
    public final /* synthetic */ String c;

    public /* synthetic */ xo3(dp3 dp3Var, String str, byte b) {
        this.a = b;
        this.b = dp3Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        dp3 dp3Var = this.b;
        switch (b) {
            case 0:
                dp3Var.D(str);
                break;
            default:
                dp3Var.L = str;
                ao3 ao3Var = new ao3(p9c.z0(p9c.E0(str, null, null)), 0L, null, false);
                ao3Var.e = str;
                ao3Var.f = R.drawable.outline_ai_translate2;
                dp3Var.c(ao3Var);
                break;
        }
    }
}
