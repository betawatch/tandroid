// default package

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class wy8 extends m9a {
    public final /* synthetic */ c9a[] f2;
    public final /* synthetic */ ProfileActivity g2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wy8(ProfileActivity profileActivity, ProfileActivity profileActivity2, Activity activity, Integer num, int i, iwb iwbVar, int i2, c9a[] c9aVarArr) {
        super(profileActivity2, activity, true, num, i, true, iwbVar, i2);
        this.g2 = profileActivity;
        this.f2 = c9aVarArr;
    }

    @Override // m9a
    public final boolean F(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        int i;
        if (tL_starGiftUnique == null) {
            return true;
        }
        i = ((e) this.g2).currentAccount;
        return s5b.v(i, false).k(tL_starGiftUnique.id) == null || xi7.e1().getInt("statusgiftpage", 0) >= 2;
    }

    @Override // m9a
    public final long getDialogId() {
        return this.g2.a();
    }

    @Override // m9a
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        TLRPC.EmojiStatus emojiStatus;
        int i;
        int i2;
        int i3;
        c9a[] c9aVarArr = this.f2;
        ProfileActivity profileActivity = this.g2;
        if (tL_starGiftUnique != null) {
            i = ((e) profileActivity).currentAccount;
            TL_stars.SavedStarGift k = s5b.v(i, false).k(tL_starGiftUnique.id);
            if (k != null && xi7.e1().getInt("statusgiftpage", 0) < 2) {
                xi7.e1().edit().putInt("statusgiftpage", xi7.e1().getInt("statusgiftpage", 0) + 1).apply();
                Context context = getContext();
                i2 = ((e) profileActivity).currentAccount;
                i3 = ((e) profileActivity).currentAccount;
                h3b h3bVar = new h3b(context, i2, njc.h(i3).e(), profileActivity.A0, null);
                h3bVar.i2(k, null);
                h3bVar.o2();
                h3bVar.show();
                c9a c9aVar = c9aVarArr[0];
                if (c9aVar != null) {
                    profileActivity.k6 = null;
                    c9aVar.dismiss();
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
        TLRPC.EmojiStatus emojiStatus2 = emojiStatus;
        profileActivity.F = tL_starGiftUnique != null ? Long.valueOf(tL_starGiftUnique.id) : null;
        xi7 messagesController = profileActivity.getMessagesController();
        TLRPC.Chat chat = profileActivity.F2;
        messagesController.v5(chat == null ? 0L : -chat.id, emojiStatus2, tL_starGiftUnique, null);
        om omVar = profileActivity.G;
        if (omVar != null) {
            if (l != null) {
                omVar.j(l.longValue(), true);
            } else if (profileActivity.F2 == null) {
                omVar.g(profileActivity.r2(), true);
            } else {
                omVar.g(null, true);
            }
            profileActivity.G.m(tL_starGiftUnique != null, true);
        }
        if (l != null) {
            yn ynVar = profileActivity.e0;
            bd9 bd9Var = new bd9();
            long longValue = l.longValue();
            bd9Var.g = longValue;
            bd9Var.h = longValue;
            ynVar.a(bd9Var);
        }
        profileActivity.W3();
        profileActivity.Y3();
        c9a c9aVar2 = c9aVarArr[0];
        if (c9aVar2 != null) {
            profileActivity.k6 = null;
            c9aVar2.dismiss();
        }
    }
}
