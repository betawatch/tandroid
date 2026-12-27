// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z52 implements e62 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLRPC.User b;

    public /* synthetic */ z52(TLRPC.User user, byte b) {
        this.a = b;
        this.b = user;
    }

    @Override // e62
    public final String run() {
        wn8 g;
        StringBuilder sb;
        String str;
        byte b = this.a;
        TLRPC.User user = this.b;
        switch (b) {
            case 0:
                g = wn8.g();
                sb = new StringBuilder("+");
                str = user.phone;
                break;
            default:
                g = wn8.g();
                sb = new StringBuilder("+");
                str = user.phone;
                break;
        }
        return ayb.k(sb, str, g);
    }
}
