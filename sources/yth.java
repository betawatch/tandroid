// default package

import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class yth {
    public static i66 a() {
        h66 h66Var = (h66) do7.c().a(h66.class);
        bch bchVar = h66Var.b;
        bchVar.getClass();
        n3i n3iVar = h66Var.a;
        i66 i66Var = new i66(bchVar, n3iVar, (Executor) h66Var.c.a.get());
        zzf zzfVar = new zzf((byte) 23, false);
        zzfVar.d = i66Var.f;
        zia ziaVar = new zia((byte) 24, false);
        ziaVar.c = i66.i();
        zzfVar.e = new cuh(ziaVar);
        cz czVar = new cz(zzfVar, 1);
        Task task = n3iVar.e;
        zkg.a(1, new ue1(n3iVar, czVar, enh.c, task.isSuccessful() ? (String) task.getResult() : u96.c.a(n3iVar.g), (byte) 3));
        ((AtomicInteger) ((bch) i66Var.d.get()).b).incrementAndGet();
        return i66Var;
    }
}
