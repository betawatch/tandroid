// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class y93 implements gp4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ y93(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006f  */
    @Override // gp4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Object obj, wy2 wy2Var) {
        x93 x93Var;
        int i;
        Object g;
        byte b = this.a;
        gfc gfcVar = gfc.a;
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
                            k4f.b(obj3);
                            gp4 gp4Var = (gp4) obj2;
                            a6b a6bVar = (a6b) obj;
                            if (a6bVar instanceof ja9) {
                                throw ((ja9) a6bVar).b;
                            }
                            if (a6bVar instanceof j83) {
                                Object obj4 = ((j83) a6bVar).b;
                                x93Var.b = 1;
                                return gp4Var.c(obj4, x93Var) == sz2Var ? sz2Var : gfcVar;
                            }
                            if (!(a6bVar instanceof nk4 ? true : a6bVar instanceof oec)) {
                                throw new pr2();
                            }
                            knb.g("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                        } else {
                            if (i == 1) {
                                k4f.b(obj3);
                                return gfcVar;
                            }
                            knb.g("call to 'resume' before 'invoke' with coroutine");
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
                return ((na3Var.h.s() instanceof nk4) || (g = na3Var.g(true, wy2Var)) != sz2Var) ? gfcVar : g;
            default:
                bfa bfaVar = (bfa) obj;
                npa npaVar = (npa) obj2;
                bfaVar.getClass();
                npaVar.h = bfaVar;
                if (npaVar.j) {
                    npaVar.j = false;
                    npaVar.b();
                }
                Object e = npaVar.e(bfaVar.a.a, kpa.a, wy2Var);
                return e == sz2Var ? e : gfcVar;
        }
    }
}
