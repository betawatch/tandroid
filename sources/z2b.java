// default package

import android.content.Context;
import android.content.SharedPreferences;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.VoIPPreNotificationService;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stats;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class z2b implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ z2b(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0264  */
    @Override // org.telegram.tgnet.RequestDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        String str;
        String str2;
        String str3;
        JSONException jSONException;
        long[] jArr;
        byte b = 4;
        byte b2 = 18;
        byte b3 = 1;
        switch (this.a) {
            case 0:
                Utilities.d.b(new m59(this.b, (Object) tLObject, (Object) tL_error, this.c, (byte) 26));
                break;
            case 1:
                hdb hdbVar = (hdb) this.b;
                df dfVar = (df) this.c;
                if (tLObject instanceof TL_stars.TL_payments_uniqueStarGift) {
                    TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift = (TL_stars.TL_payments_uniqueStarGift) tLObject;
                    wp7.w1(hdbVar.a).q4(tL_payments_uniqueStarGift.users, false);
                    wp7.w1(hdbVar.a).j4(tL_payments_uniqueStarGift.chats, false);
                    if (tL_payments_uniqueStarGift.gift instanceof TL_stars.TL_starGiftUnique) {
                        an.h3(new uab((Object) hdbVar, (Object) tL_payments_uniqueStarGift, (byte) 8));
                        break;
                    }
                }
                an.h3(new oma((Object) dfVar, (Object) tL_error, (byte) 25));
                break;
            case 2:
                an.h3(new nab(this.b, (Object) tLObject, this.c, (Object) tL_error, (byte) 0));
                break;
            case 3:
                hdb hdbVar2 = (hdb) this.b;
                m3c m3cVar = (m3c) this.c;
                if (tLObject instanceof TLRPC.Updates) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    wp7.w1(hdbVar2.a).q4(updates.users, false);
                    wp7.w1(hdbVar2.a).j4(updates.chats, false);
                }
                an.h3(new nab((m28) hdbVar2, tL_error, tLObject, (Object) m3cVar, (byte) 1));
                break;
            case 4:
                an.h3(new hxa((Object) tLObject, this.b, (String) this.c, b2));
                break;
            case 5:
                an.h3(new hxa(this.b, (Object) tLObject, this.c, (byte) 19));
                break;
            case 6:
                an.h3(new sj1((tfb) this.b, tLObject, tL_error, (ege) this.c));
                break;
            case 7:
                sjb sjbVar = (sjb) this.b;
                wfe wfeVar = (wfe) this.c;
                byte b4 = sjbVar.i;
                String str4 = null;
                if (tL_error == null) {
                    if (tLObject instanceof TL_stats.TL_statsGraph) {
                        try {
                            nn1 n0 = fkb.n0(new JSONObject(((TL_stats.TL_statsGraph) tLObject).json.data), b4, sjbVar.m);
                            try {
                                str4 = ((TL_stats.TL_statsGraph) tLObject).zoom_token;
                                if (b4 == 4 && (jArr = n0.a) != null && jArr.length > 0) {
                                    long j = jArr[jArr.length - 1];
                                    sjbVar.e = new n8b(n0, j);
                                    sjbVar.c = j;
                                }
                                str3 = str4;
                                str4 = n0;
                            } catch (JSONException e) {
                                jSONException = e;
                                str3 = str4;
                                str4 = n0;
                                jSONException.printStackTrace();
                                if (tLObject instanceof TL_stats.TL_statsGraphError) {
                                }
                                str = str4;
                                str2 = str3;
                                an.h3(new nab((Object) sjbVar, (Object) str, (Object) str2, (Object) wfeVar, (byte) 5));
                                return;
                            }
                        } catch (JSONException e2) {
                            jSONException = e2;
                            str3 = null;
                        }
                    } else {
                        str3 = null;
                    }
                    if (tLObject instanceof TL_stats.TL_statsGraphError) {
                        sjbVar.l = false;
                        sjbVar.a = true;
                        sjbVar.b = ((TL_stats.TL_statsGraphError) tLObject).error;
                    }
                    str = str4;
                    str2 = str3;
                } else {
                    str = null;
                    str2 = null;
                }
                an.h3(new nab((Object) sjbVar, (Object) str, (Object) str2, (Object) wfeVar, (byte) 5));
                break;
            case 8:
                an.h3(new nab(this.b, (Object) tLObject, this.c, (Object) tL_error, (byte) 6));
                break;
            case 9:
                an.h3(new nab((m28) this.b, tL_error, tLObject, this.c, (byte) 8));
                break;
            case 10:
                an.h3(new nab((m28) this.b, tL_error, tLObject, this.c, (byte) 9));
                break;
            case 11:
                inb inbVar = (inb) this.b;
                j9d j9dVar = (j9d) this.c;
                if (tLObject instanceof ukc) {
                    an.h3(new hxa((Object) inbVar, (Object) j9dVar, tLObject, (byte) 27));
                    break;
                }
                break;
            case 12:
                an.h3(new hxa(this.b, (Object) tLObject, this.c, (byte) 29));
                break;
            case 13:
                an.h3(new nab(this.b, (Object) tLObject, this.c, (Object) tL_error, (byte) 10));
                break;
            case 14:
                an.h3(new znb((lsb) this.b, tLObject, (wp7) this.c, b));
                break;
            case 15:
                an.h3(new nab(this.b, this.c, tLObject, (Object) tL_error, (byte) 13));
                break;
            case 16:
                an.h3(new znb((eqd) this.b, tLObject, (eqd) this.c, (byte) 10));
                break;
            case 17:
                an.h3(new znb((jtd) this.b, (String) this.c, tL_error, (byte) 12));
                break;
            case 18:
                jtd jtdVar = (jtd) this.b;
                ztc ztcVar = (ztc) this.c;
                jtdVar.getClass();
                if (!(tLObject instanceof TLRPC.TL_theme)) {
                    an.h3(new znb(jtdVar, tL_error, ztcVar, (byte) 11));
                    break;
                } else {
                    an.h3(new yob(jtdVar, (TLRPC.TL_theme) tLObject, (byte) 26));
                    break;
                }
            case 19:
                an.h3(new znb((ovd) this.b, tLObject, (SharedPreferences) this.c, (byte) 14));
                break;
            case 20:
                an.h3(new znb((d2e) this.b, (String) this.c, tLObject, b2));
                break;
            case 21:
                wp7 wp7Var = (wp7) this.b;
                s3d s3dVar = (s3d) this.c;
                if (!(tLObject instanceof TLRPC.Updates)) {
                    if (tL_error != null && z31.a) {
                        StringBuilder sb = new StringBuilder("saving local transcription of msg_id=");
                        sb.append(s3dVar.id);
                        sb.append(" failed: ");
                        dd9.r(tL_error.text, sb);
                        break;
                    }
                } else {
                    wp7Var.f4((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            case 22:
                an.h3(new nab((m28) this.b, tL_error, tLObject, this.c, (byte) 17));
                break;
            case 23:
                an.h3(new nab(this.b, (Object) tLObject, this.c, (Object) tL_error, (byte) 21));
                break;
            case 24:
                mae maeVar = (mae) this.b;
                byte[] bArr = (byte[]) this.c;
                if (tL_error != null) {
                    an.h3(new hae(maeVar, tL_error, (byte) 2));
                    break;
                } else {
                    an.h3(new gae(maeVar, bArr, b3));
                    break;
                }
            case 25:
                an.i3(new nab((mee) this.b, (String) this.c, tL_error, tLObject), 2L);
                break;
            case 26:
                an.h3(new nab(this.b, this.c, tLObject, (Object) tL_error, (byte) 25));
                break;
            case 27:
                an.h3(new nke((coe) this.b, tLObject, (hhd) this.c, (byte) 3));
                break;
            case 28:
                VoIPPreNotificationService.lambda$acknowledge$3((Context) this.b, (Runnable) this.c, tLObject, tL_error);
                break;
            default:
                ((VoIPService) this.b).lambda$startGroupCheckShortpoll$67((ded) this.c, tLObject, tL_error);
                break;
        }
    }
}
