// default package

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.messenger.video.VideoAds;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.StickersActivity;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class xfa implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xfa(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, bvb bvbVar) {
        byte b = this.a;
        byte b2 = 15;
        byte b3 = 16;
        byte b4 = 25;
        byte b5 = 29;
        byte b6 = 4;
        byte b7 = 19;
        byte b8 = 27;
        byte b9 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                pm.h3(new y9a((yfa) obj, bvbVar, tLObject, b6));
                break;
            case 1:
                pm.h3(new npa(tLObject, (tg9) obj, b2));
                break;
            case 2:
                pm.h3(new npa(obj, (Object) tLObject, (byte) 17));
                break;
            case 3:
                fya fyaVar = (fya) obj;
                if (dja.b(xfb.b, tLObject)) {
                    hg7.c0(fyaVar.l1).p1(new ArrayList(Arrays.asList(fyaVar.E1.k)), true, true, true, 0, false, 0, 0L);
                    break;
                }
                break;
            case 4:
                pm.h3(new r1b((StickersActivity) obj, (byte) 1));
                break;
            case 5:
                pm.h3(new y9a((i2b) obj, bvbVar, tLObject, b8));
                break;
            case 6:
                pm.h3(new npa((jv1) obj, bvbVar, b4));
                break;
            case 7:
                pm.h3(new kqa((v6b) obj, b7));
                break;
            case 8:
                pm.h3(new npa(obj, (Object) tLObject, (byte) 26));
                break;
            case 9:
                pm.h3(new npa((c3b) obj, tLObject, b8));
                break;
            case 10:
                pm.h3(new l3b((s5b) obj, tLObject, b2));
                break;
            case 11:
                pm.h3(new l3b((h6b) obj, tLObject, b3));
                break;
            case 12:
                e4f e4fVar = (e4f) obj;
                if (bvbVar == null) {
                    pnd pndVar = (pnd) tLObject;
                    ArrayList arrayList = new ArrayList();
                    for (int i = 0; i < pndVar.chats.size(); i++) {
                        jlb jlbVar = pndVar.chats.get(i);
                        int currentTime = (e4fVar.getConnectionsManager().getCurrentTime() - pndVar.dates.get(i).intValue()) / 86400;
                        String G = currentTime < 30 ? md6.G(currentTime, "Days", new Object[0]) : currentTime < 365 ? md6.G(currentTime / 30, "Months", new Object[0]) : md6.G(currentTime / 365, "Years", new Object[0]);
                        if (lc2.n0(jlbVar)) {
                            arrayList.add(md6.a0("InactiveChatSignature", null, 2131748853, md6.G(jlbVar.participants_count, "Members", new Object[0]), G));
                        } else if (lc2.T(jlbVar)) {
                            arrayList.add(md6.a0("InactiveChannelSignature", null, 2131748854, G));
                        } else {
                            arrayList.add(md6.a0("InactiveChatSignature", null, 2131748853, md6.G(jlbVar.participants_count, "Members", new Object[0]), G));
                        }
                    }
                    pm.h3(new r2b((Object) e4fVar, (Object) arrayList, (Object) pndVar, (byte) 18));
                    break;
                }
                break;
            case 13:
                t5f t5fVar = (t5f) obj;
                if (tLObject != null) {
                    t5fVar.getMessagesController().d4((k8d) tLObject, false);
                    break;
                } else {
                    t5fVar.getClass();
                    break;
                }
            case 14:
                c8f c8fVar = (c8f) obj;
                if (tLObject != null) {
                    k8d k8dVar = (k8d) tLObject;
                    rd7.w1(c8fVar.e).d4(k8dVar, false);
                    if (!k8dVar.chats.isEmpty()) {
                        pm.i3(new qwe((Object) c8fVar, (Object) k8dVar, (byte) 12), 1000L);
                        break;
                    }
                }
                break;
            case 15:
                pm.h3(new qwe((qaf) obj, tLObject, b3));
                break;
            case 16:
                cdf cdfVar = (cdf) obj;
                cdfVar.getClass();
                pm.h3(new r2b((byte) 23, (Object) cdfVar, (Object) bvbVar, tLObject));
                break;
            case 17:
                int i2 = UndoView.m0;
                pm.h3(new qwe((UndoView) obj, tLObject, b4));
                break;
            case 18:
                pm.h3(new qwe((c01) obj, tLObject, b8));
                break;
            case 19:
                yhf yhfVar = (yhf) obj;
                yhfVar.getClass();
                pm.h3(new qwe((Object) yhfVar, (Object) tLObject, (byte) 28));
                break;
            case 20:
                g09 g09Var = (g09) obj;
                g09Var.getClass();
                pm.h3(new qwe(g09Var, tLObject, b5));
                break;
            case 21:
                pm.h3(new mif((pif) obj, tLObject, b9));
                break;
            case 22:
                ((VideoAds) obj).lambda$load$1(tLObject, bvbVar);
                break;
            case 23:
                VoIPService.lambda$updateServerConfig$104((SharedPreferences) obj, tLObject, bvbVar);
                break;
            case 24:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj;
                wallpapersListActivity.getClass();
                pm.h3(new fpf(wallpapersListActivity, b5));
                break;
            case 25:
                d5g d5gVar = (d5g) obj;
                if (tLObject != null) {
                    pm.h3(new i2g(d5gVar, tLObject, b6));
                    break;
                }
                break;
            case 26:
                pm.h3(new i2g((r6g) obj, tLObject, (byte) 9));
                break;
            default:
                pm.h3(new i2g(tLObject, (k9g) obj, b7));
                break;
        }
    }
}
