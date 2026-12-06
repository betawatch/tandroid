// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class xs implements gcb {
    public final /* synthetic */ View a;
    public final /* synthetic */ TLRPC.StickerSetCovered b;
    public final /* synthetic */ zs c;

    public xs(zs zsVar, View view, TLRPC.StickerSetCovered stickerSetCovered) {
        this.c = zsVar;
        this.a = view;
        this.b = stickerSetCovered;
    }

    @Override // gcb
    public final void a() {
        u29 u29Var = ((ws) this.a).f;
        if (u29Var != null) {
            u29Var.a(true, true);
        }
        qm6 qm6Var = this.c.a;
        TLRPC.StickerSetCovered stickerSetCovered = this.b;
        qm6Var.k(stickerSetCovered.set.id, stickerSetCovered);
    }
}
