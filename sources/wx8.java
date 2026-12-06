// default package

import android.content.Context;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class wx8 extends ata {
    public final /* synthetic */ ProfileActivity Q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wx8(ProfileActivity profileActivity, Context context, nvb nvbVar) {
        super(context, nvbVar);
        this.Q0 = profileActivity;
    }

    @Override // ata, wa4
    public final void q(int i, float f, float f2, xa4 xa4Var) {
        super.q(i, f, f2, xa4Var);
        RectF rectF = ProfileActivity.s7;
        this.Q0.c4();
    }
}
