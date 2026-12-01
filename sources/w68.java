// default package

import org.telegram.ui.p;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class w68 extends d6 {
    public final /* synthetic */ p a;

    public w68(p pVar) {
        this.a = pVar;
    }

    @Override // d6
    public final void b(int i) {
        p pVar = this.a;
        if (i == -1) {
            if (pVar.Q0) {
                return;
            }
            pVar.finishFragment();
            return;
        }
        if (i != 1 || pVar.Q0) {
            return;
        }
        if (pVar.v0 != 3) {
            gl.u1(pVar.getParentActivity().getCurrentFocus());
        }
        byte b = pVar.v0;
        if (b == 0) {
            pVar.I0(true);
            pVar.E0();
            return;
        }
        int i2 = 0;
        if (b == 1) {
            while (true) {
                y69[] y69VarArr = pVar.h;
                if (i2 >= y69VarArr.length) {
                    break;
                }
                if (y69VarArr[i2].b.f) {
                    pVar.H0 = pVar.F0.shipping_options.get(i2);
                    break;
                }
                i2++;
            }
            pVar.h0();
            return;
        }
        if (b == 2) {
            pVar.C0();
        } else if (b == 3) {
            pVar.Z();
        } else if (b == 6) {
            pVar.F0(false);
        }
    }
}
