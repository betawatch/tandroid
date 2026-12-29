// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ydb implements m7, an7 {
    public final /* synthetic */ meb a;

    public /* synthetic */ ydb(meb mebVar) {
        this.a = mebVar;
    }

    @Override // an7
    public final void a(String str) {
        meb mebVar = this.a;
        new uv5(mebVar.getContext(), mebVar.h2, null, mebVar.K0).show();
    }

    @Override // m7
    public final void h(int i) {
        String str;
        meb mebVar = this.a;
        e eVar = mebVar.E1;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = mebVar.L1;
        if (tL_messages_stickerSet != null) {
            TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
            if (stickerSet == null || !stickerSet.emojis) {
                str = "https://" + mk7.w1(mebVar.a).S2 + "/addstickers/" + mebVar.L1.set.short_name;
            } else {
                str = "https://" + mk7.w1(mebVar.a).S2 + "/addemoji/" + mebVar.L1.set.short_name;
            }
            String str2 = str;
            byte b = 1;
            if (i == 1) {
                Context context = mebVar.G1;
                if (context == null && eVar != null) {
                    context = eVar.getParentActivity();
                }
                if (context == null) {
                    context = mebVar.getContext();
                }
                aeb aebVar = new aeb(mebVar, context, str2, str2, mebVar.K0);
                if (eVar == null) {
                    aebVar.show();
                    return;
                }
                eVar.showDialog(aebVar);
                if (eVar instanceof yv1) {
                    boolean g8 = ((yv1) eVar).g8();
                    aebVar.j0 = g8;
                    aebVar.h = g8;
                    return;
                }
                return;
            }
            byte b2 = 2;
            if (i == 2) {
                try {
                    nm.g(str2);
                    new v41((FrameLayout) mebVar.b, mebVar.K0).k(false).j();
                    return;
                } catch (Exception e) {
                    ug4.g(e, true);
                    return;
                }
            }
            if (i == 3) {
                if (mebVar.K1) {
                    mebVar.B0();
                    return;
                } else {
                    mebVar.D0();
                    return;
                }
            }
            if (i == 4) {
                qeb.c(mebVar.L1.set, mebVar.K0, mebVar.getContext(), new h9b(mebVar, b));
            } else if (i == 5) {
                qeb.b(mebVar.L1.set, mebVar.K0, mebVar.getContext(), new zdb(mebVar, b2));
            }
        }
    }
}
