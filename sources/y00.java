// default package

import android.content.Context;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
