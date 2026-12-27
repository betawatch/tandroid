// default package

import android.content.Context;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.VoIPPreNotificationService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stats;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class x3b implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ x3b(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0247  */
    @Override // org.telegram.tgnet.RequestDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        String str;
        String str2;
        String str3;
        long[] jArr;
        byte b = 28;
        byte b2 = 11;
        byte b3 = 19;
        byte b4 = 1;
        byte b5 = 4;
        byte b6 = 0;
        switch (this.a) {
            case 0:
                Utilities.d.b(new l69(this.b, (Object) tLObject, (Object) tL_error, this.c, (byte) 25));
                break;
            case 1:
                Utilities.d.b(new l69(this.b, (Object) tLObject, (Object) tL_error, this.c, (byte) 26));
                break;
            case 2:
                geb gebVar = (geb) this.b;
                df dfVar = (df) this.c;
                if (tLObject instanceof TL_stars.TL_payments_uniqueStarGift) {
                    TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift = (TL_stars.TL_payments_uniqueStarGift) tLObject;
                    kq7.w1(gebVar.a).q4(tL_payments_uniqueStarGift.users, false);
                    kq7.w1(gebVar.a).j4(tL_payments_uniqueStarGift.chats, false);
                    if (tL_payments_uniqueStarGift.gift instanceof TL_stars.TL_starGiftUnique) {
                        an.h3(new jbb(gebVar, tL_payments_uniqueStarGift, b2));
                        break;
                    }
                }
                an.h3(new tja(dfVar, tL_error, b));
                break;
            case 3:
                an.h3(new nbb(this.b, (Object) tLObject, this.c, (Object) tL_error, (byte) 0));
                break;
            case 4:
                geb gebVar2 = (geb) this.b;
                t4c t4cVar = (t4c) this.c;
                if (tLObject instanceof TLRPC.Updates) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    kq7.w1(gebVar2.a).q4(updates.users, false);
                    kq7.w1(gebVar2.a).j4(updates.chats, false);
                }
                an.h3(new nbb((a38) gebVar2, tL_error, tLObject, (Object) t4cVar, (byte) 1));
                break;
            case 5:
                an.h3(new kta(b3, tLObject, (e) this.b, (String) this.c));
                break;
            case 6:
                an.h3(new kta(this.b, (Object) tLObject, this.c, (byte) 20));
                break;
            case 7:
                an.h3(new tj1((sgb) this.b, tLObject, tL_error, (qhe) this.c));
                break;
            case 8:
                rkb rkbVar = (rkb) this.b;
                ihe iheVar = (ihe) this.c;
                byte b7 = rkbVar.i;
                String str4 = null;
                if (tL_error == null) {
                    if (tLObject instanceof TL_stats.TL_statsGraph) {
                        try {
                            on1 n0 = elb.n0(new JSONObject(((TL_stats.TL_statsGraph) tLObject).json.data), b7, rkbVar.m);
                            try {
                                str4 = ((TL_stats.TL_statsGraph) tLObject).zoom_token;
                                if (b7 == 4 && (jArr = n0.a) != null && jArr.length > 0) {
                                    long j = jArr[jArr.length - 1];
                                    rkbVar.e = new m9b(n0, j);
                                    rkbVar.c = j;
                                }
                                str3 = str4;
                                str4 = n0;
                            } catch (JSONException e) {
                                e = e;
                                str3 = str4;
                                str4 = n0;
                                e.printStackTrace();
                                if (tLObject instanceof TL_stats.TL_statsGraphError) {
                                }
                                str = str4;
                                str2 = str3;
                                an.h3(new nbb((Object) rkbVar, (Object) str, (Object) str2, (Object) iheVar, (byte) 5));
                                return;
                            }
                        } catch (JSONException e2) {
                            e = e2;
                            str3 = null;
                        }
                    } else {
                        str3 = null;
                    }
                    if (tLObject instanceof TL_stats.TL_statsGraphError) {
                        rkbVar.l = false;
                        rkbVar.a = true;
                        rkbVar.b = ((TL_stats.TL_statsGraphError) tLObject).error;
                    }
                    str = str4;
                    str2 = str3;
                } else {
                    str = null;
                    str2 = null;
                }
                an.h3(new nbb((Object) rkbVar, (Object) str, (Object) str2, (Object) iheVar, (byte) 5));
                break;
            case 9:
                an.h3(new nbb(this.b, (Object) tLObject, this.c, (Object) tL_error, (byte) 6));
                break;
            case 10:
                an.h3(new nbb((a38) this.b, tL_error, tLObject, this.c, (byte) 8));
                break;
            case 11:
                an.h3(new nbb((a38) this.b, tL_error, tLObject, this.c, (byte) 9));
                break;
            case 12:
                hob hobVar = (hob) this.b;
                tad tadVar = (tad) this.c;
                if (tLObject instanceof cmc) {
                    an.h3(new kta(hobVar, tadVar, (cmc) tLObject, b));
                    break;
                }
                break;
            case 13:
                an.h3(new yob((zob) this.b, tLObject, (Runnable) this.c, b6));
                break;
            case 14:
                an.h3(new nbb(this.b, (Object) tLObject, this.c, (Object) tL_error, (byte) 10));
                break;
            case 15:
                an.h3(new yob(this.b, (Object) tLObject, this.c, (byte) 5));
                break;
            case 16:
                an.h3(new nbb(this.b, this.c, tLObject, (Object) tL_error, (byte) 13));
                break;
            case 17:
                an.h3(new yob((nrd) this.b, tLObject, (nrd) this.c, b2));
                break;
            case 18:
                an.h3(new yob(this.b, this.c, (Object) tL_error, (byte) 13));
                break;
            case 19:
                tud tudVar = (tud) this.b;
                hvc hvcVar = (hvc) this.c;
                tudVar.getClass();
                if (!(tLObject instanceof TLRPC.TL_theme)) {
                    an.h3(new yob((Object) tudVar, (Object) tL_error, (Object) hvcVar, (byte) 12));
                    break;
                } else {
                    an.h3(new lpb(tudVar, (TLRPC.TL_theme) tLObject, (byte) 29));
                    break;
                }
            case 20:
                an.h3(new yob(this.b, (Object) tLObject, this.c, (byte) 15));
                break;
            case 21:
                an.h3(new yob(b3, (q3e) this.b, (String) this.c, tLObject));
                break;
            case 22:
                kq7 kq7Var = (kq7) this.b;
                a5d a5dVar = (a5d) this.c;
                if (!(tLObject instanceof TLRPC.Updates)) {
                    if (tL_error != null && a41.a) {
                        StringBuilder sb = new StringBuilder("saving local transcription of msg_id=");
                        sb.append(a5dVar.id);
                        sb.append(" failed: ");
                        de9.r(tL_error.text, sb);
                        break;
                    }
                } else {
                    kq7Var.f4((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            case 23:
                an.h3(new nbb((a38) this.b, tL_error, tLObject, this.c, (byte) 17));
                break;
            case 24:
                an.h3(new nbb(this.b, (Object) tLObject, this.c, (Object) tL_error, (byte) 21));
                break;
            case 25:
                ybe ybeVar = (ybe) this.b;
                byte[] bArr = (byte[]) this.c;
                if (tL_error != null) {
                    an.h3(new tbe(ybeVar, tL_error, (byte) 2));
                    break;
                } else {
                    an.h3(new sbe(ybeVar, bArr, b4));
                    break;
                }
            case 26:
                an.i3(new nbb((yfe) this.b, (String) this.c, tL_error, tLObject), 2L);
                break;
            case 27:
                an.h3(new nbb(this.b, this.c, tLObject, (Object) tL_error, (byte) 25));
                break;
            case 28:
                an.h3(new yle((rpe) this.b, tLObject, (rid) this.c, b5));
                break;
            default:
                VoIPPreNotificationService.lambda$acknowledge$3((Context) this.b, (Runnable) this.c, tLObject, tL_error);
                break;
        }
    }
}
