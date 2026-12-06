// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class y34 extends xfc {
    public static final /* synthetic */ int b = 0;

    static {
        xfc.h(new y34());
    }

    public static yfc i(TLRPC.StickerSetCovered stickerSetCovered, p34 p34Var, boolean z) {
        yfc L = yfc.L(y34.class);
        long j = stickerSetCovered.set.id;
        long j2 = 1 + j;
        L.d = (int) (j2 ^ (j2 >>> 32));
        L.C = j;
        L.H = stickerSetCovered;
        L.I = p34Var;
        L.e = z;
        return L;
    }

    @Override // xfc
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        es4 es4Var = (es4) view;
        Object obj = yfcVar.H;
        if (obj instanceof TLRPC.TL_messages_stickerSet) {
            es4Var.setPack((TLRPC.TL_messages_stickerSet) obj);
        } else if (obj instanceof TLRPC.StickerSetCovered) {
            TLRPC.Document document = ((p34) yfcVar.I).e;
            es4Var.d.setText(((TLRPC.StickerSetCovered) obj).set.short_name);
            es4Var.c.d(document, null, null, null, false, false);
        }
        es4Var.a(yfcVar.e, false);
    }

    @Override // xfc
    public final boolean c(yfc yfcVar, yfc yfcVar2) {
        return yfcVar.C == yfcVar2.C && yfcVar.e == yfcVar2.e;
    }

    @Override // xfc
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        es4 es4Var = new es4(context, nvbVar);
        es4Var.setLayoutParams(new qe9(ul.M(64.0f), -1));
        return es4Var;
    }

    @Override // xfc
    public final boolean e(yfc yfcVar, yfc yfcVar2) {
        return yfcVar.C == yfcVar2.C;
    }
}
