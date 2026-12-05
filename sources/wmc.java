// default package

import android.content.Context;
import java.nio.ByteBuffer;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class wmc extends ne3 {
    public final /* synthetic */ bnc d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wmc(bnc bncVar, Context context) {
        super(context);
        this.d = bncVar;
    }

    /* JADX WARN: Type inference failed for: r11v3, types: [float[], java.io.Serializable] */
    @Override // ne3
    public final ic3 b(Context context) {
        a40 a40Var = new a40(context, (byte) 2);
        at9 at9Var = new at9();
        at9Var.f = this.d;
        es4 es4Var = new es4();
        es4Var.d = new float[0];
        es4Var.e = (byte) 3;
        es4Var.c = new float[513];
        es4Var.a = new float[1024];
        es4Var.b = new float[1024];
        int[] iArr = new int[1024];
        es4Var.f = iArr;
        iArr[0] = 0;
        int i = 512;
        int i2 = 1;
        while (i2 < 1024) {
            for (int i3 = 0; i3 < i2; i3++) {
                int[] iArr2 = es4Var.f;
                iArr2[i3 + i2] = iArr2[i3] + i;
            }
            i2 <<= 1;
            i >>= 1;
        }
        es4Var.g = new float[1024];
        es4Var.h = new float[1024];
        for (int i4 = 0; i4 < 1024; i4++) {
            double d = (-3.1415927f) / i4;
            es4Var.g[i4] = (float) Math.sin(d);
            es4Var.h[i4] = (float) Math.cos(d);
        }
        at9Var.c = es4Var;
        at9Var.d = new float[1024];
        at9Var.a = 0;
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(TLObject.FLAG_13);
        at9Var.e = allocateDirect;
        allocateDirect.position(0);
        a40Var.d = new z17(new n30[]{new krb(at9Var)});
        return a40Var.b();
    }
}
