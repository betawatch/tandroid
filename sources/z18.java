// default package

import org.telegram.messenger.voip.OpusDred;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z18 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ yv7 b;
    public final /* synthetic */ uv7[] c;

    public /* synthetic */ z18(yv7 yv7Var, uv7[] uv7VarArr) {
        this.b = yv7Var;
        this.c = uv7VarArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uv7[] uv7VarArr = this.c;
        yv7 yv7Var = this.b;
        switch (b) {
            case 0:
                uv7 uv7Var = uv7VarArr[0];
                if (uv7Var != null) {
                    yv7Var.n(uv7Var, 1);
                    uv7VarArr[0] = null;
                    break;
                }
                break;
            default:
                OpusDred.lambda$loadDocument$12(yv7Var, uv7VarArr);
                break;
        }
    }

    public /* synthetic */ z18(uv7[] uv7VarArr, yv7 yv7Var) {
        this.c = uv7VarArr;
        this.b = yv7Var;
    }
}
