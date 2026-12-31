// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class z86 implements qk, te, eqa {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i96 b;

    public /* synthetic */ z86(i96 i96Var, byte b) {
        this.a = b;
        this.b = i96Var;
    }

    @Override // qk
    public final void B(int i, int i2, boolean z) {
        this.b.f0(i);
    }

    @Override // eqa
    public final void m(int i) {
        byte b = this.a;
        i96 i96Var = this.b;
        switch (b) {
            case 2:
                if (i >= i96Var.S.size()) {
                    i96Var.x.setText("");
                    break;
                } else {
                    i96Var.x.setText(rf6.s(i96Var.getConnectionsManager().getCurrentTime() + ((Integer) r0.get(i)).intValue(), false));
                    break;
                }
            default:
                i96Var.J.clearFocus();
                i96Var.R = true;
                ArrayList arrayList = i96Var.U;
                int size = arrayList.size();
                e96 e96Var = i96Var.J;
                if (i < size) {
                    e96Var.setText(((Integer) arrayList.get(i)).toString());
                } else {
                    e96Var.setText("");
                }
                i96Var.R = false;
                break;
        }
    }

    @Override // eqa
    public final void p() {
        byte b = this.a;
    }

    @Override // te
    public final void q(bf bfVar, int i) {
        i96 i96Var = this.b;
        ej4 ej4Var = i96Var.W;
        kxb kxbVar = i96Var.e;
        switch (ej4Var.a) {
            case 10:
                break;
            default:
                ((zn6) ej4Var.b).q0(kxbVar);
                break;
        }
        i96Var.finishFragment();
    }

    private final void a() {
    }

    private final void b() {
    }
}
