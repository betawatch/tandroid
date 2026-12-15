// default package

import android.content.Context;
import android.graphics.RectF;
import android.os.SystemClock;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class xec implements zmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ xec(Object obj, long j, TLObject tLObject, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = tLObject;
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [boolean] */
    @Override // zmc
    public final void a(Object obj) {
        ?? r0;
        byte b = this.a;
        boolean z = true;
        long j = this.b;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                jfc jfcVar = (jfc) obj3;
                bb7 bb7Var = (bb7) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                TLRPC.Message message = bb7Var.k;
                message.summaryText = tL_textWithEntities;
                if (tL_textWithEntities == null) {
                    message.summarizedOpen = false;
                }
                jfcVar.getMessagesStorage().c2(j, bb7Var.k);
                sv7.f(jfcVar.currentAccount).k(sv7.O1, bb7Var, Boolean.TRUE);
                break;
            case 1:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj3;
                Long l = (Long) obj;
                bm.r((w93) obj2);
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
                ((de) obj2).r(150L);
                om3 om3Var = ((ll3) obj3).b;
                Boolean bool = om3Var.H.bot_participant;
                if (bool != null && bool.booleanValue()) {
                    om3Var.getMessagesController().k(this.b, om3Var.getMessagesController().X1(Long.valueOf(om3Var.I)), null, om3Var, false, runnable, new oe(runnable, (byte) 12));
                    break;
                } else {
                    runnable.run();
                    break;
                }
                break;
            case 3:
                f05 f05Var = (f05) obj3;
                f05Var.d(j).c = (ArrayList) obj;
                f05Var.f(j, (TL_payments.TL_StarGiftAuctionState) obj2);
                break;
            case 4:
                ((zmc) obj2).a(j == ((q95) obj3).l() ? (z85) obj : null);
                break;
            case 5:
                TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) obj2;
                ((gj7) obj3).run();
                if (!((Boolean) obj).booleanValue()) {
                    e18.g(j);
                    e18.s(2131749479, tL_messageActionStarGiftOnchainOffer.gift);
                    break;
                }
                break;
            case 6:
                String str = (String) obj2;
                w18.x((TL_stars.TL_starGiftUnique) obj3, ((Boolean) obj).booleanValue() ? ii6.a0(null, null, 2131749471, str, w18.n(j)) : ii6.a0(null, null, 2131749551, str), null);
                break;
            case 7:
                RectF rectF = ProfileActivity.s7;
                ((ProfileActivity) obj3).G2((Context) obj2, j, (TL_payments.connectedBotStarRef) obj);
                break;
            case 8:
                t4b t4bVar = (t4b) obj3;
                mj7 mj7Var = (mj7) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus != null && tL_premium_boostsStatus.level < mj7Var.n4.g2.f()) {
                    ji1 G0 = mj7Var.G0();
                    long j2 = this.b;
                    G0.b(j2, tL_premium_boostsStatus, new zec((Object) t4bVar, (Object) tL_premium_boostsStatus, j2, (Object) mj7Var, (byte) 8));
                    break;
                } else {
                    t4bVar.b2.setLoading(false);
                    t4bVar.x2(true);
                    break;
                }
            default:
                vhb vhbVar = (vhb) obj3;
                wpc wpcVar = (wpc) obj2;
                ArrayList arrayList = (ArrayList) obj;
                if (!vhbVar.h && vhbVar.p == wpcVar) {
                    StringBuilder sb = new StringBuilder("Dictation: captions: ");
                    sb.append(arrayList.size());
                    sb.append(" chunks kept, read in ");
                    sb.append(SystemClock.elapsedRealtime() - j);
                    qs9.r(" ms", sb);
                    vhbVar.q = arrayList;
                    vhbVar.r = true;
                    vhbVar.a();
                    vhbVar.m();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ xec(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
