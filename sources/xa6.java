// default package

import android.graphics.Typeface;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class xa6 {
    public int a;
    public long b;
    public int c;
    public long d;
    public int e;
    public ArrayList f;

    public final float a() {
        int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        int i = currentTime;
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            wa6 wa6Var = (wa6) obj;
            if (wa6Var.g > 0) {
                i = Math.min(i, wa6Var.d);
                i2 = Math.max(i2, czh.b(this.a, (int) wa6Var.g, 0) + wa6Var.d);
            }
        }
        Typeface typeface = pm.a;
        return (currentTime - i2) / (i - i2);
    }

    public final int b() {
        int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            wa6 wa6Var = (wa6) obj;
            long j = wa6Var.g;
            if (j > 0 && currentTime - wa6Var.d <= czh.b(this.a, (int) j, 0)) {
                i += (int) wa6Var.g;
            }
        }
        this.d = Math.max(this.d, i);
        return i;
    }

    public final void c() {
        int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            wa6 wa6Var = (wa6) obj;
            if (wa6Var.g > 0) {
                currentTime = Math.min(currentTime, wa6Var.d);
            }
        }
        this.c = currentTime;
    }
}
