// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class x4i {
    public static final Object a(i4a i4aVar, i4a i4aVar2, lx4 lx4Var) {
        Object vr2Var;
        Object C;
        try {
            k6f.a(2, lx4Var);
            vr2Var = lx4Var.invoke(i4aVar2, i4aVar);
        } catch (Throwable th) {
            vr2Var = new vr2(th, false);
        }
        sz2 sz2Var = sz2.a;
        if (vr2Var == sz2Var || (C = i4aVar.C(vr2Var)) == ogg.b) {
            return sz2Var;
        }
        if (C instanceof vr2) {
            throw ((vr2) C).a;
        }
        return ogg.a(C);
    }
}
