// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class wsc implements vhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ btc b;
    public final /* synthetic */ String[] c;

    public /* synthetic */ wsc(btc btcVar, String[] strArr, byte b) {
        this.a = b;
        this.b = btcVar;
        this.c = strArr;
    }

    @Override // vhc
    public final void a(Object obj) {
        ip3 ip3Var;
        ip3 ip3Var2;
        etc etcVar;
        byte b = this.a;
        String[] strArr = this.c;
        btc btcVar = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                if (num.intValue() != 0) {
                    String str = strArr[num.intValue() - 1];
                    sn3 N = DictationAsr.N(str);
                    boolean z = (N == null || DictationAsr.z(N)) ? false : true;
                    DictationAsr.c0(str);
                    DictationAsr.t(N);
                    if (z && btcVar.c == 2 && btcVar.Y == null && btcVar.g0 == null) {
                        btcVar.N.clear();
                        btcVar.q();
                    }
                    String L = ho3.L(str);
                    btcVar.n0 = L;
                    tsc tscVar = btcVar.L;
                    if (tscVar != null) {
                        tscVar.setLanguage(L);
                    }
                    if (btcVar.c == 2 && (ip3Var = btcVar.f) != null) {
                        ip3Var.j(str);
                    }
                    btcVar.v();
                    break;
                } else {
                    DictationAsr.d0(true);
                    break;
                }
                break;
            default:
                btcVar.getClass();
                if (num.intValue() != 0) {
                    String str2 = strArr[num.intValue() - 1];
                    sn3 N2 = DictationAsr.N(str2);
                    boolean z2 = (N2 == null || DictationAsr.z(N2)) ? false : true;
                    DictationAsr.c0(str2);
                    DictationAsr.t(N2);
                    if (z2 && btcVar.c == 2 && (etcVar = btcVar.h) != null) {
                        btcVar.n = "";
                        if (etcVar.Q1) {
                            etcVar.y1 = null;
                        }
                        etcVar.l0 = "";
                        etcVar.z1 = -1;
                        etcVar.m0 = null;
                        etcVar.p0.clear();
                        etcVar.V0 = true;
                        etcVar.E0 = 0.0f;
                        etcVar.D0 = 0.0f;
                        etcVar.F0 = 0.0f;
                        etcVar.G0 = 0.0f;
                        etcVar.I0 = -1.0f;
                        etcVar.H0 = -1.0f;
                        etcVar.K0 = -1.0f;
                        etcVar.M0 = false;
                        etcVar.T0 = 0L;
                        etcVar.U0 = 0.0f;
                        etcVar.B0 = true;
                        etcVar.a1 = true;
                        etcVar.invalidate();
                    }
                    etc etcVar2 = btcVar.h;
                    if (etcVar2 != null) {
                        etcVar2.setLanguage(ho3.L(str2));
                    }
                    if (btcVar.c == 2 && (ip3Var2 = btcVar.f) != null) {
                        ip3Var2.j(str2);
                    }
                    btcVar.v();
                    break;
                } else {
                    DictationAsr.d0(true);
                    break;
                }
                break;
        }
    }
}
