// default package

import android.os.Bundle;
import android.widget.Toast;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_channels_createChannel;
import org.telegram.tlgen.TLMethod_messages_createChat;
import org.telegram.tlgen.TLMethod_messages_faveSticker;
import org.telegram.tlgen.TLMethod_messages_saveGif;
import org.telegram.tlgen.TLMethod_messages_saveRecentSticker;
import org.telegram.tlgen.TLMethod_stats_loadAsyncGraph;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class vi5 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ vi5(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        int i;
        sn1 sn1Var;
        sn1 sn1Var2;
        byte b = this.a;
        sn1 sn1Var3 = null;
        int i2 = 0;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                cn.g3(new ti5((Object) tLObject, obj3, obj2, obj, (byte) 1));
                break;
            case 1:
                tp5 tp5Var = (tp5) obj3;
                String str = (String) obj;
                up5 up5Var = tp5Var.r;
                if (Objects.equals(tp5Var.h, (String) obj2) && (tLObject instanceof TLRPC.TL_messages_foundStickerSets)) {
                    ArrayList arrayList = new ArrayList();
                    ArrayList<TLRPC.StickerSetCovered> arrayList2 = ((TLRPC.TL_messages_foundStickerSets) tLObject).sets;
                    int size = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size) {
                        TLRPC.StickerSetCovered stickerSetCovered = arrayList2.get(i3);
                        i3++;
                        TLRPC.StickerSetCovered stickerSetCovered2 = stickerSetCovered;
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = new TLRPC.TL_messages_stickerSet();
                        TLRPC.StickerSet stickerSet = stickerSetCovered2.set;
                        tL_messages_stickerSet.set = stickerSet;
                        tL_messages_stickerSet.documents = stickerSetCovered2.covers;
                        if (!up5Var.R || stickerSet.emojis) {
                            arrayList.add(tL_messages_stickerSet);
                        }
                    }
                    String trim = str.toLowerCase(Locale.ROOT).trim();
                    ArrayList arrayList3 = new ArrayList();
                    i = ((e) up5Var).currentAccount;
                    ArrayList u0 = i57.e0(i).u0(up5Var.l0());
                    int size2 = u0.size();
                    while (i2 < size2) {
                        Object obj4 = u0.get(i2);
                        i2++;
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj4;
                        String str2 = tL_messages_stickerSet2.set.short_name;
                        Locale locale = Locale.ROOT;
                        if (str2.toLowerCase(locale).contains(trim) || tL_messages_stickerSet2.set.title.toLowerCase(locale).contains(trim)) {
                            arrayList3.add(tL_messages_stickerSet2);
                        }
                    }
                    cn.g3(new ti5((Object) tp5Var, (Object) arrayList, (Object) arrayList3, (Object) str, (byte) 4));
                    break;
                }
                break;
            case 2:
                String str3 = LaunchActivity.I1;
                cn.g3(new m75(obj3, (Object) tLObject, obj2, obj, (Object) tL_error, (byte) 13));
                break;
            case 3:
                String str4 = LaunchActivity.I1;
                cn.g3(new m75(obj3, obj2, (Object) tLObject, obj, (Object) tL_error, (byte) 11));
                break;
            case 4:
                String str5 = LaunchActivity.I1;
                cn.g3(new m75(obj3, (Object) tLObject, obj2, obj, (Object) tL_error, (byte) 14));
                break;
            case 5:
                cn.g3(new m75((byte) 15, obj3, (Object) tLObject, obj2, obj, tL_error));
                break;
            case 6:
                cn.g3(new h56(obj3, obj2, obj, (byte) 23));
                break;
            case 7:
                cn.g3(new m75((p5b) obj3, tLObject, (Bundle) obj2, tL_error, (TLMethod) obj, (byte) 17));
                break;
            case 8:
                cn.g3(new m75((p5b) obj3, tLObject, (Bundle) obj2, tL_error, (TLMethod) obj, (byte) 18));
                break;
            case 9:
                cn.g3(new m75((p5b) obj3, tLObject, (Bundle) obj2, tL_error, (TLMethod) obj, (byte) 19));
                break;
            case 10:
                cn.g3(new m75(obj3, (Object) tLObject, obj2, obj, (Object) tL_error, (byte) 21));
                break;
            case 11:
                i57 i57Var = (i57) obj3;
                TLMethod_messages_faveSticker tLMethod_messages_faveSticker = (TLMethod_messages_faveSticker) obj;
                if (tL_error != null && ol4.r(tL_error.text) && obj2 != null) {
                    i57Var.getFileRefController().u(new Object[]{tLMethod_messages_faveSticker}, obj2);
                    break;
                } else {
                    cn.g3(new i27(i57Var, (byte) 7));
                    break;
                }
                break;
            case 12:
                i57 i57Var2 = (i57) obj3;
                TLMethod_messages_saveRecentSticker tLMethod_messages_saveRecentSticker = (TLMethod_messages_saveRecentSticker) obj;
                if (tL_error != null && ol4.r(tL_error.text) && obj2 != null) {
                    i57Var2.getFileRefController().u(new Object[]{tLMethod_messages_saveRecentSticker}, obj2);
                    break;
                }
                break;
            case 13:
                cn.g3(new jb7(tL_error, (d81) obj3, (r91) obj2, (Runnable) obj, (byte) 4));
                break;
            case 14:
                bk7 bk7Var = (bk7) obj3;
                String str6 = (String) obj2;
                TLMethod_stats_loadAsyncGraph tLMethod_stats_loadAsyncGraph = (TLMethod_stats_loadAsyncGraph) obj;
                bk7Var.getClass();
                if (tLObject instanceof TL_stats.TL_statsGraph) {
                    try {
                        sn1Var2 = mkb.m0(new JSONObject(((TL_stats.TL_statsGraph) tLObject).json.data), 1, false);
                    } catch (JSONException e) {
                        e.printStackTrace();
                        sn1Var2 = null;
                    }
                    sn1Var = sn1Var2;
                } else {
                    if (tLObject instanceof TL_stats.TL_statsGraphError) {
                        cn.g3(new td7(bk7Var, (TL_stats.TL_statsGraphError) tLObject, (byte) 2));
                    }
                    sn1Var = null;
                }
                cn.g3(new m75((byte) 22, (Object) bk7Var, (Object) sn1Var, (Object) str6, (Object) tLMethod_stats_loadAsyncGraph, tL_error));
                break;
            case 15:
                yj7 yj7Var = (yj7) obj3;
                String str7 = (String) obj2;
                lz lzVar = (lz) obj;
                if (tLObject instanceof TL_stats.TL_statsGraph) {
                    try {
                        sn1Var3 = mkb.m0(new JSONObject(((TL_stats.TL_statsGraph) tLObject).json.data), yj7Var.r.i, false);
                    } catch (JSONException e2) {
                        e2.printStackTrace();
                    }
                } else if (tLObject instanceof TL_stats.TL_statsGraphError) {
                    Toast.makeText(yj7Var.getContext(), ((TL_stats.TL_statsGraphError) tLObject).error, 1).show();
                }
                cn.g3(new jb7(yj7Var, sn1Var3, str7, lzVar, (byte) 5));
                break;
            case 16:
                cq7 cq7Var = (cq7) obj3;
                e eVar = (e) obj2;
                TLMethod_messages_createChat tLMethod_messages_createChat = (TLMethod_messages_createChat) obj;
                if (tL_error == null) {
                    if (tLObject instanceof TLRPC.TL_messages_invitedUsers) {
                        TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = (TLRPC.TL_messages_invitedUsers) tLObject;
                        cq7Var.e4(tL_messages_invitedUsers.updates, false);
                        cn.g3(new hj2(cq7Var, tL_messages_invitedUsers, (byte) 9));
                        break;
                    }
                } else {
                    cn.g3(new xl7(cq7Var, tL_error, eVar, tLMethod_messages_createChat, (byte) 2));
                    break;
                }
                break;
            case 17:
                cq7 cq7Var2 = (cq7) obj3;
                e eVar2 = (e) obj2;
                TLMethod_channels_createChannel tLMethod_channels_createChannel = (TLMethod_channels_createChannel) obj;
                if (tL_error == null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    cq7Var2.e4(updates, false);
                    cn.g3(new td7(cq7Var2, updates, (byte) 16));
                    break;
                } else {
                    cn.g3(new xl7(cq7Var2, tL_error, eVar2, tLMethod_channels_createChannel, (byte) 1));
                    break;
                }
            case 18:
                cq7 cq7Var3 = (cq7) obj3;
                TLMethod_messages_saveGif tLMethod_messages_saveGif = (TLMethod_messages_saveGif) obj;
                if (tL_error != null && ol4.r(tL_error.text)) {
                    cq7Var3.getFileRefController().u(new Object[]{tLMethod_messages_saveGif}, obj2);
                    break;
                }
                break;
            case 19:
                cn.g3(new m75((byte) 25, obj3, (Object) tLObject, obj2, obj, tL_error));
                break;
            case 20:
                cq7 cq7Var4 = (cq7) obj3;
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) obj2;
                String str8 = (String) obj;
                if ((tLObject instanceof TLRPC.TL_boolTrue) && chatFull != null) {
                    cn.g3(new gn7(cq7Var4, chatFull, str8, (byte) 3));
                    break;
                }
                break;
            case 21:
                cq7 cq7Var5 = (cq7) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                if (tLObject != null) {
                    TLRPC.TL_messages_affectedHistory tL_messages_affectedHistory = (TLRPC.TL_messages_affectedHistory) tLObject;
                    boolean T = fh2.T(chat);
                    int i4 = tL_messages_affectedHistory.pts;
                    int i5 = tL_messages_affectedHistory.pts_count;
                    if (T) {
                        cq7Var5.b4(i4, i5, chat.id);
                    } else {
                        cq7Var5.c4(i4, -1, i5);
                    }
                    cq7Var5.getMessagesStorage().i2(chat != null ? -chat.id : user.id, null, false, 0, 0, false, null);
                    break;
                }
                break;
            case 22:
                cq7 cq7Var6 = (cq7) obj3;
                jn7 jn7Var = (jn7) obj2;
                je2 je2Var = (je2) obj;
                cq7Var6.getClass();
                if (tLObject == null) {
                    if (tL_error != null && !"CHAT_NOT_MODIFIED".equals(tL_error.text)) {
                        if (je2Var != null) {
                            je2Var.run();
                            break;
                        }
                    } else if (jn7Var != null) {
                        jn7Var.run();
                        break;
                    }
                } else {
                    cq7Var6.e4((TLRPC.Updates) tLObject, false);
                    cn.g3(new on7(cq7Var6, (byte) 13));
                    if (jn7Var != null) {
                        jn7Var.run();
                        break;
                    }
                }
                break;
            case 23:
                cn.g3(new fz7(obj3, tLObject, obj2, (Object) tL_error, obj, (byte) 0));
                break;
            case 24:
                cn.g3(new jb7((d18) obj3, (vv1) obj2, tLObject, (pg5) obj, (byte) 13));
                break;
            case 25:
                cn.g3(new fz7(obj3, tL_error, obj2, (Object) tLObject, (TLObject) obj, (byte) 3));
                break;
            case 26:
                p pVar = (p) obj3;
                t18 t18Var = (t18) obj2;
                TLMethod tLMethod = (TLMethod) obj;
                pVar.getClass();
                if (!(tLObject instanceof TLRPC.TL_payments_validatedRequestedInfo)) {
                    cn.g3(new m98((Object) pVar, (Object) tL_error, (Object) tLMethod, (byte) 6));
                    break;
                } else {
                    cn.g3(new m98((Object) pVar, tLObject, (Object) t18Var, (byte) 5));
                    break;
                }
            case 27:
                p pVar2 = (p) obj3;
                pVar2.getClass();
                cn.g3(new fz7((Object) pVar2, tL_error, (Object) tLObject, obj2, (TLObject) obj, (byte) 4));
                break;
            case 28:
                cn.g3(new jb7((em8) obj3, tLObject, (TL_stories.StoryItem) obj2, (cxc) obj, (byte) 19));
                break;
            default:
                cn.g3(new jb7((dr8) obj3, tLObject, (yuc) obj2, (TLRPC.Photo) obj, (byte) 23));
                break;
        }
    }
}
