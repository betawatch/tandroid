// default package

import android.content.Context;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class y12 extends c02 {
    public final /* synthetic */ w22 z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y12(w22 w22Var, stb stbVar, Context context) {
        super(R.drawable.send_plane_24, stbVar, context, false);
        this.z0 = w22Var;
    }

    @Override // c02
    public final boolean b() {
        return false;
    }

    @Override // c02
    public final boolean c() {
        return !this.z0.d2;
    }

    @Override // c02
    public final int getFillColor() {
        return xtb.v0(xtb.S5, this.z0.a);
    }
}
