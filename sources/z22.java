// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z22 implements e32 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLRPC.User b;

    public /* synthetic */ z22(TLRPC.User user, byte b) {
        this.a = b;
        this.b = user;
    }

    @Override // e32
    public final String run() {
        d98 f;
        StringBuilder sb;
        String str;
        byte b = this.a;
        TLRPC.User user = this.b;
        switch (b) {
            case 0:
                f = d98.f();
                sb = new StringBuilder("+");
                str = user.phone;
                break;
            default:
                f = d98.f();
                sb = new StringBuilder("+");
                str = user.phone;
                break;
        }
        return mqb.k(sb, str, f);
    }
}
