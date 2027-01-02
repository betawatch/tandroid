// default package

import android.content.Context;
import java.nio.ByteBuffer;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class vnf extends mc3 {
    public final /* synthetic */ aof d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vnf(aof aofVar, Context context) {
        super(context);
        this.d = aofVar;
    }

    /* JADX WARN: Type inference failed for: r11v3, types: [float[], java.io.Serializable] */
    @Override // mc3
    public final y93 d(Context context) {
        x40 x40Var = new x40(context, (byte) 2);
        xl9 xl9Var = new xl9();
        xl9Var.f = this.d;
        op4 op4Var = new op4();
        op4Var.d = new float[0];
        op4Var.e = (byte) 3;
        op4Var.c = new float[513];
        op4Var.a = new float[1024];
        op4Var.b = new float[1024];
        int[] iArr = new int[1024];
        op4Var.f = iArr;
        iArr[0] = 0;
        int i = 512;
        int i2 = 1;
        while (i2 < 1024) {
            for (int i3 = 0; i3 < i2; i3++) {
                int[] iArr2 = op4Var.f;
                iArr2[i3 + i2] = iArr2[i3] + i;
            }
            i2 <<= 1;
            i >>= 1;
        }
        op4Var.g = new float[1024];
        op4Var.h = new float[1024];
        for (int i4 = 0; i4 < 1024; i4++) {
            double d = (-3.1415927f) / i4;
            op4Var.g[i4] = (float) Math.sin(d);
            op4Var.h[i4] = (float) Math.cos(d);
        }
        xl9Var.c = op4Var;
        xl9Var.d = new float[1024];
        xl9Var.a = 0;
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(TLObject.FLAG_13);
        xl9Var.e = allocateDirect;
        allocateDirect.position(0);
        x40Var.d = new qg2(new k40[]{new dj1(xl9Var)});
        return x40Var.b();
    }
}
