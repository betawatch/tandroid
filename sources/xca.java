// default package

import android.view.View;
import org.telegram.ui.Components.Switch;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class xca implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cz1 b;
    public final /* synthetic */ ykb c;
    public final /* synthetic */ jb1 d;

    public /* synthetic */ xca(jb1 jb1Var, cz1 cz1Var, ykb ykbVar, byte b) {
        this.a = b;
        this.d = jb1Var;
        this.b = cz1Var;
        this.c = ykbVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        jb1 jb1Var = this.d;
        ykb ykbVar = this.c;
        cz1 cz1Var = this.b;
        switch (b) {
            case 0:
                ((Switch) cz1Var.f).c(!r3.h, true);
                ykbVar.encrypted_requests_disabled = !r3.h;
                jb1Var.z0();
                break;
            default:
                ((Switch) cz1Var.f).c(!r3.h, true);
                ykbVar.call_requests_disabled = !r3.h;
                jb1Var.z0();
                break;
        }
    }
}
