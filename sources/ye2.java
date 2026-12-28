// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ye2 extends of9 {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ye2(byte b, Context context, Object obj) {
        this.c = b;
        this.e = obj;
        this.d = context;
    }

    @Override // of9
    public final int b() {
        switch (this.c) {
            case 0:
                ze2 ze2Var = (ze2) this.e;
                return (!ze2Var.d.isEmpty() ? ze2Var.n.size() + 1 : 0) + 2;
            default:
                return 14;
        }
    }

    @Override // of9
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

    @Override // of9
    public final void t(kg9 kg9Var, int i) {
        int i2;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                View view = kg9Var.a;
                ze2 ze2Var = (ze2) obj;
                int d = d(i);
                if (d == 0) {
                    jge jgeVar = (jge) view;
                    cke.X(jgeVar.getTextView(), aje.v6, null);
                    int i3 = ze2Var.s;
                    if (i3 != 1) {
                        if (i3 != 0) {
                            if (i3 == 2) {
                                jgeVar.setText(ki6.M0(2131751352, null));
                                break;
                            }
                        } else {
                            jgeVar.setText(ki6.M0(2131751082, null));
                            break;
                        }
                    } else {
                        jgeVar.setText(ki6.M0(2131751070, null));
                        break;
                    }
                } else if (d == 1) {
                    ((zl5) view).setText(ki6.M0(2131747387, null));
                    break;
                } else if (d == 2) {
                    dqb dqbVar = (dqb) ze2Var.n.get(i - 3);
                    boolean contains = ze2Var.d.contains(dqbVar.reaction);
                    i2 = ((e) ze2Var).currentAccount;
                    ((zc0) view).a(dqbVar, contains, i2);
                    break;
                }
                break;
            default:
                y38 y38Var = (y38) kg9Var.a;
                z38 z38Var = (z38) obj;
                y38Var.getLayoutParams().height = ((z38Var.getHeight() - z38Var.getPaddingTop()) - z38Var.getPaddingBottom()) / 2;
                nf8 nf8Var = z38Var.l3;
                if (nf8Var != null) {
                    y38Var.a = nf8Var.b(i);
                    y38Var.invalidate();
                    y38Var.b = z38Var.k3 == i ? 1.0f : 0.0f;
                    y38Var.invalidate();
                    break;
                }
                break;
        }
    }

    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Context context = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                ze2 ze2Var = (ze2) obj;
                if (i == 0) {
                    return new ue9(new jge(context));
                }
                if (i == 1) {
                    return new ue9(new zl5(context, 23));
                }
                if (i != 3) {
                    return new ue9(new zc0(context, false, false));
                }
                FrameLayout frameLayout = new FrameLayout(context);
                nm.F2(ze2Var.r);
                frameLayout.addView(ze2Var.r);
                frameLayout.setLayoutParams(new wf9(-1, -2));
                return new ue9(frameLayout);
            default:
                return new ue9(new y38((z38) obj, context));
        }
    }
}
