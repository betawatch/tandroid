// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xl7 implements ege {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ TLObject f;
    public final /* synthetic */ Object g;

    public /* synthetic */ xl7(int i, String str, boolean[] zArr, oe5 oe5Var, TLRPC.User user, String str2) {
        this.c = i;
        this.b = str;
        this.d = zArr;
        this.e = oe5Var;
        this.f = user;
        this.g = str2;
    }

    @Override // ege
    public final void a(Object obj) {
        byte b = 0;
        switch (this.a) {
            case 0:
                wp7 wp7Var = (wp7) this.b;
                boolean[] zArr = (boolean[]) this.d;
                TL_bots.BotInfo[] botInfoArr = (TL_bots.BotInfo[]) this.e;
                TLRPC.User user = (TLRPC.User) this.f;
                int i = this.c;
                wl7 wl7Var = (wl7) this.g;
                TL_bots.BotInfo botInfo = (TL_bots.BotInfo) obj;
                if (!zArr[0]) {
                    botInfoArr[0] = botInfo;
                    if (botInfo != null) {
                        wl7Var.run();
                        break;
                    } else {
                        TLRPC.UserFull c2 = wp7Var.c2(user.id);
                        if (c2 != null) {
                            botInfoArr[0] = c2.bot_info;
                            wl7Var.run();
                            break;
                        } else if (!zArr[0]) {
                            wp7Var.k3(user, i, true, new xm7(zArr, botInfoArr, wl7Var, b));
                            break;
                        }
                    }
                }
                break;
            case 1:
                wp7 wp7Var2 = (wp7) this.b;
                clc clcVar = (clc) this.d;
                int[] iArr = (int[]) this.e;
                int i2 = this.c;
                TLRPC.Chat chat = (TLRPC.Chat) this.f;
                h98 h98Var = (h98) this.g;
                clc clcVar2 = (clc) obj;
                wp7Var2.getClass();
                if (clcVar2 != null) {
                    clcVar.missing_invitees.addAll(clcVar2.missing_invitees);
                }
                int i3 = iArr[0] + 1;
                iArr[0] = i3;
                if (i3 >= i2) {
                    if (!clcVar.missing_invitees.isEmpty()) {
                        an.h3(new t47((Object) wp7Var2, (Object) chat, (Object) clcVar, (byte) 2));
                    }
                    if (h98Var != null) {
                        h98Var.run();
                        break;
                    }
                }
                break;
            default:
                int i4 = this.c;
                String str = (String) this.b;
                boolean[] zArr2 = (boolean[]) this.d;
                oe5 oe5Var = (oe5) this.e;
                TLRPC.User user2 = (TLRPC.User) this.f;
                String str2 = (String) this.g;
                if (!((Boolean) obj).booleanValue()) {
                    if (!zArr2[0] && oe5Var.m) {
                        ife.h(i4, str, user2.id);
                        gfe.j(gfe.k(), "WALLET_SEND_UNCERTAIN");
                        break;
                    } else {
                        ife.a(i4, str);
                        w50.w(oo6.a0(null, null, 2131750425, str2), gfe.k(), R.raw.error, 36);
                        break;
                    }
                } else {
                    ife.g().edit().putBoolean(ife.d(i4, str).concat("_accepted"), true).apply();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ xl7(wp7 wp7Var, clc clcVar, int[] iArr, int i, TLRPC.Chat chat, h98 h98Var) {
        this.b = wp7Var;
        this.d = clcVar;
        this.e = iArr;
        this.c = i;
        this.f = chat;
        this.g = h98Var;
    }

    public /* synthetic */ xl7(wp7 wp7Var, boolean[] zArr, TL_bots.BotInfo[] botInfoArr, TLRPC.User user, int i, wl7 wl7Var) {
        this.b = wp7Var;
        this.d = zArr;
        this.e = botInfoArr;
        this.f = user;
        this.c = i;
        this.g = wl7Var;
    }
}
