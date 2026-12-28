// default package

import android.content.Context;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class x10 implements qnb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;

    public /* synthetic */ x10(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    @Override // qnb
    public final Object get() {
        byte b = this.a;
        Context context = this.b;
        switch (b) {
            case 0:
                return k20.e(context);
            case 1:
                return new af3(context, new td3());
            case 2:
                return new hf3(context);
            case 3:
                return new af3(context, new td3());
            case 4:
                return new gg3(context);
            default:
                return tc3.d(context);
        }
    }
}
