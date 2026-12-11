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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class vcc implements xkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ vcc(Object obj, long j, TLObject tLObject, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = tLObject;
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [boolean] */
    @Override // xkc
    public final void a(Object obj) {
        ?? r0;
        byte b = this.a;
        boolean z = true;
        long j = this.b;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                hdc hdcVar = (hdc) obj3;
                ca7 ca7Var = (ca7) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                TLRPC.Message message = ca7Var.k;
                message.summaryText = tL_textWithEntities;
                if (tL_textWithEntities == null) {
                    message.summarizedOpen = false;
                }
                hdcVar.getMessagesStorage().a2(j, ca7Var.k);
                ru7.f(hdcVar.currentAccount).k(ru7.O1, ca7Var, Boolean.TRUE);
                break;
            case 1:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj3;
                Long l = (Long) obj;
                am.r((i93) obj2);
                if (!dataSettingsActivity.W && System.currentTimeMillis() - j <= 120) {
                    z = false;
                }
                dataSettingsActivity.W = z;
                dataSettingsActivity.Y = l.longValue();
                dataSettingsActivity.X = false;
                if (dataSettingsActivity.a != null && (r0 = dataSettingsActivity.s) >= 0) {
                    dataSettingsActivity.t0(r0 == true ? 1 : 0);
                    break;
                }
                break;
            case 2:
                Runnable runnable = (Runnable) obj;
                ((ce) obj2).r(150L);
                am3 am3Var = ((xk3) obj3).b;
                Boolean bool = am3Var.H.bot_participant;
                if (bool != null && bool.booleanValue()) {
                    am3Var.getMessagesController().k(this.b, am3Var.getMessagesController().X1(Long.valueOf(am3Var.I)), null, am3Var, false, runnable, new ne(runnable, (byte) 12));
                    break;
                } else {
                    runnable.run();
                    break;
                }
                break;
            case 3:
                oz4 oz4Var = (oz4) obj3;
                oz4Var.d(j).c = (ArrayList) obj;
                oz4Var.f(j, (TL_payments.TL_StarGiftAuctionState) obj2);
                break;
            case 4:
                ((xkc) obj2).a(j == ((w85) obj3).l() ? (g85) obj : null);
                break;
            case 5:
                TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) obj2;
                ((fi7) obj3).run();
                if (!((Boolean) obj).booleanValue()) {
                    b08.g(j);
                    b08.s(2131749488, tL_messageActionStarGiftOnchainOffer.gift);
                    break;
                }
                break;
            case 6:
                String str = (String) obj2;
                q08.x((TL_stars.TL_starGiftUnique) obj3, ((Boolean) obj).booleanValue() ? jh6.a0(null, null, 2131749480, str, q08.n(j)) : jh6.a0(null, null, 2131749560, str));
                break;
            case 7:
                RectF rectF = ProfileActivity.s7;
                ((ProfileActivity) obj3).G2((Context) obj2, j, (TL_payments.connectedBotStarRef) obj);
                break;
            default:
                d3b d3bVar = (d3b) obj3;
                li7 li7Var = (li7) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus != null && tL_premium_boostsStatus.level < li7Var.n4.h2.f()) {
                    gi1 G0 = li7Var.G0();
                    long j2 = this.b;
                    G0.b(j2, tL_premium_boostsStatus, new xcc((Object) d3bVar, (Object) tL_premium_boostsStatus, j2, (Object) li7Var, (byte) 8));
                    break;
                } else {
                    d3bVar.b2.setLoading(false);
                    d3bVar.y2(true);
                    break;
                }
        }
    }

    public /* synthetic */ vcc(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
