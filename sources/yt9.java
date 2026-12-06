// default package

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.messenger.video.VideoAds;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.StickersActivity;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class yt9 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ yt9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        TLRPC.TL_groupCallParticipantVideo tL_groupCallParticipantVideo;
        byte b = this.a;
        byte b2 = 22;
        byte b3 = 10;
        byte b4 = 6;
        byte b5 = 9;
        byte b6 = 21;
        byte b7 = 20;
        byte b8 = 2;
        int i = 0;
        byte b9 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                ul.e3(new et9((zt9) obj, tLObject, tL_error, b9));
                break;
            case 1:
                fx9 fx9Var = (fx9) obj;
                int i2 = fx9Var.e;
                if (tLObject instanceof TL_phone.groupCall) {
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
                    qh7.s1(i2).k4(groupcall.users, false);
                    qh7.s1(i2).d4(groupcall.chats, false);
                    if (fx9Var.P != null && !fx9Var.w) {
                        while (true) {
                            if (i < groupcall.participants.size()) {
                                if (ai3.n(groupcall.participants.get(i).peer) == fx9Var.b) {
                                    fx9Var.y = groupcall.participants.get(i);
                                } else {
                                    i++;
                                }
                            }
                        }
                        TLRPC.GroupCallParticipant groupCallParticipant = fx9Var.y;
                        if (groupCallParticipant != null && (tL_groupCallParticipantVideo = groupCallParticipant.video) != null) {
                            NativeInstance nativeInstance = fx9Var.P;
                            String str = tL_groupCallParticipantVideo.endpoint;
                            NativeInstance.SsrcGroup[] J = fx9.J(tL_groupCallParticipantVideo);
                            fx9Var.K(J);
                            nativeInstance.addIncomingVideoOutput(2, str, J, fx9Var.Q, ai3.n(fx9Var.y.peer));
                            ul.e3(new si9(fx9Var, fx9Var.y.video.endpoint, b2));
                            break;
                        } else {
                            ul.e3(new zw9(fx9Var, b8));
                            break;
                        }
                    }
                }
                break;
            case 2:
                ul.e3(new b4a((v8a) obj, tLObject, b4));
                break;
            case 3:
                ul.e3(new et9((cpa) obj, tL_error, tLObject, b2));
                break;
            case 4:
                ul.e3(new yza(tLObject, (ax9) obj, b3));
                break;
            case 5:
                ul.e3(new yza(obj, (Object) tLObject, (byte) 12));
                break;
            case 6:
                t7b t7bVar = (t7b) obj;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    gk7.a0(t7bVar.i1).l1(new ArrayList(Arrays.asList(t7bVar.B1.k)), true, true, true, 0, false, 0, 0L);
                    break;
                }
                break;
            case 7:
                ul.e3(new obb((StickersActivity) obj, (byte) 1));
                break;
            case 8:
                ul.e3(new vza(obj, (Object) tL_error, (Object) tLObject, (byte) 13));
                break;
            case 9:
                ul.e3(new yza((dx1) obj, tL_error, b7));
                break;
            case 10:
                ul.e3(new rcb((ahb) obj, b8));
                break;
            case 11:
                ul.e3(new yza((jdb) obj, tLObject, b6));
                break;
            case 12:
                ul.e3(new yza(obj, (Object) tLObject, (byte) 23));
                break;
            case 13:
                ul.e3(new geb((ufb) obj, tLObject, b5));
                break;
            case 14:
                ul.e3(new geb((jgb) obj, tLObject, b3));
                break;
            case 15:
                v4c v4cVar = (v4c) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_inactiveChats tL_messages_inactiveChats = (TLRPC.TL_messages_inactiveChats) tLObject;
                    ArrayList arrayList = new ArrayList();
                    for (int i3 = 0; i3 < tL_messages_inactiveChats.chats.size(); i3++) {
                        TLRPC.Chat chat = tL_messages_inactiveChats.chats.get(i3);
                        int currentTime = (v4cVar.getConnectionsManager().getCurrentTime() - tL_messages_inactiveChats.dates.get(i3).intValue()) / 86400;
                        String G = currentTime < 30 ? fg6.G(currentTime, "Days", new Object[0]) : currentTime < 365 ? fg6.G(currentTime / 30, "Months", new Object[0]) : fg6.G(currentTime / 365, "Years", new Object[0]);
                        if (se2.n0(chat)) {
                            arrayList.add(fg6.a0("InactiveChatSignature", null, 2131748958, fg6.G(chat.participants_count, "Members", new Object[0]), G));
                        } else if (se2.T(chat)) {
                            arrayList.add(fg6.a0("InactiveChannelSignature", null, 2131748959, G));
                        } else {
                            arrayList.add(fg6.a0("InactiveChatSignature", null, 2131748958, fg6.G(chat.participants_count, "Members", new Object[0]), G));
                        }
                    }
                    ul.e3(new oyb((Object) v4cVar, (Object) arrayList, (Object) tL_messages_inactiveChats, (byte) 4));
                    break;
                }
                break;
            case 16:
                l6c l6cVar = (l6c) obj;
                if (tLObject != null) {
                    l6cVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    break;
                } else {
                    l6cVar.getClass();
                    break;
                }
            case 17:
                d9c d9cVar = (d9c) obj;
                if (tLObject != null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    qh7.s1(d9cVar.e).Z3(updates, false);
                    if (!updates.chats.isEmpty()) {
                        ul.f3(new x0c(d9cVar, updates, b4), 1000L);
                        break;
                    }
                }
                break;
            case 18:
                ul.e3(new x0c((jbc) obj, tLObject, b5));
                break;
            case 19:
                udc udcVar = (udc) obj;
                udcVar.getClass();
                ul.e3(new oyb((Object) udcVar, tL_error, (Object) tLObject, (byte) 8));
                break;
            case 20:
                int i4 = UndoView.j0;
                ul.e3(new x0c(obj, (Object) tLObject, (byte) 17));
                break;
            case 21:
                uic uicVar = (uic) obj;
                uicVar.getClass();
                ul.e3(new x0c((Object) uicVar, (Object) tLObject, (byte) 19));
                break;
            case 22:
                yic yicVar = (yic) obj;
                yicVar.getClass();
                ul.e3(new x0c(yicVar, tLObject, b7));
                break;
            case 23:
                ul.e3(new x0c((pjc) obj, tLObject, b6));
                break;
            case 24:
                ((VideoAds) obj).lambda$load$1(tLObject, tL_error);
                break;
            case 25:
                VoIPService.lambda$updateServerConfig$104((SharedPreferences) obj, tLObject, tL_error);
                break;
            case 26:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj;
                wallpapersListActivity.getClass();
                ul.e3(new unc(wallpapersListActivity, (byte) 29));
                break;
            case 27:
                o4d o4dVar = (o4d) obj;
                if (tLObject != null) {
                    ul.e3(new pxc(o4dVar, tLObject, (byte) 15));
                    break;
                }
                break;
            case 28:
                ul.e3(new pxc((d6d) obj, tLObject, b7));
                break;
            default:
                ul.e3(new u8d(tLObject, (y8d) obj, b9));
                break;
        }
    }
}
