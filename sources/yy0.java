// default package

import android.animation.AnimatorSet;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yy0 implements fz3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ yy0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // fz3
    public final void a(z8b z8bVar, boolean z, float f, float f2) {
        AnimatorSet animatorSet;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((pp) obj).e();
                break;
            case 1:
                q51 q51Var = (q51) obj;
                if (q51Var.d == z8bVar) {
                    q51Var.d = null;
                    break;
                }
                break;
            case 2:
                f41 f41Var = (f41) obj;
                if (!z) {
                    f41Var.run();
                    break;
                }
                break;
            case 3:
                jd1 jd1Var = (jd1) obj;
                z8b z8bVar2 = jd1Var.I;
                if (z8bVar2 != null) {
                    z8bVar2.d();
                    jd1Var.I = null;
                    break;
                }
                break;
            case 4:
                t42 t42Var = (t42) obj;
                if (t42Var.U3 == z8bVar && (animatorSet = t42Var.y) != null && !animatorSet.isRunning()) {
                    dr1 dr1Var = t42Var.W3;
                    t42Var.W3 = null;
                    if (dr1Var != null) {
                        dr1Var.run();
                        break;
                    }
                }
                break;
            case 5:
                m72 m72Var = (m72) obj;
                m72Var.A0 = null;
                m72Var.B0 = 1.0f;
                m72Var.B0();
                break;
            case 6:
                v08 v08Var = (v08) obj;
                if (v08Var.e) {
                    f = v08Var.b;
                }
                v08Var.a = f;
                v08Var.e = false;
                v08Var.g.C1();
                break;
            case 7:
                pj8 pj8Var = (pj8) obj;
                if (z8bVar == pj8Var.c) {
                    pj8Var.c = null;
                    break;
                }
                break;
            case 8:
                ((nt8) obj).E();
                break;
            case 9:
                gqa gqaVar = (gqa) obj;
                gqaVar.r = false;
                gqaVar.dismiss();
                break;
            case 10:
                iqa iqaVar = (iqa) obj;
                iqaVar.s = false;
                iqaVar.r = false;
                if (!z) {
                    z8bVar.d();
                }
                if (z8bVar == iqaVar.f) {
                    iqaVar.f = null;
                    break;
                }
                break;
            case 11:
                bxa bxaVar = (bxa) obj;
                bxaVar.y1.setVisibility(8);
                bxaVar.t2.setVisibility(8);
                zwa zwaVar = bxaVar.F1;
                zwaVar.f = null;
                zwaVar.f();
                bxaVar.v2 = null;
                bxaVar.G2 = false;
                break;
            case 12:
                bxa bxaVar2 = ((jwa) obj).d;
                bxaVar2.z1.setVisibility(8);
                bxaVar2.A1.setVisibility(8);
                bxaVar2.s2.setVisibility(8);
                bxaVar2.v2 = null;
                break;
            case 13:
                ((exa) obj).c.setTag(R.id.spring_tag, null);
                break;
            case 14:
                ((vye) obj).f(z, f);
                break;
            default:
                c1f c1fVar = (c1f) obj;
                c1fVar.e0 = null;
                c1fVar.f0 = 1.0f;
                c1fVar.O0();
                break;
        }
    }
}
