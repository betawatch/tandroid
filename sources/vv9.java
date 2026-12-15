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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class vv9 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ vv9(Object obj, byte b) {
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
        byte b5 = 2;
        int i = 0;
        Object[] objArr = 0;
        byte b6 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                bm.f3(new fq9((wv9) obj, tLObject, tL_error, b2));
                break;
            case 1:
                cz9 cz9Var = (cz9) obj;
                int i2 = cz9Var.e;
                if (tLObject instanceof TL_phone.groupCall) {
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
                    mj7.s1(i2).k4(groupcall.users, false);
                    mj7.s1(i2).d4(groupcall.chats, false);
                    if (cz9Var.P != null && !cz9Var.w) {
                        while (true) {
                            if (i < groupcall.participants.size()) {
                                if (si3.n(groupcall.participants.get(i).peer) == cz9Var.b) {
                                    cz9Var.y = groupcall.participants.get(i);
                                } else {
                                    i++;
                                }
                            }
                        }
                        TLRPC.GroupCallParticipant groupCallParticipant = cz9Var.y;
                        if (groupCallParticipant != null && (tL_groupCallParticipantVideo = groupCallParticipant.video) != null) {
                            NativeInstance nativeInstance = cz9Var.P;
                            String str = tL_groupCallParticipantVideo.endpoint;
                            NativeInstance.SsrcGroup[] J = cz9.J(tL_groupCallParticipantVideo);
                            cz9Var.K(J);
                            nativeInstance.addIncomingVideoOutput(2, str, J, cz9Var.Q, si3.n(cz9Var.y.peer));
                            bm.f3(new uy9(cz9Var, cz9Var.y.video.endpoint, b6));
                            break;
                        } else {
                            bm.f3(new xy9(cz9Var, b5));
                            break;
                        }
                    }
                }
                break;
            case 2:
                bm.f3(new uy9(obj, (Object) tLObject, (byte) 15));
                break;
            case 3:
                bm.f3(new fq9(obj, (Object) tL_error, (Object) tLObject, (byte) 25));
                break;
            case 4:
                bm.f3(new bra(tLObject, (ip9) obj, b3));
                break;
            case 5:
                bm.f3(new bra(obj, (Object) tLObject, (byte) 23));
                break;
            case 6:
                bab babVar = (bab) obj;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    am7.a0(babVar.i1).n1(new ArrayList(Arrays.asList(babVar.B1.k)), true, true, true, 0, false, 0, 0L);
                    break;
                }
                break;
            case 7:
                bm.f3(new wdb((StickersActivity) obj, (byte) 1));
                break;
            case 8:
                bm.f3(new kza(obj, (Object) tL_error, (Object) tLObject, (byte) 16));
                break;
            case 9:
                bm.f3(new teb(obj, (Object) tL_error, b6));
                break;
            case 10:
                bm.f3(new y8b(obj, (byte) 9));
                break;
            case 11:
                bm.f3(new teb(obj, tLObject, b5));
                break;
            case 12:
                bm.f3(new teb(obj, tLObject, b2));
                break;
            case 13:
                bm.f3(new teb(obj, tLObject, b4));
                break;
            case 14:
                bm.f3(new teb(obj, tLObject, b3));
                break;
            case 15:
                l7c l7cVar = (l7c) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_inactiveChats tL_messages_inactiveChats = (TLRPC.TL_messages_inactiveChats) tLObject;
                    ArrayList arrayList = new ArrayList();
                    for (int i3 = 0; i3 < tL_messages_inactiveChats.chats.size(); i3++) {
                        TLRPC.Chat chat = tL_messages_inactiveChats.chats.get(i3);
                        int currentTime = (l7cVar.getConnectionsManager().getCurrentTime() - tL_messages_inactiveChats.dates.get(i3).intValue()) / 86400;
                        String G = currentTime < 30 ? ii6.G(currentTime, "Days", new Object[0]) : currentTime < 365 ? ii6.G(currentTime / 30, "Months", new Object[0]) : ii6.G(currentTime / 365, "Years", new Object[0]);
                        if (bf2.n0(chat)) {
                            arrayList.add(ii6.a0("InactiveChatSignature", null, 2131748932, ii6.G(chat.participants_count, "Members", new Object[0]), G));
                        } else if (bf2.T(chat)) {
                            arrayList.add(ii6.a0("InactiveChannelSignature", null, 2131748933, G));
                        } else {
                            arrayList.add(ii6.a0("InactiveChatSignature", null, 2131748932, ii6.G(chat.participants_count, "Members", new Object[0]), G));
                        }
                    }
                    bm.f3(new hub(l7cVar, arrayList, tL_messages_inactiveChats, (byte) 7));
                    break;
                }
                break;
            case 16:
                b9c b9cVar = (b9c) obj;
                if (tLObject != null) {
                    b9cVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    break;
                } else {
                    b9cVar.getClass();
                    break;
                }
            case 17:
                tbc tbcVar = (tbc) obj;
                if (tLObject != null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    mj7.s1(tbcVar.e).Z3(updates, false);
                    if (!updates.chats.isEmpty()) {
                        bm.g3(new apb((Object) tbcVar, (Object) updates, (byte) 17), 1000L);
                        break;
                    }
                }
                break;
            case 18:
                bm.f3(new apb((zdc) obj, tLObject, b4));
                break;
            case 19:
                lgc lgcVar = (lgc) obj;
                lgcVar.getClass();
                bm.f3(new hub(lgcVar, tL_error, tLObject, (byte) 11));
                break;
            case 20:
                int i4 = UndoView.j0;
                bm.f3(new apb(obj, (Object) tLObject, (byte) 28));
                break;
            case 21:
                glc glcVar = (glc) obj;
                glcVar.getClass();
                bm.f3(new flc(glcVar, tLObject, objArr == true ? 1 : 0));
                break;
            case 22:
                klc klcVar = (klc) obj;
                klcVar.getClass();
                bm.f3(new flc(klcVar, tLObject, b6));
                break;
            case 23:
                bm.f3(new flc((amc) obj, tLObject, b5));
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
                bm.f3(new b3d(wallpapersListActivity, (byte) 6));
                break;
            case 27:
                e7d e7dVar = (e7d) obj;
                if (tLObject != null) {
                    bm.f3(new iwc(e7dVar, tLObject, (byte) 26));
                    break;
                }
                break;
            case 28:
                bm.f3(new j8d((u8d) obj, tLObject, b6));
                break;
            default:
                bm.f3(new j8d(tLObject, (obd) obj, (byte) 12));
                break;
        }
    }
}
