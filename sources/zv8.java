// default package

import android.content.Context;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class zv8 extends poa {
    public final /* synthetic */ ProfileActivity T0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zv8(ProfileActivity profileActivity, Context context, wue wueVar) {
        super(context, wueVar);
        this.T0 = profileActivity;
    }

    @Override // poa, ka4
    public final void Q(int i, float f, float f2, la4 la4Var) {
        super.Q(i, f, f2, la4Var);
        RectF rectF = ProfileActivity.o7;
        this.T0.p4();
    }
}
