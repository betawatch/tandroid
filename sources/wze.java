// default package

import android.content.Context;
import android.graphics.RectF;
import android.os.SystemClock;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class wze implements d8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ wze(Object obj, long j, TLObject tLObject, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = tLObject;
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [boolean] */
    @Override // d8f
    public final void a(Object obj) {
        ?? r0;
        byte b = this.a;
        boolean z = true;
        long j = this.b;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                i0f i0fVar = (i0f) obj3;
                xa7 xa7Var = (xa7) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                TLRPC.Message message = xa7Var.k;
                message.summaryText = tL_textWithEntities;
                if (tL_textWithEntities == null) {
                    message.summarizedOpen = false;
                }
                i0fVar.getMessagesStorage().d2(j, xa7Var.k);
                yv7.f(i0fVar.currentAccount).k(yv7.O1, xa7Var, Boolean.TRUE);
                break;
            case 1:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj3;
                Long l = (Long) obj;
                nm.r((b93) obj2);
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
                ((ze) obj2).r(150L);
                zm3 zm3Var = ((yl3) obj3).b;
                Boolean bool = zm3Var.K.bot_participant;
                if (bool != null && bool.booleanValue()) {
                    zm3Var.getMessagesController().k(this.b, zm3Var.getMessagesController().b2(Long.valueOf(zm3Var.L)), null, zm3Var, false, runnable, new cg(runnable, (byte) 12));
                    break;
                } else {
                    runnable.run();
                    break;
                }
                break;
            case 3:
                g15 g15Var = (g15) obj3;
                g15Var.d(j).c = (ArrayList) obj;
                g15Var.f(j, (nfd) obj2);
                break;
            case 4:
                ((d8f) obj2).a(j == ((db5) obj3).l() ? (oa5) obj : null);
                break;
            case 5:
                dec decVar = (dec) obj2;
                ((jg7) obj3).run();
                if (!((Boolean) obj).booleanValue()) {
                    l18.g(j);
                    l18.s(2131749412, decVar.gift);
                    break;
                }
                break;
            case 6:
                String str = (String) obj2;
                d28.x((TL_stars.TL_starGiftUnique) obj3, ((Boolean) obj).booleanValue() ? ki6.a0(null, null, 2131749404, str, d28.n(j)) : ki6.a0(null, null, 2131749484, str), null);
                break;
            case 7:
                RectF rectF = ProfileActivity.o7;
                ((ProfileActivity) obj3).R2((Context) obj2, j, (qxb) obj);
                break;
            case 8:
                c3b c3bVar = (c3b) obj3;
                gj7 gj7Var = (gj7) obj2;
                ahd ahdVar = (ahd) obj;
                if (ahdVar != null && ahdVar.level < gj7Var.r4.n2.f()) {
                    ki1 I0 = gj7Var.I0();
                    long j2 = this.b;
                    I0.b(j2, ahdVar, new yze((Object) c3bVar, (Object) ahdVar, j2, (Object) gj7Var, (byte) 8));
                    break;
                } else {
                    c3bVar.e2.setLoading(false);
                    c3bVar.E2(true);
                    break;
                }
            default:
                zfb zfbVar = (zfb) obj3;
                dcf dcfVar = (dcf) obj2;
                ArrayList arrayList = (ArrayList) obj;
                if (!zfbVar.i && zfbVar.q == dcfVar) {
                    StringBuilder sb = new StringBuilder("Dictation: captions: ");
                    sb.append(arrayList.size());
                    sb.append(" chunks kept, read in ");
                    sb.append(SystemClock.elapsedRealtime() - j);
                    g59.r(" ms", sb);
                    zfbVar.r = arrayList;
                    zfbVar.s = true;
                    zfbVar.a();
                    zfbVar.o();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ wze(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
