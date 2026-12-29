// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class vy6 implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zz6 b;
    public final /* synthetic */ TLRPC.StickerSet c;

    public /* synthetic */ vy6(zz6 zz6Var, TLRPC.StickerSet stickerSet, byte b) {
        this.a = b;
        this.b = zz6Var;
        this.c = stickerSet;
    }

    @Override // ubf
    public final void a(Object obj) {
        byte b = this.a;
        TLRPC.StickerSet stickerSet = this.c;
        zz6 zz6Var = this.b;
        switch (b) {
            case 0:
                zz6Var.i1(stickerSet.id, false);
                break;
            default:
                zz6Var.j1(stickerSet.id, false);
                break;
        }
    }
}
