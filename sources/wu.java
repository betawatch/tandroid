// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.l;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class wu implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ ax7 d;

    public /* synthetic */ wu(mk7 mk7Var, long j, int i) {
        this.d = mk7Var;
        this.b = j;
        this.c = i;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        ax7 ax7Var = this.d;
        switch (b) {
            case 0:
                nm.h3(new ef7(ax7Var, (Object) tLObject, this.c, this.b, (byte) 2));
                break;
            default:
                mk7 mk7Var = (mk7) ax7Var;
                mk7Var.q5.remove(this.b + "_" + this.c);
                if (tL_error == null && tLObject != null) {
                    mk7Var.d4((y1d) tLObject, false);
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
