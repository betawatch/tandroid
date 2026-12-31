// default package

import android.content.Context;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.media.metrics.LogSessionId;
import android.os.Build;
import java.util.concurrent.Executors;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class va3 {
    public final Context a;
    public final wk0 b;
    public final v73 c;
    public final LogSessionId d;
    public nw3 e;
    public q74 f;

    public va3(Context context, wk0 wk0Var, LogSessionId logSessionId) {
        BitmapFactory.Options options;
        this.a = context.getApplicationContext();
        this.b = wk0Var;
        this.d = logSessionId;
        if (Build.VERSION.SDK_INT >= 26) {
            options = new BitmapFactory.Options();
            options.inPreferredColorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
        } else {
            options = null;
        }
        nti ntiVar = new nti(context);
        ntiVar.c = j4i.a(Executors.newSingleThreadExecutor());
        ntiVar.d = options;
        ntiVar.a = TLObject.FLAG_12;
        this.c = new v73(ntiVar);
    }
}
