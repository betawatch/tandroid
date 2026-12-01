// default package

import android.os.Handler;
import j$.util.Objects;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class yr9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ is9 b;
    public final /* synthetic */ vt9 c;
    public final /* synthetic */ long d;

    public /* synthetic */ yr9(is9 is9Var, vt9 vt9Var, long j, byte b) {
        this.a = b;
        this.b = is9Var;
        this.c = vt9Var;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                is9 is9Var = this.b;
                is9Var.c.post(new yr9(is9Var, this.c, this.d, (byte) 1));
                break;
            default:
                is9 is9Var2 = this.b;
                vt9 vt9Var = this.c;
                long j = this.d;
                if (is9Var2.U && is9Var2.F == vt9Var) {
                    is9Var2.j.b("camera switch first preview frame: path=DUAL_ACTIVE, totalElapsedMs=" + is9.x(j));
                    cu9 cu9Var = (cu9) is9Var2.k.b;
                    Handler handler = cu9Var.i;
                    uh4 uh4Var = cu9Var.d;
                    Objects.requireNonNull(uh4Var);
                    handler.post(new ba9(uh4Var, (byte) 20));
                    break;
                }
                break;
        }
    }
}
