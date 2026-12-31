// default package

import android.content.Context;
import androidx.media3.effect.SingleInputVideoGraph$Factory;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class wm7 implements bnf {
    public final /* synthetic */ byte a;
    public final rmf b;

    public wm7() {
        this.a = (byte) 1;
        this.b = new fl8();
    }

    @Override // bnf
    public final dnf a(Context context, jm2 jm2Var, cnf cnfVar, Executor executor, long j, boolean z) {
        byte b = this.a;
        rmf rmfVar = this.b;
        switch (b) {
            case 0:
                return new xm7(context, (ef3) rmfVar, jm2Var, cnfVar, executor, z);
            default:
                try {
                    return ((bnf) SingleInputVideoGraph$Factory.class.getConstructor(rmf.class).newInstance((fl8) rmfVar)).a(context, jm2Var, cnfVar, executor, j, z);
                } catch (Exception e) {
                    qba.p(e);
                    return null;
                }
        }
    }

    public wm7(ef3 ef3Var) {
        this.a = (byte) 0;
        this.b = ef3Var;
    }
}
