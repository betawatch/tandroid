// default package

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class vl3 extends qba {
    public final /* synthetic */ hba[] i2;
    public final /* synthetic */ an3 j2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vl3(an3 an3Var, an3 an3Var2, Activity activity, Integer num, ule uleVar, hba[] hbaVarArr) {
        super(an3Var2, activity, true, num, 0, uleVar);
        this.j2 = an3Var;
        this.i2 = hbaVarArr;
    }

    @Override // qba
    public final boolean E(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        int i;
        if (tL_starGiftUnique == null) {
            return true;
        }
        i = ((e) this.j2).currentAccount;
        return h7b.v(i, false).k(tL_starGiftUnique.id) == null || mk7.g1().getInt("statusgiftpage", 0) >= 2;
    }

    @Override // qba
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        int i2;
        int i3;
        ule uleVar;
        TLRPC.EmojiStatus emojiStatus;
        hba[] hbaVarArr = this.i2;
        an3 an3Var = this.j2;
        if (l == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else if (tL_starGiftUnique != null) {
            i = ((e) an3Var).currentAccount;
            voc k = h7b.v(i, false).k(tL_starGiftUnique.id);
            if (k != null && mk7.g1().getInt("statusgiftpage", 0) < 2) {
                mk7.g1().edit().putInt("statusgiftpage", mk7.g1().getInt("statusgiftpage", 0) + 1).apply();
                Context context = getContext();
                i2 = ((e) an3Var).currentAccount;
                i3 = ((e) an3Var).currentAccount;
                long e = t9f.h(i3).e();
                uleVar = ((e) an3Var).resourceProvider;
                v4b v4bVar = new v4b(context, i2, e, uleVar, null);
                v4bVar.m2(k, null);
                v4bVar.t2();
                v4bVar.show();
                hba hbaVar = hbaVarArr[0];
                if (hbaVar != null) {
                    an3Var.Q0 = null;
                    hbaVar.dismiss();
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
        an3Var.getMessagesController().A5(emojiStatus, tL_starGiftUnique);
        if (l != null) {
            lo loVar = an3Var.J3;
            af9 af9Var = new af9();
            long longValue = l.longValue();
            af9Var.g = longValue;
            af9Var.h = longValue;
            loVar.a(af9Var);
        }
        hba hbaVar2 = hbaVarArr[0];
        if (hbaVar2 != null) {
            an3Var.Q0 = null;
            hbaVar2.dismiss();
        }
    }
}
