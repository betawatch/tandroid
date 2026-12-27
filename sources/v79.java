// default package

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class v79 extends pja {
    public final /* synthetic */ gja[] i2;
    public final /* synthetic */ ProfileActivity j2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v79(ProfileActivity profileActivity, ProfileActivity profileActivity2, Activity activity, Integer num, int i, krd krdVar, int i2, gja[] gjaVarArr) {
        super(profileActivity2, activity, true, num, i, true, krdVar, i2);
        this.j2 = profileActivity;
        this.i2 = gjaVarArr;
    }

    @Override // pja
    public final boolean E(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        int i;
        if (tL_starGiftUnique == null) {
            return true;
        }
        i = ((e) this.j2).currentAccount;
        return sgb.v(i, false).k(tL_starGiftUnique.id) == null || kq7.g1().getInt("statusgiftpage", 0) >= 2;
    }

    @Override // pja
    public final long getDialogId() {
        return this.j2.a();
    }

    @Override // pja
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        TLRPC.EmojiStatus emojiStatus;
        int i;
        int i2;
        int i3;
        gja[] gjaVarArr = this.i2;
        ProfileActivity profileActivity = this.j2;
        if (tL_starGiftUnique != null) {
            i = ((e) profileActivity).currentAccount;
            TL_stars.SavedStarGift k = sgb.v(i, false).k(tL_starGiftUnique.id);
            if (k != null && kq7.g1().getInt("statusgiftpage", 0) < 2) {
                kq7.g1().edit().putInt("statusgiftpage", kq7.g1().getInt("statusgiftpage", 0) + 1).apply();
                Context context = getContext();
                i2 = ((e) profileActivity).currentAccount;
                i3 = ((e) profileActivity).currentAccount;
                geb gebVar = new geb(context, i2, mfe.h(i3).e(), profileActivity.D0, null);
                gebVar.n2(k, null);
                gebVar.t2();
                gebVar.show();
                gja gjaVar = gjaVarArr[0];
                if (gjaVar != null) {
                    profileActivity.f6 = null;
                    gjaVar.dismiss();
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
        kq7 messagesController = profileActivity.getMessagesController();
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
            jm9 jm9Var = new jm9();
            long longValue = l.longValue();
            jm9Var.g = longValue;
            jm9Var.h = longValue;
            yoVar.a(jm9Var);
        }
        profileActivity.j4();
        profileActivity.l4();
        gja gjaVar2 = gjaVarArr[0];
        if (gjaVar2 != null) {
            profileActivity.f6 = null;
            gjaVar2.dismiss();
        }
    }
}
