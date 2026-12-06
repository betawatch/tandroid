// default package

import android.content.Context;
import android.view.ViewGroup;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class v71 extends s71 {
    public final /* synthetic */ d81 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v71(d81 d81Var, Context context) {
        super(context);
        this.d = d81Var;
        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = ul.M(5.0f);
        this.a.setOnClickListener(new k1(this, (byte) 27));
    }
}
