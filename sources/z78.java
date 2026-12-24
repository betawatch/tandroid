// default package

import java.util.ListIterator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class z78 extends dc6 implements a15 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ f88 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z78(f88 f88Var, byte b) {
        super(0);
        this.b = b;
        this.c = f88Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Object] */
    @Override // a15
    public final Object invoke() {
        zy4 zy4Var;
        byte b = this.b;
        nuc nucVar = nuc.a;
        f88 f88Var = this.c;
        switch (b) {
            case 0:
                f88Var.a();
                break;
            case 1:
                zy4 zy4Var2 = f88Var.c;
                if (zy4Var2 == null) {
                    lu luVar = f88Var.b;
                    ListIterator listIterator = luVar.listIterator(luVar.c);
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            zy4Var = listIterator.previous();
                            if (((zy4) zy4Var).a) {
                            }
                        } else {
                            zy4Var = 0;
                        }
                    }
                    zy4Var2 = zy4Var;
                }
                f88Var.c = null;
                if (zy4Var2 != null) {
                    zy4Var2.a();
                    break;
                }
                break;
            default:
                f88Var.a();
                break;
        }
        return nucVar;
    }
}
