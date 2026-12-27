// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class zlb extends yae {
    public static final /* synthetic */ int b = 0;

    static {
        yae.h(new zlb());
    }

    @Override // yae
    public final void a(pn9 pn9Var, View view, zae zaeVar) {
        amb ambVar = (amb) view;
        boolean z = false;
        ambVar.b(zaeVar != null && zaeVar.e, true);
        if ((pn9Var instanceof qce) && ((qce) pn9Var).n3) {
            z = true;
        }
        ambVar.c(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0078  */
    @Override // yae
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(View view, zae zaeVar, boolean z, kce kceVar, qce qceVar) {
        int i = kceVar.f;
        amb ambVar = (amb) view;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) zaeVar.H;
        boolean z2 = false;
        ambVar.d(tL_messages_stickerSet, z, false);
        ambVar.b(zaeVar.e, false);
        ambVar.c(qceVar.n3);
        ambVar.setOnOptionsClick(zaeVar.E);
        ambVar.H.setOnClickListener(zaeVar.F);
        ambVar.I.setOnClickListener(zaeVar.F);
        ambVar.J.setOnClickListener(zaeVar.F);
        TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
        if (stickerSet == null || !stickerSet.emojis) {
            return;
        }
        int i2 = 1;
        boolean E0 = c57.e0(i).E0(tL_messages_stickerSet.set.id, true);
        boolean p = aee.h(i).p();
        boolean z3 = !p;
        if (!p) {
            for (int i3 = 0; i3 < tL_messages_stickerSet.documents.size(); i3++) {
                if (hh7.y3(tL_messages_stickerSet.documents.get(i3))) {
                }
            }
            if (z2) {
                i2 = E0 ? 4 : 3;
            } else if (E0 && !tL_messages_stickerSet.set.official) {
                i2 = 2;
            }
            ambVar.e(i2);
        }
        z2 = z3;
        if (z2) {
        }
        ambVar.e(i2);
    }

    @Override // yae
    public final View d(Context context, pn9 pn9Var, int i, bqd bqdVar) {
        amb ambVar = new amb(context, 1);
        if (pn9Var instanceof qce) {
            ambVar.setOnReorderButtonTouchListener(new h8((qce) pn9Var, ambVar, (byte) 7));
        }
        return ambVar;
    }
}
