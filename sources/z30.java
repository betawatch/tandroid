// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class z30 extends cg9 {
    public final /* synthetic */ byte c;
    public final Context d;

    public /* synthetic */ z30(Context context, byte b) {
        this.c = b;
        this.d = context;
    }

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        switch (this.c) {
            case 0:
                if (eh9Var.b() == 1) {
                    break;
                }
                break;
            default:
                int b = eh9Var.b();
                if (b == 1 || b == 2 || b == 3 || b == 4 || b == 7) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // ig9
    public final int b() {
        switch (this.c) {
            case 0:
                return 3;
            default:
                return 6;
        }
    }

    @Override // ig9
    public final int d(int i) {
        switch (this.c) {
            case 0:
                if (i == 0) {
                    return 0;
                }
                return i != 1 ? 2 : 1;
            default:
                if (i == 0 || i == 6) {
                    return 0;
                }
                if (i == 7) {
                    return 1;
                }
                return (i == 5 || i == 8) ? 3 : 2;
        }
    }

    @Override // ig9
    public final void t(eh9 eh9Var, int i) {
        switch (this.c) {
            case 0:
                int i2 = eh9Var.f;
                View view = eh9Var.a;
                if (i2 != 0) {
                    if (i2 != 1) {
                        ((mvb) view).setText(hi6.M0(2131753908, null));
                        break;
                    } else {
                        ((uwb) view).c(hi6.M0(2131753907, null), hi6.M0(((m40) ssd.a.a()) == m40.b ? 2131753905 : 2131753906, null), false, false);
                        break;
                    }
                } else {
                    ((vl5) view).setText(hi6.M0(2131753909, null));
                    break;
                }
            default:
                int i3 = eh9Var.f;
                View view2 = eh9Var.a;
                if (i3 != 0) {
                    if (i3 != 1) {
                        if (i3 != 2) {
                            ((mvb) view2).setText(i == 5 ? hi6.M0(2131745626, null) : hi6.M0(2131745629, null));
                            break;
                        } else {
                            uwb uwbVar = (uwb) view2;
                            if (i != 1) {
                                if (i != 2) {
                                    if (i != 3) {
                                        uwbVar.c(hi6.M0(2131745636, null), iy9.a0(ssd.e.a()), false, false);
                                        break;
                                    } else {
                                        uwbVar.c(hi6.M0(2131745628, null), ps9.k(new StringBuilder(), ((ay9) ssd.d.a()).a, " FPS"), false, true);
                                        break;
                                    }
                                } else {
                                    String M0 = hi6.M0(2131745635, null);
                                    zx9 zx9Var = (zx9) ssd.c.a();
                                    uwbVar.c(M0, zx9Var == zx9.a ? hi6.M0(2131745634, null) : zx9Var == zx9.b ? hi6.M0(2131745632, null) : hi6.M0(2131745633, null), false, true);
                                    break;
                                }
                            } else {
                                uwbVar.c(hi6.M0(2131745625, null), ps9.k(new StringBuilder(), ((dy9) ssd.b.a()).a, "p"), false, true);
                                break;
                            }
                        }
                    } else {
                        ((avb) view2).f(hi6.M0(2131745630, null), ssd.f.a(), false);
                        break;
                    }
                } else {
                    ((vl5) view2).setText(i == 0 ? hi6.M0(2131745627, null) : hi6.M0(2131745631, null));
                    break;
                }
        }
    }

    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        View mvbVar;
        switch (this.c) {
            case 0:
                Context context = this.d;
                View vl5Var = i == 0 ? new vl5(context) : i == 1 ? new uwb(context) : new mvb(context);
                vl5Var.setLayoutParams(new qg9(-1, -2));
                return new nf9(vl5Var);
            default:
                Context context2 = this.d;
                if (i == 0) {
                    mvbVar = new vl5(context2);
                } else if (i == 1) {
                    mvbVar = new avb(context2);
                } else if (i == 2) {
                    uwb uwbVar = new uwb(context2);
                    uwbVar.setCanDisable(true);
                    mvbVar = uwbVar;
                } else {
                    mvbVar = new mvb(context2);
                }
                mvbVar.setLayoutParams(new qg9(-1, -2));
                return new nf9(mvbVar);
        }
    }
}
