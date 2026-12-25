// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class vmb implements o7, os7 {
    public final /* synthetic */ jnb a;

    public /* synthetic */ vmb(jnb jnbVar) {
        this.a = jnbVar;
    }

    @Override // os7
    public final void a(String str) {
        jnb jnbVar = this.a;
        new m16(jnbVar.getContext(), jnbVar.h2, null, jnbVar.K0).show();
    }

    @Override // o7
    public final void h(int i) {
        String str;
        jnb jnbVar = this.a;
        e eVar = jnbVar.E1;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = jnbVar.L1;
        if (tL_messages_stickerSet != null) {
            TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
            if (stickerSet == null || !stickerSet.emojis) {
                str = "https://" + cq7.w1(jnbVar.a).S2 + "/addstickers/" + jnbVar.L1.set.short_name;
            } else {
                str = "https://" + cq7.w1(jnbVar.a).S2 + "/addemoji/" + jnbVar.L1.set.short_name;
            }
            String str2 = str;
            byte b = 1;
            if (i == 1) {
                Context context = jnbVar.G1;
                if (context == null && eVar != null) {
                    context = eVar.getParentActivity();
                }
                if (context == null) {
                    context = jnbVar.getContext();
                }
                xmb xmbVar = new xmb(jnbVar, context, str2, str2, jnbVar.K0);
                if (eVar == null) {
                    xmbVar.show();
                    return;
                }
                eVar.showDialog(xmbVar);
                if (eVar instanceof wx1) {
                    boolean d8 = ((wx1) eVar).d8();
                    xmbVar.j0 = d8;
                    xmbVar.h = d8;
                    return;
                }
                return;
            }
            byte b2 = 2;
            if (i == 2) {
                try {
                    cn.g(str2);
                    new b61((FrameLayout) jnbVar.b, jnbVar.K0).k(false).j();
                    return;
                } catch (Exception e) {
                    rk4.g(e, true);
                    return;
                }
            }
            if (i == 3) {
                if (jnbVar.K1) {
                    jnbVar.B0();
                    return;
                } else {
                    jnbVar.D0();
                    return;
                }
            }
            if (i == 4) {
                onb.c(jnbVar.L1.set, jnbVar.K0, jnbVar.getContext(), new aib(jnbVar, b));
            } else if (i == 5) {
                onb.b(jnbVar.L1.set, jnbVar.K0, jnbVar.getContext(), new wmb(jnbVar, b2));
            }
        }
    }
}
