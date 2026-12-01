// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class zdb extends pnc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ yeb c;

    public /* synthetic */ zdb(yeb yebVar, Context context, byte b) {
        this.a = b;
        this.c = yebVar;
        this.b = context;
    }

    @Override // pnc
    public final void b(View view, int i, int i2) {
        switch (this.a) {
            case 0:
                ((teb) view).b(i2);
                break;
            default:
                ((teb) view).b(i2);
                break;
        }
    }

    @Override // pnc
    public final View d(int i) {
        byte b = this.a;
        Context context = this.b;
        yeb yebVar = this.c;
        switch (b) {
        }
        return new teb(yebVar, context);
    }

    @Override // pnc
    public final int e() {
        switch (this.a) {
            case 0:
                return 2;
            default:
                return 1;
        }
    }

    @Override // pnc
    public final int h(int i) {
        switch (this.a) {
            case 0:
                if (i == 0) {
                    return 0;
                }
                return this.c.C1;
            default:
                return 5;
        }
    }
}
