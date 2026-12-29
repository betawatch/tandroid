// default package

import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class vb2 {
    public static final vb2 H;
    public static final vb2 I;
    public static final vb2 J;
    public static final vb2 K;
    public static final vb2 L;
    public static final vb2 M;
    public static final vb2 N;
    public static final vb2 O;
    public static final vb2[] P;
    public static final /* synthetic */ vb2[] Q;
    public static final vb2 a;
    public static final vb2 b;
    public static final vb2 c;
    public static final vb2 d;
    public static final vb2 e;
    public static final vb2 f;
    public static final vb2 h;
    public static final vb2 n;
    public static final vb2 r;
    public static final vb2 s;
    public static final vb2 w;
    public static final vb2 x;
    public static final vb2 y;

    static {
        vb2 vb2Var = new vb2("MESSAGE", 0);
        a = vb2Var;
        vb2 vb2Var2 = new vb2("ACTION", 1);
        b = vb2Var2;
        vb2 vb2Var3 = new vb2("UNREAD", 2);
        c = vb2Var3;
        vb2 vb2Var4 = new vb2("BOT_INFO", 3);
        d = vb2Var4;
        vb2 vb2Var5 = new vb2("LOADING", 4);
        e = vb2Var5;
        vb2 vb2Var6 = new vb2("SPACER", 5);
        f = vb2Var6;
        vb2 vb2Var7 = new vb2("USER_INFO", 6);
        h = vb2Var7;
        vb2 vb2Var8 = new vb2("USER_NAME_TIME", 7);
        n = vb2Var8;
        vb2 vb2Var9 = new vb2("BOT_ASK", 8);
        r = vb2Var9;
        vb2 vb2Var10 = new vb2("UNSUPPORTED", 9);
        s = vb2Var10;
        vb2 vb2Var11 = new vb2("BACKGROUND_BUTTONS", 10);
        w = vb2Var11;
        vb2 vb2Var12 = new vb2("MESSAGES_BUTTONS", 11);
        x = vb2Var12;
        vb2 vb2Var13 = new vb2("HIDDEN", 12);
        y = vb2Var13;
        vb2 vb2Var14 = new vb2("ACTION_GIFT", 13);
        H = vb2Var14;
        vb2 vb2Var15 = new vb2("ACTION_OFFER", 14);
        I = vb2Var15;
        vb2 vb2Var16 = new vb2("ACTION_NOTICE", 15);
        J = vb2Var16;
        vb2 vb2Var17 = new vb2("ACTION_UNIQUE_GIFT", 16);
        K = vb2Var17;
        vb2 vb2Var18 = new vb2("ACTION_WALLET", 17);
        L = vb2Var18;
        vb2 vb2Var19 = new vb2("ACTION_BIRTHDAY", 18);
        M = vb2Var19;
        vb2 vb2Var20 = new vb2("ACTION_PHOTO", 19);
        N = vb2Var20;
        vb2 vb2Var21 = new vb2("ACTION_POST_APPROVAL", 20);
        O = vb2Var21;
        Q = new vb2[]{vb2Var, vb2Var2, vb2Var3, vb2Var4, vb2Var5, vb2Var6, vb2Var7, vb2Var8, vb2Var9, vb2Var10, vb2Var11, vb2Var12, vb2Var13, vb2Var14, vb2Var15, vb2Var16, vb2Var17, vb2Var18, vb2Var19, vb2Var20, vb2Var21};
        P = values();
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x0071, code lost:
    
        if (r1.rejected == false) goto L53;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static vb2 a(dc7 dc7Var) {
        TLRPC.Message message = dc7Var.k;
        if (message != null && (message.action instanceof mfc)) {
            return L;
        }
        int i = dc7Var.D;
        if (i == 32) {
            return M;
        }
        if (message != null) {
            aec aecVar = message.action;
            if (aecVar instanceof ygc) {
                ygc ygcVar = (ygc) aecVar;
                if (!ygcVar.refunded && (ygcVar.gift instanceof TL_stars.TL_starGiftUnique)) {
                    return K;
                }
            }
        }
        HashMap hashMap = j15.k0;
        if (i == 30 || i == 18 || i == 25 || i == 31) {
            return H;
        }
        if (i == 33 || i == 35 || i == 34) {
            return I;
        }
        if (i != 37 && i != 21 && i != 22 && !dc7Var.M4()) {
            TLRPC.Message message2 = dc7Var.k;
            aec aecVar2 = message2 != null ? message2.action : null;
            if (aecVar2 instanceof lhc) {
                lhc lhcVar = (lhc) aecVar2;
                if (!lhcVar.balance_too_low) {
                }
            }
            return dc7Var.D == 11 ? N : (message2 == null || !(message2.action instanceof lhc)) ? b : O;
        }
        return J;
    }

    public static vb2 c(dc7 dc7Var) {
        vb2 vb2Var = dc7Var.U;
        return vb2Var == b ? a(dc7Var) : vb2Var;
    }

    public static vb2 valueOf(String str) {
        return (vb2) Enum.valueOf(vb2.class, str);
    }

    public static vb2[] values() {
        return (vb2[]) Q.clone();
    }

    public final boolean b() {
        return this == b || this == H || this == I || this == J || this == K || this == L || this == M || this == N || this == O;
    }
}
