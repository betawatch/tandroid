// default package

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class wp7 {
    public final WeakReference a;
    public final Executor b;
    public final /* synthetic */ vx2 c;

    public wp7(vx2 vx2Var, jc3 jc3Var, Executor executor) {
        this.c = vx2Var;
        this.a = new WeakReference(jc3Var);
        this.b = executor;
    }
}
