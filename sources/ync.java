// default package

import android.content.Context;
import java.nio.ByteBuffer;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ync extends ye3 {
    public final /* synthetic */ doc d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ync(doc docVar, Context context) {
        super(context);
        this.d = docVar;
    }

    /* JADX WARN: Type inference failed for: r11v3, types: [float[], java.io.Serializable] */
    @Override // ye3
    public final sc3 b(Context context) {
        k40 k40Var = new k40(context, (byte) 2);
        gu9 gu9Var = new gu9();
        gu9Var.f = this.d;
        ms4 ms4Var = new ms4();
        ms4Var.d = new float[0];
        ms4Var.e = (byte) 3;
        ms4Var.c = new float[513];
        ms4Var.a = new float[1024];
        ms4Var.b = new float[1024];
        int[] iArr = new int[1024];
        ms4Var.f = iArr;
        iArr[0] = 0;
        int i = 512;
        int i2 = 1;
        while (i2 < 1024) {
            for (int i3 = 0; i3 < i2; i3++) {
                int[] iArr2 = ms4Var.f;
                iArr2[i3 + i2] = iArr2[i3] + i;
            }
            i2 <<= 1;
            i >>= 1;
        }
        ms4Var.g = new float[1024];
        ms4Var.h = new float[1024];
        for (int i4 = 0; i4 < 1024; i4++) {
            double d = (-3.1415927f) / i4;
            ms4Var.g[i4] = (float) Math.sin(d);
            ms4Var.h[i4] = (float) Math.cos(d);
        }
        gu9Var.c = ms4Var;
        gu9Var.d = new float[1024];
        gu9Var.a = 0;
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(TLObject.FLAG_13);
        gu9Var.e = allocateDirect;
        allocateDirect.position(0);
        k40Var.d = new j37(new x30[]{new msb(gu9Var)});
        return k40Var.b();
    }
}
