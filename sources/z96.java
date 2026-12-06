// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class z96 implements vj, td, mua {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ja6 b;

    public /* synthetic */ z96(ja6 ja6Var, byte b) {
        this.a = b;
        this.b = ja6Var;
    }

    @Override // vj
    public final void B(int i, int i2, boolean z) {
        this.b.a0(i);
    }

    @Override // mua
    public final void j(int i) {
        byte b = this.a;
        ja6 ja6Var = this.b;
        switch (b) {
            case 2:
                if (i >= ja6Var.P.size()) {
                    ja6Var.x.setText("");
                    break;
                } else {
                    ja6Var.x.setText(fg6.s(ja6Var.getConnectionsManager().getCurrentTime() + ((Integer) r0.get(i)).intValue(), false));
                    break;
                }
            default:
                ja6Var.G.clearFocus();
                ja6Var.O = true;
                ArrayList arrayList = ja6Var.R;
                int size = arrayList.size();
                ea6 ea6Var = ja6Var.G;
                if (i < size) {
                    ea6Var.setText(((Integer) arrayList.get(i)).toString());
                } else {
                    ea6Var.setText("");
                }
                ja6Var.O = false;
                break;
        }
    }

    @Override // mua
    public final void n() {
        byte b = this.a;
    }

    @Override // td
    public final void r(wd wdVar, int i) {
        ja6 ja6Var = this.b;
        ja6Var.T.a(ja6Var.e);
        ja6Var.finishFragment();
    }

    private final void a() {
    }

    private final void b() {
    }
}
