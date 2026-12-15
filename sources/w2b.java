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
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w2b implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ w2b(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0208  */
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
        byte b = this.a;
        byte b2 = 9;
        byte b3 = 2;
        byte b4 = 1;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                bm.f3(new mza(tLObject, (f) obj2, (String) obj, b2));
                break;
            case 1:
                bm.f3(new mza(obj2, (Object) tLObject, obj, (byte) 10));
                break;
            case 2:
                bm.f3(new hi1((g7b) obj2, tLObject, tL_error, (cnc) obj));
                break;
            case 3:
                hbb hbbVar = (hbb) obj2;
                umc umcVar = (umc) obj;
                byte b5 = hbbVar.i;
                String str4 = null;
                if (tL_error == null) {
                    if (tLObject instanceof TL_stats.TL_statsGraph) {
                        try {
                            am1 g0 = vbb.g0(new JSONObject(((TL_stats.TL_statsGraph) tLObject).json.data), b5, hbbVar.m);
                            try {
                                str4 = ((TL_stats.TL_statsGraph) tLObject).zoom_token;
                                if (b5 == 4 && (jArr = g0.a) != null && jArr.length > 0) {
                                    long j = jArr[jArr.length - 1];
                                    hbbVar.e = new c0b(g0, j);
                                    hbbVar.c = j;
                                }
                                str3 = str4;
                                str4 = g0;
                            } catch (JSONException e) {
                                jSONException = e;
                                str3 = str4;
                                str4 = g0;
                                jSONException.printStackTrace();
                                if (tLObject instanceof TL_stats.TL_statsGraphError) {
                                }
                                str = str4;
                                str2 = str3;
                                bm.f3(new d2b((Object) hbbVar, (Object) str, (Object) str2, (Object) umcVar, (byte) 4));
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
                        hbbVar.l = false;
                        hbbVar.a = true;
                        hbbVar.b = ((TL_stats.TL_statsGraphError) tLObject).error;
                    }
                    str = str4;
                    str2 = str3;
                } else {
                    str = null;
                    str2 = null;
                }
                bm.f3(new d2b((Object) hbbVar, (Object) str, (Object) str2, (Object) umcVar, (byte) 4));
                break;
            case 4:
                bm.f3(new d2b(obj2, (Object) tLObject, obj, (Object) tL_error, (byte) 5));
                break;
            case 5:
                bm.f3(new d2b(obj2, (Object) tL_error, (Object) tLObject, obj, (byte) 8));
                break;
            case 6:
                bm.f3(new d2b(obj2, (Object) tL_error, (Object) tLObject, obj, (byte) 7));
                break;
            case 7:
                zeb zebVar = (zeb) obj2;
                TLRPC.TL_messages_searchStickerSets tL_messages_searchStickerSets = (TLRPC.TL_messages_searchStickerSets) obj;
                if (tLObject instanceof TLRPC.TL_messages_foundStickerSets) {
                    bm.f3(new mza((Object) zebVar, (Object) tL_messages_searchStickerSets, tLObject, (byte) 18));
                    break;
                }
                break;
            case 8:
                bm.f3(new mza(obj2, (Object) tLObject, obj, (byte) 20));
                break;
            case 9:
                bm.f3(new d2b(obj2, (Object) tLObject, obj, (Object) tL_error, (byte) 9));
                break;
            case 10:
                bm.f3(new mza(obj2, (Object) tLObject, obj, (byte) 25));
                break;
            case 11:
                bm.f3(new d2b(obj2, obj, (Object) tLObject, (Object) tL_error, (byte) 12));
                break;
            case 12:
                bm.f3(new jub((fyb) obj2, tLObject, (fyb) obj, b4));
                break;
            case 13:
                bm.f3(new jub((j1c) obj2, (String) obj, tL_error, (byte) 3));
                break;
            case 14:
                j1c j1cVar = (j1c) obj2;
                TL_account.updateTheme updatetheme = (TL_account.updateTheme) obj;
                j1cVar.getClass();
                if (!(tLObject instanceof TLRPC.TL_theme)) {
                    bm.f3(new jub(j1cVar, tL_error, updatetheme, b3));
                    break;
                } else {
                    bm.f3(new cpb((Object) j1cVar, tLObject, (byte) 6));
                    break;
                }
            case 15:
                bm.f3(new jub((j3c) obj2, tLObject, (SharedPreferences) obj, (byte) 5));
                break;
            case 16:
                bm.f3(new jub((z9c) obj2, (String) obj, tLObject, b2));
                break;
            case 17:
                bm.f3(new d2b(obj2, (Object) tL_error, (Object) tLObject, obj, (byte) 16));
                break;
            case 18:
                bm.f3(new d2b(obj2, (Object) tLObject, obj, (Object) tL_error, (byte) 20));
                break;
            case 19:
                xhc xhcVar = (xhc) obj2;
                byte[] bArr = (byte[]) obj;
                if (tL_error != null) {
                    bm.f3(new thc(xhcVar, tL_error, b3));
                    break;
                } else {
                    bm.f3(new shc(xhcVar, bArr, b4));
                    break;
                }
            case 20:
                bm.g3(new d2b(obj2, obj, (Object) tL_error, (Object) tLObject, (byte) 23), 2L);
                break;
            case 21:
                bm.f3(new jub((ttc) obj2, tLObject, (TL_stories.TL_stories_getStoriesViews) obj, (byte) 23));
                break;
            case 22:
                VoIPPreNotificationService.lambda$acknowledge$3((Context) obj2, (Runnable) obj, tLObject, tL_error);
                break;
            case 23:
                ((VoIPService) obj2).lambda$startGroupCheckShortpoll$67((TL_phone.checkGroupCall) obj, tLObject, tL_error);
                break;
            case 24:
                ((VoIPService) obj2).lambda$startOutgoingCall$10((byte[]) obj, tLObject, tL_error);
                break;
            case 25:
                ((VoIPService) obj2).lambda$startConferenceGroupCall$35((k5) obj, tLObject, tL_error);
                break;
            case 26:
                bm.f3(new zzc((n6d) obj2, tLObject, (m6d) obj, tL_error, (byte) 7));
                break;
            default:
                bm.f3(new kwc((b7d) obj2, (int[]) obj, (byte) 24));
                break;
        }
    }
}
