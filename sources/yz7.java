// default package

import java.util.ListIterator;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class yz7 extends o56 implements rv4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ e08 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yz7(e08 e08Var, byte b) {
        super(0);
        this.b = b;
        this.c = e08Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Object] */
    @Override // rv4
    public final Object invoke() {
        au4 au4Var;
        byte b = this.b;
        ojc ojcVar = ojc.a;
        e08 e08Var = this.c;
        switch (b) {
            case 0:
                e08Var.a();
                break;
            case 1:
                au4 au4Var2 = e08Var.c;
                if (au4Var2 == null) {
                    kt ktVar = e08Var.b;
                    ListIterator listIterator = ktVar.listIterator(ktVar.c);
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            au4Var = listIterator.previous();
                            if (((au4) au4Var).a) {
                            }
                        } else {
                            au4Var = 0;
                        }
                    }
                    au4Var2 = au4Var;
                }
                e08Var.c = null;
                if (au4Var2 != null) {
                    au4Var2.a();
                    break;
                }
                break;
            default:
                e08Var.a();
                break;
        }
        return ojcVar;
    }
}
