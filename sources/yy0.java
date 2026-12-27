// default package

import android.animation.AnimatorSet;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yy0 implements ez3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ yy0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ez3
    public final void a(a8b a8bVar, boolean z, float f, float f2) {
        AnimatorSet animatorSet;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((pp) obj).e();
                break;
            case 1:
                p51 p51Var = (p51) obj;
                if (p51Var.d == a8bVar) {
                    p51Var.d = null;
                    break;
                }
                break;
            case 2:
                e41 e41Var = (e41) obj;
                if (!z) {
                    e41Var.run();
                    break;
                }
                break;
            case 3:
                id1 id1Var = (id1) obj;
                a8b a8bVar2 = id1Var.I;
                if (a8bVar2 != null) {
                    a8bVar2.d();
                    id1Var.I = null;
                    break;
                }
                break;
            case 4:
                s42 s42Var = (s42) obj;
                if (s42Var.U3 == a8bVar && (animatorSet = s42Var.y) != null && !animatorSet.isRunning()) {
                    cr1 cr1Var = s42Var.W3;
                    s42Var.W3 = null;
                    if (cr1Var != null) {
                        cr1Var.run();
                        break;
                    }
                }
                break;
            case 5:
                l72 l72Var = (l72) obj;
                l72Var.A0 = null;
                l72Var.B0 = 1.0f;
                l72Var.B0();
                break;
            case 6:
                h08 h08Var = (h08) obj;
                if (h08Var.e) {
                    f = h08Var.b;
                }
                h08Var.a = f;
                h08Var.e = false;
                h08Var.g.C1();
                break;
            case 7:
                ni8 ni8Var = (ni8) obj;
                if (a8bVar == ni8Var.c) {
                    ni8Var.c = null;
                    break;
                }
                break;
            case 8:
                ((ns8) obj).E();
                break;
            case 9:
                hpa hpaVar = (hpa) obj;
                hpaVar.r = false;
                hpaVar.dismiss();
                break;
            case 10:
                jpa jpaVar = (jpa) obj;
                jpaVar.s = false;
                jpaVar.r = false;
                if (!z) {
                    a8bVar.d();
                }
                if (a8bVar == jpaVar.f) {
                    jpaVar.f = null;
                    break;
                }
                break;
            case 11:
                bwa bwaVar = (bwa) obj;
                bwaVar.y1.setVisibility(8);
                bwaVar.t2.setVisibility(8);
                zva zvaVar = bwaVar.F1;
                zvaVar.f = null;
                zvaVar.f();
                bwaVar.v2 = null;
                bwaVar.G2 = false;
                break;
            case 12:
                bwa bwaVar2 = ((jva) obj).d;
                bwaVar2.z1.setVisibility(8);
                bwaVar2.A1.setVisibility(8);
                bwaVar2.s2.setVisibility(8);
                bwaVar2.v2 = null;
                break;
            case 13:
                ((ewa) obj).c.setTag(R.id.spring_tag, null);
                break;
            case 14:
                ((gxe) obj).f(z, f);
                break;
            default:
                nze nzeVar = (nze) obj;
                nzeVar.e0 = null;
                nzeVar.f0 = 1.0f;
                nzeVar.O0();
                break;
        }
    }
}
