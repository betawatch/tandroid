// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y9b implements m7, nj7 {
    public final /* synthetic */ nab a;

    public /* synthetic */ y9b(nab nabVar) {
        this.a = nabVar;
    }

    @Override // nj7
    public final void a(String str) {
        nab nabVar = this.a;
        new zs5(nabVar.getContext(), nabVar.e2, null, nabVar.H0).show();
    }

    @Override // m7
    public final void k(int i) {
        String str;
        nab nabVar = this.a;
        e eVar = nabVar.B1;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = nabVar.I1;
        if (tL_messages_stickerSet != null) {
            TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
            if (stickerSet == null || !stickerSet.emojis) {
                str = "https://" + ah7.s1(nabVar.a).P2 + "/addstickers/" + nabVar.I1.set.short_name;
            } else {
                str = "https://" + ah7.s1(nabVar.a).P2 + "/addemoji/" + nabVar.I1.set.short_name;
            }
            String str2 = str;
            if (i == 1) {
                Context context = nabVar.D1;
                if (context == null && eVar != null) {
                    context = eVar.getParentActivity();
                }
                if (context == null) {
                    context = nabVar.getContext();
                }
                bab babVar = new bab(nabVar, context, str2, str2, nabVar.H0);
                if (eVar == null) {
                    babVar.show();
                    return;
                }
                eVar.showDialog(babVar);
                if (eVar instanceof cw1) {
                    boolean X7 = ((cw1) eVar).X7();
                    babVar.g0 = X7;
                    babVar.h = X7;
                    return;
                }
                return;
            }
            byte b = 0;
            byte b2 = 2;
            if (i == 2) {
                try {
                    pl.g(str2);
                    new c41((FrameLayout) nabVar.b, nabVar.H0).k(false).j();
                    return;
                } catch (Exception e) {
                    ve4.g(e, true);
                    return;
                }
            }
            if (i == 3) {
                if (nabVar.H1) {
                    nabVar.A0();
                    return;
                } else {
                    nabVar.C0();
                    return;
                }
            }
            if (i == 4) {
                sab.c(nabVar.I1.set, nabVar.H0, nabVar.getContext(), new aab(nabVar, b));
            } else if (i == 5) {
                sab.b(nabVar.I1.set, nabVar.H0, nabVar.getContext(), new z9b(nabVar, b2));
            }
        }
    }
}
