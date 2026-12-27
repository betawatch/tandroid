// default package

import android.content.Context;
import android.graphics.RectF;
import android.os.SystemClock;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class z8e implements qhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ z8e(Object obj, long j, TLObject tLObject, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = tLObject;
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [boolean] */
    @Override // qhe
    public final void a(Object obj) {
        ?? r0;
        byte b = this.a;
        boolean z = true;
        long j = this.b;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                l9e l9eVar = (l9e) obj3;
                vh7 vh7Var = (vh7) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                TLRPC.Message message = vh7Var.k;
                message.summaryText = tL_textWithEntities;
                if (tL_textWithEntities == null) {
                    message.summarizedOpen = false;
                }
                l9eVar.getMessagesStorage().d2(j, vh7Var.k);
                e38.f(l9eVar.currentAccount).k(e38.O1, vh7Var, Boolean.TRUE);
                break;
            case 1:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj3;
                Long l = (Long) obj;
                an.r((yb3) obj2);
                if (!dataSettingsActivity.Z && System.currentTimeMillis() - j <= 120) {
                    z = false;
                }
                dataSettingsActivity.Z = z;
                dataSettingsActivity.b0 = l.longValue();
                dataSettingsActivity.a0 = false;
                if (dataSettingsActivity.a != null && (r0 = dataSettingsActivity.s) >= 0) {
                    dataSettingsActivity.A0(r0 == true ? 1 : 0);
                    break;
                }
                break;
            case 2:
                Runnable runnable = (Runnable) obj;
                ((df) obj2).r(150L);
                zp3 zp3Var = ((wo3) obj3).b;
                Boolean bool = zp3Var.K.bot_participant;
                if (bool != null && bool.booleanValue()) {
                    zp3Var.getMessagesController().k(this.b, zp3Var.getMessagesController().b2(Long.valueOf(zp3Var.L)), null, zp3Var, false, runnable, new pf(runnable, (byte) 12));
                    break;
                } else {
                    runnable.run();
                    break;
                }
                break;
            case 3:
                h55 h55Var = (h55) obj3;
                h55Var.d(j).c = (ArrayList) obj;
                h55Var.f(j, (TL_payments.TL_StarGiftAuctionState) obj2);
                break;
            case 4:
                ((qhe) obj2).a(j == ((hf5) obj3).l() ? (re5) obj : null);
                break;
            case 5:
                TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) obj2;
                ((rn7) obj3).run();
                if (!((Boolean) obj).booleanValue()) {
                    b98.g(j);
                    b98.s(2131749412, tL_messageActionStarGiftOnchainOffer.gift);
                    break;
                }
                break;
            case 6:
                String str = (String) obj2;
                u98.x((TL_stars.TL_starGiftUnique) obj3, ((Boolean) obj).booleanValue() ? qo6.a0(null, null, 2131749404, str, u98.n(j)) : qo6.a0(null, null, 2131749484, str), null);
                break;
            case 7:
                RectF rectF = ProfileActivity.o7;
                ((ProfileActivity) obj3).R2((Context) obj2, j, (j2c) obj);
                break;
            case 8:
                geb gebVar = (geb) obj3;
                kq7 kq7Var = (kq7) obj2;
                opc opcVar = (opc) obj;
                if (opcVar != null && opcVar.level < kq7Var.r4.o2.f()) {
                    vj1 I0 = kq7Var.I0();
                    long j2 = this.b;
                    I0.b(j2, opcVar, new b9e((Object) gebVar, (Object) opcVar, j2, (Object) kq7Var, (byte) 8));
                    break;
                } else {
                    gebVar.e2.setLoading(false);
                    gebVar.E2(true);
                    break;
                }
            default:
                jrb jrbVar = (jrb) obj3;
                sle sleVar = (sle) obj2;
                ArrayList arrayList = (ArrayList) obj;
                if (!jrbVar.i && jrbVar.q == sleVar) {
                    StringBuilder sb = new StringBuilder("Dictation: captions: ");
                    sb.append(arrayList.size());
                    sb.append(" chunks kept, read in ");
                    sb.append(SystemClock.elapsedRealtime() - j);
                    de9.r(" ms", sb);
                    jrbVar.r = arrayList;
                    jrbVar.s = true;
                    jrbVar.a();
                    jrbVar.o();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ z8e(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
