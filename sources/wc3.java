// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class wc3 implements dv4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wc3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006f  */
    @Override // dv4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Object obj, p13 p13Var) {
        vc3 vc3Var;
        int i;
        Object g;
        byte b = this.a;
        rde rdeVar = rde.a;
        l23 l23Var = l23.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                if (p13Var instanceof vc3) {
                    vc3Var = (vc3) p13Var;
                    int i2 = vc3Var.b;
                    if ((i2 & TLObject.FLAG_31) != 0) {
                        vc3Var.b = i2 - TLObject.FLAG_31;
                        Object obj3 = vc3Var.a;
                        i = vc3Var.b;
                        if (i != 0) {
                            q5h.b(obj3);
                            dv4 dv4Var = (dv4) obj2;
                            rjb rjbVar = (rjb) obj;
                            if (rjbVar instanceof nm9) {
                                throw ((nm9) rjbVar).b;
                            }
                            if (rjbVar instanceof hb3) {
                                Object obj4 = ((hb3) rjbVar).b;
                                vc3Var.b = 1;
                                return dv4Var.c(obj4, vc3Var) == l23Var ? l23Var : rdeVar;
                            }
                            if (!(rjbVar instanceof hq4 ? true : rjbVar instanceof xce)) {
                                throw new ku2();
                            }
                            dld.b("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                        } else {
                            if (i == 1) {
                                q5h.b(obj3);
                                return rdeVar;
                            }
                            dld.b("call to 'resume' before 'invoke' with coroutine");
                        }
                        return null;
                    }
                }
                vc3Var = new vc3(this, p13Var);
                Object obj32 = vc3Var.a;
                i = vc3Var.b;
                if (i != 0) {
                }
                return null;
            case 1:
                ld3 ld3Var = (ld3) obj2;
                return ((ld3Var.h.h() instanceof hq4) || (g = ld3Var.g(true, p13Var)) != l23Var) ? rdeVar : g;
            default:
                csa csaVar = (csa) obj;
                k2b k2bVar = (k2b) obj2;
                csaVar.getClass();
                k2bVar.h = csaVar;
                if (k2bVar.j) {
                    k2bVar.j = false;
                    k2bVar.b();
                }
                Object e = k2bVar.e(csaVar.a.a, h2b.a, p13Var);
                return e == l23Var ? e : rdeVar;
        }
    }
}
