// default package

import java.util.ListIterator;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class xz7 extends n56 implements qv4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ d08 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xz7(d08 d08Var, byte b) {
        super(0);
        this.b = b;
        this.c = d08Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Object] */
    @Override // qv4
    public final Object invoke() {
        zt4 zt4Var;
        byte b = this.b;
        mjc mjcVar = mjc.a;
        d08 d08Var = this.c;
        switch (b) {
            case 0:
                d08Var.a();
                break;
            case 1:
                zt4 zt4Var2 = d08Var.c;
                if (zt4Var2 == null) {
                    kt ktVar = d08Var.b;
                    ListIterator listIterator = ktVar.listIterator(ktVar.c);
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            zt4Var = listIterator.previous();
                            if (((zt4) zt4Var).a) {
                            }
                        } else {
                            zt4Var = 0;
                        }
                    }
                    zt4Var2 = zt4Var;
                }
                d08Var.c = null;
                if (zt4Var2 != null) {
                    zt4Var2.a();
                    break;
                }
                break;
            default:
                d08Var.a();
                break;
        }
        return mjcVar;
    }
}
