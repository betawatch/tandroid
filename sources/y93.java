// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class y93 implements fp4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ y93(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006f  */
    @Override // fp4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Object obj, wy2 wy2Var) {
        x93 x93Var;
        int i;
        Object g;
        byte b = this.a;
        ffc ffcVar = ffc.a;
        sz2 sz2Var = sz2.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                if (wy2Var instanceof x93) {
                    x93Var = (x93) wy2Var;
                    int i2 = x93Var.b;
                    if ((i2 & TLObject.FLAG_31) != 0) {
                        x93Var.b = i2 - TLObject.FLAG_31;
                        Object obj3 = x93Var.a;
                        i = x93Var.b;
                        if (i != 0) {
                            j4f.b(obj3);
                            fp4 fp4Var = (fp4) obj2;
                            z5b z5bVar = (z5b) obj;
                            if (z5bVar instanceof ia9) {
                                throw ((ia9) z5bVar).b;
                            }
                            if (z5bVar instanceof j83) {
                                Object obj4 = ((j83) z5bVar).b;
                                x93Var.b = 1;
                                return fp4Var.c(obj4, x93Var) == sz2Var ? sz2Var : ffcVar;
                            }
                            if (!(z5bVar instanceof mk4 ? true : z5bVar instanceof nec)) {
                                throw new pr2();
                            }
                            jnb.g("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                        } else {
                            if (i == 1) {
                                j4f.b(obj3);
                                return ffcVar;
                            }
                            jnb.g("call to 'resume' before 'invoke' with coroutine");
                        }
                        return null;
                    }
                }
                x93Var = new x93(this, wy2Var);
                Object obj32 = x93Var.a;
                i = x93Var.b;
                if (i != 0) {
                }
                return null;
            case 1:
                na3 na3Var = (na3) obj2;
                return ((na3Var.h.s() instanceof mk4) || (g = na3Var.g(true, wy2Var)) != sz2Var) ? ffcVar : g;
            default:
                afa afaVar = (afa) obj;
                mpa mpaVar = (mpa) obj2;
                afaVar.getClass();
                mpaVar.h = afaVar;
                if (mpaVar.j) {
                    mpaVar.j = false;
                    mpaVar.b();
                }
                Object e = mpaVar.e(afaVar.a.a, jpa.a, wy2Var);
                return e == sz2Var ? e : ffcVar;
        }
    }
}
