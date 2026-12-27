// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ymb extends kce {
    public static final /* synthetic */ int b = 0;

    static {
        kce.h(new ymb());
    }

    @Override // kce
    public final void a(oo9 oo9Var, View view, lce lceVar) {
        zmb zmbVar = (zmb) view;
        boolean z = false;
        zmbVar.b(lceVar != null && lceVar.e, true);
        if ((oo9Var instanceof cee) && ((cee) oo9Var).n3) {
            z = true;
        }
        zmbVar.c(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0078  */
    @Override // kce
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        int i = wdeVar.f;
        zmb zmbVar = (zmb) view;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) lceVar.H;
        boolean z2 = false;
        zmbVar.d(tL_messages_stickerSet, z, false);
        zmbVar.b(lceVar.e, false);
        zmbVar.c(ceeVar.n3);
        zmbVar.setOnOptionsClick(lceVar.E);
        zmbVar.H.setOnClickListener(lceVar.F);
        zmbVar.I.setOnClickListener(lceVar.F);
        zmbVar.J.setOnClickListener(lceVar.F);
        TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
        if (stickerSet == null || !stickerSet.emojis) {
            return;
        }
        int i2 = 1;
        boolean E0 = q57.e0(i).E0(tL_messages_stickerSet.set.id, true);
        boolean p = mfe.h(i).p();
        boolean z3 = !p;
        if (!p) {
            for (int i3 = 0; i3 < tL_messages_stickerSet.documents.size(); i3++) {
                if (vh7.y3(tL_messages_stickerSet.documents.get(i3))) {
                }
            }
            if (z2) {
                i2 = E0 ? 4 : 3;
            } else if (E0 && !tL_messages_stickerSet.set.official) {
                i2 = 2;
            }
            zmbVar.e(i2);
        }
        z2 = z3;
        if (z2) {
        }
        zmbVar.e(i2);
    }

    @Override // kce
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        zmb zmbVar = new zmb(context, 1);
        if (oo9Var instanceof cee) {
            zmbVar.setOnReorderButtonTouchListener(new h8((cee) oo9Var, zmbVar, (byte) 7));
        }
        return zmbVar;
    }
}
