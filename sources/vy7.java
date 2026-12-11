// default package

import java.util.ListIterator;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class vy7 extends p46 implements bv4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ bz7 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vy7(bz7 bz7Var, byte b) {
        super(0);
        this.b = b;
        this.c = bz7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Object] */
    @Override // bv4
    public final Object invoke() {
        kt4 kt4Var;
        byte b = this.b;
        mhc mhcVar = mhc.a;
        bz7 bz7Var = this.c;
        switch (b) {
            case 0:
                bz7Var.a();
                break;
            case 1:
                kt4 kt4Var2 = bz7Var.c;
                if (kt4Var2 == null) {
                    jt jtVar = bz7Var.b;
                    ListIterator listIterator = jtVar.listIterator(jtVar.c);
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            kt4Var = listIterator.previous();
                            if (((kt4) kt4Var).a) {
                            }
                        } else {
                            kt4Var = 0;
                        }
                    }
                    kt4Var2 = kt4Var;
                }
                bz7Var.c = null;
                if (kt4Var2 != null) {
                    kt4Var2.a();
                    break;
                }
                break;
            default:
                bz7Var.a();
                break;
        }
        return mhcVar;
    }
}
