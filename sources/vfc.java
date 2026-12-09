// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vfc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fgc b;

    public /* synthetic */ vfc(fgc fgcVar, byte b) {
        this.a = b;
        this.b = fgcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        fgc fgcVar = this.b;
        switch (b) {
            case 0:
                break;
            case 1:
                EditTextBoldCursor editTextBoldCursor = fgcVar.n;
                if (editTextBoldCursor != null) {
                    if (editTextBoldCursor.length() == 0) {
                        fgcVar.K0(true);
                        return;
                    }
                    fgcVar.g0[2].L(49);
                    fgcVar.g0[2].P(false, 0.0f);
                    fgcVar.a.d();
                    return;
                }
                return;
            case 2:
                EditTextBoldCursor editTextBoldCursor2 = fgcVar.n;
                if (editTextBoldCursor2 == null || editTextBoldCursor2.getVisibility() != 0) {
                    return;
                }
                fgcVar.n.requestFocus();
                bm.H3(fgcVar.n);
                return;
            case 3:
                yk6 yk6Var = fgcVar.x;
                if (yk6Var == null || yk6Var.getVisibility() != 0) {
                    return;
                }
                fgcVar.x.f[0].requestFocus();
                return;
            case 4:
                if (fgcVar.h0 != null) {
                    fgcVar.K0(false);
                    return;
                }
                return;
            case 5:
                fgcVar.v0();
                return;
            case 6:
                bm.g3(new vfc(fgcVar, (byte) 7), 150L);
                return;
            default:
                nm2[] nm2VarArr = fgcVar.x.f;
                int length = nm2VarArr.length;
                while (i < length) {
                    nm2VarArr[i].B(0.0f);
                    i++;
                }
                return;
        }
        while (true) {
            nm2[] nm2VarArr2 = fgcVar.x.f;
            if (i >= nm2VarArr2.length) {
                return;
            }
            nm2VarArr2[i].B(0.0f);
            i++;
        }
    }
}
