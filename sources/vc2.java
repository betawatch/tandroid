// default package

import android.R;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vc2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ld2 b;

    public /* synthetic */ vc2(ld2 ld2Var, byte b) {
        this.a = b;
        this.b = ld2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        ld2 ld2Var = this.b;
        switch (b) {
            case 0:
                ld2Var.r2();
                break;
            case 1:
                ld2Var.s2();
                break;
            case 2:
                fm2 fm2Var = ld2Var.x;
                fm2Var.a(ld2Var.oc);
                fm2Var.a(ld2Var.pc);
                ld2Var.k3();
                s87 s87Var = ld2Var.T5;
                if (s87Var != null) {
                    s87Var.n0(null);
                    s87 s87Var2 = ld2Var.T5;
                    if (s87Var2.z != null) {
                        s87Var2.z = null;
                        s87Var2.k0();
                    }
                    fd2 fd2Var = ld2Var.ib;
                    if (fd2Var != null) {
                        fd2Var.A0(ld2Var, true);
                        break;
                    }
                }
                break;
            case 3:
                if (ld2Var.h8 && !ld2Var.i8 && ld2Var.j8) {
                    ld2Var.i8 = true;
                    ld2Var.ab.setState(new int[]{R.attr.state_pressed, R.attr.state_enabled});
                    break;
                }
                break;
            case 4:
                ld2Var.ab.setState(new int[0]);
                ld2Var.invalidate();
                break;
            case 5:
                ld2Var.S5 = false;
                ld2Var.getMessageObject().N0 = true;
                q87 q87Var = ld2Var.t3;
                if (q87Var != null) {
                    ArrayList arrayList = q87Var.f;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        ((p87) obj).y.clear();
                    }
                }
                q87 q87Var2 = ld2Var.p3;
                if (q87Var2 != null) {
                    ArrayList arrayList2 = q87Var2.f;
                    int size2 = arrayList2.size();
                    while (i < size2) {
                        Object obj2 = arrayList2.get(i);
                        i++;
                        ((p87) obj2).y.clear();
                    }
                } else {
                    ArrayList arrayList3 = ld2Var.T5.B2;
                    if (arrayList3 != null) {
                        int size3 = arrayList3.size();
                        while (i < size3) {
                            Object obj3 = arrayList3.get(i);
                            i++;
                            ((p87) obj3).y.clear();
                        }
                    }
                }
                ld2Var.invalidate();
                break;
            case 6:
                ld2Var.getMessageObject().C.N0 = true;
                ld2Var.jc.clear();
                ld2Var.invalidate();
                break;
            case 7:
                fd2 fd2Var2 = ld2Var.ib;
                if (fd2Var2 != null) {
                    fd2Var2.A0(ld2Var, false);
                    break;
                }
                break;
            case 8:
                ld2Var.ab.setState(new int[0]);
                ld2Var.invalidate();
                break;
            case 9:
                ld2Var.post(new vc2(ld2Var, (byte) 5));
                break;
            case 10:
                fd2 fd2Var3 = ld2Var.ib;
                if (fd2Var3 != null) {
                    fd2Var3.Z0(ld2Var);
                    break;
                }
                break;
            case 11:
                ld2Var.k3();
                break;
            case 12:
                int i3 = v69.v;
                if (ld2Var != null) {
                    ld2Var.invalidate();
                }
                if (ld2Var.getParent() instanceof View) {
                    ((View) ld2Var.getParent()).invalidate();
                    break;
                }
                break;
            default:
                int i4 = v69.v;
                if (ld2Var != null) {
                    ld2Var.invalidate();
                }
                if (ld2Var.getParent() instanceof View) {
                    ((View) ld2Var.getParent()).invalidate();
                    break;
                }
                break;
        }
    }
}
