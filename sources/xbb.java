// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class xbb extends plc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ wcb c;

    public /* synthetic */ xbb(wcb wcbVar, Context context, byte b) {
        this.a = b;
        this.c = wcbVar;
        this.b = context;
    }

    @Override // plc
    public final void b(View view, int i, int i2) {
        switch (this.a) {
            case 0:
                ((rcb) view).b(i2);
                break;
            default:
                ((rcb) view).b(i2);
                break;
        }
    }

    @Override // plc
    public final View d(int i) {
        byte b = this.a;
        Context context = this.b;
        wcb wcbVar = this.c;
        switch (b) {
        }
        return new rcb(wcbVar, context);
    }

    @Override // plc
    public final int e() {
        switch (this.a) {
            case 0:
                return 2;
            default:
                return 1;
        }
    }

    @Override // plc
    public final int h(int i) {
        switch (this.a) {
            case 0:
                if (i == 0) {
                    return 0;
                }
                return this.c.G1;
            default:
                return 5;
        }
    }
}
