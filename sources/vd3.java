// default package

import android.content.Context;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.FirebaseMessagingRegistrar;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class vd3 implements ps2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z89 b;

    public /* synthetic */ vd3(z89 z89Var, byte b) {
        this.a = b;
        this.b = z89Var;
    }

    @Override // ps2
    public final Object r0(un2 un2Var) {
        FirebaseMessaging lambda$getComponents$0;
        byte b = this.a;
        z89 z89Var = this.b;
        switch (b) {
            case 0:
                return new xd3((Context) un2Var.b(Context.class), ((dn4) un2Var.b(dn4.class)).d(), un2Var.K(dm5.class), un2Var.e(hg3.class), (Executor) un2Var.i(z89Var));
            default:
                lambda$getComponents$0 = FirebaseMessagingRegistrar.lambda$getComponents$0(z89Var, un2Var);
                return lambda$getComponents$0;
        }
    }
}
