// default package

import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class xd2 {
    public static final xd2 H;
    public static final xd2 I;
    public static final xd2 J;
    public static final xd2 K;
    public static final xd2 L;
    public static final xd2 M;
    public static final xd2 N;
    public static final xd2 O;
    public static final xd2[] P;
    public static final /* synthetic */ xd2[] Q;
    public static final xd2 a;
    public static final xd2 b;
    public static final xd2 c;
    public static final xd2 d;
    public static final xd2 e;
    public static final xd2 f;
    public static final xd2 h;
    public static final xd2 n;
    public static final xd2 r;
    public static final xd2 s;
    public static final xd2 w;
    public static final xd2 x;
    public static final xd2 y;

    static {
        xd2 xd2Var = new xd2("MESSAGE", 0);
        a = xd2Var;
        xd2 xd2Var2 = new xd2("ACTION", 1);
        b = xd2Var2;
        xd2 xd2Var3 = new xd2("UNREAD", 2);
        c = xd2Var3;
        xd2 xd2Var4 = new xd2("BOT_INFO", 3);
        d = xd2Var4;
        xd2 xd2Var5 = new xd2("LOADING", 4);
        e = xd2Var5;
        xd2 xd2Var6 = new xd2("SPACER", 5);
        f = xd2Var6;
        xd2 xd2Var7 = new xd2("USER_INFO", 6);
        h = xd2Var7;
        xd2 xd2Var8 = new xd2("USER_NAME_TIME", 7);
        n = xd2Var8;
        xd2 xd2Var9 = new xd2("BOT_ASK", 8);
        r = xd2Var9;
        xd2 xd2Var10 = new xd2("UNSUPPORTED", 9);
        s = xd2Var10;
        xd2 xd2Var11 = new xd2("BACKGROUND_BUTTONS", 10);
        w = xd2Var11;
        xd2 xd2Var12 = new xd2("MESSAGES_BUTTONS", 11);
        x = xd2Var12;
        xd2 xd2Var13 = new xd2("HIDDEN", 12);
        y = xd2Var13;
        xd2 xd2Var14 = new xd2("ACTION_GIFT", 13);
        H = xd2Var14;
        xd2 xd2Var15 = new xd2("ACTION_OFFER", 14);
        I = xd2Var15;
        xd2 xd2Var16 = new xd2("ACTION_NOTICE", 15);
        J = xd2Var16;
        xd2 xd2Var17 = new xd2("ACTION_UNIQUE_GIFT", 16);
        K = xd2Var17;
        xd2 xd2Var18 = new xd2("ACTION_WALLET", 17);
        L = xd2Var18;
        xd2 xd2Var19 = new xd2("ACTION_BIRTHDAY", 18);
        M = xd2Var19;
        xd2 xd2Var20 = new xd2("ACTION_PHOTO", 19);
        N = xd2Var20;
        xd2 xd2Var21 = new xd2("ACTION_POST_APPROVAL", 20);
        O = xd2Var21;
        Q = new xd2[]{xd2Var, xd2Var2, xd2Var3, xd2Var4, xd2Var5, xd2Var6, xd2Var7, xd2Var8, xd2Var9, xd2Var10, xd2Var11, xd2Var12, xd2Var13, xd2Var14, xd2Var15, xd2Var16, xd2Var17, xd2Var18, xd2Var19, xd2Var20, xd2Var21};
        P = values();
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x0071, code lost:
    
        if (r1.rejected == false) goto L53;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static xd2 a(vh7 vh7Var) {
        TLRPC.Message message = vh7Var.k;
        if (message != null && (message.action instanceof TLRPC.TL_messageActionGramTransfer)) {
            return L;
        }
        int i = vh7Var.D;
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
        HashMap hashMap = j55.k0;
        if (i == 30 || i == 18 || i == 25 || i == 31) {
            return H;
        }
        if (i == 33 || i == 35 || i == 34) {
            return I;
        }
        if (i != 37 && i != 21 && i != 22 && !vh7Var.K4()) {
            TLRPC.Message message2 = vh7Var.k;
            TLRPC.MessageAction messageAction2 = message2 != null ? message2.action : null;
            if (messageAction2 instanceof TLRPC.TL_messageActionSuggestedPostApproval) {
                TLRPC.TL_messageActionSuggestedPostApproval tL_messageActionSuggestedPostApproval = (TLRPC.TL_messageActionSuggestedPostApproval) messageAction2;
                if (!tL_messageActionSuggestedPostApproval.balance_too_low) {
                }
            }
            return vh7Var.D == 11 ? N : (message2 == null || !(message2.action instanceof TLRPC.TL_messageActionSuggestedPostApproval)) ? b : O;
        }
        return J;
    }

    public static xd2 c(vh7 vh7Var) {
        xd2 xd2Var = vh7Var.U;
        return xd2Var == b ? a(vh7Var) : xd2Var;
    }

    public static xd2 valueOf(String str) {
        return (xd2) Enum.valueOf(xd2.class, str);
    }

    public static xd2[] values() {
        return (xd2[]) Q.clone();
    }

    public final boolean b() {
        return this == b || this == H || this == I || this == J || this == K || this == L || this == M || this == N || this == O;
    }
}
