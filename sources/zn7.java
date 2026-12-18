// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class zn7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d91 b;

    public /* synthetic */ zn7(d91 d91Var, byte b) {
        this.a = b;
        this.b = d91Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        int i;
        int i2;
        byte b = this.a;
        boolean z = true;
        String str = "";
        d91 d91Var = this.b;
        switch (b) {
            case 0:
                if (!(tLObject instanceof TLRPC.TL_help_appConfigNotModified)) {
                    if (!(tLObject instanceof TLRPC.TL_help_appConfig)) {
                        if (tL_error != null) {
                            str = tL_error.code + " " + tL_error.text;
                        }
                        pj4.d("getting appconfig error ".concat(str));
                        Boolean bool = Boolean.FALSE;
                        if (tL_error != null && ((i = tL_error.code) == -2000 || i == -2001)) {
                            z = false;
                        }
                        d91Var.a(bool, null, 0L, Boolean.valueOf(z));
                        break;
                    } else {
                        d91Var.a(Boolean.FALSE, (TLRPC.TL_help_appConfig) tLObject, Long.valueOf(r11.hash), Boolean.TRUE);
                        break;
                    }
                } else {
                    Boolean bool2 = Boolean.TRUE;
                    d91Var.a(bool2, null, 0L, bool2);
                    break;
                }
                break;
            case 1:
                if (!(tLObject instanceof TLRPC.TL_messages_availableEffectsNotModified)) {
                    if (!(tLObject instanceof TLRPC.TL_messages_availableEffects)) {
                        if (tL_error != null) {
                            str = tL_error.code + " " + tL_error.text;
                        }
                        pj4.d("getting available effects error ".concat(str));
                        Boolean bool3 = Boolean.FALSE;
                        if (tL_error != null && ((i2 = tL_error.code) == -2000 || i2 == -2001)) {
                            z = false;
                        }
                        d91Var.a(bool3, null, 0L, Boolean.valueOf(z));
                        break;
                    } else {
                        d91Var.a(Boolean.FALSE, (TLRPC.TL_messages_availableEffects) tLObject, Long.valueOf(r11.hash), Boolean.TRUE);
                        break;
                    }
                } else {
                    Boolean bool4 = Boolean.TRUE;
                    d91Var.a(bool4, null, 0L, bool4);
                    break;
                }
                break;
            case 2:
                if (!(tLObject instanceof TLRPC.TL_messages_emojiGroupsNotModified)) {
                    boolean z2 = tLObject instanceof TLRPC.TL_messages_emojiGroups;
                    Boolean bool5 = Boolean.FALSE;
                    if (!z2) {
                        d91Var.a(bool5, null, 0L, Boolean.TRUE);
                        break;
                    } else {
                        d91Var.a(bool5, (TLRPC.TL_messages_emojiGroups) tLObject, Long.valueOf(r11.hash), Boolean.TRUE);
                        break;
                    }
                } else {
                    Boolean bool6 = Boolean.TRUE;
                    d91Var.a(bool6, null, 0L, bool6);
                    break;
                }
            default:
                if (!(tLObject instanceof TLRPC.TL_emojiListNotModified)) {
                    boolean z3 = tLObject instanceof TLRPC.TL_emojiList;
                    Boolean bool7 = Boolean.FALSE;
                    if (!z3) {
                        d91Var.a(bool7, null, 0L, Boolean.TRUE);
                        break;
                    } else {
                        TLRPC.TL_emojiList tL_emojiList = (TLRPC.TL_emojiList) tLObject;
                        d91Var.a(bool7, tL_emojiList, Long.valueOf(tL_emojiList.hash), Boolean.TRUE);
                        break;
                    }
                } else {
                    Boolean bool8 = Boolean.TRUE;
                    d91Var.a(bool8, null, 0L, bool8);
                    break;
                }
        }
    }
}
