// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w9c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gac b;

    public /* synthetic */ w9c(gac gacVar, byte b) {
        this.a = b;
        this.b = gacVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        gac gacVar = this.b;
        switch (b) {
            case 0:
                break;
            case 1:
                EditTextBoldCursor editTextBoldCursor = gacVar.n;
                if (editTextBoldCursor != null) {
                    if (editTextBoldCursor.length() == 0) {
                        gacVar.J0(true);
                        return;
                    }
                    gacVar.g0[2].K(49);
                    gacVar.g0[2].O(false, 0.0f);
                    gacVar.a.d();
                    return;
                }
                return;
            case 2:
                EditTextBoldCursor editTextBoldCursor2 = gacVar.n;
                if (editTextBoldCursor2 == null || editTextBoldCursor2.getVisibility() != 0) {
                    return;
                }
                gacVar.n.requestFocus();
                gl.F3(gacVar.n);
                return;
            case 3:
                gg6 gg6Var = gacVar.x;
                if (gg6Var == null || gg6Var.getVisibility() != 0) {
                    return;
                }
                gacVar.x.f[0].requestFocus();
                return;
            case 4:
                if (gacVar.h0 != null) {
                    gacVar.J0(false);
                    return;
                }
                return;
            case 5:
                gacVar.t0();
                return;
            case 6:
                gl.e3(new w9c(gacVar, (byte) 7), 150L);
                return;
            default:
                xk2[] xk2VarArr = gacVar.x.f;
                int length = xk2VarArr.length;
                while (i < length) {
                    xk2VarArr[i].A(0.0f);
                    i++;
                }
                return;
        }
        while (true) {
            xk2[] xk2VarArr2 = gacVar.x.f;
            if (i >= xk2VarArr2.length) {
                return;
            }
            xk2VarArr2[i].A(0.0f);
            i++;
        }
    }
}
