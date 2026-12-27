// default package

import android.content.Context;
import java.nio.ByteBuffer;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class xje extends ai3 {
    public final /* synthetic */ cke d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xje(cke ckeVar, Context context) {
        super(context);
        this.d = ckeVar;
    }

    /* JADX WARN: Type inference failed for: r11v3, types: [float[], java.io.Serializable] */
    @Override // ai3
    public final nf3 d(Context context) {
        s50 s50Var = new s50(context, (byte) 2);
        r2a r2aVar = new r2a();
        r2aVar.f = this.d;
        tx4 tx4Var = new tx4();
        tx4Var.d = new float[0];
        tx4Var.e = (byte) 3;
        tx4Var.c = new float[513];
        tx4Var.a = new float[1024];
        tx4Var.b = new float[1024];
        int[] iArr = new int[1024];
        tx4Var.f = iArr;
        iArr[0] = 0;
        int i = 512;
        int i2 = 1;
        while (i2 < 1024) {
            for (int i3 = 0; i3 < i2; i3++) {
                int[] iArr2 = tx4Var.f;
                iArr2[i3 + i2] = iArr2[i3] + i;
            }
            i2 <<= 1;
            i >>= 1;
        }
        tx4Var.g = new float[1024];
        tx4Var.h = new float[1024];
        for (int i4 = 0; i4 < 1024; i4++) {
            double d = (-3.1415927f) / i4;
            tx4Var.g[i4] = (float) Math.sin(d);
            tx4Var.h[i4] = (float) Math.cos(d);
        }
        r2aVar.c = tx4Var;
        r2aVar.d = new float[1024];
        r2aVar.a = 0;
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(TLObject.FLAG_13);
        r2aVar.e = allocateDirect;
        allocateDirect.position(0);
        s50Var.d = new s63(new f50[]{new kl1(r2aVar)});
        return s50Var.b();
    }
}
