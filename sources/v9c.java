// default package

import android.content.Context;
import android.graphics.RectF;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v9c implements vhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ v9c(Object obj, long j, TLObject tLObject, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = tLObject;
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [boolean] */
    @Override // vhc
    public final void a(Object obj) {
        ?? r0;
        byte b = this.a;
        boolean z = true;
        long j = this.b;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                gac gacVar = (gac) obj3;
                z77 z77Var = (z77) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                TLRPC.Message message = z77Var.k;
                message.summaryText = tL_textWithEntities;
                if (tL_textWithEntities == null) {
                    message.summarizedOpen = false;
                }
                gacVar.getMessagesStorage().Z1(j, z77Var.k);
                or7.f(gacVar.currentAccount).k(or7.M1, z77Var, Boolean.TRUE);
                break;
            case 1:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj3;
                Long l = (Long) obj;
                gl.r((h83) obj2);
                if (!dataSettingsActivity.W && System.currentTimeMillis() - j <= 120) {
                    z = false;
                }
                dataSettingsActivity.W = z;
                dataSettingsActivity.Y = l.longValue();
                dataSettingsActivity.X = false;
                if (dataSettingsActivity.a != null && (r0 = dataSettingsActivity.s) >= 0) {
                    dataSettingsActivity.s0(r0 == true ? 1 : 0);
                    break;
                }
                break;
            case 2:
                Runnable runnable = (Runnable) obj;
                ((hd) obj2).q(150L);
                yk3 yk3Var = ((vj3) obj3).b;
                Boolean bool = yk3Var.H.bot_participant;
                if (bool != null && bool.booleanValue()) {
                    yk3Var.getMessagesController().k(this.b, yk3Var.getMessagesController().X1(Long.valueOf(yk3Var.I)), null, yk3Var, false, runnable, new sd(runnable, (byte) 12));
                    break;
                } else {
                    runnable.run();
                    break;
                }
                break;
            case 3:
                cy4 cy4Var = (cy4) obj3;
                cy4Var.d(j).c = (ArrayList) obj;
                cy4Var.f(j, (TL_payments.TL_StarGiftAuctionState) obj2);
                break;
            case 4:
                ((vhc) obj2).a(j == ((i65) obj3).l() ? (r55) obj : null);
                break;
            case 5:
                TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) obj2;
                ((ah7) obj3).run();
                if (!((Boolean) obj).booleanValue()) {
                    dx7.g(j);
                    dx7.s(2131749504, tL_messageActionStarGiftOnchainOffer.gift);
                    break;
                }
                break;
            case 6:
                String str = (String) obj2;
                qx7.v((TL_stars.TL_starGiftUnique) obj3, ((Boolean) obj).booleanValue() ? ue6.a0(null, null, 2131749496, str, qx7.l(j)) : ue6.a0(null, null, 2131749573, str));
                break;
            case 7:
                RectF rectF = ProfileActivity.Z6;
                ((ProfileActivity) obj3).v2((Context) obj2, j, (TL_payments.connectedBotStarRef) obj);
                break;
            default:
                xza xzaVar = (xza) obj3;
                fg7 fg7Var = (fg7) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus != null && tL_premium_boostsStatus.level < fg7Var.l4.g2.f()) {
                    lh1 G0 = fg7Var.G0();
                    long j2 = this.b;
                    G0.b(j2, tL_premium_boostsStatus, new x9c((Object) xzaVar, (Object) tL_premium_boostsStatus, j2, (Object) fg7Var, (byte) 8));
                    break;
                } else {
                    xzaVar.b2.setLoading(false);
                    xzaVar.v2(true);
                    break;
                }
        }
    }

    public /* synthetic */ v9c(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
