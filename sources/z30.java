// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class z30 extends dg9 {
    public final /* synthetic */ byte c;
    public final Context d;

    public /* synthetic */ z30(Context context, byte b) {
        this.c = b;
        this.d = context;
    }

    @Override // dg9
    public final boolean D(fh9 fh9Var) {
        switch (this.c) {
            case 0:
                if (fh9Var.b() == 1) {
                    break;
                }
                break;
            default:
                int b = fh9Var.b();
                if (b == 1 || b == 2 || b == 3 || b == 4 || b == 7) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // jg9
    public final int b() {
        switch (this.c) {
            case 0:
                return 3;
            default:
                return 6;
        }
    }

    @Override // jg9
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

    @Override // jg9
    public final void t(fh9 fh9Var, int i) {
        switch (this.c) {
            case 0:
                int i2 = fh9Var.f;
                View view = fh9Var.a;
                if (i2 != 0) {
                    if (i2 != 1) {
                        ((ovb) view).setText(ii6.M0(2131753908, null));
                        break;
                    } else {
                        ((wwb) view).c(ii6.M0(2131753907, null), ii6.M0(((m40) usd.a.a()) == m40.b ? 2131753905 : 2131753906, null), false, false);
                        break;
                    }
                } else {
                    ((wl5) view).setText(ii6.M0(2131753909, null));
                    break;
                }
            default:
                int i3 = fh9Var.f;
                View view2 = fh9Var.a;
                if (i3 != 0) {
                    if (i3 != 1) {
                        if (i3 != 2) {
                            ((ovb) view2).setText(i == 5 ? ii6.M0(2131745626, null) : ii6.M0(2131745629, null));
                            break;
                        } else {
                            wwb wwbVar = (wwb) view2;
                            if (i != 1) {
                                if (i != 2) {
                                    if (i != 3) {
                                        wwbVar.c(ii6.M0(2131745636, null), jy9.a0(usd.e.a()), false, false);
                                        break;
                                    } else {
                                        wwbVar.c(ii6.M0(2131745628, null), qs9.k(new StringBuilder(), ((by9) usd.d.a()).a, " FPS"), false, true);
                                        break;
                                    }
                                } else {
                                    String M0 = ii6.M0(2131745635, null);
                                    ay9 ay9Var = (ay9) usd.c.a();
                                    wwbVar.c(M0, ay9Var == ay9.a ? ii6.M0(2131745634, null) : ay9Var == ay9.b ? ii6.M0(2131745632, null) : ii6.M0(2131745633, null), false, true);
                                    break;
                                }
                            } else {
                                wwbVar.c(ii6.M0(2131745625, null), qs9.k(new StringBuilder(), ((ey9) usd.b.a()).a, "p"), false, true);
                                break;
                            }
                        }
                    } else {
                        ((cvb) view2).f(ii6.M0(2131745630, null), usd.f.a(), false);
                        break;
                    }
                } else {
                    ((wl5) view2).setText(i == 0 ? ii6.M0(2131745627, null) : ii6.M0(2131745631, null));
                    break;
                }
        }
    }

    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        View ovbVar;
        switch (this.c) {
            case 0:
                Context context = this.d;
                View wl5Var = i == 0 ? new wl5(context) : i == 1 ? new wwb(context) : new ovb(context);
                wl5Var.setLayoutParams(new rg9(-1, -2));
                return new of9(wl5Var);
            default:
                Context context2 = this.d;
                if (i == 0) {
                    ovbVar = new wl5(context2);
                } else if (i == 1) {
                    ovbVar = new cvb(context2);
                } else if (i == 2) {
                    wwb wwbVar = new wwb(context2);
                    wwbVar.setCanDisable(true);
                    ovbVar = wwbVar;
                } else {
                    ovbVar = new ovb(context2);
                }
                ovbVar.setLayoutParams(new rg9(-1, -2));
                return new of9(ovbVar);
        }
    }
}
