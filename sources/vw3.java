// default package

import android.os.Bundle;
import android.util.Pair;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vw3 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ vw3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        byte b2 = 9;
        byte b3 = 2;
        byte b4 = 26;
        byte b5 = 1;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                gl.d3(new lv2((ww3) obj2, (String) obj, tLObject, (byte) 20));
                break;
            case 1:
                gl.d3(new ey3((ef4) obj2, (hd) obj, (byte) 25));
                break;
            case 2:
                gl.d3(new ey3((kg4) obj2, (hd) obj, (byte) 29));
                break;
            case 3:
                gl.d3(new of4((eg4) obj2, tL_error, (cg4) obj, b3));
                break;
            case 4:
                FiltersSetupActivity filtersSetupActivity = (FiltersSetupActivity) obj2;
                filtersSetupActivity.getClass();
                gl.d3(new pf4(filtersSetupActivity, (TLRPC.TL_messages_toggleDialogFilterTags) obj, (byte) 3));
                break;
            case 5:
                gl.d3(new co1((no4) obj2, tL_error, tLObject, (gfc) obj, false, (byte) 20));
                break;
            case 6:
                gl.d3(new pf4((no4) obj2, (Pair) obj, b2));
                break;
            case 7:
                gl.d3(new of4(b2, (su4) obj2, (ce7) obj, tLObject));
                break;
            case 8:
                gl.d3(new of4(obj2, obj, (Object) tLObject, (byte) 10));
                break;
            case 9:
                gl.d3(new d75((s95) obj2, tL_error, tLObject, (String) obj, (byte) 3));
                break;
            case 10:
                he5 he5Var = (he5) obj2;
                if (Objects.equals(he5Var.a.e, (String) obj)) {
                    gl.d3(new pf4(he5Var, tLObject, b4));
                    break;
                }
                break;
            case 11:
                gl.d3(new d75((qe5) obj2, tL_error, tLObject, (TLRPC.TL_channels_getParticipants) obj, (byte) 6));
                break;
            case 12:
                ys5 ys5Var = (ys5) obj2;
                String str = (String) obj;
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    if (!vector.objects.isEmpty()) {
                        TLRPC.LangPackString langPackString = (TLRPC.LangPackString) vector.objects.get(0);
                        if (langPackString instanceof TLRPC.TL_langPackString) {
                            gl.d3(new of4((Object) ys5Var, langPackString, (Object) str, (byte) 28));
                            break;
                        }
                    }
                }
                break;
            case 13:
                String str2 = LaunchActivity.C1;
                gl.d3(new d75((hd) obj2, tLObject, (u8) obj, tL_error, (byte) 10));
                break;
            case 14:
                String str3 = LaunchActivity.C1;
                gl.d3(new lt5(obj2, (Object) tLObject, obj, (byte) 6));
                break;
            case 15:
                gl.d3(new d75((l66) obj2, (TLRPC.TL_chatInviteExported) obj, tL_error, tLObject, (byte) 11));
                break;
            case 16:
                gl.d3(new lt5(obj2, (Object) tLObject, obj, (byte) 12));
                break;
            case 17:
                gl.d3(new lt5(obj2, (Object) tLObject, (TLRPC.User) obj, (byte) 13));
                break;
            case 18:
                gl.d3(new d75((e76) obj2, tLObject, (HashSet) obj, tL_error, (byte) 13));
                break;
            case 19:
                vi6 vi6Var = (vi6) obj2;
                Bundle bundle = (Bundle) obj;
                if (tLObject != null && !(((TLRPC.auth_SentCode) tLObject).type instanceof TLRPC.TL_auth_sentCodeTypeFirebaseSms)) {
                    gl.d3(new lt5((Object) vi6Var, (Object) bundle, (Object) tLObject, (byte) 22));
                    break;
                } else {
                    gl.d3(new nf6(vi6Var, b3));
                    break;
                }
                break;
            case 20:
                gl.d3(new d75((ah6) obj2, tLObject, (String) obj, tL_error, (byte) 17));
                break;
            case 21:
                gl.d3(new lt5((yh6) obj2, tL_error, (TL_account.confirmPhone) obj, b4));
                break;
            case 22:
                gl.d3(new di6((ui6) obj2, tLObject, (HashMap) obj, b5));
                break;
            case 23:
                gl.d3(new d75((ui6) obj2, tL_error, tLObject, (String) obj, (byte) 21));
                break;
            case 24:
                ot6 ot6Var = (ot6) obj2;
                TLRPC.TL_messages_saveGif tL_messages_saveGif = (TLRPC.TL_messages_saveGif) obj;
                if (tL_error != null && td4.r(tL_error.text)) {
                    ot6Var.getFileRefController().u(new Object[]{tL_messages_saveGif}, "gif");
                    break;
                }
                break;
            case 25:
                gl.d3(new di6((ot6) obj2, tLObject, (TLRPC.Document) obj, (byte) 7));
                break;
            case 26:
                ot6 ot6Var2 = (ot6) obj2;
                qx4 qx4Var = (qx4) obj;
                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                if (tLObject instanceof TLRPC.TL_attachMenuBotsNotModified) {
                    ot6Var2.x1(null, 0L, currentTimeMillis, false);
                } else if (tLObject instanceof TLRPC.TL_attachMenuBots) {
                    TLRPC.TL_attachMenuBots tL_attachMenuBots = (TLRPC.TL_attachMenuBots) tLObject;
                    ot6Var2.x1(tL_attachMenuBots, tL_attachMenuBots.hash, currentTimeMillis, false);
                }
                if (qx4Var != null) {
                    gl.d3(qx4Var);
                    break;
                }
                break;
            case 27:
                gl.d3(new di6((v27) obj2, (String) obj, tLObject, (byte) 15));
                break;
            case 28:
                gl.d3(new di6((ce7) obj2, tLObject, (ArrayList) obj, (byte) 19));
                break;
            default:
                ce7 ce7Var = (ce7) obj2;
                bo2 bo2Var = (bo2) obj;
                if (tL_error == null) {
                    ce7Var.Y3((TLRPC.Updates) tLObject, false);
                    if (bo2Var != null) {
                        gl.d3(bo2Var);
                        break;
                    }
                }
                break;
        }
    }
}
