// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class yvc implements xkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dwc b;
    public final /* synthetic */ String[] c;

    public /* synthetic */ yvc(dwc dwcVar, String[] strArr, byte b) {
        this.a = b;
        this.b = dwcVar;
        this.c = strArr;
    }

    @Override // xkc
    public final void a(Object obj) {
        lq3 lq3Var;
        lq3 lq3Var2;
        gwc gwcVar;
        byte b = this.a;
        String[] strArr = this.c;
        dwc dwcVar = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                if (num.intValue() != 0) {
                    String str = strArr[num.intValue() - 1];
                    uo3 V = DictationAsr.V(str);
                    boolean z = (V == null || DictationAsr.B(V)) ? false : true;
                    DictationAsr.m0(str);
                    DictationAsr.u(V, str);
                    if (z && dwcVar.c == 2 && dwcVar.Y == null && dwcVar.g0 == null) {
                        dwcVar.N.clear();
                        dwcVar.p();
                    }
                    String L = kp3.L(str);
                    dwcVar.n0 = L;
                    uvc uvcVar = dwcVar.L;
                    if (uvcVar != null) {
                        uvcVar.setLanguage(L);
                    }
                    if (dwcVar.c == 2 && (lq3Var = dwcVar.f) != null) {
                        lq3Var.l(str);
                    }
                    dwcVar.u();
                    break;
                } else {
                    DictationAsr.n0(true);
                    break;
                }
                break;
            default:
                dwcVar.getClass();
                if (num.intValue() != 0) {
                    String str2 = strArr[num.intValue() - 1];
                    uo3 V2 = DictationAsr.V(str2);
                    boolean z2 = (V2 == null || DictationAsr.B(V2)) ? false : true;
                    DictationAsr.m0(str2);
                    DictationAsr.u(V2, str2);
                    if (z2 && dwcVar.c == 2 && (gwcVar = dwcVar.h) != null) {
                        dwcVar.n = "";
                        if (gwcVar.S1) {
                            gwcVar.A1 = null;
                        }
                        gwcVar.n0 = "";
                        gwcVar.B1 = -1;
                        gwcVar.o0 = null;
                        gwcVar.r0.clear();
                        gwcVar.X0 = true;
                        gwcVar.G0 = 0.0f;
                        gwcVar.F0 = 0.0f;
                        gwcVar.H0 = 0.0f;
                        gwcVar.I0 = 0.0f;
                        gwcVar.K0 = -1.0f;
                        gwcVar.J0 = -1.0f;
                        gwcVar.M0 = -1.0f;
                        gwcVar.O0 = false;
                        gwcVar.V0 = 0L;
                        gwcVar.W0 = 0.0f;
                        gwcVar.D0 = true;
                        gwcVar.c1 = true;
                        gwcVar.invalidate();
                    }
                    gwc gwcVar2 = dwcVar.h;
                    if (gwcVar2 != null) {
                        gwcVar2.setLanguage(kp3.L(str2));
                    }
                    if (dwcVar.c == 2 && (lq3Var2 = dwcVar.f) != null) {
                        lq3Var2.l(str2);
                    }
                    dwcVar.u();
                    break;
                } else {
                    DictationAsr.n0(true);
                    break;
                }
                break;
        }
    }
}
