// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class z30 extends fg9 {
    public final /* synthetic */ byte c;
    public final Context d;

    public /* synthetic */ z30(Context context, byte b) {
        this.c = b;
        this.d = context;
    }

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        switch (this.c) {
            case 0:
                if (hh9Var.b() == 1) {
                    break;
                }
                break;
            default:
                int b = hh9Var.b();
                if (b == 1 || b == 2 || b == 3 || b == 4 || b == 7) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // lg9
    public final int b() {
        switch (this.c) {
            case 0:
                return 3;
            default:
                return 6;
        }
    }

    @Override // lg9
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

    @Override // lg9
    public final void t(hh9 hh9Var, int i) {
        switch (this.c) {
            case 0:
                int i2 = hh9Var.f;
                View view = hh9Var.a;
                if (i2 != 0) {
                    if (i2 != 1) {
                        ((qvb) view).setText(ki6.M0(2131753908, null));
                        break;
                    } else {
                        ((ywb) view).c(ki6.M0(2131753907, null), ki6.M0(((m40) wsd.a.a()) == m40.b ? 2131753905 : 2131753906, null), false, false);
                        break;
                    }
                } else {
                    ((yl5) view).setText(ki6.M0(2131753909, null));
                    break;
                }
            default:
                int i3 = hh9Var.f;
                View view2 = hh9Var.a;
                if (i3 != 0) {
                    if (i3 != 1) {
                        if (i3 != 2) {
                            ((qvb) view2).setText(i == 5 ? ki6.M0(2131745626, null) : ki6.M0(2131745629, null));
                            break;
                        } else {
                            ywb ywbVar = (ywb) view2;
                            if (i != 1) {
                                if (i != 2) {
                                    if (i != 3) {
                                        ywbVar.c(ki6.M0(2131745636, null), ly9.a0(wsd.e.a()), false, false);
                                        break;
                                    } else {
                                        ywbVar.c(ki6.M0(2131745628, null), ss9.k(new StringBuilder(), ((dy9) wsd.d.a()).a, " FPS"), false, true);
                                        break;
                                    }
                                } else {
                                    String M0 = ki6.M0(2131745635, null);
                                    cy9 cy9Var = (cy9) wsd.c.a();
                                    ywbVar.c(M0, cy9Var == cy9.a ? ki6.M0(2131745634, null) : cy9Var == cy9.b ? ki6.M0(2131745632, null) : ki6.M0(2131745633, null), false, true);
                                    break;
                                }
                            } else {
                                ywbVar.c(ki6.M0(2131745625, null), ss9.k(new StringBuilder(), ((gy9) wsd.b.a()).a, "p"), false, true);
                                break;
                            }
                        }
                    } else {
                        ((evb) view2).f(ki6.M0(2131745630, null), wsd.f.a(), false);
                        break;
                    }
                } else {
                    ((yl5) view2).setText(i == 0 ? ki6.M0(2131745627, null) : ki6.M0(2131745631, null));
                    break;
                }
        }
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        View qvbVar;
        switch (this.c) {
            case 0:
                Context context = this.d;
                View yl5Var = i == 0 ? new yl5(context) : i == 1 ? new ywb(context) : new qvb(context);
                yl5Var.setLayoutParams(new tg9(-1, -2));
                return new qf9(yl5Var);
            default:
                Context context2 = this.d;
                if (i == 0) {
                    qvbVar = new yl5(context2);
                } else if (i == 1) {
                    qvbVar = new evb(context2);
                } else if (i == 2) {
                    ywb ywbVar = new ywb(context2);
                    ywbVar.setCanDisable(true);
                    qvbVar = ywbVar;
                } else {
                    qvbVar = new qvb(context2);
                }
                qvbVar.setLayoutParams(new tg9(-1, -2));
                return new qf9(qvbVar);
        }
    }
}
