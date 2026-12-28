// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.l;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class wu implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ uv7 d;

    public /* synthetic */ wu(gj7 gj7Var, long j, int i) {
        this.d = gj7Var;
        this.b = j;
        this.c = i;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        uv7 uv7Var = this.d;
        switch (b) {
            case 0:
                nm.h3(new xd7(uv7Var, (Object) tLObject, this.c, this.b, (byte) 2));
                break;
            default:
                gj7 gj7Var = (gj7) uv7Var;
                gj7Var.q5.remove(this.b + "_" + this.c);
                if (tL_error == null && tLObject != null) {
                    gj7Var.f4((ezc) tLObject, false);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ wu(l lVar, int i, long j) {
        this.d = lVar;
        this.c = i;
        this.b = j;
    }
}
