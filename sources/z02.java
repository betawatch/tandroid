// default package

import android.content.Context;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class z02 extends ez1 {
    public final /* synthetic */ s12 z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z02(s12 s12Var, kqb kqbVar, Context context) {
        super(R.drawable.send_plane_24, kqbVar, context, false);
        this.z0 = s12Var;
    }

    @Override // ez1
    public final boolean b() {
        return false;
    }

    @Override // ez1
    public final boolean c() {
        return !this.z0.R2;
    }

    @Override // ez1
    public final int getFillColor() {
        return pqb.v0(pqb.S5, this.z0.J0);
    }
}
