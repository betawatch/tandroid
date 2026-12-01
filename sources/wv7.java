// default package

import java.util.ListIterator;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class wv7 extends d26 implements rt4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ cw7 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wv7(cw7 cw7Var, byte b) {
        super(0);
        this.b = b;
        this.c = cw7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Object] */
    @Override // rt4
    public final Object invoke() {
        bs4 bs4Var;
        byte b = this.b;
        jec jecVar = jec.a;
        cw7 cw7Var = this.c;
        switch (b) {
            case 0:
                cw7Var.a();
                break;
            case 1:
                bs4 bs4Var2 = cw7Var.c;
                if (bs4Var2 == null) {
                    js jsVar = cw7Var.b;
                    ListIterator listIterator = jsVar.listIterator(jsVar.c);
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            bs4Var = listIterator.previous();
                            if (((bs4) bs4Var).a) {
                            }
                        } else {
                            bs4Var = 0;
                        }
                    }
                    bs4Var2 = bs4Var;
                }
                cw7Var.c = null;
                if (bs4Var2 != null) {
                    bs4Var2.a();
                    break;
                }
                break;
            default:
                cw7Var.a();
                break;
        }
        return jecVar;
    }
}
