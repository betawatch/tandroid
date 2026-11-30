// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class v58 extends y3a {
    public final /* synthetic */ y58 f2;
    public final /* synthetic */ o3a[] g2;
    public final /* synthetic */ z58 h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v58(z58 z58Var, e eVar, Context context, Integer num, int i, kqb kqbVar, int i2, int i3, y58 y58Var, o3a[] o3aVarArr) {
        super(eVar, context, true, num, i, true, kqbVar, i2, i3);
        this.h2 = z58Var;
        this.f2 = y58Var;
        this.g2 = o3aVarArr;
    }

    @Override // y3a
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override // y3a
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        z58 z58Var = this.h2;
        if (tL_starGiftUnique != null) {
            if (z58Var.n0) {
                z58Var.s = null;
                z58Var.r = ce7.p0(tL_starGiftUnique);
            } else {
                TLRPC.PeerColor peerColor = tL_starGiftUnique.peer_color;
                if (!(peerColor instanceof TLRPC.TL_peerColorCollectible)) {
                    return;
                }
                z58Var.s = (TLRPC.TL_peerColorCollectible) peerColor;
                z58Var.r = null;
            }
            z58Var.J = null;
            z58Var.h = -1;
        } else {
            z58Var.n = l == null ? 0L : l.longValue();
            z58Var.r = null;
            z58Var.s = null;
            z58Var.J = null;
        }
        this.f2.b(true);
        z58Var.j(true);
        z58Var.i();
        z58Var.f(true);
        o3a o3aVar = this.g2[0];
        if (o3aVar != null) {
            z58Var.p0 = null;
            o3aVar.dismiss();
        }
    }
}
