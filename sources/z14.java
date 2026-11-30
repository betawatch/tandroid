// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class z14 extends sac {
    public static final /* synthetic */ int b = 0;

    static {
        sac.h(new z14());
    }

    public static tac i(TLRPC.StickerSetCovered stickerSetCovered, q14 q14Var, boolean z) {
        tac K = tac.K(z14.class);
        long j = stickerSetCovered.set.id;
        long j2 = 1 + j;
        K.d = (int) (j2 ^ (j2 >>> 32));
        K.C = j;
        K.H = stickerSetCovered;
        K.I = q14Var;
        K.e = z;
        return K;
    }

    @Override // sac
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        yp4 yp4Var = (yp4) view;
        Object obj = tacVar.H;
        if (obj instanceof TLRPC.TL_messages_stickerSet) {
            yp4Var.setPack((TLRPC.TL_messages_stickerSet) obj);
        } else if (obj instanceof TLRPC.StickerSetCovered) {
            TLRPC.Document document = ((q14) tacVar.I).e;
            yp4Var.d.setText(((TLRPC.StickerSetCovered) obj).set.short_name);
            yp4Var.c.d(document, null, null, null, false, false);
        }
        yp4Var.a(tacVar.e, false);
    }

    @Override // sac
    public final boolean c(tac tacVar, tac tacVar2) {
        return tacVar.C == tacVar2.C && tacVar.e == tacVar2.e;
    }

    @Override // sac
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        yp4 yp4Var = new yp4(context, kqbVar);
        yp4Var.setLayoutParams(new z99(gl.M(64.0f), -1));
        return yp4Var;
    }

    @Override // sac
    public final boolean e(tac tacVar, tac tacVar2) {
        return tacVar.C == tacVar2.C;
    }
}
