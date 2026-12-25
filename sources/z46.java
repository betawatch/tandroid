// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class z46 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e33 b;
    public final /* synthetic */ String c;

    public /* synthetic */ z46(e33 e33Var, String str, byte b) {
        this.a = b;
        this.b = e33Var;
        this.c = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v2 */
    @Override // java.lang.Runnable
    public final void run() {
        byte b = 1;
        switch (this.a) {
            case 0:
                Utilities.g.b(new z46(this.b, this.c, b));
                break;
            default:
                e33 e33Var = this.b;
                String str = this.c;
                a56 a56Var = (a56) e33Var.c;
                String lowerCase = str.trim().toLowerCase();
                if (!lowerCase.isEmpty()) {
                    ?? r5 = 0;
                    String S0 = uo6.D0().S0(lowerCase, true, false);
                    if (lowerCase.equals(S0) || S0.isEmpty()) {
                        S0 = null;
                    }
                    int i = (S0 != null ? 1 : 0) + 1;
                    String[] strArr = new String[i];
                    strArr[0] = lowerCase;
                    if (S0 != null) {
                        strArr[1] = S0;
                    }
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    int i2 = 0;
                    while (i2 < a56Var.n.w.size()) {
                        e03 e03Var = (e03) a56Var.n.w.get(i2);
                        String lowerCase2 = h03.m(r5, e03Var.i, e03Var.j).toLowerCase();
                        String S02 = uo6.D0().S0(lowerCase2, true, r5);
                        if (lowerCase2.equals(S02)) {
                            S02 = null;
                        }
                        int i3 = r5;
                        int i4 = i3;
                        while (true) {
                            if (i3 < i) {
                                String str2 = strArr[i3];
                                if (lowerCase2.startsWith(str2) || hd9.s(" ", str2, lowerCase2) || (S02 != null && (S02.startsWith(str2) || hd9.s(" ", str2, S02)))) {
                                    i4 = 1;
                                }
                                if (i4 != 0) {
                                    arrayList2.add(cn.s0(e03Var.i, e03Var.j, str2));
                                    arrayList.add(e03Var);
                                } else {
                                    i3++;
                                }
                            }
                        }
                        i2++;
                        r5 = 0;
                    }
                    cn.g3(new on4(a56Var, arrayList, arrayList2, (byte) 29));
                    break;
                } else {
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    a56Var.getClass();
                    cn.g3(new on4(a56Var, arrayList3, arrayList4, (byte) 29));
                    break;
                }
                break;
        }
    }
}
