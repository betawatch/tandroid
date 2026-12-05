// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class y93 implements pp4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ y93(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006f  */
    @Override // pp4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Object obj, wy2 wy2Var) {
        x93 x93Var;
        int i;
        Object g;
        byte b = this.a;
        vgc vgcVar = vgc.a;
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
                            e6f.b(obj3);
                            pp4 pp4Var = (pp4) obj2;
                            o7b o7bVar = (o7b) obj;
                            if (o7bVar instanceof rb9) {
                                throw ((rb9) o7bVar).b;
                            }
                            if (o7bVar instanceof j83) {
                                Object obj4 = ((j83) o7bVar).b;
                                x93Var.b = 1;
                                return pp4Var.c(obj4, x93Var) == sz2Var ? sz2Var : vgcVar;
                            }
                            if (!(o7bVar instanceof yk4 ? true : o7bVar instanceof dgc)) {
                                throw new qr2();
                            }
                            xob.c("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                        } else {
                            if (i == 1) {
                                e6f.b(obj3);
                                return vgcVar;
                            }
                            xob.c("call to 'resume' before 'invoke' with coroutine");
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
                return ((na3Var.h.w() instanceof yk4) || (g = na3Var.g(true, wy2Var)) != sz2Var) ? vgcVar : g;
            default:
                iga igaVar = (iga) obj;
                uqa uqaVar = (uqa) obj2;
                igaVar.getClass();
                uqaVar.h = igaVar;
                if (uqaVar.j) {
                    uqaVar.j = false;
                    uqaVar.b();
                }
                Object e = uqaVar.e(igaVar.a.a, rqa.a, wy2Var);
                return e == sz2Var ? e : vgcVar;
        }
    }
}
