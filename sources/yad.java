// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class yad implements kyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ebd b;
    public final /* synthetic */ String[] c;

    public /* synthetic */ yad(ebd ebdVar, String[] strArr, byte b) {
        this.a = b;
        this.b = ebdVar;
        this.c = strArr;
    }

    @Override // kyc
    public final void a(Object obj) {
        xu3 xu3Var;
        xu3 xu3Var2;
        hbd hbdVar;
        byte b = this.a;
        String[] strArr = this.c;
        ebd ebdVar = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                if (num.intValue() != 0) {
                    String str = strArr[num.intValue() - 1];
                    ft3 j0 = DictationAsr.j0(str);
                    boolean z = (j0 == null || DictationAsr.N(j0)) ? false : true;
                    DictationAsr.C0(str);
                    DictationAsr.E(j0, str);
                    if (z && ebdVar.c == 2 && ebdVar.e0 == null && ebdVar.m0 == null) {
                        ebdVar.T.clear();
                        ebdVar.r();
                    }
                    String L = ut3.L(str);
                    ebdVar.t0 = L;
                    vad vadVar = ebdVar.R;
                    if (vadVar != null) {
                        vadVar.setLanguage(L);
                    }
                    if (ebdVar.c == 2 && (xu3Var = ebdVar.f) != null) {
                        xu3Var.m(str);
                    }
                    ebdVar.x();
                    break;
                } else {
                    DictationAsr.D0(true);
                    break;
                }
                break;
            default:
                ebdVar.getClass();
                if (num.intValue() != 0) {
                    String str2 = strArr[num.intValue() - 1];
                    ft3 j02 = DictationAsr.j0(str2);
                    boolean z2 = (j02 == null || DictationAsr.N(j02)) ? false : true;
                    DictationAsr.C0(str2);
                    DictationAsr.E(j02, str2);
                    if (z2 && ebdVar.c == 2 && (hbdVar = ebdVar.h) != null) {
                        ebdVar.n = "";
                        if (hbdVar.V1) {
                            hbdVar.D1 = null;
                        }
                        hbdVar.q0 = "";
                        hbdVar.E1 = -1;
                        hbdVar.r0 = null;
                        hbdVar.u0.clear();
                        hbdVar.a1 = true;
                        hbdVar.J0 = 0.0f;
                        hbdVar.I0 = 0.0f;
                        hbdVar.K0 = 0.0f;
                        hbdVar.L0 = 0.0f;
                        hbdVar.N0 = -1.0f;
                        hbdVar.M0 = -1.0f;
                        hbdVar.P0 = -1.0f;
                        hbdVar.R0 = false;
                        hbdVar.Y0 = 0L;
                        hbdVar.Z0 = 0.0f;
                        hbdVar.G0 = true;
                        hbdVar.f1 = true;
                        hbdVar.invalidate();
                    }
                    hbd hbdVar2 = ebdVar.h;
                    if (hbdVar2 != null) {
                        hbdVar2.setLanguage(ut3.L(str2));
                    }
                    if (ebdVar.c == 2 && (xu3Var2 = ebdVar.f) != null) {
                        xu3Var2.m(str2);
                    }
                    ebdVar.x();
                    break;
                } else {
                    DictationAsr.D0(true);
                    break;
                }
                break;
        }
    }
}
