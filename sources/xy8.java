// default package

import android.content.Context;
import android.os.Process;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class xy8 {
    public final Context a;
    public final gtb b;
    public final int c;
    public final gtb d;
    public final gtb e;
    public boolean f;

    public xy8(Context context, iqc iqcVar) {
        context.getClass();
        iqcVar.getClass();
        this.a = context;
        final byte b = 0;
        this.b = new gtb(new yv4(this) { // from class: wy8
            public final /* synthetic */ xy8 b;

            {
                this.b = this;
            }

            @Override // yv4
            public final Object invoke() {
                byte b2 = b;
                xy8 xy8Var = this.b;
                switch (b2) {
                    case 0:
                        return ((zy8) xy8Var.e.getValue()).a;
                    default:
                        return t4.f(xy8Var.a);
                }
            }
        });
        this.c = Process.myPid();
        this.d = new gtb(new ps2(iqcVar, (byte) 2));
        final byte b2 = 1;
        this.e = new gtb(new yv4(this) { // from class: wy8
            public final /* synthetic */ xy8 b;

            {
                this.b = this;
            }

            @Override // yv4
            public final Object invoke() {
                byte b22 = b2;
                xy8 xy8Var = this.b;
                switch (b22) {
                    case 0:
                        return ((zy8) xy8Var.e.getValue()).a;
                    default:
                        return t4.f(xy8Var.a);
                }
            }
        });
    }

    public final String a() {
        return (String) this.b.getValue();
    }

    public final Map b(Map map) {
        gtb gtbVar = this.d;
        if (map == null) {
            Map singletonMap = Collections.singletonMap(a(), new vy8(Process.myPid(), (String) gtbVar.getValue()));
            singletonMap.getClass();
            return singletonMap;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.put(a(), new vy8(Process.myPid(), (String) gtbVar.getValue()));
        int size = linkedHashMap.size();
        if (size == 0) {
            return x54.a;
        }
        if (size != 1) {
            return new LinkedHashMap(linkedHashMap);
        }
        Map.Entry entry = (Map.Entry) linkedHashMap.entrySet().iterator().next();
        Map singletonMap2 = Collections.singletonMap(entry.getKey(), entry.getValue());
        singletonMap2.getClass();
        return singletonMap2;
    }
}
