// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yt5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oz2 b;
    public final /* synthetic */ String c;

    public /* synthetic */ yt5(oz2 oz2Var, String str, byte b) {
        this.a = b;
        this.b = oz2Var;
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
                Utilities.g.c(new yt5(this.b, this.c, b));
                break;
            default:
                oz2 oz2Var = this.b;
                String str = this.c;
                zt5 zt5Var = (zt5) oz2Var.c;
                String lowerCase = str.trim().toLowerCase();
                if (!lowerCase.isEmpty()) {
                    ?? r5 = 0;
                    String S0 = nd6.D0().S0(lowerCase, true, false);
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
                    while (i2 < zt5Var.n.w.size()) {
                        ow2 ow2Var = (ow2) zt5Var.n.w.get(i2);
                        String lowerCase2 = rw2.m(r5, ow2Var.i, ow2Var.j).toLowerCase();
                        String S02 = nd6.D0().S0(lowerCase2, true, r5);
                        if (lowerCase2.equals(S02)) {
                            S02 = null;
                        }
                        int i3 = r5;
                        int i4 = i3;
                        while (true) {
                            if (i3 < i) {
                                String str2 = strArr[i3];
                                if (lowerCase2.startsWith(str2) || mk9.t(" ", str2, lowerCase2) || (S02 != null && (S02.startsWith(str2) || mk9.t(" ", str2, S02)))) {
                                    i4 = 1;
                                }
                                if (i4 != 0) {
                                    arrayList2.add(hm.r0(ow2Var.i, ow2Var.j, str2));
                                    arrayList.add(ow2Var);
                                } else {
                                    i3++;
                                }
                            }
                        }
                        i2++;
                        r5 = 0;
                    }
                    hm.c3(new wf4(zt5Var, arrayList, arrayList2, (byte) 29));
                    break;
                } else {
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    zt5Var.getClass();
                    hm.c3(new wf4(zt5Var, arrayList3, arrayList4, (byte) 29));
                    break;
                }
                break;
        }
    }
}
