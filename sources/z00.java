// default package

import android.content.Context;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class z00 implements ilb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;

    public /* synthetic */ z00(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    @Override // ilb
    public final Object get() {
        byte b = this.a;
        Context context = this.b;
        switch (b) {
            case 0:
                return h10.e(context);
            case 1:
                return new je3(context, new dd3());
            case 2:
                return new oe3(context);
            case 3:
                return new je3(context, new dd3());
            case 4:
                return new mf3(context, new wgf((byte) 13));
            default:
                return lc3.d(context);
        }
    }
}
