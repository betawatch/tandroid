// default package

import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class zna implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ aoa b;

    public /* synthetic */ zna(aoa aoaVar, byte b) {
        this.a = b;
        this.b = aoaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        aoa aoaVar = this.b;
        switch (b) {
            case 0:
                aoaVar.k0();
                break;
            case 1:
                aoaVar.presentFragment(new SessionsActivity(0));
                break;
            case 2:
                ArrayList i0 = aoaVar.i0();
                if (!i0.isEmpty() && aoaVar.getParentActivity() != null) {
                    int size = i0.size();
                    CharSequence[] charSequenceArr = new CharSequence[size];
                    for (int i = 0; i < size; i++) {
                        s8d f = zhf.h(((Integer) i0.get(i)).intValue()).f();
                        charSequenceArr[i] = f != null ? iif.r(f) : "";
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(aoaVar.getParentActivity());
                    String M0 = rf6.M0(2131744822, null);
                    bf bfVar = alertDialog$Builder.a;
                    bfVar.V = M0;
                    alertDialog$Builder.e(charSequenceArr, new cj((Object) aoaVar, i0, (byte) 14));
                    aoaVar.showDialog(bfVar);
                    break;
                }
                break;
            case 3:
                if (aoaVar.getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(aoaVar.getParentActivity());
                    String M02 = rf6.M0(2131748349, null);
                    bf bfVar2 = alertDialog$Builder2.a;
                    bfVar2.V = M02;
                    bfVar2.X = rf6.M0(2131754035, null);
                    alertDialog$Builder2.j(rf6.M0(2131748349, null), new uv9(aoaVar, (byte) 12));
                    alertDialog$Builder2.g(rf6.M0(2131752532, null), null);
                    aoaVar.showDialog(bfVar2);
                    TextView textView = (TextView) bfVar2.d(-1);
                    if (textView != null) {
                        textView.setTextColor(ave.v0(null, ave.k7, false));
                        break;
                    }
                }
                break;
            default:
                aoaVar.h = false;
                k61 k61Var = aoaVar.d;
                if (k61Var != null) {
                    k61Var.setLoading(false);
                    break;
                }
                break;
        }
    }
}
