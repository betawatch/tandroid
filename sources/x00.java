// default package

import android.content.Context;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class x00 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ ule c;
    public final /* synthetic */ TL_stars.StarGift d;

    public /* synthetic */ x00(Context context, ule uleVar, TL_stars.StarGift starGift, byte b) {
        this.a = b;
        this.b = context;
        this.c = uleVar;
        this.d = starGift;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                e10.X0(this.c, this.b, this.d);
                break;
            default:
                e10.X0(this.c, this.b, this.d);
                break;
        }
    }
}
