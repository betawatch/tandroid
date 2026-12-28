// default package

import android.content.Context;
import java.nio.ByteBuffer;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class xbf extends hf3 {
    public final /* synthetic */ ccf d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xbf(ccf ccfVar, Context context) {
        super(context);
        this.d = ccfVar;
    }

    /* JADX WARN: Type inference failed for: r11v3, types: [float[], java.io.Serializable] */
    @Override // hf3
    public final rc3 d(Context context) {
        d50 d50Var = new d50(context, (byte) 2);
        iu9 iu9Var = new iu9();
        iu9Var.f = this.d;
        vt4 vt4Var = new vt4();
        vt4Var.d = new float[0];
        vt4Var.e = (byte) 3;
        vt4Var.c = new float[513];
        vt4Var.a = new float[1024];
        vt4Var.b = new float[1024];
        int[] iArr = new int[1024];
        vt4Var.f = iArr;
        iArr[0] = 0;
        int i = 512;
        int i2 = 1;
        while (i2 < 1024) {
            for (int i3 = 0; i3 < i2; i3++) {
                int[] iArr2 = vt4Var.f;
                iArr2[i3 + i2] = iArr2[i3] + i;
            }
            i2 <<= 1;
            i >>= 1;
        }
        vt4Var.g = new float[1024];
        vt4Var.h = new float[1024];
        for (int i4 = 0; i4 < 1024; i4++) {
            double d = (-3.1415927f) / i4;
            vt4Var.g[i4] = (float) Math.sin(d);
            vt4Var.h[i4] = (float) Math.cos(d);
        }
        iu9Var.c = vt4Var;
        iu9Var.d = new float[1024];
        iu9Var.a = 0;
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(TLObject.FLAG_13);
        iu9Var.e = allocateDirect;
        allocateDirect.position(0);
        d50Var.d = new bl2(new q40[]{new ak1(iu9Var)});
        return d50Var.b();
    }
}
