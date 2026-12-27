// default package

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class w69 extends pia {
    public final /* synthetic */ gia[] i2;
    public final /* synthetic */ ProfileActivity j2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w69(ProfileActivity profileActivity, ProfileActivity profileActivity2, Activity activity, Integer num, int i, bqd bqdVar, int i2, gia[] giaVarArr) {
        super(profileActivity2, activity, true, num, i, true, bqdVar, i2);
        this.j2 = profileActivity;
        this.i2 = giaVarArr;
    }

    @Override // pia
    public final boolean E(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        int i;
        if (tL_starGiftUnique == null) {
            return true;
        }
        i = ((e) this.j2).currentAccount;
        return tfb.v(i, false).k(tL_starGiftUnique.id) == null || wp7.g1().getInt("statusgiftpage", 0) >= 2;
    }

    @Override // pia
    public final long getDialogId() {
        return this.j2.a();
    }

    @Override // pia
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        TLRPC.EmojiStatus emojiStatus;
        int i;
        int i2;
        int i3;
        gia[] giaVarArr = this.i2;
        ProfileActivity profileActivity = this.j2;
        if (tL_starGiftUnique != null) {
            i = ((e) profileActivity).currentAccount;
            TL_stars.SavedStarGift k = tfb.v(i, false).k(tL_starGiftUnique.id);
            if (k != null && wp7.g1().getInt("statusgiftpage", 0) < 2) {
                wp7.g1().edit().putInt("statusgiftpage", wp7.g1().getInt("statusgiftpage", 0) + 1).apply();
                Context context = getContext();
                i2 = ((e) profileActivity).currentAccount;
                i3 = ((e) profileActivity).currentAccount;
                hdb hdbVar = new hdb(context, i2, aee.h(i3).e(), profileActivity.D0, null);
                hdbVar.n2(k, null);
                hdbVar.t2();
                hdbVar.show();
                gia giaVar = giaVarArr[0];
                if (giaVar != null) {
                    profileActivity.f6 = null;
                    giaVar.dismiss();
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
        profileActivity.I = tL_starGiftUnique != null ? Long.valueOf(tL_starGiftUnique.id) : null;
        wp7 messagesController = profileActivity.getMessagesController();
        TLRPC.Chat chat = profileActivity.I2;
        messagesController.B5(chat == null ? 0L : -chat.id, emojiStatus2, tL_starGiftUnique, null);
        nn nnVar = profileActivity.J;
        if (nnVar != null) {
            if (l != null) {
                nnVar.j(l.longValue(), true);
            } else if (profileActivity.I2 == null) {
                nnVar.g(profileActivity.w2(), true);
            } else {
                nnVar.g(null, true);
            }
            profileActivity.J.m(tL_starGiftUnique != null, true);
        }
        if (l != null) {
            yo yoVar = profileActivity.h0;
            kl9 kl9Var = new kl9();
            long longValue = l.longValue();
            kl9Var.g = longValue;
            kl9Var.h = longValue;
            yoVar.a(kl9Var);
        }
        profileActivity.j4();
        profileActivity.l4();
        gia giaVar2 = giaVarArr[0];
        if (giaVar2 != null) {
            profileActivity.f6 = null;
            giaVar2.dismiss();
        }
    }
}
