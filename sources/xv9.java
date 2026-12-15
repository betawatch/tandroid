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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xv9 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xv9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        TLRPC.TL_groupCallParticipantVideo tL_groupCallParticipantVideo;
        byte b = this.a;
        byte b2 = 4;
        byte b3 = 21;
        byte b4 = 20;
        byte b5 = 7;
        byte b6 = 2;
        int i = 0;
        Object[] objArr = 0;
        byte b7 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                bm.f3(new hq9((yv9) obj, tLObject, tL_error, b2));
                break;
            case 1:
                ez9 ez9Var = (ez9) obj;
                int i2 = ez9Var.e;
                if (tLObject instanceof TL_phone.groupCall) {
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
                    oj7.s1(i2).k4(groupcall.users, false);
                    oj7.s1(i2).d4(groupcall.chats, false);
                    if (ez9Var.P != null && !ez9Var.w) {
                        while (true) {
                            if (i < groupcall.participants.size()) {
                                if (si3.n(groupcall.participants.get(i).peer) == ez9Var.b) {
                                    ez9Var.y = groupcall.participants.get(i);
                                } else {
                                    i++;
                                }
                            }
                        }
                        TLRPC.GroupCallParticipant groupCallParticipant = ez9Var.y;
                        if (groupCallParticipant != null && (tL_groupCallParticipantVideo = groupCallParticipant.video) != null) {
                            NativeInstance nativeInstance = ez9Var.P;
                            String str = tL_groupCallParticipantVideo.endpoint;
                            NativeInstance.SsrcGroup[] J = ez9.J(tL_groupCallParticipantVideo);
                            ez9Var.K(J);
                            nativeInstance.addIncomingVideoOutput(2, str, J, ez9Var.Q, si3.n(ez9Var.y.peer));
                            bm.f3(new wy9(ez9Var, ez9Var.y.video.endpoint, b7));
                            break;
                        } else {
                            bm.f3(new zy9(ez9Var, b6));
                            break;
                        }
                    }
                }
                break;
            case 2:
                bm.f3(new wy9(obj, (Object) tLObject, (byte) 15));
                break;
            case 3:
                bm.f3(new hq9(obj, (Object) tL_error, (Object) tLObject, (byte) 25));
                break;
            case 4:
                bm.f3(new dra(tLObject, (kp9) obj, b3));
                break;
            case 5:
                bm.f3(new dra(obj, (Object) tLObject, (byte) 23));
                break;
            case 6:
                dab dabVar = (dab) obj;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    cm7.a0(dabVar.i1).n1(new ArrayList(Arrays.asList(dabVar.B1.k)), true, true, true, 0, false, 0, 0L);
                    break;
                }
                break;
            case 7:
                bm.f3(new ydb((StickersActivity) obj, (byte) 1));
                break;
            case 8:
                bm.f3(new mza(obj, (Object) tL_error, (Object) tLObject, (byte) 16));
                break;
            case 9:
                bm.f3(new veb(obj, (Object) tL_error, b7));
                break;
            case 10:
                bm.f3(new g8b(obj, (byte) 10));
                break;
            case 11:
                bm.f3(new veb(obj, tLObject, b6));
                break;
            case 12:
                bm.f3(new veb(obj, tLObject, b2));
                break;
            case 13:
                bm.f3(new veb(obj, tLObject, b4));
                break;
            case 14:
                bm.f3(new veb(obj, tLObject, b3));
                break;
            case 15:
                n7c n7cVar = (n7c) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_inactiveChats tL_messages_inactiveChats = (TLRPC.TL_messages_inactiveChats) tLObject;
                    ArrayList arrayList = new ArrayList();
                    for (int i3 = 0; i3 < tL_messages_inactiveChats.chats.size(); i3++) {
                        TLRPC.Chat chat = tL_messages_inactiveChats.chats.get(i3);
                        int currentTime = (n7cVar.getConnectionsManager().getCurrentTime() - tL_messages_inactiveChats.dates.get(i3).intValue()) / 86400;
                        String G = currentTime < 30 ? ki6.G(currentTime, "Days", new Object[0]) : currentTime < 365 ? ki6.G(currentTime / 30, "Months", new Object[0]) : ki6.G(currentTime / 365, "Years", new Object[0]);
                        if (bf2.n0(chat)) {
                            arrayList.add(ki6.a0("InactiveChatSignature", null, 2131748932, ki6.G(chat.participants_count, "Members", new Object[0]), G));
                        } else if (bf2.T(chat)) {
                            arrayList.add(ki6.a0("InactiveChannelSignature", null, 2131748933, G));
                        } else {
                            arrayList.add(ki6.a0("InactiveChatSignature", null, 2131748932, ki6.G(chat.participants_count, "Members", new Object[0]), G));
                        }
                    }
                    bm.f3(new jub(n7cVar, arrayList, tL_messages_inactiveChats, b5));
                    break;
                }
                break;
            case 16:
                d9c d9cVar = (d9c) obj;
                if (tLObject != null) {
                    d9cVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    break;
                } else {
                    d9cVar.getClass();
                    break;
                }
            case 17:
                vbc vbcVar = (vbc) obj;
                if (tLObject != null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    oj7.s1(vbcVar.e).Z3(updates, false);
                    if (!updates.chats.isEmpty()) {
                        bm.g3(new cpb((Object) vbcVar, (Object) updates, (byte) 17), 1000L);
                        break;
                    }
                }
                break;
            case 18:
                bm.f3(new cpb((bec) obj, tLObject, b4));
                break;
            case 19:
                ngc ngcVar = (ngc) obj;
                ngcVar.getClass();
                bm.f3(new jub(ngcVar, tL_error, tLObject, (byte) 11));
                break;
            case 20:
                int i4 = UndoView.j0;
                bm.f3(new cpb(obj, (Object) tLObject, (byte) 28));
                break;
            case 21:
                ilc ilcVar = (ilc) obj;
                ilcVar.getClass();
                bm.f3(new hlc(ilcVar, tLObject, objArr == true ? 1 : 0));
                break;
            case 22:
                mlc mlcVar = (mlc) obj;
                mlcVar.getClass();
                bm.f3(new hlc(mlcVar, tLObject, b7));
                break;
            case 23:
                bm.f3(new hlc((dmc) obj, tLObject, b6));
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
                bm.f3(new i2d(wallpapersListActivity, b5));
                break;
            case 27:
                g7d g7dVar = (g7d) obj;
                if (tLObject != null) {
                    bm.f3(new kwc(g7dVar, tLObject, (byte) 26));
                    break;
                }
                break;
            case 28:
                bm.f3(new l8d((w8d) obj, tLObject, b7));
                break;
            default:
                bm.f3(new l8d(tLObject, (qbd) obj, (byte) 12));
                break;
        }
    }
}
