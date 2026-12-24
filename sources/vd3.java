// default package

import android.content.Context;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.FirebaseMessagingRegistrar;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class vd3 implements ct2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kb9 b;

    public /* synthetic */ vd3(kb9 kb9Var, byte b) {
        this.a = b;
        this.b = kb9Var;
    }

    @Override // ct2
    public final Object K(ko2 ko2Var) {
        FirebaseMessaging lambda$getComponents$0;
        byte b = this.a;
        kb9 kb9Var = this.b;
        switch (b) {
            case 0:
                return new xd3((Context) ko2Var.b(Context.class), ((dm4) ko2Var.b(dm4.class)).d(), ko2Var.F(nm5.class), ko2Var.d(fg3.class), (Executor) ko2Var.j(kb9Var));
            default:
                lambda$getComponents$0 = FirebaseMessagingRegistrar.lambda$getComponents$0(kb9Var, ko2Var);
                return lambda$getComponents$0;
        }
    }
}
