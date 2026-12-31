// default package

import android.content.Context;
import java.nio.ByteBuffer;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class wnf extends qd3 {
    public final /* synthetic */ bof d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wnf(bof bofVar, Context context) {
        super(context);
        this.d = bofVar;
    }

    /* JADX WARN: Type inference failed for: r11v3, types: [float[], java.io.Serializable] */
    @Override // qd3
    public final db3 d(Context context) {
        y40 y40Var = new y40(context, (byte) 2);
        dq9 dq9Var = new dq9();
        dq9Var.f = this.d;
        ir4 ir4Var = new ir4();
        ir4Var.d = new float[0];
        ir4Var.e = (byte) 3;
        ir4Var.c = new float[513];
        ir4Var.a = new float[1024];
        ir4Var.b = new float[1024];
        int[] iArr = new int[1024];
        ir4Var.f = iArr;
        iArr[0] = 0;
        int i = 512;
        int i2 = 1;
        while (i2 < 1024) {
            for (int i3 = 0; i3 < i2; i3++) {
                int[] iArr2 = ir4Var.f;
                iArr2[i3 + i2] = iArr2[i3] + i;
            }
            i2 <<= 1;
            i >>= 1;
        }
        ir4Var.g = new float[1024];
        ir4Var.h = new float[1024];
        for (int i4 = 0; i4 < 1024; i4++) {
            double d = (-3.1415927f) / i4;
            ir4Var.g[i4] = (float) Math.sin(d);
            ir4Var.h[i4] = (float) Math.cos(d);
        }
        dq9Var.c = ir4Var;
        dq9Var.d = new float[1024];
        dq9Var.a = 0;
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(TLObject.FLAG_13);
        dq9Var.e = allocateDirect;
        allocateDirect.position(0);
        y40Var.d = new oh2(new l40[]{new kj1(dq9Var)});
        return y40Var.b();
    }
}
