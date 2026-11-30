// default package

import android.content.Context;
import android.os.Process;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class yr8 {
    public final Context a;
    public final qkb b;
    public final int c;
    public final qkb d;
    public final qkb e;
    public boolean f;

    public yr8(Context context, tgc tgcVar) {
        context.getClass();
        tgcVar.getClass();
        this.a = context;
        final byte b = 0;
        this.b = new qkb(new us4(this) { // from class: xr8
            public final /* synthetic */ yr8 b;

            {
                this.b = this;
            }

            @Override // us4
            public final Object invoke() {
                byte b2 = b;
                yr8 yr8Var = this.b;
                switch (b2) {
                    case 0:
                        return ((as8) yr8Var.e.getValue()).a;
                    default:
                        return t4.f(yr8Var.a);
                }
            }
        });
        this.c = Process.myPid();
        this.d = new qkb(new qq2(tgcVar, (byte) 2));
        final byte b2 = 1;
        this.e = new qkb(new us4(this) { // from class: xr8
            public final /* synthetic */ yr8 b;

            {
                this.b = this;
            }

            @Override // us4
            public final Object invoke() {
                byte b22 = b2;
                yr8 yr8Var = this.b;
                switch (b22) {
                    case 0:
                        return ((as8) yr8Var.e.getValue()).a;
                    default:
                        return t4.f(yr8Var.a);
                }
            }
        });
    }

    public final String a() {
        return (String) this.b.getValue();
    }

    public final Map b(Map map) {
        qkb qkbVar = this.d;
        if (map == null) {
            Map singletonMap = Collections.singletonMap(a(), new wr8(Process.myPid(), (String) qkbVar.getValue()));
            singletonMap.getClass();
            return singletonMap;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.put(a(), new wr8(Process.myPid(), (String) qkbVar.getValue()));
        int size = linkedHashMap.size();
        if (size == 0) {
            return k34.a;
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
