// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class zq6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ long c;
    public final /* synthetic */ ih0 d;

    public /* synthetic */ zq6(ih0 ih0Var, boolean z, long j, byte b) {
        this.a = b;
        this.d = ih0Var;
        this.b = z;
        this.c = j;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, bvb bvbVar) {
        byte b = this.a;
        ih0 ih0Var = this.d;
        switch (b) {
            case 0:
                pm.h3(new k71((ut6) ih0Var, tLObject, this.b, this.c, (byte) 4));
                break;
            default:
                pm.h3(new k71((rd7) ih0Var, tLObject, this.b, this.c, (byte) 6));
                break;
        }
    }
}
