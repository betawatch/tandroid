// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ze2 extends gh9 {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ze2(byte b, Context context, Object obj) {
        this.c = b;
        this.e = obj;
        this.d = context;
    }

    @Override // gh9
    public final int b() {
        switch (this.c) {
            case 0:
                af2 af2Var = (af2) this.e;
                return (!af2Var.d.isEmpty() ? af2Var.n.size() + 1 : 0) + 2;
            default:
                return 14;
        }
    }

    @Override // gh9
    public final int d(int i) {
        switch (this.c) {
            case 0:
                if (i == 0) {
                    return 3;
                }
                if (i == 1) {
                    return 0;
                }
                return i != 2 ? 2 : 1;
            default:
                return super.d(i);
        }
    }

    @Override // gh9
    public final void t(ci9 ci9Var, int i) {
        int i2;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                View view = ci9Var.a;
                af2 af2Var = (af2) obj;
                int d = d(i);
                if (d == 0) {
                    fje fjeVar = (fje) view;
                    ane.X(fjeVar.getTextView(), yle.v6, null);
                    int i3 = af2Var.s;
                    if (i3 != 1) {
                        if (i3 != 0) {
                            if (i3 == 2) {
                                fjeVar.setText(fj6.M0(2131751352, null));
                                break;
                            }
                        } else {
                            fjeVar.setText(fj6.M0(2131751082, null));
                            break;
                        }
                    } else {
                        fjeVar.setText(fj6.M0(2131751070, null));
                        break;
                    }
                } else if (d == 1) {
                    ((bm5) view).setText(fj6.M0(2131747354, null));
                    break;
                } else if (d == 2) {
                    lsb lsbVar = (lsb) af2Var.n.get(i - 3);
                    boolean contains = af2Var.d.contains(lsbVar.reaction);
                    i2 = ((e) af2Var).currentAccount;
                    ((zc0) view).a(lsbVar, contains, i2);
                    break;
                }
                break;
            default:
                r58 r58Var = (r58) ci9Var.a;
                s58 s58Var = (s58) obj;
                r58Var.getLayoutParams().height = ((s58Var.getHeight() - s58Var.getPaddingTop()) - s58Var.getPaddingBottom()) / 2;
                fh8 fh8Var = s58Var.l3;
                if (fh8Var != null) {
                    r58Var.a = fh8Var.b(i);
                    r58Var.invalidate();
                    r58Var.b = s58Var.k3 == i ? 1.0f : 0.0f;
                    r58Var.invalidate();
                    break;
                }
                break;
        }
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Context context = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                af2 af2Var = (af2) obj;
                if (i == 0) {
                    return new mg9(new fje(context));
                }
                if (i == 1) {
                    return new mg9(new bm5(context, 23));
                }
                if (i != 3) {
                    return new mg9(new zc0(context, false, false));
                }
                FrameLayout frameLayout = new FrameLayout(context);
                nm.F2(af2Var.r);
                frameLayout.addView(af2Var.r);
                frameLayout.setLayoutParams(new oh9(-1, -2));
                return new mg9(frameLayout);
            default:
                return new mg9(new r58((s58) obj, context));
        }
    }
}
