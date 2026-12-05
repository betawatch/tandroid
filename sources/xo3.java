// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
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
                zn3 zn3Var = new zn3(dbc.A0(dbc.F0(str, null, null)), 0L, null, false);
                zn3Var.e = str;
                zn3Var.f = R.drawable.outline_ai_translate2;
                dp3Var.c(zn3Var);
                break;
        }
    }
}
