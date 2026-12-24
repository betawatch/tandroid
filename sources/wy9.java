// default package

import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class wy9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b0a b;
    public final /* synthetic */ nn0 c;

    public /* synthetic */ wy9(b0a b0aVar, nn0 nn0Var, byte b) {
        this.a = b;
        this.b = b0aVar;
        this.c = nn0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nn0 nn0Var = this.c;
        b0a b0aVar = this.b;
        switch (b) {
            case 0:
                b0aVar.h3(nn0Var);
                break;
            case 1:
                View K1 = b0aVar.K1(nn0Var);
                if (K1 instanceof w3a) {
                    w3a w3aVar = (w3a) K1;
                    w3aVar.A();
                    w3aVar.getEditText().setSelection(0);
                    break;
                }
                break;
            case 2:
                b0aVar.h3(nn0Var);
                break;
            case 3:
                b0aVar.g3(nn0Var, true);
                break;
            case 4:
                b0aVar.g3(nn0Var, false);
                break;
            case 5:
                b0aVar.g3(nn0Var, true);
                break;
            case 6:
                b0aVar.h3(nn0Var);
                break;
            case 7:
                b0aVar.f3(nn0Var, false);
                break;
            case 8:
                b0aVar.f3(nn0Var, true);
                break;
            case 9:
                b0aVar.f3(nn0Var, true);
                break;
            case 10:
                b0aVar.h3(nn0Var);
                break;
            case 11:
                b0aVar.g3(nn0Var, false);
                break;
            case 12:
                b0aVar.f3(nn0Var, true);
                break;
            case 13:
                KeyEvent.Callback K12 = b0aVar.K1(nn0Var);
                if (K12 instanceof l6c) {
                    b0aVar.y3.a0(0, 0, (l6c) K12);
                    break;
                }
                break;
            case 14:
                KeyEvent.Callback K13 = b0aVar.K1(nn0Var);
                if (K13 instanceof l6c) {
                    b0aVar.y3.a0(0, K13 instanceof w3a ? ((w3a) K13).getEditText().length() : 0, (l6c) K13);
                    break;
                }
                break;
            case 15:
                b0aVar.j3(nn0Var);
                break;
            case 16:
                b0aVar.h3(nn0Var);
                break;
            case 17:
                View K14 = b0aVar.K1(nn0Var);
                if (!(K14 instanceof w3a)) {
                    if (K14 instanceof j3a) {
                        j3a j3aVar = (j3a) K14;
                        if (j3aVar.getGrid().getChildCount() > 0) {
                            View childAt = j3aVar.getGrid().getChildAt(0);
                            if (childAt instanceof m3a) {
                                ((m3a) childAt).a.P();
                                break;
                            }
                        }
                    }
                } else {
                    w3a w3aVar2 = (w3a) K14;
                    w3aVar2.A();
                    w3aVar2.getEditText().setSelection(w3aVar2.getEditText().length());
                    break;
                }
                break;
            case 18:
                b0aVar.i3(nn0Var);
                break;
            case 19:
                View K15 = b0aVar.K1(nn0Var);
                if (K15 instanceof dx9) {
                    ((dx9) K15).d.P();
                    break;
                }
                break;
            case 20:
                b0aVar.i3(nn0Var);
                break;
            case 21:
                View K16 = b0aVar.K1(nn0Var);
                if (K16 instanceof w3a) {
                    w3a w3aVar3 = (w3a) K16;
                    w3aVar3.A();
                    w3aVar3.getEditText().setSelection(0);
                    break;
                }
                break;
            case 22:
                b0aVar.l5(nn0Var, "");
                break;
            case 23:
                b0aVar.i3(nn0Var);
                break;
            case 24:
                View K17 = b0aVar.K1(nn0Var);
                if (K17 instanceof w3a) {
                    w3a w3aVar4 = (w3a) K17;
                    w3aVar4.A();
                    w3aVar4.getEditText().setSelection(0);
                    break;
                }
                break;
            case 25:
                b0aVar.h3(nn0Var);
                break;
            case 26:
                b0aVar.h3(nn0Var);
                break;
            case 27:
                b0aVar.h3(nn0Var);
                break;
            case 28:
                b0aVar.h3(nn0Var);
                break;
            default:
                b0aVar.h3(nn0Var);
                break;
        }
    }
}
