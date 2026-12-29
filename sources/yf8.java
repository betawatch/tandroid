// default package

import android.content.Context;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class yf8 extends yib {
    public final /* synthetic */ lmb L;
    public final /* synthetic */ tg8 M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yf8(tg8 tg8Var, Context context, ag8 ag8Var, y73 y73Var, lmb lmbVar) {
        super(context, ag8Var, y73Var);
        this.M = tg8Var;
        this.L = lmbVar;
    }

    @Override // yib
    public final void b(boolean z) {
        pg8 pg8Var = this.M.u1;
        if (pg8Var != null) {
            lmb lmbVar = ((cmb) pg8Var).d;
            lmbVar.l1 = z;
            lmbVar.U();
        }
    }

    @Override // yib
    public final Bitmap getPlayingBitmap() {
        return this.M.getPlayingBitmap();
    }
}
