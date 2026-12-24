// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class ysb extends r5d {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ wtb c;

    public /* synthetic */ ysb(wtb wtbVar, Context context, byte b) {
        this.a = b;
        this.c = wtbVar;
        this.b = context;
    }

    @Override // r5d
    public final void b(View view, int i, int i2) {
        switch (this.a) {
            case 0:
                ((rtb) view).b(i2);
                break;
            default:
                ((rtb) view).b(i2);
                break;
        }
    }

    @Override // r5d
    public final View d(int i) {
        byte b = this.a;
        Context context = this.b;
        wtb wtbVar = this.c;
        switch (b) {
        }
        return new rtb(wtbVar, context);
    }

    @Override // r5d
    public final int e() {
        switch (this.a) {
            case 0:
                return 2;
            default:
                return 1;
        }
    }

    @Override // r5d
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
