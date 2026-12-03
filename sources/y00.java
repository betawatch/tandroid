// default package

import android.content.Context;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class y00 implements ilb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;

    public /* synthetic */ y00(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    @Override // ilb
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
                return new lf3(context, new xgf((byte) 13));
            default:
                return kc3.d(context);
        }
    }
}
