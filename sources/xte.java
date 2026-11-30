// default package

import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class xte {
    public static k06 a() {
        j06 j06Var = (j06) rh7.c().a(j06.class);
        qde qdeVar = j06Var.b;
        qdeVar.getClass();
        g5f g5fVar = j06Var.a;
        k06 k06Var = new k06(qdeVar, g5fVar, (Executor) j06Var.c.a.get());
        hba hbaVar = new hba();
        hbaVar.c = k06Var.f;
        ewd ewdVar = new ewd((byte) 6);
        ewdVar.c = k06.e();
        hbaVar.d = new vve(ewdVar);
        qx qxVar = new qx(hbaVar, 1);
        Task task = g5fVar.e;
        mqb.c(1, new fd1(g5fVar, qxVar, xoe.c, task.isSuccessful() ? (String) task.getResult() : x36.c.a(g5fVar.g), (byte) 2));
        ((qde) k06Var.d.get()).b.incrementAndGet();
        return k06Var;
    }
}
