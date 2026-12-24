// default package

import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class yy9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b0a b;
    public final /* synthetic */ nn0 c;
    public final /* synthetic */ int d;

    public /* synthetic */ yy9(b0a b0aVar, nn0 nn0Var, int i, byte b) {
        this.a = b;
        this.b = b0aVar;
        this.c = nn0Var;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View K1;
        byte b = this.a;
        int i = this.d;
        nn0 nn0Var = this.c;
        b0a b0aVar = this.b;
        switch (b) {
            case 0:
                K1 = nn0Var != null ? b0aVar.K1(nn0Var) : null;
                if (K1 instanceof w3a) {
                    w3a w3aVar = (w3a) K1;
                    w3aVar.A();
                    w3aVar.getEditText().setSelection(Math.min(i, w3aVar.getEditText().length()));
                    break;
                }
                break;
            case 1:
                K1 = nn0Var != null ? b0aVar.K1(nn0Var) : null;
                if (K1 instanceof w3a) {
                    w3a w3aVar2 = (w3a) K1;
                    w3aVar2.A();
                    w3aVar2.getEditText().setSelection(Math.min(i, w3aVar2.getEditText().length()));
                    break;
                }
                break;
            case 2:
                View K12 = b0aVar.K1(nn0Var);
                if (K12 instanceof w3a) {
                    w3a w3aVar3 = (w3a) K12;
                    w3aVar3.A();
                    w3aVar3.getEditText().setSelection(Math.max(0, Math.min(i, w3aVar3.getEditText().length())));
                    break;
                }
                break;
            case 3:
                View K13 = b0aVar.K1(nn0Var);
                if (K13 instanceof w3a) {
                    w3a w3aVar4 = (w3a) K13;
                    w3aVar4.A();
                    w3aVar4.getEditText().setSelection(Math.max(0, Math.min(i, w3aVar4.getEditText().length())));
                    break;
                }
                break;
            case 4:
                View K14 = b0aVar.K1(nn0Var);
                if (K14 instanceof w3a) {
                    w3a w3aVar5 = (w3a) K14;
                    w3aVar5.A();
                    w3aVar5.getEditText().setSelection(Math.max(0, Math.min(i, w3aVar5.getEditText().length())));
                    break;
                }
                break;
            default:
                View K15 = b0aVar.K1(nn0Var);
                if (K15 instanceof w3a) {
                    w3a w3aVar6 = (w3a) K15;
                    w3aVar6.A();
                    w3aVar6.getEditText().setSelection(Math.max(0, Math.min(i, w3aVar6.getEditText().length())));
                    break;
                }
                break;
        }
    }
}
