// default package

import android.content.Context;
import android.view.ViewGroup;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class y71 extends v71 {
    public final /* synthetic */ h81 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y71(h81 h81Var, Context context) {
        super(context);
        this.d = h81Var;
        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = pm.M(5.0f);
        this.a.setOnClickListener(new j1(this, (byte) 29));
    }
}
