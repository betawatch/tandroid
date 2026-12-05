// default package

import android.content.Context;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class z00 implements vmb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;

    public /* synthetic */ z00(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    @Override // vmb
    public final Object get() {
        byte b = this.a;
        Context context = this.b;
        switch (b) {
            case 0:
                return h10.e(context);
            case 1:
                return new ie3(context, new cd3());
            case 2:
                return new ne3(context);
            case 3:
                return new ie3(context, new cd3());
            case 4:
                return new lf3(context, new lif((byte) 13));
            default:
                return kc3.d(context);
        }
    }
}
