// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class v66 implements qk, te, ila {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f76 b;

    public /* synthetic */ v66(f76 f76Var, byte b) {
        this.a = b;
        this.b = f76Var;
    }

    @Override // ila
    public final void k(int i) {
        byte b = this.a;
        f76 f76Var = this.b;
        switch (b) {
            case 2:
                if (i >= f76Var.S.size()) {
                    f76Var.x.setText("");
                    break;
                } else {
                    f76Var.x.setText(md6.s(f76Var.getConnectionsManager().getCurrentTime() + ((Integer) r0.get(i)).intValue(), false));
                    break;
                }
            default:
                f76Var.J.clearFocus();
                f76Var.R = true;
                ArrayList arrayList = f76Var.U;
                int size = arrayList.size();
                a76 a76Var = f76Var.J;
                if (i < size) {
                    a76Var.setText(((Integer) arrayList.get(i)).toString());
                } else {
                    a76Var.setText("");
                }
                f76Var.R = false;
                break;
        }
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        f76 f76Var = this.b;
        f76Var.W.q(f76Var.e);
        f76Var.finishFragment();
    }

    @Override // ila
    public final void u() {
        byte b = this.a;
    }

    @Override // qk
    public final void y(int i, int i2, boolean z) {
        this.b.g0(i);
    }

    private final void a() {
    }

    private final void b() {
    }
}
