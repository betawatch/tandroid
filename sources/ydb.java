// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ydb implements o7, ul7 {
    public final /* synthetic */ meb a;

    public /* synthetic */ ydb(meb mebVar) {
        this.a = mebVar;
    }

    @Override // ul7
    public final void a(String str) {
        meb mebVar = this.a;
        new lv5(mebVar.getContext(), mebVar.e2, null, mebVar.H0).show();
    }

    @Override // o7
    public final void l(int i) {
        String str;
        meb mebVar = this.a;
        e eVar = mebVar.B1;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = mebVar.I1;
        if (tL_messages_stickerSet != null) {
            TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
            if (stickerSet == null || !stickerSet.emojis) {
                str = "https://" + ij7.s1(mebVar.a).P2 + "/addstickers/" + mebVar.I1.set.short_name;
            } else {
                str = "https://" + ij7.s1(mebVar.a).P2 + "/addemoji/" + mebVar.I1.set.short_name;
            }
            String str2 = str;
            byte b = 1;
            if (i == 1) {
                Context context = mebVar.D1;
                if (context == null && eVar != null) {
                    context = eVar.getParentActivity();
                }
                if (context == null) {
                    context = mebVar.getContext();
                }
                aeb aebVar = new aeb(mebVar, context, str2, str2, mebVar.H0);
                if (eVar == null) {
                    aebVar.show();
                    return;
                }
                eVar.showDialog(aebVar);
                if (eVar instanceof gw1) {
                    boolean U7 = ((gw1) eVar).U7();
                    aebVar.g0 = U7;
                    aebVar.h = U7;
                    return;
                }
                return;
            }
            byte b2 = 2;
            if (i == 2) {
                try {
                    bm.g(str2);
                    new m41((FrameLayout) mebVar.b, mebVar.H0).k(false).j();
                    return;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            }
            if (i == 3) {
                if (mebVar.H1) {
                    mebVar.A0();
                    return;
                } else {
                    mebVar.C0();
                    return;
                }
            }
            if (i == 4) {
                reb.c(mebVar.I1.set, mebVar.H0, mebVar.getContext(), new c9b(mebVar, b));
            } else if (i == 5) {
                reb.b(mebVar.I1.set, mebVar.H0, mebVar.getContext(), new zdb(mebVar, b2));
            }
        }
    }
}
