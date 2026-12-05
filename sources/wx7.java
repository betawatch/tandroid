// default package

import java.util.ListIterator;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class wx7 extends h36 implements tu4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ cy7 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wx7(cy7 cy7Var, byte b) {
        super(0);
        this.b = b;
        this.c = cy7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Object] */
    @Override // tu4
    public final Object invoke() {
        dt4 dt4Var;
        byte b = this.b;
        vgc vgcVar = vgc.a;
        cy7 cy7Var = this.c;
        switch (b) {
            case 0:
                cy7Var.a();
                break;
            case 1:
                dt4 dt4Var2 = cy7Var.c;
                if (dt4Var2 == null) {
                    xs xsVar = cy7Var.b;
                    ListIterator listIterator = xsVar.listIterator(xsVar.c);
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            dt4Var = listIterator.previous();
                            if (((dt4) dt4Var).a) {
                            }
                        } else {
                            dt4Var = 0;
                        }
                    }
                    dt4Var2 = dt4Var;
                }
                cy7Var.c = null;
                if (dt4Var2 != null) {
                    dt4Var2.a();
                    break;
                }
                break;
            default:
                cy7Var.a();
                break;
        }
        return vgcVar;
    }
}
