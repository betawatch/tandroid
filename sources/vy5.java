// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vy5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wy5 b;
    public final /* synthetic */ String c;

    public /* synthetic */ vy5(wy5 wy5Var, String str, byte b) {
        this.a = b;
        this.b = wy5Var;
        this.c = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v1, types: [kh6] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v9 */
    @Override // java.lang.Runnable
    public final void run() {
        String str;
        String K;
        ?? r3 = 0;
        byte b = 1;
        switch (this.a) {
            case 0:
                wy5 wy5Var = this.b;
                String str2 = this.c;
                wy5Var.getClass();
                bm.f3(new vy5(wy5Var, str2, b));
                break;
            case 1:
                wy5 wy5Var2 = this.b;
                String str3 = this.c;
                p3a p3aVar = wy5Var2.e;
                nw3 nw3Var = wy5Var2.n.c2;
                p3aVar.g(str3, true, nw3Var != null, true, nw3Var != null, 0L, false, 0, 0);
                dr3 dr3Var = Utilities.g;
                vy5 vy5Var = new vy5(wy5Var2, str3, (byte) 2);
                wy5Var2.h = vy5Var;
                dr3Var.b(vy5Var);
                break;
            default:
                wy5 wy5Var3 = this.b;
                String str4 = this.c;
                ArrayList arrayList = wy5Var3.n.U1;
                String lowerCase = str4.trim().toLowerCase();
                if (lowerCase.length() != 0) {
                    String S0 = kh6.D0().S0(lowerCase, true, false);
                    if (lowerCase.equals(S0) || S0.length() == 0) {
                        S0 = null;
                    }
                    int i = (S0 != null ? 1 : 0) + 1;
                    String[] strArr = new String[i];
                    strArr[0] = lowerCase;
                    if (S0 != null) {
                        strArr[1] = S0;
                    }
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    int i2 = 0;
                    while (i2 < arrayList.size()) {
                        TLObject tLObject = (TLObject) arrayList.get(i2);
                        boolean z = tLObject instanceof TLRPC.User;
                        if (z) {
                            TLRPC.User user = (TLRPC.User) tLObject;
                            str = sx2.m(r3, user.first_name, user.last_name).toLowerCase();
                            K = bkc.p(user);
                        } else {
                            TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                            str = chat.title;
                            K = we2.K(chat, r3);
                        }
                        String S02 = kh6.D0().S0(str, true, r3);
                        if (str.equals(S02)) {
                            S02 = null;
                        }
                        boolean z2 = r3;
                        int i3 = r3;
                        while (true) {
                            if (i3 < i) {
                                String str5 = strArr[i3];
                                ?? r8 = (str.startsWith(str5) || op9.t(" ", str5, str) || (S02 != null && (S02.startsWith(str5) || op9.t(" ", str5, S02)))) ? 1 : (K == null || !K.startsWith(str5)) ? z2 : 2;
                                if (r8 != 0) {
                                    if (r8 != 1) {
                                        arrayList3.add(bm.s0(k10.i("@", K), null, "@" + str5));
                                    } else if (z) {
                                        TLRPC.User user2 = (TLRPC.User) tLObject;
                                        arrayList3.add(bm.s0(user2.first_name, user2.last_name, str5));
                                    } else {
                                        arrayList3.add(bm.s0(((TLRPC.Chat) tLObject).title, null, str5));
                                    }
                                    arrayList2.add(tLObject);
                                } else {
                                    z2 = r8;
                                    i3++;
                                }
                            }
                        }
                        i2++;
                        r3 = 0;
                    }
                    bm.f3(new ry5(wy5Var3, arrayList2, arrayList3, b));
                    break;
                } else {
                    bm.f3(new ry5(wy5Var3, new ArrayList(), new ArrayList(), b));
                    break;
                }
        }
    }
}
