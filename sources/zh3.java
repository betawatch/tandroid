// default package

import android.os.Bundle;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class zh3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bk3 b;

    public /* synthetic */ zh3(bk3 bk3Var, byte b) {
        this.a = b;
        this.b = bk3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i2;
        byte b = this.a;
        bk3 bk3Var = this.b;
        switch (b) {
            case 0:
                jl3 jl3Var = bk3Var.S0;
                if (!jl3Var.P || !jl3Var.C3().H()) {
                    jl3Var.Z4(true, true);
                    break;
                } else {
                    jl3Var.I0.h();
                    break;
                }
                break;
            case 1:
                bk3Var.S0.I0.j(0L);
                break;
            case 2:
                Bundle bundle = new Bundle();
                jl3 jl3Var2 = bk3Var.S0;
                i = ((e) jl3Var2).currentAccount;
                bundle.putLong("dialog_id", zhf.h(i).e());
                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                bundle.putInt("start_from", 9);
                jl3Var2.presentFragment(new jq6(bundle, null));
                break;
            default:
                Bundle bundle2 = new Bundle();
                jl3 jl3Var3 = bk3Var.S0;
                i2 = ((e) jl3Var3).currentAccount;
                bundle2.putLong("dialog_id", zhf.h(i2).e());
                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                jl3Var3.presentFragment(new jq6(bundle2, null));
                break;
        }
    }
}
