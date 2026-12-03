// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class z93 implements hp4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ z93(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006f  */
    @Override // hp4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Object obj, xy2 xy2Var) {
        y93 y93Var;
        int i;
        Object g;
        byte b = this.a;
        gfc gfcVar = gfc.a;
        tz2 tz2Var = tz2.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                if (xy2Var instanceof y93) {
                    y93Var = (y93) xy2Var;
                    int i2 = y93Var.b;
                    if ((i2 & TLObject.FLAG_31) != 0) {
                        y93Var.b = i2 - TLObject.FLAG_31;
                        Object obj3 = y93Var.a;
                        i = y93Var.b;
                        if (i != 0) {
                            j4f.b(obj3);
                            hp4 hp4Var = (hp4) obj2;
                            a6b a6bVar = (a6b) obj;
                            if (a6bVar instanceof ka9) {
                                throw ((ka9) a6bVar).b;
                            }
                            if (a6bVar instanceof k83) {
                                Object obj4 = ((k83) a6bVar).b;
                                y93Var.b = 1;
                                return hp4Var.c(obj4, y93Var) == tz2Var ? tz2Var : gfcVar;
                            }
                            if (!(a6bVar instanceof nk4 ? true : a6bVar instanceof oec)) {
                                throw new qr2();
                            }
                            knb.g("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                        } else {
                            if (i == 1) {
                                j4f.b(obj3);
                                return gfcVar;
                            }
                            knb.g("call to 'resume' before 'invoke' with coroutine");
                        }
                        return null;
                    }
                }
                y93Var = new y93(this, xy2Var);
                Object obj32 = y93Var.a;
                i = y93Var.b;
                if (i != 0) {
                }
                return null;
            case 1:
                oa3 oa3Var = (oa3) obj2;
                return ((oa3Var.h.s() instanceof nk4) || (g = oa3Var.g(true, xy2Var)) != tz2Var) ? gfcVar : g;
            default:
                bfa bfaVar = (bfa) obj;
                npa npaVar = (npa) obj2;
                bfaVar.getClass();
                npaVar.h = bfaVar;
                if (npaVar.j) {
                    npaVar.j = false;
                    npaVar.b();
                }
                Object e = npaVar.e(bfaVar.a.a, kpa.a, xy2Var);
                return e == tz2Var ? e : gfcVar;
        }
    }
}
