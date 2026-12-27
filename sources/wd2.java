// default package

import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class wd2 {
    public static final wd2 H;
    public static final wd2 I;
    public static final wd2 J;
    public static final wd2 K;
    public static final wd2 L;
    public static final wd2 M;
    public static final wd2 N;
    public static final wd2 O;
    public static final wd2[] P;
    public static final /* synthetic */ wd2[] Q;
    public static final wd2 a;
    public static final wd2 b;
    public static final wd2 c;
    public static final wd2 d;
    public static final wd2 e;
    public static final wd2 f;
    public static final wd2 h;
    public static final wd2 n;
    public static final wd2 r;
    public static final wd2 s;
    public static final wd2 w;
    public static final wd2 x;
    public static final wd2 y;

    static {
        wd2 wd2Var = new wd2("MESSAGE", 0);
        a = wd2Var;
        wd2 wd2Var2 = new wd2("ACTION", 1);
        b = wd2Var2;
        wd2 wd2Var3 = new wd2("UNREAD", 2);
        c = wd2Var3;
        wd2 wd2Var4 = new wd2("BOT_INFO", 3);
        d = wd2Var4;
        wd2 wd2Var5 = new wd2("LOADING", 4);
        e = wd2Var5;
        wd2 wd2Var6 = new wd2("SPACER", 5);
        f = wd2Var6;
        wd2 wd2Var7 = new wd2("USER_INFO", 6);
        h = wd2Var7;
        wd2 wd2Var8 = new wd2("USER_NAME_TIME", 7);
        n = wd2Var8;
        wd2 wd2Var9 = new wd2("BOT_ASK", 8);
        r = wd2Var9;
        wd2 wd2Var10 = new wd2("UNSUPPORTED", 9);
        s = wd2Var10;
        wd2 wd2Var11 = new wd2("BACKGROUND_BUTTONS", 10);
        w = wd2Var11;
        wd2 wd2Var12 = new wd2("MESSAGES_BUTTONS", 11);
        x = wd2Var12;
        wd2 wd2Var13 = new wd2("HIDDEN", 12);
        y = wd2Var13;
        wd2 wd2Var14 = new wd2("ACTION_GIFT", 13);
        H = wd2Var14;
        wd2 wd2Var15 = new wd2("ACTION_OFFER", 14);
        I = wd2Var15;
        wd2 wd2Var16 = new wd2("ACTION_NOTICE", 15);
        J = wd2Var16;
        wd2 wd2Var17 = new wd2("ACTION_UNIQUE_GIFT", 16);
        K = wd2Var17;
        wd2 wd2Var18 = new wd2("ACTION_WALLET", 17);
        L = wd2Var18;
        wd2 wd2Var19 = new wd2("ACTION_BIRTHDAY", 18);
        M = wd2Var19;
        wd2 wd2Var20 = new wd2("ACTION_PHOTO", 19);
        N = wd2Var20;
        wd2 wd2Var21 = new wd2("ACTION_POST_APPROVAL", 20);
        O = wd2Var21;
        Q = new wd2[]{wd2Var, wd2Var2, wd2Var3, wd2Var4, wd2Var5, wd2Var6, wd2Var7, wd2Var8, wd2Var9, wd2Var10, wd2Var11, wd2Var12, wd2Var13, wd2Var14, wd2Var15, wd2Var16, wd2Var17, wd2Var18, wd2Var19, wd2Var20, wd2Var21};
        P = values();
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x0071, code lost:
    
        if (r1.rejected == false) goto L53;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static wd2 a(hh7 hh7Var) {
        TLRPC.Message message = hh7Var.k;
        if (message != null && (message.action instanceof TLRPC.TL_messageActionGramTransfer)) {
            return L;
        }
        int i = hh7Var.D;
        if (i == 32) {
            return M;
        }
        if (message != null) {
            TLRPC.MessageAction messageAction = message.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                if (!tL_messageActionStarGiftUnique.refunded && (tL_messageActionStarGiftUnique.gift instanceof TL_stars.TL_starGiftUnique)) {
                    return K;
                }
            }
        }
        HashMap hashMap = i55.k0;
        if (i == 30 || i == 18 || i == 25 || i == 31) {
            return H;
        }
        if (i == 33 || i == 35 || i == 34) {
            return I;
        }
        if (i != 37 && i != 21 && i != 22 && !hh7Var.K4()) {
            TLRPC.Message message2 = hh7Var.k;
            TLRPC.MessageAction messageAction2 = message2 != null ? message2.action : null;
            if (messageAction2 instanceof TLRPC.TL_messageActionSuggestedPostApproval) {
                TLRPC.TL_messageActionSuggestedPostApproval tL_messageActionSuggestedPostApproval = (TLRPC.TL_messageActionSuggestedPostApproval) messageAction2;
                if (!tL_messageActionSuggestedPostApproval.balance_too_low) {
                }
            }
            return hh7Var.D == 11 ? N : (message2 == null || !(message2.action instanceof TLRPC.TL_messageActionSuggestedPostApproval)) ? b : O;
        }
        return J;
    }

    public static wd2 c(hh7 hh7Var) {
        wd2 wd2Var = hh7Var.U;
        return wd2Var == b ? a(hh7Var) : wd2Var;
    }

    public static wd2 valueOf(String str) {
        return (wd2) Enum.valueOf(wd2.class, str);
    }

    public static wd2[] values() {
        return (wd2[]) Q.clone();
    }

    public final boolean b() {
        return this == b || this == H || this == I || this == J || this == K || this == L || this == M || this == N || this == O;
    }
}
