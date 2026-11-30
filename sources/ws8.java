// default package

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ws8 extends y3a {
    public final /* synthetic */ o3a[] f2;
    public final /* synthetic */ ProfileActivity g2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ws8(ProfileActivity profileActivity, ProfileActivity profileActivity2, Activity activity, Integer num, int i, kqb kqbVar, int i2, o3a[] o3aVarArr) {
        super(profileActivity2, activity, true, num, i, true, kqbVar, i2);
        this.g2 = profileActivity;
        this.f2 = o3aVarArr;
    }

    @Override // y3a
    public final boolean F(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        int i;
        if (tL_starGiftUnique == null) {
            return true;
        }
        i = ((e) this.g2).currentAccount;
        return wza.v(i, false).k(tL_starGiftUnique.id) == null || ce7.e1().getInt("statusgiftpage", 0) >= 2;
    }

    @Override // y3a
    public final long getDialogId() {
        return this.g2.a();
    }

    @Override // y3a
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        TLRPC.EmojiStatus emojiStatus;
        int i;
        int i2;
        int i3;
        o3a[] o3aVarArr = this.f2;
        ProfileActivity profileActivity = this.g2;
        if (tL_starGiftUnique != null) {
            i = ((e) profileActivity).currentAccount;
            TL_stars.SavedStarGift k = wza.v(i, false).k(tL_starGiftUnique.id);
            if (k != null && ce7.e1().getInt("statusgiftpage", 0) < 2) {
                ce7.e1().edit().putInt("statusgiftpage", ce7.e1().getInt("statusgiftpage", 0) + 1).apply();
                Context context = getContext();
                i2 = ((e) profileActivity).currentAccount;
                i3 = ((e) profileActivity).currentAccount;
                kxa kxaVar = new kxa(context, i2, pdc.h(i3).e(), profileActivity.A0, null);
                kxaVar.o2(k, null);
                kxaVar.t2();
                kxaVar.show();
                o3a o3aVar = o3aVarArr[0];
                if (o3aVar != null) {
                    profileActivity.T5 = null;
                    o3aVar.dismiss();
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
        ce7 messagesController = profileActivity.getMessagesController();
        TLRPC.Chat chat = profileActivity.F2;
        messagesController.u5(chat == null ? 0L : -chat.id, emojiStatus, tL_starGiftUnique);
        tl tlVar = profileActivity.G;
        if (tlVar != null) {
            if (l != null) {
                tlVar.j(l.longValue(), true);
            } else if (profileActivity.F2 == null) {
                tlVar.g(profileActivity.h2(), true);
            } else {
                tlVar.g(null, true);
            }
            profileActivity.G.m(tL_starGiftUnique != null, true);
        }
        if (l != null) {
            ym ymVar = profileActivity.e0;
            e79 e79Var = new e79();
            long longValue = l.longValue();
            e79Var.g = longValue;
            e79Var.h = longValue;
            ymVar.a(e79Var);
        }
        profileActivity.L3();
        profileActivity.N3();
        o3a o3aVar2 = o3aVarArr[0];
        if (o3aVar2 != null) {
            profileActivity.T5 = null;
            o3aVar2.dismiss();
        }
    }
}
