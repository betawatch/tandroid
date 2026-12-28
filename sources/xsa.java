// default package

import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class xsa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ysa b;

    public /* synthetic */ xsa(ysa ysaVar, byte b) {
        this.a = b;
        this.b = ysaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ysa ysaVar = this.b;
        switch (b) {
            case 0:
                ysaVar.l0();
                break;
            case 1:
                ysaVar.presentFragment(new SessionsActivity(0));
                break;
            case 2:
                ArrayList j0 = ysaVar.j0();
                if (!j0.isEmpty() && ysaVar.getParentActivity() != null) {
                    int size = j0.size();
                    CharSequence[] charSequenceArr = new CharSequence[size];
                    for (int i = 0; i < size; i++) {
                        qzc f = b6f.h(((Integer) j0.get(i)).intValue()).f();
                        charSequenceArr[i] = f != null ? n6f.r(f) : "";
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ysaVar.getParentActivity());
                    String M0 = ki6.M0(2131744855, null);
                    ze zeVar = alertDialog$Builder.a;
                    zeVar.V = M0;
                    alertDialog$Builder.e(charSequenceArr, new zi((Object) ysaVar, j0, (byte) 14));
                    ysaVar.showDialog(zeVar);
                    break;
                }
                break;
            case 3:
                if (ysaVar.getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(ysaVar.getParentActivity());
                    String M02 = ki6.M0(2131748382, null);
                    ze zeVar2 = alertDialog$Builder2.a;
                    zeVar2.V = M02;
                    zeVar2.X = ki6.M0(2131754035, null);
                    alertDialog$Builder2.j(ki6.M0(2131748382, null), new saa(ysaVar, (byte) 6));
                    alertDialog$Builder2.g(ki6.M0(2131752532, null), null);
                    ysaVar.showDialog(zeVar2);
                    TextView textView = (TextView) zeVar2.d(-1);
                    if (textView != null) {
                        textView.setTextColor(aje.v0(null, aje.k7, false));
                        break;
                    }
                }
                break;
            default:
                ysaVar.h = false;
                v61 v61Var = ysaVar.d;
                if (v61Var != null) {
                    v61Var.setLoading(false);
                    break;
                }
                break;
        }
    }
}
