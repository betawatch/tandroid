// default package

import org.telegram.messenger.voip.OpusDred;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yx7 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ es7 b;
    public final /* synthetic */ as7[] c;

    public /* synthetic */ yx7(es7 es7Var, as7[] as7VarArr) {
        this.b = es7Var;
        this.c = as7VarArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        as7[] as7VarArr = this.c;
        es7 es7Var = this.b;
        switch (b) {
            case 0:
                as7 as7Var = as7VarArr[0];
                if (as7Var != null) {
                    es7Var.n(as7Var, 1);
                    as7VarArr[0] = null;
                    break;
                }
                break;
            default:
                OpusDred.lambda$loadDocument$12(es7Var, as7VarArr);
                break;
        }
    }

    public /* synthetic */ yx7(as7[] as7VarArr, es7 es7Var) {
        this.c = as7VarArr;
        this.b = es7Var;
    }
}
