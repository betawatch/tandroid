// default package

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class yi3 extends f5a {
    public final /* synthetic */ v4a[] f2;
    public final /* synthetic */ gk3 g2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yi3(gk3 gk3Var, gk3 gk3Var2, Activity activity, Integer num, trb trbVar, v4a[] v4aVarArr) {
        super(gk3Var2, activity, true, num, 0, trbVar);
        this.g2 = gk3Var;
        this.f2 = v4aVarArr;
    }

    @Override // f5a
    public final boolean F(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        int i;
        if (tL_starGiftUnique == null) {
            return true;
        }
        i = ((e) this.g2).currentAccount;
        return e1b.v(i, false).k(tL_starGiftUnique.id) == null || ef7.e1().getInt("statusgiftpage", 0) >= 2;
    }

    @Override // f5a
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        int i2;
        int i3;
        trb trbVar;
        TLRPC.EmojiStatus emojiStatus;
        v4a[] v4aVarArr = this.f2;
        gk3 gk3Var = this.g2;
        if (l == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else if (tL_starGiftUnique != null) {
            i = ((e) gk3Var).currentAccount;
            TL_stars.SavedStarGift k = e1b.v(i, false).k(tL_starGiftUnique.id);
            if (k != null && ef7.e1().getInt("statusgiftpage", 0) < 2) {
                ef7.e1().edit().putInt("statusgiftpage", ef7.e1().getInt("statusgiftpage", 0) + 1).apply();
                Context context = getContext();
                i2 = ((e) gk3Var).currentAccount;
                i3 = ((e) gk3Var).currentAccount;
                long e = wec.h(i3).e();
                trbVar = ((e) gk3Var).resourceProvider;
                sya syaVar = new sya(context, i2, e, trbVar, null);
                syaVar.o2(k, null);
                syaVar.t2();
                syaVar.show();
                v4a v4aVar = v4aVarArr[0];
                if (v4aVar != null) {
                    gk3Var.N0 = null;
                    v4aVar.dismiss();
                    return;
                }
                return;
            }
            TLRPC.TL_inputEmojiStatusCollectible tL_inputEmojiStatusCollectible = new TLRPC.TL_inputEmojiStatusCollectible();
            tL_inputEmojiStatusCollectible.collectible_id = tL_starGiftUnique.id;
            emojiStatus = tL_inputEmojiStatusCollectible;
            if (num != null) {
                tL_inputEmojiStatusCollectible.flags |= 1;
                tL_inputEmojiStatusCollectible.until = num.intValue();
                emojiStatus = tL_inputEmojiStatusCollectible;
            }
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = l.longValue();
            emojiStatus = tL_emojiStatus;
            if (num != null) {
                tL_emojiStatus.flags |= 1;
                tL_emojiStatus.until = num.intValue();
                emojiStatus = tL_emojiStatus;
            }
        }
        gk3Var.getMessagesController().v5(emojiStatus, tL_starGiftUnique);
        if (l != null) {
            zm zmVar = gk3Var.G3;
            k89 k89Var = new k89();
            long longValue = l.longValue();
            k89Var.g = longValue;
            k89Var.h = longValue;
            zmVar.a(k89Var);
        }
        v4a v4aVar2 = v4aVarArr[0];
        if (v4aVar2 != null) {
            gk3Var.N0 = null;
            v4aVar2.dismiss();
        }
    }
}
