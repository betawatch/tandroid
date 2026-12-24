// default package

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class y79 extends xja {
    public final /* synthetic */ oja[] i2;
    public final /* synthetic */ ProfileActivity j2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y79(ProfileActivity profileActivity, ProfileActivity profileActivity2, Activity activity, Integer num, int i, h8c h8cVar, int i2, oja[] ojaVarArr) {
        super(profileActivity2, activity, true, num, i, true, h8cVar, i2);
        this.j2 = profileActivity;
        this.i2 = ojaVarArr;
    }

    @Override // xja
    public final boolean E(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        int i;
        if (tL_starGiftUnique == null) {
            return true;
        }
        i = ((e) this.j2).currentAccount;
        return ygb.v(i, false).k(tL_starGiftUnique.id) == null || pq7.f1().getInt("statusgiftpage", 0) >= 2;
    }

    @Override // xja
    public final long getDialogId() {
        return this.j2.a();
    }

    @Override // xja
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        TLRPC.EmojiStatus emojiStatus;
        int i;
        int i2;
        int i3;
        oja[] ojaVarArr = this.i2;
        ProfileActivity profileActivity = this.j2;
        if (tL_starGiftUnique != null) {
            i = ((e) profileActivity).currentAccount;
            TL_stars.SavedStarGift k = ygb.v(i, false).k(tL_starGiftUnique.id);
            if (k != null && pq7.f1().getInt("statusgiftpage", 0) < 2) {
                pq7.f1().edit().putInt("statusgiftpage", pq7.f1().getInt("statusgiftpage", 0) + 1).apply();
                Context context = getContext();
                i2 = ((e) profileActivity).currentAccount;
                i3 = ((e) profileActivity).currentAccount;
                meb mebVar = new meb(context, i2, hwc.h(i3).e(), profileActivity.D0, null);
                mebVar.n2(k, null);
                mebVar.t2();
                mebVar.show();
                oja ojaVar = ojaVarArr[0];
                if (ojaVar != null) {
                    profileActivity.f6 = null;
                    ojaVar.dismiss();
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
        pq7 messagesController = profileActivity.getMessagesController();
        TLRPC.Chat chat = profileActivity.I2;
        messagesController.z5(chat == null ? 0L : -chat.id, emojiStatus2, tL_starGiftUnique, null);
        pn pnVar = profileActivity.J;
        if (pnVar != null) {
            if (l != null) {
                pnVar.j(l.longValue(), true);
            } else if (profileActivity.I2 == null) {
                pnVar.g(profileActivity.w2(), true);
            } else {
                pnVar.g(null, true);
            }
            profileActivity.J.m(tL_starGiftUnique != null, true);
        }
        if (l != null) {
            ap apVar = profileActivity.h0;
            pm9 pm9Var = new pm9();
            long longValue = l.longValue();
            pm9Var.g = longValue;
            pm9Var.h = longValue;
            apVar.a(pm9Var);
        }
        profileActivity.j4();
        profileActivity.l4();
        oja ojaVar2 = ojaVarArr[0];
        if (ojaVar2 != null) {
            profileActivity.f6 = null;
            ojaVar2.dismiss();
        }
    }
}
