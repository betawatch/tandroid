// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class vqb extends h3d {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ urb c;

    public /* synthetic */ vqb(urb urbVar, Context context, byte b) {
        this.a = b;
        this.c = urbVar;
        this.b = context;
    }

    @Override // h3d
    public final void b(View view, int i, int i2) {
        switch (this.a) {
            case 0:
                ((prb) view).b(i2);
                break;
            default:
                ((prb) view).b(i2);
                break;
        }
    }

    @Override // h3d
    public final View d(int i) {
        byte b = this.a;
        Context context = this.b;
        urb urbVar = this.c;
        switch (b) {
        }
        return new prb(urbVar, context);
    }

    @Override // h3d
    public final int e() {
        switch (this.a) {
            case 0:
                return 2;
            default:
                return 1;
        }
    }

    @Override // h3d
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
