// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xi5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zi5 b;
    public final /* synthetic */ String c;

    public /* synthetic */ xi5(zi5 zi5Var, String str, byte b) {
        this.a = b;
        this.b = zi5Var;
        this.c = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v1, types: [hi6] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v7 */
    @Override // java.lang.Runnable
    public final void run() {
        String K;
        String str;
        ?? r3 = 0;
        byte b = 1;
        switch (this.a) {
            case 0:
                zi5 zi5Var = this.b;
                String str2 = this.c;
                zi5Var.getClass();
                bm.f3(new xi5(zi5Var, str2, b));
                break;
            case 1:
                zi5 zi5Var2 = this.b;
                String str3 = this.c;
                p4a p4aVar = zi5Var2.f;
                bj5 bj5Var = zi5Var2.J;
                p4aVar.g(str3, true, bj5Var.P || bj5Var.Q, true, false, 0L, false, 0, 0);
                sr3 sr3Var = Utilities.g;
                xi5 xi5Var = new xi5(zi5Var2, str3, (byte) 2);
                zi5Var2.h = xi5Var;
                sr3Var.b(xi5Var);
                break;
            default:
                zi5 zi5Var3 = this.b;
                String str4 = this.c;
                ArrayList arrayList = zi5Var3.r;
                String lowerCase = str4.trim().toLowerCase();
                if (!lowerCase.isEmpty()) {
                    String S0 = hi6.D0().S0(lowerCase, true, false);
                    if (lowerCase.equals(S0) || S0.isEmpty()) {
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
                            str = by2.m(r3, user.first_name, user.last_name).toLowerCase();
                            K = rlc.p(user);
                        } else if (tLObject instanceof TLRPC.Chat) {
                            TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                            String str5 = chat.title;
                            K = bf2.K(chat, r3);
                            str = str5;
                        } else {
                            i2++;
                            r3 = 0;
                        }
                        String S02 = hi6.D0().S0(str, true, r3);
                        if (str.equals(S02)) {
                            S02 = null;
                        }
                        boolean z2 = r3;
                        int i3 = r3;
                        while (true) {
                            if (i3 < i) {
                                String str6 = strArr[i3];
                                ?? r9 = (str.startsWith(str6) || ps9.s(" ", str6, str) || (S02 != null && (S02.startsWith(str6) || ps9.s(" ", str6, S02)))) ? 1 : (K == null || !K.startsWith(str6)) ? z2 : 2;
                                if (r9 != 0) {
                                    if (r9 != 1) {
                                        arrayList3.add(bm.s0(o40.j("@", K), null, "@" + str6));
                                    } else if (z) {
                                        TLRPC.User user2 = (TLRPC.User) tLObject;
                                        arrayList3.add(bm.s0(user2.first_name, user2.last_name, str6));
                                    } else if (tLObject instanceof TLRPC.Chat) {
                                        arrayList3.add(bm.s0(((TLRPC.Chat) tLObject).title, null, str6));
                                    }
                                    arrayList2.add(tLObject);
                                } else {
                                    z2 = r9;
                                    i3++;
                                }
                            }
                        }
                        i2++;
                        r3 = 0;
                    }
                    bm.f3(new oj4(zi5Var3, arrayList2, arrayList3, (byte) 21));
                    break;
                } else {
                    bm.f3(new oj4(zi5Var3, new ArrayList(), new ArrayList(), (byte) 21));
                    break;
                }
        }
    }
}
