// default package

import android.content.Context;
import android.content.SharedPreferences;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.messenger.voip.VoIPPreNotificationService;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stats;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zxa implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ zxa(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01ff  */
    @Override // org.telegram.tgnet.RequestDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        String str;
        String str2;
        String str3;
        JSONException jSONException;
        ql1 f0;
        long[] jArr;
        byte b = this.a;
        byte b2 = 1;
        byte b3 = 0;
        byte b4 = 4;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                q0b q0bVar = (q0b) obj2;
                TL_stars.InputSavedStarGift inputSavedStarGift = (TL_stars.InputSavedStarGift) obj;
                if (tLObject instanceof TLRPC.Updates) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    ah7.s1(q0bVar.a).k4(updates.users, false);
                    ah7.s1(q0bVar.a).d4(updates.chats, false);
                }
                pl.e3(new aya((Object) q0bVar, (Object) tL_error, (Object) tLObject, (Object) inputSavedStarGift, (byte) 0));
                break;
            case 1:
                pl.e3(new jya(tLObject, (f) obj2, (String) obj, b4));
                break;
            case 2:
                pl.e3(new jya(obj2, (Object) tLObject, (Runnable) obj, (byte) 5));
                break;
            case 3:
                pl.e3(new xh1((c3b) obj2, tLObject, tL_error, (qic) obj));
                break;
            case 4:
                b7b b7bVar = (b7b) obj2;
                iic iicVar = (iic) obj;
                byte b5 = b7bVar.i;
                String str4 = null;
                if (tL_error == null) {
                    if (tLObject instanceof TL_stats.TL_statsGraph) {
                        try {
                            f0 = p7b.f0(new JSONObject(((TL_stats.TL_statsGraph) tLObject).json.data), b5, b7bVar.m);
                        } catch (JSONException e) {
                            jSONException = e;
                            str3 = null;
                        }
                        try {
                            str4 = ((TL_stats.TL_statsGraph) tLObject).zoom_token;
                            if (b5 == 4 && (jArr = f0.a) != null && jArr.length > 0) {
                                long j = jArr[jArr.length - 1];
                                b7bVar.e = new awa(f0, j);
                                b7bVar.c = j;
                            }
                            str3 = str4;
                            str4 = f0;
                        } catch (JSONException e2) {
                            jSONException = e2;
                            str3 = str4;
                            str4 = f0;
                            jSONException.printStackTrace();
                            if (tLObject instanceof TL_stats.TL_statsGraphError) {
                            }
                            str = str4;
                            str2 = str3;
                            pl.e3(new aya((Object) b7bVar, (Object) str, (Object) str2, (Object) iicVar, (byte) 3));
                            return;
                        }
                    } else {
                        str3 = null;
                    }
                    if (tLObject instanceof TL_stats.TL_statsGraphError) {
                        b7bVar.l = false;
                        b7bVar.a = true;
                        b7bVar.b = ((TL_stats.TL_statsGraphError) tLObject).error;
                    }
                    str = str4;
                    str2 = str3;
                } else {
                    str = null;
                    str2 = null;
                }
                pl.e3(new aya((Object) b7bVar, (Object) str, (Object) str2, (Object) iicVar, (byte) 3));
                break;
            case 5:
                pl.e3(new aya(obj2, tLObject, obj, tL_error, (byte) 4));
                break;
            case 6:
                pl.e3(new aya(obj2, (Object) tL_error, (Object) tLObject, obj, (byte) 7));
                break;
            case 7:
                pl.e3(new aya(obj2, (Object) tL_error, (Object) tLObject, obj, (byte) 6));
                break;
            case 8:
                tab tabVar = (tab) obj2;
                TLRPC.TL_messages_searchStickerSets tL_messages_searchStickerSets = (TLRPC.TL_messages_searchStickerSets) obj;
                if (tLObject instanceof TLRPC.TL_messages_foundStickerSets) {
                    pl.e3(new jya((Object) tabVar, (Object) tL_messages_searchStickerSets, tLObject, (byte) 13));
                    break;
                }
                break;
            case 9:
                pl.e3(new jya(obj2, (Object) tLObject, (Runnable) obj, (byte) 15));
                break;
            case 10:
                pl.e3(new aya(obj2, tLObject, obj, tL_error, (byte) 8));
                break;
            case 11:
                pl.e3(new jya(obj2, (Object) tLObject, obj, (byte) 20));
                break;
            case 12:
                pl.e3(new aya((mqb) obj2, (qd) obj, tLObject, tL_error));
                break;
            case 13:
                pl.e3(new jya(obj2, (Object) tLObject, obj, (byte) 26));
                break;
            case 14:
                pl.e3(new jya(obj2, obj, (Object) tL_error, (byte) 28));
                break;
            case 15:
                uwb uwbVar = (uwb) obj2;
                TL_account.updateTheme updatetheme = (TL_account.updateTheme) obj;
                uwbVar.getClass();
                if (!(tLObject instanceof TLRPC.TL_theme)) {
                    pl.e3(new jya((Object) uwbVar, (Object) tL_error, (Object) updatetheme, (byte) 27));
                    break;
                } else {
                    pl.e3(new ieb((Object) uwbVar, tLObject, (byte) 14));
                    break;
                }
            case 16:
                pl.e3(new tyb((uyb) obj2, tLObject, (SharedPreferences) obj, b3));
                break;
            case 17:
                pl.e3(new tyb(b4, (n5c) obj2, (String) obj, tLObject));
                break;
            case 18:
                pl.e3(new aya(obj2, (Object) tL_error, (Object) tLObject, obj, (byte) 16));
                break;
            case 19:
                pl.e3(new aya(obj2, tLObject, obj, tL_error, (byte) 20));
                break;
            case 20:
                pdc pdcVar = (pdc) obj2;
                byte[] bArr = (byte[]) obj;
                if (tL_error != null) {
                    pl.e3(new kdc(pdcVar, tL_error, (byte) 3));
                    break;
                } else {
                    pl.e3(new idc(pdcVar, bArr, b2));
                    break;
                }
            case 21:
                pl.f3(new aya((lhc) obj2, (String) obj, tL_error, tLObject), 2L);
                break;
            case 22:
                pl.e3(new tyb(obj2, (Object) tLObject, obj, (byte) 18));
                break;
            case 23:
                VoIPPreNotificationService.lambda$acknowledge$3((Context) obj2, (Runnable) obj, tLObject, tL_error);
                break;
            case 24:
                ((VoIPService) obj2).lambda$startGroupCheckShortpoll$67((TL_phone.checkGroupCall) obj, tLObject, tL_error);
                break;
            case 25:
                ((VoIPService) obj2).lambda$startOutgoingCall$10((byte[]) obj, tLObject, tL_error);
                break;
            case 26:
                ((VoIPService) obj2).lambda$startConferenceGroupCall$35((k5) obj, tLObject, tL_error);
                break;
            case 27:
                pl.e3(new mvc((y1d) obj2, tLObject, (x1d) obj, tL_error, (byte) 7));
                break;
            default:
                pl.e3(new qzc((m2d) obj2, (int[]) obj, (byte) 2));
                break;
        }
    }
}
