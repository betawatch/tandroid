// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class z93 implements fr4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ z93(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006f  */
    @Override // fr4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Object obj, uy2 uy2Var) {
        y93 y93Var;
        int i;
        Object g;
        byte b = this.a;
        j4f j4fVar = j4f.a;
        qz2 qz2Var = qz2.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                if (uy2Var instanceof y93) {
                    y93Var = (y93) uy2Var;
                    int i2 = y93Var.b;
                    if ((i2 & TLObject.FLAG_31) != 0) {
                        y93Var.b = i2 - TLObject.FLAG_31;
                        Object obj3 = y93Var.a;
                        i = y93Var.b;
                        if (i != 0) {
                            gwh.b(obj3);
                            fr4 fr4Var = (fr4) obj2;
                            n8b n8bVar = (n8b) obj;
                            if (n8bVar instanceof md9) {
                                throw ((md9) n8bVar).b;
                            }
                            if (n8bVar instanceof k83) {
                                Object obj4 = ((k83) n8bVar).b;
                                y93Var.b = 1;
                                return fr4Var.c(obj4, y93Var) == qz2Var ? qz2Var : j4fVar;
                            }
                            if (!(n8bVar instanceof nm4 ? true : n8bVar instanceof p3f)) {
                                throw new vr2();
                            }
                            vce.b("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                        } else {
                            if (i == 1) {
                                gwh.b(obj3);
                                return j4fVar;
                            }
                            vce.b("call to 'resume' before 'invoke' with coroutine");
                        }
                        return null;
                    }
                }
                y93Var = new y93(this, uy2Var);
                Object obj32 = y93Var.a;
                i = y93Var.b;
                if (i != 0) {
                }
                return null;
            case 1:
                oa3 oa3Var = (oa3) obj2;
                return ((oa3Var.h.j() instanceof nm4) || (g = oa3Var.g(true, uy2Var)) != qz2Var) ? j4fVar : g;
            default:
                uha uhaVar = (uha) obj;
                mra mraVar = (mra) obj2;
                uhaVar.getClass();
                mraVar.h = uhaVar;
                if (mraVar.j) {
                    mraVar.j = false;
                    mraVar.b();
                }
                Object e = mraVar.e(uhaVar.a.a, jra.a, uy2Var);
                return e == qz2Var ? e : j4fVar;
        }
    }
}
