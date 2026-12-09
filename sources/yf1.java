// default package

import android.app.Activity;
import android.content.Context;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class yf1 extends cg1 {
    public final /* synthetic */ byte K = 1;
    public final /* synthetic */ gf9 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yf1(zf1 zf1Var, Activity activity, iwb iwbVar) {
        super(activity, iwbVar);
        this.L = zf1Var;
        this.a = true;
    }

    @Override // cg1
    public final String getUsernameEditable() {
        byte b = this.K;
        gf9 gf9Var = this.L;
        switch (b) {
            case 0:
                return ((zf1) gf9Var).c.r;
            default:
                n7 n7Var = ((rb2) gf9Var).c.j3.b;
                if (n7Var == null) {
                    return null;
                }
                return n7Var.getText().toString();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yf1(rb2 rb2Var, Context context, iwb iwbVar) {
        super(context, iwbVar);
        this.L = rb2Var;
    }
}
