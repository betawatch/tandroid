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
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class x9b implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ x9b(Object obj, Object obj2, byte b) {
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
        wm1 m0;
        long[] jArr;
        byte b = this.a;
        byte b2 = 4;
        byte b3 = 21;
        byte b4 = 12;
        byte b5 = 1;
        byte b6 = 28;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                pcb pcbVar = (pcb) obj2;
                TL_stars.InputSavedStarGift inputSavedStarGift = (TL_stars.InputSavedStarGift) obj;
                if (tLObject instanceof TLRPC.Updates) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    ep7.s1(pcbVar.a).k4(updates.users, false);
                    ep7.s1(pcbVar.a).d4(updates.chats, false);
                }
                cm.f3(new r9b((r18) pcbVar, tL_error, tLObject, (Object) inputSavedStarGift, (byte) 2));
                break;
            case 1:
                cm.f3(new eza(tLObject, (e) obj2, (String) obj, b4));
                break;
            case 2:
                cm.f3(new eza(obj2, (Object) tLObject, obj, (byte) 13));
                break;
            case 3:
                cm.f3(new bj1((afb) obj2, tLObject, tL_error, (yvc) obj));
                break;
            case 4:
                ajb ajbVar = (ajb) obj2;
                qvc qvcVar = (qvc) obj;
                byte b7 = ajbVar.i;
                String str4 = null;
                if (tL_error == null) {
                    if (tLObject instanceof TL_stats.TL_statsGraph) {
                        try {
                            m0 = njb.m0(new JSONObject(((TL_stats.TL_statsGraph) tLObject).json.data), b7, ajbVar.m);
                        } catch (JSONException e) {
                            jSONException = e;
                            str3 = null;
                        }
                        try {
                            str4 = ((TL_stats.TL_statsGraph) tLObject).zoom_token;
                            if (b7 == 4 && (jArr = m0.a) != null && jArr.length > 0) {
                                long j = jArr[jArr.length - 1];
                                ajbVar.e = new w7b(m0, j);
                                ajbVar.c = j;
                            }
                            str3 = str4;
                            str4 = m0;
                        } catch (JSONException e2) {
                            jSONException = e2;
                            str3 = str4;
                            str4 = m0;
                            jSONException.printStackTrace();
                            if (tLObject instanceof TL_stats.TL_statsGraphError) {
                            }
                            str2 = str3;
                            str = str4;
                            cm.f3(new r9b((Object) ajbVar, (Object) str, (Object) str2, (Object) qvcVar, (byte) 5));
                            return;
                        }
                    } else {
                        str3 = null;
                    }
                    if (tLObject instanceof TL_stats.TL_statsGraphError) {
                        ajbVar.l = false;
                        ajbVar.a = true;
                        ajbVar.b = ((TL_stats.TL_statsGraphError) tLObject).error;
                    }
                    str2 = str3;
                    str = str4;
                } else {
                    str = null;
                    str2 = null;
                }
                cm.f3(new r9b((Object) ajbVar, (Object) str, (Object) str2, (Object) qvcVar, (byte) 5));
                break;
            case 5:
                cm.f3(new r9b(obj2, (Object) tLObject, obj, (Object) tL_error, (byte) 6));
                break;
            case 6:
                cm.f3(new r9b((r18) obj2, tL_error, tLObject, obj, (byte) 9));
                break;
            case 7:
                cm.f3(new r9b((r18) obj2, tL_error, tLObject, obj, (byte) 8));
                break;
            case 8:
                rmb rmbVar = (rmb) obj2;
                TLRPC.TL_messages_searchStickerSets tL_messages_searchStickerSets = (TLRPC.TL_messages_searchStickerSets) obj;
                if (tLObject instanceof TLRPC.TL_messages_foundStickerSets) {
                    cm.f3(new eza(rmbVar, tL_messages_searchStickerSets, (TLRPC.TL_messages_foundStickerSets) tLObject, b3));
                    break;
                }
                break;
            case 9:
                cm.f3(new eza(obj2, (Object) tLObject, obj, (byte) 23));
                break;
            case 10:
                cm.f3(new r9b(obj2, (Object) tLObject, obj, (Object) tL_error, (byte) 10));
                break;
            case 11:
                cm.f3(new eza((prb) obj2, tLObject, (ep7) obj, b6));
                break;
            case 12:
                cm.f3(new r9b((byte) 13, obj2, obj, (Object) tL_error, tLObject));
                break;
            case 13:
                cm.f3(new hsb((i6c) obj2, tLObject, (i6c) obj, b2));
                break;
            case 14:
                cm.f3(new hsb((o9c) obj2, (String) obj, tL_error, (byte) 6));
                break;
            case 15:
                o9c o9cVar = (o9c) obj2;
                TL_account.updateTheme updatetheme = (TL_account.updateTheme) obj;
                o9cVar.getClass();
                if (!(tLObject instanceof TLRPC.TL_theme)) {
                    cm.f3(new hsb(o9cVar, tL_error, updatetheme, (byte) 5));
                    break;
                } else {
                    cm.f3(new hob(o9cVar, (TLRPC.TL_theme) tLObject, b3));
                    break;
                }
            case 16:
                cm.f3(new hsb((rbc) obj2, tLObject, (SharedPreferences) obj, (byte) 8));
                break;
            case 17:
                cm.f3(new hsb((hic) obj2, (String) obj, tLObject, b4));
                break;
            case 18:
                cm.f3(new r9b((r18) obj2, tL_error, tLObject, obj, (byte) 17));
                break;
            case 19:
                cm.f3(new r9b(obj2, (Object) tLObject, obj, (Object) tL_error, (byte) 21));
                break;
            case 20:
                mqc mqcVar = (mqc) obj2;
                byte[] bArr = (byte[]) obj;
                if (tL_error != null) {
                    cm.f3(new iqc(mqcVar, tL_error, (byte) 2));
                    break;
                } else {
                    cm.f3(new hqc(mqcVar, bArr, b5));
                    break;
                }
            case 21:
                cm.g3(new r9b((luc) obj2, (String) obj, tL_error, tLObject), 2L);
                break;
            case 22:
                cm.f3(new hsb((b4d) obj2, tLObject, (TL_stories.TL_stories_getStoriesViews) obj, b6));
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
                cm.f3(new u6d((vgd) obj2, tLObject, (ugd) obj, tL_error, (byte) 8));
                break;
            default:
                cm.f3(new mad((jhd) obj2, (int[]) obj, (byte) 15));
                break;
        }
    }
}
