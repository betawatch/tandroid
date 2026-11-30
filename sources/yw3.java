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
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yw3 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ yw3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        byte b2 = 9;
        byte b3 = 2;
        byte b4 = 1;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                hl.d3(new nv2((zw3) obj2, (String) obj, tLObject, (byte) 20));
                break;
            case 1:
                hl.d3(new hy3((kf4) obj2, (id) obj, (byte) 25));
                break;
            case 2:
                hl.d3(new hy3((qg4) obj2, (id) obj, (byte) 29));
                break;
            case 3:
                hl.d3(new uf4((kg4) obj2, tL_error, (ig4) obj, b3));
                break;
            case 4:
                FiltersSetupActivity filtersSetupActivity = (FiltersSetupActivity) obj2;
                filtersSetupActivity.getClass();
                hl.d3(new vf4(filtersSetupActivity, (TLRPC.TL_messages_toggleDialogFilterTags) obj, (byte) 3));
                break;
            case 5:
                hl.d3(new co1((so4) obj2, tL_error, tLObject, (ngc) obj, false, (byte) 20));
                break;
            case 6:
                hl.d3(new vf4((so4) obj2, (Pair) obj, b2));
                break;
            case 7:
                hl.d3(new uf4(b2, (bv4) obj2, (ef7) obj, tLObject));
                break;
            case 8:
                hl.d3(new uf4(obj2, obj, (Object) tLObject, (byte) 10));
                break;
            case 9:
                hl.d3(new h85((wa5) obj2, tL_error, tLObject, (String) obj, (byte) 3));
                break;
            case 10:
                lf5 lf5Var = (lf5) obj2;
                if (Objects.equals(lf5Var.a.e, (String) obj)) {
                    hl.d3(new vf4(lf5Var, tLObject, (byte) 27));
                    break;
                }
                break;
            case 11:
                hl.d3(new h85((uf5) obj2, tL_error, tLObject, (TLRPC.TL_channels_getParticipants) obj, (byte) 6));
                break;
            case 12:
                bu5 bu5Var = (bu5) obj2;
                String str = (String) obj;
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    if (!vector.objects.isEmpty()) {
                        TLRPC.LangPackString langPackString = (TLRPC.LangPackString) vector.objects.get(0);
                        if (langPackString instanceof TLRPC.TL_langPackString) {
                            hl.d3(new uf4((Object) bu5Var, langPackString, (Object) str, (byte) 28));
                            break;
                        }
                    }
                }
                break;
            case 13:
                String str2 = LaunchActivity.C1;
                hl.d3(new h85((id) obj2, tLObject, (u8) obj, tL_error, (byte) 10));
                break;
            case 14:
                String str3 = LaunchActivity.C1;
                hl.d3(new ou5(obj2, (Object) tLObject, obj, (byte) 6));
                break;
            case 15:
                hl.d3(new h85((p76) obj2, (TLRPC.TL_chatInviteExported) obj, tL_error, tLObject, (byte) 11));
                break;
            case 16:
                hl.d3(new ou5(obj2, (Object) tLObject, obj, (byte) 12));
                break;
            case 17:
                hl.d3(new ou5(obj2, (Object) tLObject, (TLRPC.User) obj, (byte) 13));
                break;
            case 18:
                hl.d3(new h85((h86) obj2, tLObject, (HashSet) obj, tL_error, (byte) 13));
                break;
            case 19:
                ak6 ak6Var = (ak6) obj2;
                Bundle bundle = (Bundle) obj;
                if (tLObject != null && !(((TLRPC.auth_SentCode) tLObject).type instanceof TLRPC.TL_auth_sentCodeTypeFirebaseSms)) {
                    hl.d3(new ou5((Object) ak6Var, (Object) bundle, (Object) tLObject, (byte) 22));
                    break;
                } else {
                    hl.d3(new sg6(ak6Var, b3));
                    break;
                }
            case 20:
                hl.d3(new h85((fi6) obj2, tLObject, (String) obj, tL_error, (byte) 17));
                break;
            case 21:
                hl.d3(new ou5(obj2, (Object) tL_error, obj, (byte) 26));
                break;
            case 22:
                hl.d3(new ij6((zj6) obj2, tLObject, (HashMap) obj, b4));
                break;
            case 23:
                hl.d3(new h85((zj6) obj2, tL_error, tLObject, (String) obj, (byte) 21));
                break;
            case 24:
                qu6 qu6Var = (qu6) obj2;
                TLRPC.TL_messages_saveGif tL_messages_saveGif = (TLRPC.TL_messages_saveGif) obj;
                if (tL_error != null && zd4.r(tL_error.text)) {
                    qu6Var.getFileRefController().u(new Object[]{tL_messages_saveGif}, "gif");
                    break;
                }
                break;
            case 25:
                hl.d3(new ij6((qu6) obj2, tLObject, (TLRPC.Document) obj, (byte) 7));
                break;
            case 26:
                qu6 qu6Var2 = (qu6) obj2;
                ly4 ly4Var = (ly4) obj;
                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                if (tLObject instanceof TLRPC.TL_attachMenuBotsNotModified) {
                    qu6Var2.x1(null, 0L, currentTimeMillis, false);
                } else if (tLObject instanceof TLRPC.TL_attachMenuBots) {
                    TLRPC.TL_attachMenuBots tL_attachMenuBots = (TLRPC.TL_attachMenuBots) tLObject;
                    qu6Var2.x1(tL_attachMenuBots, tL_attachMenuBots.hash, currentTimeMillis, false);
                }
                if (ly4Var != null) {
                    hl.d3(ly4Var);
                    break;
                }
                break;
            case 27:
                hl.d3(new ij6((x37) obj2, (String) obj, tLObject, (byte) 15));
                break;
            case 28:
                hl.d3(new ij6((ef7) obj2, tLObject, (ArrayList) obj, (byte) 19));
                break;
            default:
                ef7 ef7Var = (ef7) obj2;
                co2 co2Var = (co2) obj;
                if (tL_error == null) {
                    ef7Var.Y3((TLRPC.Updates) tLObject, false);
                    if (co2Var != null) {
                        hl.d3(co2Var);
                        break;
                    }
                }
                break;
        }
    }
}
