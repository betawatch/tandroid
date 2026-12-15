// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zxc implements xmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fyc b;
    public final /* synthetic */ String[] c;

    public /* synthetic */ zxc(fyc fycVar, String[] strArr, byte b) {
        this.a = b;
        this.b = fycVar;
        this.c = strArr;
    }

    @Override // xmc
    public final void a(Object obj) {
        br3 br3Var;
        br3 br3Var2;
        iyc iycVar;
        byte b = this.a;
        String[] strArr = this.c;
        fyc fycVar = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                if (num.intValue() != 0) {
                    String str = strArr[num.intValue() - 1];
                    jp3 Y = DictationAsr.Y(str);
                    boolean z = (Y == null || DictationAsr.C(Y)) ? false : true;
                    DictationAsr.q0(str);
                    DictationAsr.v(Y, str);
                    if (z && fycVar.c == 2 && fycVar.b0 == null && fycVar.j0 == null) {
                        fycVar.Q.clear();
                        fycVar.r();
                    }
                    String L = zp3.L(str);
                    fycVar.q0 = L;
                    vxc vxcVar = fycVar.O;
                    if (vxcVar != null) {
                        vxcVar.setLanguage(L);
                    }
                    if (fycVar.c == 2 && (br3Var = fycVar.f) != null) {
                        br3Var.m(str);
                    }
                    fycVar.x();
                    break;
                } else {
                    DictationAsr.r0(true);
                    break;
                }
                break;
            default:
                fycVar.getClass();
                if (num.intValue() != 0) {
                    String str2 = strArr[num.intValue() - 1];
                    jp3 Y2 = DictationAsr.Y(str2);
                    boolean z2 = (Y2 == null || DictationAsr.C(Y2)) ? false : true;
                    DictationAsr.q0(str2);
                    DictationAsr.v(Y2, str2);
                    if (z2 && fycVar.c == 2 && (iycVar = fycVar.h) != null) {
                        fycVar.n = "";
                        if (iycVar.S1) {
                            iycVar.A1 = null;
                        }
                        iycVar.n0 = "";
                        iycVar.B1 = -1;
                        iycVar.o0 = null;
                        iycVar.r0.clear();
                        iycVar.X0 = true;
                        iycVar.G0 = 0.0f;
                        iycVar.F0 = 0.0f;
                        iycVar.H0 = 0.0f;
                        iycVar.I0 = 0.0f;
                        iycVar.K0 = -1.0f;
                        iycVar.J0 = -1.0f;
                        iycVar.M0 = -1.0f;
                        iycVar.O0 = false;
                        iycVar.V0 = 0L;
                        iycVar.W0 = 0.0f;
                        iycVar.D0 = true;
                        iycVar.c1 = true;
                        iycVar.invalidate();
                    }
                    iyc iycVar2 = fycVar.h;
                    if (iycVar2 != null) {
                        iycVar2.setLanguage(zp3.L(str2));
                    }
                    if (fycVar.c == 2 && (br3Var2 = fycVar.f) != null) {
                        br3Var2.m(str2);
                    }
                    fycVar.x();
                    break;
                } else {
                    DictationAsr.r0(true);
                    break;
                }
                break;
        }
    }
}
