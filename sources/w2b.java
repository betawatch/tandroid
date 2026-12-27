// default package

import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class w2b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x2b b;

    public /* synthetic */ w2b(x2b x2bVar, byte b) {
        this.a = b;
        this.b = x2bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        x2b x2bVar = this.b;
        switch (b) {
            case 0:
                x2bVar.l0();
                break;
            case 1:
                x2bVar.presentFragment(new SessionsActivity(0));
                break;
            case 2:
                ArrayList j0 = x2bVar.j0();
                if (!j0.isEmpty() && x2bVar.getParentActivity() != null) {
                    int size = j0.size();
                    CharSequence[] charSequenceArr = new CharSequence[size];
                    for (int i = 0; i < size; i++) {
                        TLRPC.User f = aee.h(((Integer) j0.get(i)).intValue()).f();
                        charSequenceArr[i] = f != null ? nee.r(f) : "";
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(x2bVar.getParentActivity());
                    String M0 = oo6.M0(2131744855, null);
                    df dfVar = alertDialog$Builder.a;
                    dfVar.V = M0;
                    alertDialog$Builder.e(charSequenceArr, new ij((Object) x2bVar, j0, (byte) 14));
                    x2bVar.showDialog(dfVar);
                    break;
                }
                break;
            case 3:
                if (x2bVar.getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(x2bVar.getParentActivity());
                    String M02 = oo6.M0(2131748382, null);
                    df dfVar2 = alertDialog$Builder2.a;
                    dfVar2.V = M02;
                    dfVar2.X = oo6.M0(2131754035, null);
                    alertDialog$Builder2.j(oo6.M0(2131748382, null), new vja(x2bVar, (byte) 6));
                    alertDialog$Builder2.g(oo6.M0(2131752532, null), null);
                    x2bVar.showDialog(dfVar2);
                    TextView textView = (TextView) dfVar2.d(-1);
                    if (textView != null) {
                        textView.setTextColor(fqd.v0(null, fqd.k7, false));
                        break;
                    }
                }
                break;
            default:
                x2bVar.h = false;
                y71 y71Var = x2bVar.d;
                if (y71Var != null) {
                    y71Var.setLoading(false);
                    break;
                }
                break;
        }
    }
}
