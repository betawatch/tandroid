// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class x37 implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c57 b;
    public final /* synthetic */ TLRPC.StickerSet c;

    public /* synthetic */ x37(c57 c57Var, TLRPC.StickerSet stickerSet, byte b) {
        this.a = b;
        this.b = c57Var;
        this.c = stickerSet;
    }

    @Override // ege
    public final void a(Object obj) {
        byte b = this.a;
        TLRPC.StickerSet stickerSet = this.c;
        c57 c57Var = this.b;
        switch (b) {
            case 0:
                c57Var.i1(stickerSet.id, false);
                break;
            default:
                c57Var.j1(stickerSet.id, false);
                break;
        }
    }
}
