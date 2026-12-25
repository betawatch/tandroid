// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class xh7 extends g4d {
    public final /* synthetic */ Context a;
    public final /* synthetic */ si7 b;

    public xh7(si7 si7Var, Context context) {
        this.b = si7Var;
        this.a = context;
    }

    @Override // g4d
    public final View d(int i) {
        return new mi7(this.b, this.a, i);
    }

    @Override // g4d
    public final int e() {
        return this.b.e.a.size();
    }

    @Override // g4d
    public final int h(int i) {
        return ((pi7) this.b.e.a.get(i)).a;
    }
}
