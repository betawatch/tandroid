// default package

import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class xx9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ az9 b;
    public final /* synthetic */ mn0 c;
    public final /* synthetic */ int d;

    public /* synthetic */ xx9(az9 az9Var, mn0 mn0Var, int i, byte b) {
        this.a = b;
        this.b = az9Var;
        this.c = mn0Var;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View L1;
        byte b = this.a;
        int i = this.d;
        mn0 mn0Var = this.c;
        az9 az9Var = this.b;
        switch (b) {
            case 0:
                L1 = mn0Var != null ? az9Var.L1(mn0Var) : null;
                if (L1 instanceof v2a) {
                    v2a v2aVar = (v2a) L1;
                    v2aVar.A();
                    v2aVar.getEditText().setSelection(Math.min(i, v2aVar.getEditText().length()));
                    break;
                }
                break;
            case 1:
                L1 = mn0Var != null ? az9Var.L1(mn0Var) : null;
                if (L1 instanceof v2a) {
                    v2a v2aVar2 = (v2a) L1;
                    v2aVar2.A();
                    v2aVar2.getEditText().setSelection(Math.min(i, v2aVar2.getEditText().length()));
                    break;
                }
                break;
            case 2:
                View L12 = az9Var.L1(mn0Var);
                if (L12 instanceof v2a) {
                    v2a v2aVar3 = (v2a) L12;
                    v2aVar3.A();
                    v2aVar3.getEditText().setSelection(Math.max(0, Math.min(i, v2aVar3.getEditText().length())));
                    break;
                }
                break;
            case 3:
                View L13 = az9Var.L1(mn0Var);
                if (L13 instanceof v2a) {
                    v2a v2aVar4 = (v2a) L13;
                    v2aVar4.A();
                    v2aVar4.getEditText().setSelection(Math.max(0, Math.min(i, v2aVar4.getEditText().length())));
                    break;
                }
                break;
            case 4:
                View L14 = az9Var.L1(mn0Var);
                if (L14 instanceof v2a) {
                    v2a v2aVar5 = (v2a) L14;
                    v2aVar5.A();
                    v2aVar5.getEditText().setSelection(Math.max(0, Math.min(i, v2aVar5.getEditText().length())));
                    break;
                }
                break;
            default:
                View L15 = az9Var.L1(mn0Var);
                if (L15 instanceof v2a) {
                    v2a v2aVar6 = (v2a) L15;
                    v2aVar6.A();
                    v2aVar6.getEditText().setSelection(Math.max(0, Math.min(i, v2aVar6.getEditText().length())));
                    break;
                }
                break;
        }
    }
}
