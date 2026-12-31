// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class xbb extends mrf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ tcb c;

    public /* synthetic */ xbb(tcb tcbVar, Context context, byte b) {
        this.a = b;
        this.c = tcbVar;
        this.b = context;
    }

    @Override // mrf
    public final void b(View view, int i, int i2) {
        switch (this.a) {
            case 0:
                ((ncb) view).b(i2);
                break;
            default:
                ((ncb) view).b(i2);
                break;
        }
    }

    @Override // mrf
    public final View d(int i) {
        byte b = this.a;
        Context context = this.b;
        tcb tcbVar = this.c;
        switch (b) {
        }
        return new ncb(tcbVar, context);
    }

    @Override // mrf
    public final int e() {
        switch (this.a) {
            case 0:
                return 2;
            default:
                return 1;
        }
    }

    @Override // mrf
    public final int h(int i) {
        switch (this.a) {
            case 0:
                if (i == 0) {
                    return 0;
                }
                return this.c.F1;
            default:
                return 5;
        }
    }
}
