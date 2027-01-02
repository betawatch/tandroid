// default package

import java.util.ListIterator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class xu7 extends k06 implements ls4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ dv7 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xu7(dv7 dv7Var, byte b) {
        super(0);
        this.b = b;
        this.c = dv7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Object] */
    @Override // ls4
    public final Object invoke() {
        mq4 mq4Var;
        byte b = this.b;
        egf egfVar = egf.a;
        dv7 dv7Var = this.c;
        switch (b) {
            case 0:
                dv7Var.a();
                break;
            case 1:
                mq4 mq4Var2 = dv7Var.c;
                if (mq4Var2 == null) {
                    wt wtVar = dv7Var.b;
                    ListIterator listIterator = wtVar.listIterator(wtVar.c);
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            mq4Var = listIterator.previous();
                            if (((mq4) mq4Var).a) {
                            }
                        } else {
                            mq4Var = 0;
                        }
                    }
                    mq4Var2 = mq4Var;
                }
                dv7Var.c = null;
                if (mq4Var2 != null) {
                    mq4Var2.a();
                    break;
                }
                break;
            default:
                dv7Var.a();
                break;
        }
        return egfVar;
    }
}
