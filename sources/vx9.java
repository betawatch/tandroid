// default package

import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class vx9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ az9 b;
    public final /* synthetic */ mn0 c;

    public /* synthetic */ vx9(az9 az9Var, mn0 mn0Var, byte b) {
        this.a = b;
        this.b = az9Var;
        this.c = mn0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mn0 mn0Var = this.c;
        az9 az9Var = this.b;
        switch (b) {
            case 0:
                az9Var.i3(mn0Var);
                break;
            case 1:
                View L1 = az9Var.L1(mn0Var);
                if (L1 instanceof v2a) {
                    v2a v2aVar = (v2a) L1;
                    v2aVar.A();
                    v2aVar.getEditText().setSelection(0);
                    break;
                }
                break;
            case 2:
                az9Var.i3(mn0Var);
                break;
            case 3:
                az9Var.h3(mn0Var, true);
                break;
            case 4:
                az9Var.h3(mn0Var, false);
                break;
            case 5:
                az9Var.h3(mn0Var, true);
                break;
            case 6:
                az9Var.i3(mn0Var);
                break;
            case 7:
                az9Var.g3(mn0Var, false);
                break;
            case 8:
                az9Var.g3(mn0Var, true);
                break;
            case 9:
                az9Var.g3(mn0Var, true);
                break;
            case 10:
                az9Var.i3(mn0Var);
                break;
            case 11:
                az9Var.h3(mn0Var, false);
                break;
            case 12:
                az9Var.g3(mn0Var, true);
                break;
            case 13:
                KeyEvent.Callback L12 = az9Var.L1(mn0Var);
                if (L12 instanceof e5c) {
                    az9Var.y3.a0(0, 0, (e5c) L12);
                    break;
                }
                break;
            case 14:
                KeyEvent.Callback L13 = az9Var.L1(mn0Var);
                if (L13 instanceof e5c) {
                    az9Var.y3.a0(0, L13 instanceof v2a ? ((v2a) L13).getEditText().length() : 0, (e5c) L13);
                    break;
                }
                break;
            case 15:
                az9Var.k3(mn0Var);
                break;
            case 16:
                az9Var.i3(mn0Var);
                break;
            case 17:
                View L14 = az9Var.L1(mn0Var);
                if (!(L14 instanceof v2a)) {
                    if (L14 instanceof i2a) {
                        i2a i2aVar = (i2a) L14;
                        if (i2aVar.getGrid().getChildCount() > 0) {
                            View childAt = i2aVar.getGrid().getChildAt(0);
                            if (childAt instanceof l2a) {
                                ((l2a) childAt).a.P();
                                break;
                            }
                        }
                    }
                } else {
                    v2a v2aVar2 = (v2a) L14;
                    v2aVar2.A();
                    v2aVar2.getEditText().setSelection(v2aVar2.getEditText().length());
                    break;
                }
                break;
            case 18:
                az9Var.j3(mn0Var);
                break;
            case 19:
                View L15 = az9Var.L1(mn0Var);
                if (L15 instanceof dw9) {
                    ((dw9) L15).d.P();
                    break;
                }
                break;
            case 20:
                az9Var.j3(mn0Var);
                break;
            case 21:
                View L16 = az9Var.L1(mn0Var);
                if (L16 instanceof v2a) {
                    v2a v2aVar3 = (v2a) L16;
                    v2aVar3.A();
                    v2aVar3.getEditText().setSelection(0);
                    break;
                }
                break;
            case 22:
                az9Var.m5(mn0Var, "");
                break;
            case 23:
                az9Var.j3(mn0Var);
                break;
            case 24:
                View L17 = az9Var.L1(mn0Var);
                if (L17 instanceof v2a) {
                    v2a v2aVar4 = (v2a) L17;
                    v2aVar4.A();
                    v2aVar4.getEditText().setSelection(0);
                    break;
                }
                break;
            case 25:
                az9Var.i3(mn0Var);
                break;
            case 26:
                az9Var.i3(mn0Var);
                break;
            case 27:
                az9Var.i3(mn0Var);
                break;
            case 28:
                az9Var.i3(mn0Var);
                break;
            default:
                az9Var.i3(mn0Var);
                break;
        }
    }
}
