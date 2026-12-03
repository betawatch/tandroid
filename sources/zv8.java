// default package

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class zv8 extends y6a {
    public final /* synthetic */ o6a[] f2;
    public final /* synthetic */ ProfileActivity g2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zv8(ProfileActivity profileActivity, ProfileActivity profileActivity2, Activity activity, Integer num, int i, stb stbVar, int i2, o6a[] o6aVarArr) {
        super(profileActivity2, activity, true, num, i, true, stbVar, i2);
        this.g2 = profileActivity;
        this.f2 = o6aVarArr;
    }

    @Override // y6a
    public final boolean F(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        int i;
        if (tL_starGiftUnique == null) {
            return true;
        }
        i = ((e) this.g2).currentAccount;
        return c3b.v(i, false).k(tL_starGiftUnique.id) == null || zg7.e1().getInt("statusgiftpage", 0) >= 2;
    }

    @Override // y6a
    public final long getDialogId() {
        return this.g2.a();
    }

    @Override // y6a
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        TLRPC.EmojiStatus emojiStatus;
        int i;
        int i2;
        int i3;
        o6a[] o6aVarArr = this.f2;
        ProfileActivity profileActivity = this.g2;
        if (tL_starGiftUnique != null) {
            i = ((e) profileActivity).currentAccount;
            TL_stars.SavedStarGift k = c3b.v(i, false).k(tL_starGiftUnique.id);
            if (k != null && zg7.e1().getInt("statusgiftpage", 0) < 2) {
                zg7.e1().edit().putInt("statusgiftpage", zg7.e1().getInt("statusgiftpage", 0) + 1).apply();
                Context context = getContext();
                i2 = ((e) profileActivity).currentAccount;
                i3 = ((e) profileActivity).currentAccount;
                q0b q0bVar = new q0b(context, i2, ygc.h(i3).e(), profileActivity.A0, null);
                q0bVar.i2(k, null);
                q0bVar.n2();
                q0bVar.show();
                o6a o6aVar = o6aVarArr[0];
                if (o6aVar != null) {
                    profileActivity.T5 = null;
                    o6aVar.dismiss();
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
        zg7 messagesController = profileActivity.getMessagesController();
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
            fa9 fa9Var = new fa9();
            long longValue = l.longValue();
            fa9Var.g = longValue;
            fa9Var.h = longValue;
            lnVar.a(fa9Var);
        }
        profileActivity.M3();
        profileActivity.O3();
        o6a o6aVar2 = o6aVarArr[0];
        if (o6aVar2 != null) {
            profileActivity.T5 = null;
            o6aVar2.dismiss();
        }
    }
}
