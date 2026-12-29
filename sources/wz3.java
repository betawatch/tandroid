// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class wz3 extends ijf {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ w04 c;

    public wz3(w04 w04Var, boolean z, Context context) {
        this.c = w04Var;
        this.a = z;
        this.b = context;
    }

    @Override // ijf
    public final void b(View view, int i, int i2) {
        g04 g04Var = (g04) view;
        if (this.a) {
            i = 1;
        }
        g04Var.a(i);
    }

    @Override // ijf
    public final View d(int i) {
        Context context = this.b;
        w04 w04Var = this.c;
        return i == 1 ? new f04(w04Var, context) : new l04(w04Var, context);
    }

    @Override // ijf
    public final int e() {
        return this.a ? 1 : 3;
    }

    @Override // ijf
    public final int h(int i) {
        return (i == 0 || i == 1) ? 0 : 1;
    }
}
