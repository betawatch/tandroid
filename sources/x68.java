// default package

import java.util.ListIterator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class x68 extends tb6 implements t05 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ d78 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x68(d78 d78Var, byte b) {
        super(0);
        this.b = b;
        this.c = d78Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Object] */
    @Override // t05
    public final Object invoke() {
        sy4 sy4Var;
        byte b = this.b;
        fce fceVar = fce.a;
        d78 d78Var = this.c;
        switch (b) {
            case 0:
                d78Var.a();
                break;
            case 1:
                sy4 sy4Var2 = d78Var.c;
                if (sy4Var2 == null) {
                    ju juVar = d78Var.b;
                    ListIterator listIterator = juVar.listIterator(juVar.c);
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            sy4Var = listIterator.previous();
                            if (((sy4) sy4Var).a) {
                            }
                        } else {
                            sy4Var = 0;
                        }
                    }
                    sy4Var2 = sy4Var;
                }
                d78Var.c = null;
                if (sy4Var2 != null) {
                    sy4Var2.a();
                    break;
                }
                break;
            default:
                d78Var.a();
                break;
        }
        return fceVar;
    }
}
