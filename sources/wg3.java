// default package

import android.os.Bundle;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class wg3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xi3 b;

    public /* synthetic */ wg3(xi3 xi3Var, byte b) {
        this.a = b;
        this.b = xi3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i2;
        byte b = this.a;
        xi3 xi3Var = this.b;
        switch (b) {
            case 0:
                dk3 dk3Var = xi3Var.S0;
                if (!dk3Var.P || !dk3Var.C3().H()) {
                    dk3Var.Z4(true, true);
                    break;
                } else {
                    dk3Var.I0.h();
                    break;
                }
                break;
            case 1:
                xi3Var.S0.I0.j(0L);
                break;
            case 2:
                Bundle bundle = new Bundle();
                dk3 dk3Var2 = xi3Var.S0;
                i = ((e) dk3Var2).currentAccount;
                bundle.putLong("dialog_id", yhf.h(i).e());
                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                bundle.putInt("start_from", 9);
                dk3Var2.presentFragment(new do6(bundle, null));
                break;
            default:
                Bundle bundle2 = new Bundle();
                dk3 dk3Var3 = xi3Var.S0;
                i2 = ((e) dk3Var3).currentAccount;
                bundle2.putLong("dialog_id", yhf.h(i2).e());
                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                dk3Var3.presentFragment(new do6(bundle2, null));
                break;
        }
    }
}
