// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class wv6 implements mkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yw6 b;
    public final /* synthetic */ TLRPC.StickerSet c;

    public /* synthetic */ wv6(yw6 yw6Var, TLRPC.StickerSet stickerSet, byte b) {
        this.a = b;
        this.b = yw6Var;
        this.c = stickerSet;
    }

    @Override // mkc
    public final void a(Object obj) {
        byte b = this.a;
        TLRPC.StickerSet stickerSet = this.c;
        yw6 yw6Var = this.b;
        switch (b) {
            case 0:
                yw6Var.h1(stickerSet.id, false);
                break;
            default:
                yw6Var.i1(stickerSet.id, false);
                break;
        }
    }
}
