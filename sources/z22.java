// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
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
        ka8 f;
        StringBuilder sb;
        String str;
        byte b = this.a;
        TLRPC.User user = this.b;
        switch (b) {
            case 0:
                f = ka8.f();
                sb = new StringBuilder("+");
                str = user.phone;
                break;
            default:
                f = ka8.f();
                sb = new StringBuilder("+");
                str = user.phone;
                break;
        }
        return irb.l(sb, str, f);
    }
}
