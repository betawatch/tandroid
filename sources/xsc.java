// default package

import android.content.Context;
import java.nio.ByteBuffer;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class xsc extends gf3 {
    public final /* synthetic */ ctc d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xsc(ctc ctcVar, Context context) {
        super(context);
        this.d = ctcVar;
    }

    /* JADX WARN: Type inference failed for: r11v3, types: [float[], java.io.Serializable] */
    @Override // gf3
    public final zc3 b(Context context) {
        k40 k40Var = new k40(context, (byte) 2);
        ex9 ex9Var = new ex9();
        ex9Var.f = this.d;
        at4 at4Var = new at4();
        at4Var.d = new float[0];
        at4Var.e = (byte) 3;
        at4Var.c = new float[513];
        at4Var.a = new float[1024];
        at4Var.b = new float[1024];
        int[] iArr = new int[1024];
        at4Var.f = iArr;
        iArr[0] = 0;
        int i = 512;
        int i2 = 1;
        while (i2 < 1024) {
            for (int i3 = 0; i3 < i2; i3++) {
                int[] iArr2 = at4Var.f;
                iArr2[i3 + i2] = iArr2[i3] + i;
            }
            i2 <<= 1;
            i >>= 1;
        }
        at4Var.g = new float[1024];
        at4Var.h = new float[1024];
        for (int i4 = 0; i4 < 1024; i4++) {
            double d = (-3.1415927f) / i4;
            at4Var.g[i4] = (float) Math.sin(d);
            at4Var.h[i4] = (float) Math.cos(d);
        }
        ex9Var.c = at4Var;
        ex9Var.d = new float[1024];
        ex9Var.a = 0;
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(TLObject.FLAG_13);
        ex9Var.e = allocateDirect;
        allocateDirect.position(0);
        k40Var.d = new b57(new w30[]{new owb(ex9Var)});
        return k40Var.b();
    }
}
