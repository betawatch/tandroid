// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zfb implements o7, cn7 {
    public final /* synthetic */ ngb a;

    public /* synthetic */ zfb(ngb ngbVar) {
        this.a = ngbVar;
    }

    @Override // cn7
    public final void a(String str) {
        ngb ngbVar = this.a;
        new aw5(ngbVar.getContext(), ngbVar.e2, null, ngbVar.H0).show();
    }

    @Override // o7
    public final void k(int i) {
        String str;
        ngb ngbVar = this.a;
        e eVar = ngbVar.B1;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = ngbVar.I1;
        if (tL_messages_stickerSet != null) {
            TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
            if (stickerSet == null || !stickerSet.emojis) {
                str = "https://" + pk7.u1(ngbVar.a).P2 + "/addstickers/" + ngbVar.I1.set.short_name;
            } else {
                str = "https://" + pk7.u1(ngbVar.a).P2 + "/addemoji/" + ngbVar.I1.set.short_name;
            }
            String str2 = str;
            byte b = 1;
            if (i == 1) {
                Context context = ngbVar.D1;
                if (context == null && eVar != null) {
                    context = eVar.getParentActivity();
                }
                if (context == null) {
                    context = ngbVar.getContext();
                }
                bgb bgbVar = new bgb(ngbVar, context, str2, str2, ngbVar.H0);
                if (eVar == null) {
                    bgbVar.show();
                    return;
                }
                eVar.showDialog(bgbVar);
                if (eVar instanceof zv1) {
                    boolean V7 = ((zv1) eVar).V7();
                    bgbVar.g0 = V7;
                    bgbVar.h = V7;
                    return;
                }
                return;
            }
            byte b2 = 2;
            if (i == 2) {
                try {
                    bm.g(str2);
                    new j41((FrameLayout) ngbVar.b, ngbVar.H0).k(false).j();
                    return;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            }
            if (i == 3) {
                if (ngbVar.H1) {
                    ngbVar.B0();
                    return;
                } else {
                    ngbVar.D0();
                    return;
                }
            }
            if (i == 4) {
                sgb.c(ngbVar.I1.set, ngbVar.H0, ngbVar.getContext(), new bbb(ngbVar, b));
            } else if (i == 5) {
                sgb.b(ngbVar.I1.set, ngbVar.H0, ngbVar.getContext(), new agb(ngbVar, b2));
            }
        }
    }
}
