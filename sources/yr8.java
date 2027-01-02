// default package

import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class yr8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w8d b;

    public /* synthetic */ yr8(w8d w8dVar, byte b) {
        this.a = b;
        this.b = w8dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        w8d w8dVar = this.b;
        switch (b) {
            case 0:
                RectF rectF = ProfileActivity.o7;
                pm.g("@" + hif.p(w8dVar));
                break;
            case 1:
                fo8.c1(new ArrayList(Arrays.asList(w8dVar)));
                break;
            case 2:
                fo8.c1(new ArrayList(Arrays.asList(w8dVar)));
                break;
            default:
                fo8.c1(new ArrayList(Arrays.asList(w8dVar)));
                break;
        }
    }
}
