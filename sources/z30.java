// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class z30 extends ai9 {
    public final /* synthetic */ byte c;
    public final Context d;

    public /* synthetic */ z30(Context context, byte b) {
        this.c = b;
        this.d = context;
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        switch (this.c) {
            case 0:
                if (cj9Var.b() == 1) {
                    break;
                }
                break;
            default:
                int b = cj9Var.b();
                if (b == 1 || b == 2 || b == 3 || b == 4 || b == 7) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // gi9
    public final int b() {
        switch (this.c) {
            case 0:
                return 3;
            default:
                return 6;
        }
    }

    @Override // gi9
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

    @Override // gi9
    public final void t(cj9 cj9Var, int i) {
        switch (this.c) {
            case 0:
                int i2 = cj9Var.f;
                View view = cj9Var.a;
                if (i2 != 0) {
                    if (i2 != 1) {
                        ((wxb) view).setText(wi6.M0(2131753908, null));
                        break;
                    } else {
                        ((fzb) view).c(wi6.M0(2131753907, null), wi6.M0(((m40) ewd.a.a()) == m40.b ? 2131753905 : 2131753906, null), false, false);
                        break;
                    }
                } else {
                    ((jm5) view).setText(wi6.M0(2131753909, null));
                    break;
                }
            default:
                int i3 = cj9Var.f;
                View view2 = cj9Var.a;
                if (i3 != 0) {
                    if (i3 != 1) {
                        if (i3 != 2) {
                            ((wxb) view2).setText(i == 5 ? wi6.M0(2131745576, null) : wi6.M0(2131745579, null));
                            break;
                        } else {
                            fzb fzbVar = (fzb) view2;
                            if (i != 1) {
                                if (i != 2) {
                                    if (i != 3) {
                                        fzbVar.c(wi6.M0(2131745586, null), f0a.Z(ewd.e.a()), false, false);
                                        break;
                                    } else {
                                        fzbVar.c(wi6.M0(2131745578, null), nu9.l(new StringBuilder(), ((xz9) ewd.d.a()).a, " FPS"), false, true);
                                        break;
                                    }
                                } else {
                                    String M0 = wi6.M0(2131745585, null);
                                    wz9 wz9Var = (wz9) ewd.c.a();
                                    fzbVar.c(M0, wz9Var == wz9.a ? wi6.M0(2131745584, null) : wz9Var == wz9.b ? wi6.M0(2131745582, null) : wi6.M0(2131745583, null), false, true);
                                    break;
                                }
                            } else {
                                fzbVar.c(wi6.M0(2131745575, null), nu9.l(new StringBuilder(), ((a0a) ewd.b.a()).a, "p"), false, true);
                                break;
                            }
                        }
                    } else {
                        ((kxb) view2).f(wi6.M0(2131745580, null), ewd.f.a(), false);
                        break;
                    }
                } else {
                    ((jm5) view2).setText(i == 0 ? wi6.M0(2131745577, null) : wi6.M0(2131745581, null));
                    break;
                }
        }
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        View wxbVar;
        switch (this.c) {
            case 0:
                Context context = this.d;
                View jm5Var = i == 0 ? new jm5(context) : i == 1 ? new fzb(context) : new wxb(context);
                jm5Var.setLayoutParams(new oi9(-1, -2));
                return new lh9(jm5Var);
            default:
                Context context2 = this.d;
                if (i == 0) {
                    wxbVar = new jm5(context2);
                } else if (i == 1) {
                    wxbVar = new kxb(context2);
                } else if (i == 2) {
                    fzb fzbVar = new fzb(context2);
                    fzbVar.setCanDisable(true);
                    wxbVar = fzbVar;
                } else {
                    wxbVar = new wxb(context2);
                }
                wxbVar.setLayoutParams(new oi9(-1, -2));
                return new lh9(wxbVar);
        }
    }
}
