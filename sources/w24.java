// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class w24 extends ine {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ x34 c;

    public w24(x34 x34Var, boolean z, Context context) {
        this.c = x34Var;
        this.a = z;
        this.b = context;
    }

    @Override // ine
    public final void b(View view, int i, int i2) {
        h34 h34Var = (h34) view;
        if (this.a) {
            i = 1;
        }
        h34Var.a(i);
    }

    @Override // ine
    public final View d(int i) {
        Context context = this.b;
        x34 x34Var = this.c;
        return i == 1 ? new g34(x34Var, context) : new m34(x34Var, context);
    }

    @Override // ine
    public final int e() {
        return this.a ? 1 : 3;
    }

    @Override // ine
    public final int h(int i) {
        return (i == 0 || i == 1) ? 0 : 1;
    }
}
