// default package

import android.content.Context;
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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class xza implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ xza(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0200  */
    @Override // org.telegram.tgnet.RequestDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        String str;
        String str2;
        String str3;
        JSONException jSONException;
        vl1 f0;
        long[] jArr;
        byte b = this.a;
        byte b2 = 6;
        byte b3 = 1;
        byte b4 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                m2b m2bVar = (m2b) obj2;
                TL_stars.InputSavedStarGift inputSavedStarGift = (TL_stars.InputSavedStarGift) obj;
                if (tLObject instanceof TLRPC.Updates) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    qh7.s1(m2bVar.a).k4(updates.users, false);
                    qh7.s1(m2bVar.a).d4(updates.chats, false);
                }
                ul.e3(new zza((Object) m2bVar, (Object) tL_error, (Object) tLObject, (Object) inputSavedStarGift, (byte) 0));
                break;
            case 1:
                ul.e3(new vza(tLObject, (f) obj2, (String) obj, b2));
                break;
            case 2:
                ul.e3(new vza(obj2, (Object) tLObject, obj, (byte) 7));
                break;
            case 3:
                ul.e3(new ci1((x4b) obj2, tLObject, tL_error, (mkc) obj));
                break;
            case 4:
                x8b x8bVar = (x8b) obj2;
                ekc ekcVar = (ekc) obj;
                byte b5 = x8bVar.i;
                String str4 = null;
                if (tL_error == null) {
                    if (tLObject instanceof TL_stats.TL_statsGraph) {
                        try {
                            f0 = l9b.f0(new JSONObject(((TL_stats.TL_statsGraph) tLObject).json.data), b5, x8bVar.m);
                        } catch (JSONException e) {
                            jSONException = e;
                            str3 = null;
                        }
                        try {
                            str4 = ((TL_stats.TL_statsGraph) tLObject).zoom_token;
                            if (b5 == 4 && (jArr = f0.a) != null && jArr.length > 0) {
                                long j = jArr[jArr.length - 1];
                                x8bVar.e = new wxa(f0, j);
                                x8bVar.c = j;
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
                            ul.e3(new zza((Object) x8bVar, (Object) str, (Object) str2, (Object) ekcVar, (byte) 3));
                            return;
                        }
                    } else {
                        str3 = null;
                    }
                    if (tLObject instanceof TL_stats.TL_statsGraphError) {
                        x8bVar.l = false;
                        x8bVar.a = true;
                        x8bVar.b = ((TL_stats.TL_statsGraphError) tLObject).error;
                    }
                    str = str4;
                    str2 = str3;
                } else {
                    str = null;
                    str2 = null;
                }
                ul.e3(new zza((Object) x8bVar, (Object) str, (Object) str2, (Object) ekcVar, (byte) 3));
                break;
            case 5:
                ul.e3(new zza(obj2, tLObject, obj, tL_error, (byte) 4));
                break;
            case 6:
                ul.e3(new zza(obj2, (Object) tL_error, (Object) tLObject, obj, (byte) 7));
                break;
            case 7:
                ul.e3(new zza(obj2, (Object) tL_error, (Object) tLObject, obj, (byte) 6));
                break;
            case 8:
                ocb ocbVar = (ocb) obj2;
                TLRPC.TL_messages_searchStickerSets tL_messages_searchStickerSets = (TLRPC.TL_messages_searchStickerSets) obj;
                if (tLObject instanceof TLRPC.TL_messages_foundStickerSets) {
                    ul.e3(new vza((Object) ocbVar, (Object) tL_messages_searchStickerSets, tLObject, (byte) 15));
                    break;
                }
                break;
            case 9:
                ul.e3(new vza(obj2, (Object) tLObject, obj, (byte) 17));
                break;
            case 10:
                ul.e3(new zza(obj2, tLObject, obj, tL_error, (byte) 8));
                break;
            case 11:
                ul.e3(new vza(obj2, (Object) tLObject, obj, (byte) 22));
                break;
            case 12:
                ul.e3(new zza((gsb) obj2, (wd) obj, tLObject, tL_error));
                break;
            case 13:
                ul.e3(new vza(obj2, (Object) tLObject, obj, (byte) 28));
                break;
            case 14:
                ul.e3(new oyb((syb) obj2, (String) obj, tL_error, b4));
                break;
            case 15:
                syb sybVar = (syb) obj2;
                TL_account.updateTheme updatetheme = (TL_account.updateTheme) obj;
                sybVar.getClass();
                if (!(tLObject instanceof TLRPC.TL_theme)) {
                    ul.e3(new vza((Object) sybVar, (Object) tL_error, (Object) updatetheme, (byte) 29));
                    break;
                } else {
                    ul.e3(new geb(sybVar, (TLRPC.TL_theme) tLObject, (byte) 25));
                    break;
                }
            case 16:
                ul.e3(new oyb(obj2, (Object) tLObject, obj, (byte) 2));
                break;
            case 17:
                ul.e3(new oyb((h7c) obj2, (String) obj, tLObject, b2));
                break;
            case 18:
                ul.e3(new zza(obj2, (Object) tL_error, (Object) tLObject, obj, (byte) 16));
                break;
            case 19:
                ul.e3(new zza(obj2, tLObject, obj, tL_error, (byte) 20));
                break;
            case 20:
                lfc lfcVar = (lfc) obj2;
                byte[] bArr = (byte[]) obj;
                if (tL_error != null) {
                    ul.e3(new gfc(lfcVar, tL_error, (byte) 3));
                    break;
                } else {
                    ul.e3(new efc(lfcVar, bArr, b3));
                    break;
                }
            case 21:
                ul.f3(new zza((hjc) obj2, (String) obj, tL_error, tLObject), 2L);
                break;
            case 22:
                ul.e3(new oyb(obj2, (Object) tLObject, obj, (byte) 20));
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
                ul.e3(new jxc((v3d) obj2, tLObject, (u3d) obj, tL_error, (byte) 7));
                break;
            default:
                ul.e3(new pxc((i4d) obj2, (int[]) obj, (byte) 13));
                break;
        }
    }
}
