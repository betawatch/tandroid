// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class zrb extends g4d {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ ysb c;

    public /* synthetic */ zrb(ysb ysbVar, Context context, byte b) {
        this.a = b;
        this.c = ysbVar;
        this.b = context;
    }

    @Override // g4d
    public final void b(View view, int i, int i2) {
        switch (this.a) {
            case 0:
                ((ssb) view).b(i2);
                break;
            default:
                ((ssb) view).b(i2);
                break;
        }
    }

    @Override // g4d
    public final View d(int i) {
        byte b = this.a;
        Context context = this.b;
        ysb ysbVar = this.c;
        switch (b) {
        }
        return new ssb(ysbVar, context);
    }

    @Override // g4d
    public final int e() {
        switch (this.a) {
            case 0:
                return 2;
            default:
                return 1;
        }
    }

    @Override // g4d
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
