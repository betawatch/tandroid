// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class w88 extends y6a {
    public final /* synthetic */ z88 f2;
    public final /* synthetic */ o6a[] g2;
    public final /* synthetic */ a98 h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w88(a98 a98Var, e eVar, Context context, Integer num, int i, stb stbVar, int i2, int i3, z88 z88Var, o6a[] o6aVarArr) {
        super(eVar, context, true, num, i, true, stbVar, i2, i3);
        this.h2 = a98Var;
        this.f2 = z88Var;
        this.g2 = o6aVarArr;
    }

    @Override // y6a
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override // y6a
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        a98 a98Var = this.h2;
        if (tL_starGiftUnique != null) {
            if (a98Var.n0) {
                a98Var.s = null;
                a98Var.r = zg7.p0(tL_starGiftUnique);
            } else {
                TLRPC.PeerColor peerColor = tL_starGiftUnique.peer_color;
                if (!(peerColor instanceof TLRPC.TL_peerColorCollectible)) {
                    return;
                }
                a98Var.s = (TLRPC.TL_peerColorCollectible) peerColor;
                a98Var.r = null;
            }
            a98Var.J = null;
            a98Var.h = -1;
        } else {
            a98Var.n = l == null ? 0L : l.longValue();
            a98Var.r = null;
            a98Var.s = null;
            a98Var.J = null;
        }
        this.f2.b(true);
        a98Var.j(true);
        a98Var.i();
        a98Var.f(true);
        o6a o6aVar = this.g2[0];
        if (o6aVar != null) {
            a98Var.p0 = null;
            o6aVar.dismiss();
        }
    }
}
