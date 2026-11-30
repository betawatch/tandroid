// default package

import android.content.Context;
import java.nio.ByteBuffer;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class whc extends xc3 {
    public final /* synthetic */ bic d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public whc(bic bicVar, Context context) {
        super(context);
        this.d = bicVar;
    }

    /* JADX WARN: Type inference failed for: r11v3, types: [float[], java.io.Serializable] */
    @Override // xc3
    public final sa3 b(Context context) {
        c30 c30Var = new c30(context, (byte) 2);
        to9 to9Var = new to9();
        to9Var.f = this.d;
        aq4 aq4Var = new aq4();
        aq4Var.e = new float[0];
        aq4Var.b = (byte) 3;
        aq4Var.d = new float[513];
        aq4Var.a = new float[1024];
        aq4Var.c = new float[1024];
        int[] iArr = new int[1024];
        aq4Var.h = iArr;
        iArr[0] = 0;
        int i = 512;
        int i2 = 1;
        while (i2 < 1024) {
            for (int i3 = 0; i3 < i2; i3++) {
                int[] iArr2 = (int[]) aq4Var.h;
                iArr2[i3 + i2] = iArr2[i3] + i;
            }
            i2 <<= 1;
            i >>= 1;
        }
        aq4Var.f = new float[1024];
        aq4Var.g = new float[1024];
        for (int i4 = 0; i4 < 1024; i4++) {
            double d = (-3.1415927f) / i4;
            ((float[]) aq4Var.f)[i4] = (float) Math.sin(d);
            ((float[]) aq4Var.g)[i4] = (float) Math.cos(d);
        }
        to9Var.c = aq4Var;
        to9Var.d = new float[1024];
        to9Var.a = 0;
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(TLObject.FLAG_13);
        to9Var.e = allocateDirect;
        allocateDirect.position(0);
        c30Var.d = new vy6(new p20[]{new pmb(to9Var)});
        return c30Var.b();
    }
}
