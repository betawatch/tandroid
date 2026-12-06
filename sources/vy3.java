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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class vy3 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ vy3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        byte b2 = 26;
        byte b3 = 1;
        byte b4 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ul.e3(new ix2((wy3) obj2, (String) obj, tLObject, (byte) 19));
                break;
            case 1:
                ul.e3(new h24((ph4) obj2, (wd) obj, b2));
                break;
            case 2:
                ul.e3(new zh4((vi4) obj2, (wd) obj, b4));
                break;
            case 3:
                ul.e3(new ei4(obj2, (Object) tL_error, obj, b3));
                break;
            case 4:
                FiltersSetupActivity filtersSetupActivity = (FiltersSetupActivity) obj2;
                filtersSetupActivity.getClass();
                ul.e3(new zh4(filtersSetupActivity, (TLRPC.TL_messages_toggleDialogFilterTags) obj, (byte) 4));
                break;
            case 5:
                ul.e3(new jp1((tq4) obj2, tL_error, tLObject, (mkc) obj, false, (byte) 20));
                break;
            case 6:
                ul.e3(new zh4((tq4) obj2, (Pair) obj, (byte) 10));
                break;
            case 7:
                ul.e3(new ei4(obj2, tLObject, obj, (byte) 8));
                break;
            case 8:
                ul.e3(new ei4(obj2, obj, (Object) tLObject, (byte) 9));
                break;
            case 9:
                ul.e3(new oa5((ed5) obj2, tL_error, tLObject, (String) obj, (byte) 3));
                break;
            case 10:
                rh5 rh5Var = (rh5) obj2;
                if (Objects.equals(rh5Var.a.e, (String) obj)) {
                    ul.e3(new zh4(rh5Var, tLObject, (byte) 28));
                    break;
                }
                break;
            case 11:
                ul.e3(new oa5((bi5) obj2, tL_error, tLObject, (TLRPC.TL_channels_getParticipants) obj, (byte) 6));
                break;
            case 12:
                hw5 hw5Var = (hw5) obj2;
                String str = (String) obj;
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    if (!vector.objects.isEmpty()) {
                        TLRPC.LangPackString langPackString = (TLRPC.LangPackString) vector.objects.get(0);
                        if (langPackString instanceof TLRPC.TL_langPackString) {
                            ul.e3(new ei4((Object) hw5Var, langPackString, (Object) str, (byte) 27));
                            break;
                        }
                    }
                }
                break;
            case 13:
                String str2 = LaunchActivity.C1;
                ul.e3(new oa5((wd) obj2, tLObject, (w8) obj, tL_error, (byte) 10));
                break;
            case 14:
                String str3 = LaunchActivity.C1;
                ul.e3(new dx5((LaunchActivity) obj2, tLObject, (rvb) obj, false, (byte) 6));
                break;
            case 15:
                ul.e3(new oa5((w96) obj2, (TLRPC.TL_chatInviteExported) obj, tL_error, tLObject, (byte) 11));
                break;
            case 16:
                ul.e3(new dx5((sa6) obj2, tLObject, (String) obj, false, (byte) 12));
                break;
            case 17:
                ul.e3(new dx5((oa6) obj2, tLObject, (TLRPC.User) obj, false, (byte) 13));
                break;
            case 18:
                ul.e3(new oa5((oa6) obj2, tLObject, (HashSet) obj, tL_error, (byte) 13));
                break;
            case 19:
                im6 im6Var = (im6) obj2;
                Bundle bundle = (Bundle) obj;
                if (tLObject != null && !(((TLRPC.auth_SentCode) tLObject).type instanceof TLRPC.TL_auth_sentCodeTypeFirebaseSms)) {
                    ul.e3(new dx5(im6Var, bundle, tLObject, (byte) 22));
                    break;
                } else {
                    ul.e3(new aj6(im6Var, (byte) 2));
                    break;
                }
                break;
            case 20:
                ul.e3(new oa5((nk6) obj2, tLObject, (String) obj, tL_error, (byte) 17));
                break;
            case 21:
                ul.e3(new dx5((ll6) obj2, tL_error, (TL_account.confirmPhone) obj, b2));
                break;
            case 22:
                ul.e3(new ql6((hm6) obj2, tLObject, (HashMap) obj, b3));
                break;
            case 23:
                ul.e3(new oa5((hm6) obj2, tL_error, tLObject, (String) obj, (byte) 21));
                break;
            case 24:
                yw6 yw6Var = (yw6) obj2;
                TLRPC.TL_messages_saveGif tL_messages_saveGif = (TLRPC.TL_messages_saveGif) obj;
                if (tL_error != null && eg4.r(tL_error.text)) {
                    yw6Var.getFileRefController().u(new Object[]{tL_messages_saveGif}, "gif");
                    break;
                }
                break;
            case 25:
                ul.e3(new ql6((yw6) obj2, tLObject, (TLRPC.Document) obj, (byte) 7));
                break;
            case 26:
                yw6 yw6Var2 = (yw6) obj2;
                r05 r05Var = (r05) obj;
                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                if (tLObject instanceof TLRPC.TL_attachMenuBotsNotModified) {
                    yw6Var2.x1(null, 0L, currentTimeMillis, false);
                } else if (tLObject instanceof TLRPC.TL_attachMenuBots) {
                    TLRPC.TL_attachMenuBots tL_attachMenuBots = (TLRPC.TL_attachMenuBots) tLObject;
                    yw6Var2.x1(tL_attachMenuBots, tL_attachMenuBots.hash, currentTimeMillis, false);
                }
                if (r05Var != null) {
                    ul.e3(r05Var);
                    break;
                }
                break;
            case 27:
                ul.e3(new ql6((g67) obj2, (String) obj, tLObject, (byte) 15));
                break;
            case 28:
                ul.e3(new ql6((qh7) obj2, tLObject, (ArrayList) obj, (byte) 18));
                break;
            default:
                qh7 qh7Var = (qh7) obj2;
                np2 np2Var = (np2) obj;
                if (tL_error == null) {
                    qh7Var.Z3((TLRPC.Updates) tLObject, false);
                    if (np2Var != null) {
                        ul.e3(np2Var);
                        break;
                    }
                }
                break;
        }
    }
}
