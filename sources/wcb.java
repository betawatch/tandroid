// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class wcb extends mmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ udb c;

    public /* synthetic */ wcb(udb udbVar, Context context, byte b) {
        this.a = b;
        this.c = udbVar;
        this.b = context;
    }

    @Override // mmc
    public final void b(View view, int i, int i2) {
        switch (this.a) {
            case 0:
                ((pdb) view).b(i2);
                break;
            default:
                ((pdb) view).b(i2);
                break;
        }
    }

    @Override // mmc
    public final View d(int i) {
        byte b = this.a;
        Context context = this.b;
        udb udbVar = this.c;
        switch (b) {
        }
        return new pdb(udbVar, context);
    }

    @Override // mmc
    public final int e() {
        switch (this.a) {
            case 0:
                return 2;
            default:
                return 1;
        }
    }

    @Override // mmc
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
