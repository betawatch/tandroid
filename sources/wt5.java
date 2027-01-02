// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class wt5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qx2 b;
    public final /* synthetic */ String c;

    public /* synthetic */ wt5(qx2 qx2Var, String str, byte b) {
        this.a = b;
        this.b = qx2Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 1;
        switch (this.a) {
            case 0:
                Utilities.g.b(new wt5(this.b, this.c, b));
                break;
            default:
                qx2 qx2Var = this.b;
                String str = this.c;
                c40 c40Var = (c40) qx2Var.c;
                String lowerCase = str.trim().toLowerCase();
                if (lowerCase.isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    c40Var.getClass();
                    pm.h3(new vt5(c40Var, arrayList, arrayList2, (byte) 0));
                    break;
                } else {
                    String S0 = md6.D0().S0(lowerCase, true, false);
                    if (lowerCase.equals(S0) || S0.isEmpty()) {
                        S0 = null;
                    }
                    int i = (S0 != null ? 1 : 0) + 1;
                    String[] strArr = new String[i];
                    strArr[0] = lowerCase;
                    if (S0 != null) {
                        strArr[1] = S0;
                    }
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    for (int i2 = 0; i2 < ((zt5) c40Var.r).w.size(); i2++) {
                        tu2 tu2Var = (tu2) ((zt5) c40Var.r).w.get(i2);
                        String lowerCase2 = wu2.m(0, tu2Var.i, tu2Var.j).toLowerCase();
                        String S02 = md6.D0().S0(lowerCase2, true, false);
                        if (lowerCase2.equals(S02)) {
                            S02 = null;
                        }
                        int i3 = 0;
                        boolean z = false;
                        while (true) {
                            if (i3 < i) {
                                String str2 = strArr[i3];
                                if (lowerCase2.startsWith(str2) || sr2.A(" ", str2, lowerCase2) || (S02 != null && (S02.startsWith(str2) || sr2.A(" ", str2, S02)))) {
                                    z = true;
                                }
                                if (z) {
                                    arrayList4.add(pm.s0(tu2Var.i, tu2Var.j, str2));
                                    arrayList3.add(tu2Var);
                                } else {
                                    i3++;
                                }
                            }
                        }
                    }
                    pm.h3(new vt5(c40Var, arrayList3, arrayList4, (byte) 0));
                    break;
                }
                break;
        }
    }
}
