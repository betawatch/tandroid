// default package

import org.telegram.ui.p;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class yh8 extends d6 {
    public final /* synthetic */ p a;

    public yh8(p pVar) {
        this.a = pVar;
    }

    @Override // d6
    public final void b(int i) {
        p pVar = this.a;
        if (i == -1) {
            if (pVar.T0) {
                return;
            }
            pVar.finishFragment();
            return;
        }
        if (i != 1 || pVar.T0) {
            return;
        }
        if (pVar.y0 != 3) {
            cm.w1(pVar.getParentActivity().getCurrentFocus());
        }
        byte b = pVar.y0;
        if (b == 0) {
            pVar.R0(true);
            pVar.N0();
            return;
        }
        int i2 = 0;
        if (b == 1) {
            while (true) {
                ii9[] ii9VarArr = pVar.h;
                if (i2 >= ii9VarArr.length) {
                    break;
                }
                if (ii9VarArr[i2].b.f) {
                    pVar.K0 = pVar.I0.shipping_options.get(i2);
                    break;
                }
                i2++;
            }
            pVar.p0();
            return;
        }
        if (b == 2) {
            pVar.L0();
        } else if (b == 3) {
            pVar.h0();
        } else if (b == 6) {
            pVar.O0(false);
        }
    }
}
