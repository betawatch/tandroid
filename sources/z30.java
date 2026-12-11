// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class z30 extends xe9 {
    public final /* synthetic */ byte c;
    public final Context d;

    public /* synthetic */ z30(Context context, byte b) {
        this.c = b;
        this.d = context;
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        switch (this.c) {
            case 0:
                if (zf9Var.b() == 1) {
                    break;
                }
                break;
            default:
                int b = zf9Var.b();
                if (b == 1 || b == 2 || b == 3 || b == 4 || b == 7) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // df9
    public final int b() {
        switch (this.c) {
            case 0:
                return 3;
            default:
                return 6;
        }
    }

    @Override // df9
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

    @Override // df9
    public final void t(zf9 zf9Var, int i) {
        switch (this.c) {
            case 0:
                int i2 = zf9Var.f;
                View view = zf9Var.a;
                if (i2 != 0) {
                    if (i2 != 1) {
                        ((rtb) view).setText(jh6.M0(2131753908, null));
                        break;
                    } else {
                        ((avb) view).c(jh6.M0(2131753907, null), jh6.M0(((m40) qqd.a.a()) == m40.b ? 2131753905 : 2131753906, null), false, false);
                        break;
                    }
                } else {
                    ((yk5) view).setText(jh6.M0(2131753909, null));
                    break;
                }
            default:
                int i3 = zf9Var.f;
                View view2 = zf9Var.a;
                if (i3 != 0) {
                    if (i3 != 1) {
                        if (i3 != 2) {
                            ((rtb) view2).setText(i == 5 ? jh6.M0(2131745642, null) : jh6.M0(2131745645, null));
                            break;
                        } else {
                            avb avbVar = (avb) view2;
                            if (i != 1) {
                                if (i != 2) {
                                    if (i != 3) {
                                        avbVar.c(jh6.M0(2131745652, null), zw9.a0(qqd.e.a()), false, false);
                                        break;
                                    } else {
                                        avbVar.c(jh6.M0(2131745644, null), gp9.l(new StringBuilder(), ((rw9) qqd.d.a()).a, " FPS"), false, true);
                                        break;
                                    }
                                } else {
                                    String M0 = jh6.M0(2131745651, null);
                                    qw9 qw9Var = (qw9) qqd.c.a();
                                    avbVar.c(M0, qw9Var == qw9.a ? jh6.M0(2131745650, null) : qw9Var == qw9.b ? jh6.M0(2131745648, null) : jh6.M0(2131745649, null), false, true);
                                    break;
                                }
                            } else {
                                avbVar.c(jh6.M0(2131745641, null), gp9.l(new StringBuilder(), ((uw9) qqd.b.a()).a, "p"), false, true);
                                break;
                            }
                        }
                    } else {
                        ((ftb) view2).f(jh6.M0(2131745646, null), qqd.f.a(), false);
                        break;
                    }
                } else {
                    ((yk5) view2).setText(i == 0 ? jh6.M0(2131745643, null) : jh6.M0(2131745647, null));
                    break;
                }
        }
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        View rtbVar;
        switch (this.c) {
            case 0:
                Context context = this.d;
                View yk5Var = i == 0 ? new yk5(context) : i == 1 ? new avb(context) : new rtb(context);
                yk5Var.setLayoutParams(new lf9(-1, -2));
                return new ie9(yk5Var);
            default:
                Context context2 = this.d;
                if (i == 0) {
                    rtbVar = new yk5(context2);
                } else if (i == 1) {
                    rtbVar = new ftb(context2);
                } else if (i == 2) {
                    avb avbVar = new avb(context2);
                    avbVar.setCanDisable(true);
                    rtbVar = avbVar;
                } else {
                    rtbVar = new rtb(context2);
                }
                rtbVar.setLayoutParams(new lf9(-1, -2));
                return new ie9(rtbVar);
        }
    }
}
