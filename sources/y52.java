// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y52 implements d62 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLRPC.User b;

    public /* synthetic */ y52(TLRPC.User user, byte b) {
        this.a = b;
        this.b = user;
    }

    @Override // d62
    public final String run() {
        wm8 g;
        StringBuilder sb;
        String str;
        byte b = this.a;
        TLRPC.User user = this.b;
        switch (b) {
            case 0:
                g = wm8.g();
                sb = new StringBuilder("+");
                str = user.phone;
                break;
            default:
                g = wm8.g();
                sb = new StringBuilder("+");
                str = user.phone;
                break;
        }
        return uwb.k(sb, str, g);
    }
}
