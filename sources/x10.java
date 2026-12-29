// default package

import android.content.Context;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class x10 implements ypb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;

    public /* synthetic */ x10(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    @Override // ypb
    public final Object get() {
        byte b = this.a;
        Context context = this.b;
        switch (b) {
            case 0:
                return k20.e(context);
            case 1:
                return new bf3(context, new ud3());
            case 2:
                return new if3(context);
            case 3:
                return new bf3(context, new ud3());
            case 4:
                return new hg3(context);
            default:
                return uc3.d(context);
        }
    }
}
