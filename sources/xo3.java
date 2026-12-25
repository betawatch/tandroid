// default package

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class xo3 extends xia {
    public final /* synthetic */ oia[] i2;
    public final /* synthetic */ eq3 j2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xo3(eq3 eq3Var, eq3 eq3Var2, Activity activity, Integer num, z6c z6cVar, oia[] oiaVarArr) {
        super(eq3Var2, activity, true, num, 0, z6cVar);
        this.j2 = eq3Var;
        this.i2 = oiaVarArr;
    }

    @Override // xia
    public final boolean E(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        int i;
        if (tL_starGiftUnique == null) {
            return true;
        }
        i = ((e) this.j2).currentAccount;
        return zfb.v(i, false).k(tL_starGiftUnique.id) == null || cq7.g1().getInt("statusgiftpage", 0) >= 2;
    }

    @Override // xia
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        int i2;
        int i3;
        z6c z6cVar;
        TLRPC.EmojiStatus emojiStatus;
        oia[] oiaVarArr = this.i2;
        eq3 eq3Var = this.j2;
        if (l == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else if (tL_starGiftUnique != null) {
            i = ((e) eq3Var).currentAccount;
            TL_stars.SavedStarGift k = zfb.v(i, false).k(tL_starGiftUnique.id);
            if (k != null && cq7.g1().getInt("statusgiftpage", 0) < 2) {
                cq7.g1().edit().putInt("statusgiftpage", cq7.g1().getInt("statusgiftpage", 0) + 1).apply();
                Context context = getContext();
                i2 = ((e) eq3Var).currentAccount;
                i3 = ((e) eq3Var).currentAccount;
                long e = yuc.h(i3).e();
                z6cVar = ((e) eq3Var).resourceProvider;
                ndb ndbVar = new ndb(context, i2, e, z6cVar, null);
                ndbVar.n2(k, null);
                ndbVar.t2();
                ndbVar.show();
                oia oiaVar = oiaVarArr[0];
                if (oiaVar != null) {
                    eq3Var.Q0 = null;
                    oiaVar.dismiss();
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
        eq3Var.getMessagesController().B5(emojiStatus, tL_starGiftUnique);
        if (l != null) {
            ap apVar = eq3Var.J3;
            pl9 pl9Var = new pl9();
            long longValue = l.longValue();
            pl9Var.g = longValue;
            pl9Var.h = longValue;
            apVar.a(pl9Var);
        }
        oia oiaVar2 = oiaVarArr[0];
        if (oiaVar2 != null) {
            eq3Var.Q0 = null;
            oiaVar2.dismiss();
        }
    }
}
