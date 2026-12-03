// default package

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class yv8 extends x6a {
    public final /* synthetic */ n6a[] f2;
    public final /* synthetic */ ProfileActivity g2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yv8(ProfileActivity profileActivity, ProfileActivity profileActivity2, Activity activity, Integer num, int i, rtb rtbVar, int i2, n6a[] n6aVarArr) {
        super(profileActivity2, activity, true, num, i, true, rtbVar, i2);
        this.g2 = profileActivity;
        this.f2 = n6aVarArr;
    }

    @Override // x6a
    public final boolean F(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        int i;
        if (tL_starGiftUnique == null) {
            return true;
        }
        i = ((e) this.g2).currentAccount;
        return b3b.v(i, false).k(tL_starGiftUnique.id) == null || yg7.e1().getInt("statusgiftpage", 0) >= 2;
    }

    @Override // x6a
    public final long getDialogId() {
        return this.g2.a();
    }

    @Override // x6a
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        TLRPC.EmojiStatus emojiStatus;
        int i;
        int i2;
        int i3;
        n6a[] n6aVarArr = this.f2;
        ProfileActivity profileActivity = this.g2;
        if (tL_starGiftUnique != null) {
            i = ((e) profileActivity).currentAccount;
            TL_stars.SavedStarGift k = b3b.v(i, false).k(tL_starGiftUnique.id);
            if (k != null && yg7.e1().getInt("statusgiftpage", 0) < 2) {
                yg7.e1().edit().putInt("statusgiftpage", yg7.e1().getInt("statusgiftpage", 0) + 1).apply();
                Context context = getContext();
                i2 = ((e) profileActivity).currentAccount;
                i3 = ((e) profileActivity).currentAccount;
                p0b p0bVar = new p0b(context, i2, xgc.h(i3).e(), profileActivity.A0, null);
                p0bVar.i2(k, null);
                p0bVar.n2();
                p0bVar.show();
                n6a n6aVar = n6aVarArr[0];
                if (n6aVar != null) {
                    profileActivity.T5 = null;
                    n6aVar.dismiss();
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
        } else if (l == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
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
        profileActivity.F = tL_starGiftUnique != null ? Long.valueOf(tL_starGiftUnique.id) : null;
        yg7 messagesController = profileActivity.getMessagesController();
        TLRPC.Chat chat = profileActivity.F2;
        messagesController.t5(chat == null ? 0L : -chat.id, emojiStatus, tL_starGiftUnique);
        bm bmVar = profileActivity.G;
        if (bmVar != null) {
            if (l != null) {
                bmVar.j(l.longValue(), true);
            } else if (profileActivity.F2 == null) {
                bmVar.g(profileActivity.i2(), true);
            } else {
                bmVar.g(null, true);
            }
            profileActivity.G.m(tL_starGiftUnique != null, true);
        }
        if (l != null) {
            ln lnVar = profileActivity.e0;
            ea9 ea9Var = new ea9();
            long longValue = l.longValue();
            ea9Var.g = longValue;
            ea9Var.h = longValue;
            lnVar.a(ea9Var);
        }
        profileActivity.M3();
        profileActivity.O3();
        n6a n6aVar2 = n6aVarArr[0];
        if (n6aVar2 != null) {
            profileActivity.T5 = null;
            n6aVar2.dismiss();
        }
    }
}
