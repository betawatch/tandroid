// default package

import android.app.Activity;
import android.content.Context;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class wf1 extends ag1 {
    public final /* synthetic */ byte K = 1;
    public final /* synthetic */ xe9 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wf1(xf1 xf1Var, Activity activity, ewb ewbVar) {
        super(activity, ewbVar);
        this.L = xf1Var;
        this.a = true;
    }

    @Override // ag1
    public final String getUsernameEditable() {
        byte b = this.K;
        xe9 xe9Var = this.L;
        switch (b) {
            case 0:
                return ((xf1) xe9Var).c.r;
            default:
                n7 n7Var = ((pb2) xe9Var).c.j3.b;
                if (n7Var == null) {
                    return null;
                }
                return n7Var.getText().toString();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wf1(pb2 pb2Var, Context context, ewb ewbVar) {
        super(context, ewbVar);
        this.L = pb2Var;
    }
}
