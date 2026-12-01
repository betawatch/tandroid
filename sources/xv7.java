// default package

import java.util.ListIterator;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class xv7 extends c26 implements qt4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ dw7 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xv7(dw7 dw7Var, byte b) {
        super(0);
        this.b = b;
        this.c = dw7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Object] */
    @Override // qt4
    public final Object invoke() {
        as4 as4Var;
        byte b = this.b;
        lec lecVar = lec.a;
        dw7 dw7Var = this.c;
        switch (b) {
            case 0:
                dw7Var.a();
                break;
            case 1:
                as4 as4Var2 = dw7Var.c;
                if (as4Var2 == null) {
                    js jsVar = dw7Var.b;
                    ListIterator listIterator = jsVar.listIterator(jsVar.c);
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            as4Var = listIterator.previous();
                            if (((as4) as4Var).a) {
                            }
                        } else {
                            as4Var = 0;
                        }
                    }
                    as4Var2 = as4Var;
                }
                dw7Var.c = null;
                if (as4Var2 != null) {
                    as4Var2.a();
                    break;
                }
                break;
            default:
                dw7Var.a();
                break;
        }
        return lecVar;
    }
}
