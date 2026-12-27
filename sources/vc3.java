// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class vc3 implements cv4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ vc3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006f  */
    @Override // cv4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Object obj, o13 o13Var) {
        uc3 uc3Var;
        int i;
        Object g;
        byte b = this.a;
        fce fceVar = fce.a;
        k23 k23Var = k23.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                if (o13Var instanceof uc3) {
                    uc3Var = (uc3) o13Var;
                    int i2 = uc3Var.b;
                    if ((i2 & TLObject.FLAG_31) != 0) {
                        uc3Var.b = i2 - TLObject.FLAG_31;
                        Object obj3 = uc3Var.a;
                        i = uc3Var.b;
                        if (i != 0) {
                            c4h.b(obj3);
                            cv4 cv4Var = (cv4) obj2;
                            sib sibVar = (sib) obj;
                            if (sibVar instanceof ol9) {
                                throw ((ol9) sibVar).b;
                            }
                            if (sibVar instanceof gb3) {
                                Object obj4 = ((gb3) sibVar).b;
                                uc3Var.b = 1;
                                return cv4Var.c(obj4, uc3Var) == k23Var ? k23Var : fceVar;
                            }
                            if (!(sibVar instanceof gq4 ? true : sibVar instanceof lbe)) {
                                throw new ju2();
                            }
                            ujd.b("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                        } else {
                            if (i == 1) {
                                c4h.b(obj3);
                                return fceVar;
                            }
                            ujd.b("call to 'resume' before 'invoke' with coroutine");
                        }
                        return null;
                    }
                }
                uc3Var = new uc3(this, o13Var);
                Object obj32 = uc3Var.a;
                i = uc3Var.b;
                if (i != 0) {
                }
                return null;
            case 1:
                kd3 kd3Var = (kd3) obj2;
                return ((kd3Var.h.h() instanceof gq4) || (g = kd3Var.g(true, o13Var)) != k23Var) ? fceVar : g;
            default:
                dra draVar = (dra) obj;
                l1b l1bVar = (l1b) obj2;
                draVar.getClass();
                l1bVar.h = draVar;
                if (l1bVar.j) {
                    l1bVar.j = false;
                    l1bVar.b();
                }
                Object e = l1bVar.e(draVar.a.a, i1b.a, o13Var);
                return e == k23Var ? e : fceVar;
        }
    }
}
