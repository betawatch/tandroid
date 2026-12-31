// default package

import android.content.Context;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class w02 extends bz1 {
    public final /* synthetic */ s12 C0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w02(s12 s12Var, wue wueVar, Context context) {
        super(R.drawable.send_plane_24, wueVar, context, false);
        this.C0 = s12Var;
    }

    @Override // bz1
    public final boolean b() {
        return false;
    }

    @Override // bz1
    public final boolean e() {
        return !this.C0.g2;
    }

    @Override // bz1
    public final int getFillColor() {
        return ave.u0(ave.M5, this.C0.a);
    }
}
