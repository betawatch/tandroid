// default package

import android.content.Context;
import java.nio.ByteBuffer;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class wzc extends gh3 {
    public final /* synthetic */ b0d d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wzc(b0d b0dVar, Context context) {
        super(context);
        this.d = b0dVar;
    }

    /* JADX WARN: Type inference failed for: r11v3, types: [float[], java.io.Serializable] */
    @Override // gh3
    public final te3 d(Context context) {
        u40 u40Var = new u40(context, (byte) 2);
        h2a h2aVar = new h2a();
        h2aVar.f = this.d;
        ww4 ww4Var = new ww4();
        ww4Var.d = new float[0];
        ww4Var.e = (byte) 3;
        ww4Var.c = new float[513];
        ww4Var.a = new float[1024];
        ww4Var.b = new float[1024];
        int[] iArr = new int[1024];
        ww4Var.f = iArr;
        iArr[0] = 0;
        int i = 512;
        int i2 = 1;
        while (i2 < 1024) {
            for (int i3 = 0; i3 < i2; i3++) {
                int[] iArr2 = ww4Var.f;
                iArr2[i3 + i2] = iArr2[i3] + i;
            }
            i2 <<= 1;
            i >>= 1;
        }
        ww4Var.g = new float[1024];
        ww4Var.h = new float[1024];
        for (int i4 = 0; i4 < 1024; i4++) {
            double d = (-3.1415927f) / i4;
            ww4Var.g[i4] = (float) Math.sin(d);
            ww4Var.h[i4] = (float) Math.cos(d);
        }
        h2aVar.c = ww4Var;
        h2aVar.d = new float[1024];
        h2aVar.a = 0;
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(TLObject.FLAG_13);
        h2aVar.e = allocateDirect;
        allocateDirect.position(0);
        u40Var.d = new re3(new g40[]{new sk1(h2aVar)});
        return u40Var.b();
    }
}
