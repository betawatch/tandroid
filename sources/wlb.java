// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wlb implements o7, qr7 {
    public final /* synthetic */ lmb a;

    public /* synthetic */ wlb(lmb lmbVar) {
        this.a = lmbVar;
    }

    @Override // qr7
    public final void a(String str) {
        lmb lmbVar = this.a;
        new j06(lmbVar.getContext(), lmbVar.h2, null, lmbVar.K0).show();
    }

    @Override // o7
    public final void g(int i) {
        String str;
        lmb lmbVar = this.a;
        e eVar = lmbVar.E1;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = lmbVar.L1;
        if (tL_messages_stickerSet != null) {
            TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
            if (stickerSet == null || !stickerSet.emojis) {
                str = "https://" + ep7.s1(lmbVar.a).S2 + "/addstickers/" + lmbVar.L1.set.short_name;
            } else {
                str = "https://" + ep7.s1(lmbVar.a).S2 + "/addemoji/" + lmbVar.L1.set.short_name;
            }
            String str2 = str;
            byte b = 1;
            if (i == 1) {
                Context context = lmbVar.G1;
                if (context == null && eVar != null) {
                    context = eVar.getParentActivity();
                }
                if (context == null) {
                    context = lmbVar.getContext();
                }
                zlb zlbVar = new zlb(lmbVar, context, str2, str2, lmbVar.K0);
                if (eVar == null) {
                    zlbVar.show();
                    return;
                }
                eVar.showDialog(zlbVar);
                if (eVar instanceof zw1) {
                    boolean b8 = ((zw1) eVar).b8();
                    zlbVar.j0 = b8;
                    zlbVar.h = b8;
                    return;
                }
                return;
            }
            byte b2 = 2;
            if (i == 2) {
                try {
                    cm.g(str2);
                    new d51((FrameLayout) lmbVar.b, lmbVar.K0).k(false).j();
                    return;
                } catch (Exception e) {
                    pj4.g(e, true);
                    return;
                }
            }
            if (i == 3) {
                if (lmbVar.K1) {
                    lmbVar.A0();
                    return;
                } else {
                    lmbVar.C0();
                    return;
                }
            }
            if (i == 4) {
                qmb.c(lmbVar.L1.set, lmbVar.K0, lmbVar.getContext(), new bhb(lmbVar, b));
            } else if (i == 5) {
                qmb.b(lmbVar.L1.set, lmbVar.K0, lmbVar.getContext(), new xlb(lmbVar, b2));
            }
        }
    }
}
