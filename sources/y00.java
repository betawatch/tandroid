// default package

import android.content.Context;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class y00 implements hlb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;

    public /* synthetic */ y00(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    @Override // hlb
    public final Object get() {
        byte b = this.a;
        Context context = this.b;
        switch (b) {
            case 0:
                return g10.e(context);
            case 1:
                return new ie3(context, new cd3());
            case 2:
                return new ne3(context);
            case 3:
                return new ie3(context, new cd3());
            case 4:
                return new lf3(context, new wgf((byte) 13));
            default:
                return kc3.d(context);
        }
    }
}
