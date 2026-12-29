// default package

import android.content.Context;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.FirebaseMessagingRegistrar;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class wd3 implements qs2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sa9 b;

    public /* synthetic */ wd3(sa9 sa9Var, byte b) {
        this.a = b;
        this.b = sa9Var;
    }

    @Override // qs2
    public final Object q0(vn2 vn2Var) {
        FirebaseMessaging lambda$getComponents$0;
        byte b = this.a;
        sa9 sa9Var = this.b;
        switch (b) {
            case 0:
                return new yd3((Context) vn2Var.b(Context.class), ((en4) vn2Var.b(en4.class)).d(), vn2Var.K(fm5.class), vn2Var.e(ig3.class), (Executor) vn2Var.i(sa9Var));
            default:
                lambda$getComponents$0 = FirebaseMessagingRegistrar.lambda$getComponents$0(sa9Var, vn2Var);
                return lambda$getComponents$0;
        }
    }
}
