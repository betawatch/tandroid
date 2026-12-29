// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class zm6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ an6 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;

    public /* synthetic */ zm6(an6 an6Var, String str, String str2, byte b) {
        this.a = b;
        this.b = an6Var;
        this.c = str;
        this.d = str2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                nm.h3(new wm6(this.b, tL_error, this.c, this.d, tLObject));
                break;
            default:
                nm.h3(new wm6(this.b, tL_error, tLObject, this.c, this.d));
                break;
        }
    }
}
