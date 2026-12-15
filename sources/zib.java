// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class zib extends vsc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ yjb c;

    public /* synthetic */ zib(yjb yjbVar, Context context, byte b) {
        this.a = b;
        this.c = yjbVar;
        this.b = context;
    }

    @Override // vsc
    public final void b(View view, int i, int i2) {
        switch (this.a) {
            case 0:
                ((sjb) view).b(i2);
                break;
            default:
                ((sjb) view).b(i2);
                break;
        }
    }

    @Override // vsc
    public final View d(int i) {
        byte b = this.a;
        Context context = this.b;
        yjb yjbVar = this.c;
        switch (b) {
        }
        return new sjb(yjbVar, context);
    }

    @Override // vsc
    public final int e() {
        switch (this.a) {
            case 0:
                return 2;
            default:
                return 1;
        }
    }

    @Override // vsc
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
