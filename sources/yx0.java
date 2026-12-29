// default package

import android.animation.AnimatorSet;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class yx0 implements fw3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ yx0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // fw3
    public final void a(sza szaVar, boolean z, float f, float f2) {
        AnimatorSet animatorSet;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((cp) obj).e();
                break;
            case 1:
                o41 o41Var = (o41) obj;
                if (o41Var.d == szaVar) {
                    o41Var.d = null;
                    break;
                }
                break;
            case 2:
                e31 e31Var = (e31) obj;
                if (!z) {
                    e31Var.run();
                    break;
                }
                break;
            case 3:
                cc1 cc1Var = (cc1) obj;
                sza szaVar2 = cc1Var.I;
                if (szaVar2 != null) {
                    szaVar2.d();
                    cc1Var.I = null;
                    break;
                }
                break;
            case 4:
                w22 w22Var = (w22) obj;
                if (w22Var.U3 == szaVar && (animatorSet = w22Var.y) != null && !animatorSet.isRunning()) {
                    ip1 ip1Var = w22Var.W3;
                    w22Var.W3 = null;
                    if (ip1Var != null) {
                        ip1Var.run();
                        break;
                    }
                }
                break;
            case 5:
                n52 n52Var = (n52) obj;
                n52Var.A0 = null;
                n52Var.B0 = 1.0f;
                n52Var.B0();
                break;
            case 6:
                uu7 uu7Var = (uu7) obj;
                if (uu7Var.e) {
                    f = uu7Var.b;
                }
                uu7Var.a = f;
                uu7Var.e = false;
                uu7Var.g.C1();
                break;
            case 7:
                ed8 ed8Var = (ed8) obj;
                if (szaVar == ed8Var.c) {
                    ed8Var.c = null;
                    break;
                }
                break;
            case 8:
                ((vm8) obj).E();
                break;
            case 9:
                wha whaVar = (wha) obj;
                whaVar.r = false;
                whaVar.dismiss();
                break;
            case 10:
                zha zhaVar = (zha) obj;
                zhaVar.s = false;
                zhaVar.r = false;
                if (!z) {
                    szaVar.d();
                }
                if (szaVar == zhaVar.f) {
                    zhaVar.f = null;
                    break;
                }
                break;
            case 11:
                noa noaVar = (noa) obj;
                noaVar.y1.setVisibility(8);
                noaVar.t2.setVisibility(8);
                loa loaVar = noaVar.F1;
                loaVar.f = null;
                loaVar.f();
                noaVar.v2 = null;
                noaVar.G2 = false;
                break;
            case 12:
                noa noaVar2 = ((vna) obj).d;
                noaVar2.z1.setVisibility(8);
                noaVar2.A1.setVisibility(8);
                noaVar2.s2.setVisibility(8);
                noaVar2.v2 = null;
                break;
            case 13:
                ((qoa) obj).c.setTag(R.id.spring_tag, null);
                break;
            case 14:
                ((btf) obj).f(z, f);
                break;
            default:
                gvf gvfVar = (gvf) obj;
                gvfVar.e0 = null;
                gvfVar.f0 = 1.0f;
                gvfVar.O0();
                break;
        }
    }
}
