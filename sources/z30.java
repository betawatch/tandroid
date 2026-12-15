// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class z30 extends zf9 {
    public final /* synthetic */ byte c;
    public final Context d;

    public /* synthetic */ z30(Context context, byte b) {
        this.c = b;
        this.d = context;
    }

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        switch (this.c) {
            case 0:
                if (bh9Var.b() == 1) {
                    break;
                }
                break;
            default:
                int b = bh9Var.b();
                if (b == 1 || b == 2 || b == 3 || b == 4 || b == 7) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // fg9
    public final int b() {
        switch (this.c) {
            case 0:
                return 3;
            default:
                return 6;
        }
    }

    @Override // fg9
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

    @Override // fg9
    public final void t(bh9 bh9Var, int i) {
        switch (this.c) {
            case 0:
                int i2 = bh9Var.f;
                View view = bh9Var.a;
                if (i2 != 0) {
                    if (i2 != 1) {
                        ((fvb) view).setText(fi6.M0(2131753908, null));
                        break;
                    } else {
                        ((nwb) view).c(fi6.M0(2131753907, null), fi6.M0(((m40) isd.a.a()) == m40.b ? 2131753905 : 2131753906, null), false, false);
                        break;
                    }
                } else {
                    ((tl5) view).setText(fi6.M0(2131753909, null));
                    break;
                }
            default:
                int i3 = bh9Var.f;
                View view2 = bh9Var.a;
                if (i3 != 0) {
                    if (i3 != 1) {
                        if (i3 != 2) {
                            ((fvb) view2).setText(i == 5 ? fi6.M0(2131745626, null) : fi6.M0(2131745629, null));
                            break;
                        } else {
                            nwb nwbVar = (nwb) view2;
                            if (i != 1) {
                                if (i != 2) {
                                    if (i != 3) {
                                        nwbVar.c(fi6.M0(2131745636, null), fy9.a0(isd.e.a()), false, false);
                                        break;
                                    } else {
                                        nwbVar.c(fi6.M0(2131745628, null), ms9.k(new StringBuilder(), ((xx9) isd.d.a()).a, " FPS"), false, true);
                                        break;
                                    }
                                } else {
                                    String M0 = fi6.M0(2131745635, null);
                                    wx9 wx9Var = (wx9) isd.c.a();
                                    nwbVar.c(M0, wx9Var == wx9.a ? fi6.M0(2131745634, null) : wx9Var == wx9.b ? fi6.M0(2131745632, null) : fi6.M0(2131745633, null), false, true);
                                    break;
                                }
                            } else {
                                nwbVar.c(fi6.M0(2131745625, null), ms9.k(new StringBuilder(), ((ay9) isd.b.a()).a, "p"), false, true);
                                break;
                            }
                        }
                    } else {
                        ((tub) view2).f(fi6.M0(2131745630, null), isd.f.a(), false);
                        break;
                    }
                } else {
                    ((tl5) view2).setText(i == 0 ? fi6.M0(2131745627, null) : fi6.M0(2131745631, null));
                    break;
                }
        }
    }

    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        View fvbVar;
        switch (this.c) {
            case 0:
                Context context = this.d;
                View tl5Var = i == 0 ? new tl5(context) : i == 1 ? new nwb(context) : new fvb(context);
                tl5Var.setLayoutParams(new ng9(-1, -2));
                return new kf9(tl5Var);
            default:
                Context context2 = this.d;
                if (i == 0) {
                    fvbVar = new tl5(context2);
                } else if (i == 1) {
                    fvbVar = new tub(context2);
                } else if (i == 2) {
                    nwb nwbVar = new nwb(context2);
                    nwbVar.setCanDisable(true);
                    fvbVar = nwbVar;
                } else {
                    fvbVar = new fvb(context2);
                }
                fvbVar.setLayoutParams(new ng9(-1, -2));
                return new kf9(fvbVar);
        }
    }
}
