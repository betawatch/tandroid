// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class wv5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qy2 b;
    public final /* synthetic */ String c;

    public /* synthetic */ wv5(qy2 qy2Var, String str, byte b) {
        this.a = b;
        this.b = qy2Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 1;
        switch (this.a) {
            case 0:
                Utilities.g.b(new wv5(this.b, this.c, b));
                break;
            default:
                qy2 qy2Var = this.b;
                String str = this.c;
                xv5 xv5Var = (xv5) qy2Var.c;
                String lowerCase = str.trim().toLowerCase();
                if (lowerCase.isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    xv5Var.getClass();
                    pm.h3(new vv5(xv5Var, arrayList, arrayList2, (byte) 0));
                    break;
                } else {
                    String S0 = rf6.D0().S0(lowerCase, true, false);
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
                    for (int i2 = 0; i2 < xv5Var.n.w.size(); i2++) {
                        rv2 rv2Var = (rv2) xv5Var.n.w.get(i2);
                        String lowerCase2 = uv2.m(0, rv2Var.i, rv2Var.j).toLowerCase();
                        String S02 = rf6.D0().S0(lowerCase2, true, false);
                        if (lowerCase2.equals(S02)) {
                            S02 = null;
                        }
                        int i3 = 0;
                        boolean z = false;
                        while (true) {
                            if (i3 < i) {
                                String str2 = strArr[i3];
                                if (lowerCase2.startsWith(str2) || dd8.t(" ", str2, lowerCase2) || (S02 != null && (S02.startsWith(str2) || dd8.t(" ", str2, S02)))) {
                                    z = true;
                                }
                                if (z) {
                                    arrayList4.add(pm.s0(rv2Var.i, rv2Var.j, str2));
                                    arrayList3.add(rv2Var);
                                } else {
                                    i3++;
                                }
                            }
                        }
                    }
                    pm.h3(new vv5(xv5Var, arrayList3, arrayList4, (byte) 0));
                    break;
                }
                break;
        }
    }
}
