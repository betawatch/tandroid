// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class x32 extends m96 {
    public final /* synthetic */ ds0 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x32(ds0 ds0Var, Context context) {
        super(context);
        this.r = ds0Var;
    }

    @Override // m96
    public final int k(int i, View view) {
        return to9.f(7.0f, ((z32) this.r.R).J.getPaddingTop(), super.k(i, view));
    }

    @Override // m96
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
