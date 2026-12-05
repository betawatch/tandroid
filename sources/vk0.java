// default package

import android.content.Context;
import android.graphics.Point;
import java.io.IOException;
import java.nio.ByteBuffer;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class vk0 extends ata {
    public final Context r;
    public final int s;

    public vk0(Context context) {
        super(new rb3[1], new tk0[1]);
        this.r = context;
        this.s = -1;
    }

    @Override // ata
    public final tb3 g() {
        return new tk0(this);
    }

    @Override // mb3
    public final String getName() {
        return "BitmapFactoryImageDecoder";
    }

    @Override // ata
    public final pb3 i(rb3 rb3Var, tb3 tb3Var, boolean z) {
        tk0 tk0Var = (tk0) tb3Var;
        ByteBuffer byteBuffer = rb3Var.c;
        byteBuffer.getClass();
        q4f.p(byteBuffer.hasArray());
        q4f.f(byteBuffer.arrayOffset() == 0);
        try {
            int i = this.s;
            if (i == -1) {
                Context context = this.r;
                if (context != null) {
                    Point y = wjc.y(context);
                    int i2 = y.x;
                    int i3 = y.y;
                    mr4 mr4Var = rb3Var.a;
                    if (mr4Var != null) {
                        int i4 = mr4Var.V;
                        if (i4 != -1) {
                            i2 *= i4;
                        }
                        int i5 = mr4Var.W;
                        if (i5 != -1) {
                            i3 *= i5;
                        }
                    }
                    i = (Math.max(i2, i3) << 1) - 1;
                } else {
                    i = TLObject.FLAG_12;
                }
            }
            tk0Var.a = vy.h(byteBuffer.remaining(), i, byteBuffer.array());
            tk0Var.timeUs = rb3Var.e;
            return null;
        } catch (o48 e) {
            return new hq5("Could not decode image data with BitmapFactory.", e);
        } catch (IOException e2) {
            return new hq5(e2);
        }
    }
}
