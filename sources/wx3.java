// default package

import android.os.Bundle;
import android.util.Pair;
import j$.util.Objects;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wx3 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ wx3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        byte b2 = 8;
        byte b3 = 2;
        byte b4 = 1;
        byte b5 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                gl.d3(new kw2((xx3) obj2, (String) obj, tLObject, (byte) 19));
                break;
            case 1:
                gl.d3(new i14((gg4) obj2, (hd) obj, (byte) 24));
                break;
            case 2:
                gl.d3(new i14((mh4) obj2, (hd) obj, (byte) 28));
                break;
            case 3:
                gl.d3(new ug4((gh4) obj2, tL_error, (eh4) obj, b4));
                break;
            case 4:
                FiltersSetupActivity filtersSetupActivity = (FiltersSetupActivity) obj2;
                filtersSetupActivity.getClass();
                gl.d3(new oh4(filtersSetupActivity, (TLRPC.TL_messages_toggleDialogFilterTags) obj, b3));
                break;
            case 5:
                gl.d3(new po1((pp4) obj2, tL_error, tLObject, (shc) obj, false, (byte) 20));
                break;
            case 6:
                gl.d3(new oh4((pp4) obj2, (Pair) obj, b2));
                break;
            case 7:
                gl.d3(new ug4(b2, (yv4) obj2, (fg7) obj, tLObject));
                break;
            case 8:
                gl.d3(new ug4(obj2, obj, (Object) tLObject, (byte) 9));
                break;
            case 9:
                gl.d3(new f95((ub5) obj2, tL_error, tLObject, (String) obj, (byte) 3));
                break;
            case 10:
                jg5 jg5Var = (jg5) obj2;
                if (Objects.equals(jg5Var.a.e, (String) obj)) {
                    gl.d3(new oh4(jg5Var, tLObject, (byte) 26));
                    break;
                }
                break;
            case 11:
                gl.d3(new f95((sg5) obj2, tL_error, tLObject, (TLRPC.TL_channels_getParticipants) obj, (byte) 6));
                break;
            case 12:
                zu5 zu5Var = (zu5) obj2;
                String str = (String) obj;
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    if (!vector.objects.isEmpty()) {
                        TLRPC.LangPackString langPackString = (TLRPC.LangPackString) vector.objects.get(0);
                        if (langPackString instanceof TLRPC.TL_langPackString) {
                            gl.d3(new ug4((Object) zu5Var, langPackString, (Object) str, (byte) 27));
                            break;
                        }
                    }
                }
                break;
            case 13:
                String str2 = LaunchActivity.C1;
                gl.d3(new f95((hd) obj2, tLObject, (u8) obj, tL_error, (byte) 10));
                break;
            case 14:
                String str3 = LaunchActivity.C1;
                gl.d3(new vv5((LaunchActivity) obj2, tLObject, (btb) obj, false, (byte) 5));
                break;
            case 15:
                gl.d3(new f95((m86) obj2, (TLRPC.TL_chatInviteExported) obj, tL_error, tLObject, (byte) 11));
                break;
            case 16:
                gl.d3(new vv5((i96) obj2, tLObject, (String) obj, false, (byte) 11));
                break;
            case 17:
                gl.d3(new vv5((f96) obj2, tLObject, (TLRPC.User) obj, false, (byte) 12));
                break;
            case 18:
                gl.d3(new f95((f96) obj2, tLObject, (HashSet) obj, tL_error, (byte) 13));
                break;
            case 19:
                yk6 yk6Var = (yk6) obj2;
                Bundle bundle = (Bundle) obj;
                if (tLObject != null && !(((TLRPC.auth_SentCode) tLObject).type instanceof TLRPC.TL_auth_sentCodeTypeFirebaseSms)) {
                    gl.d3(new vv5(yk6Var, bundle, tLObject, (byte) 21));
                    break;
                } else {
                    gl.d3(new qh6(yk6Var, b3));
                    break;
                }
            case 20:
                gl.d3(new f95((dj6) obj2, tLObject, (String) obj, tL_error, (byte) 17));
                break;
            case 21:
                gl.d3(new vv5((bk6) obj2, tL_error, (TL_account.confirmPhone) obj, (byte) 25));
                break;
            case 22:
                gl.d3(new pk6((xk6) obj2, tLObject, (HashMap) obj, b5));
                break;
            case 23:
                gl.d3(new f95((xk6) obj2, tL_error, tLObject, (String) obj, (byte) 21));
                break;
            case 24:
                ov6 ov6Var = (ov6) obj2;
                TLRPC.TL_messages_saveGif tL_messages_saveGif = (TLRPC.TL_messages_saveGif) obj;
                if (tL_error != null && ve4.r(tL_error.text)) {
                    ov6Var.getFileRefController().u(new Object[]{tL_messages_saveGif}, "gif");
                    break;
                }
                break;
            case 25:
                gl.d3(new pk6(obj2, (Object) tLObject, obj, (byte) 6));
                break;
            case 26:
                ov6 ov6Var2 = (ov6) obj2;
                iz4 iz4Var = (iz4) obj;
                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                if (tLObject instanceof TLRPC.TL_attachMenuBotsNotModified) {
                    ov6Var2.x1(null, 0L, currentTimeMillis, false);
                } else if (tLObject instanceof TLRPC.TL_attachMenuBots) {
                    TLRPC.TL_attachMenuBots tL_attachMenuBots = (TLRPC.TL_attachMenuBots) tLObject;
                    ov6Var2.x1(tL_attachMenuBots, tL_attachMenuBots.hash, currentTimeMillis, false);
                }
                if (iz4Var != null) {
                    gl.d3(iz4Var);
                    break;
                }
                break;
            case 27:
                gl.d3(new pk6((byte) 14, obj2, obj, tLObject));
                break;
            case 28:
                gl.d3(new pk6(obj2, (Object) tLObject, obj, (byte) 18));
                break;
            default:
                fg7 fg7Var = (fg7) obj2;
                vo2 vo2Var = (vo2) obj;
                if (tL_error == null) {
                    fg7Var.Y3((TLRPC.Updates) tLObject, false);
                    if (vo2Var != null) {
                        gl.d3(vo2Var);
                        break;
                    }
                }
                break;
        }
    }
}
