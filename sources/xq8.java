// default package

import android.content.Context;
import android.os.Process;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class xq8 {
    public final Context a;
    public final tjb b;
    public final int c;
    public final tjb d;
    public final tjb e;
    public boolean f;

    public xq8(Context context, xfc xfcVar) {
        context.getClass();
        xfcVar.getClass();
        this.a = context;
        final byte b = 0;
        this.b = new tjb(new us4(this) { // from class: wq8
            public final /* synthetic */ xq8 b;

            {
                this.b = this;
            }

            @Override // us4
            public final Object invoke() {
                byte b2 = b;
                xq8 xq8Var = this.b;
                switch (b2) {
                    case 0:
                        return ((zq8) xq8Var.e.getValue()).a;
                    default:
                        return t4.f(xq8Var.a);
                }
            }
        });
        this.c = Process.myPid();
        this.d = new tjb(new mr2(xfcVar, (byte) 2));
        final byte b2 = 1;
        this.e = new tjb(new us4(this) { // from class: wq8
            public final /* synthetic */ xq8 b;

            {
                this.b = this;
            }

            @Override // us4
            public final Object invoke() {
                byte b22 = b2;
                xq8 xq8Var = this.b;
                switch (b22) {
                    case 0:
                        return ((zq8) xq8Var.e.getValue()).a;
                    default:
                        return t4.f(xq8Var.a);
                }
            }
        });
    }

    public final String a() {
        return (String) this.b.getValue();
    }

    public final Map b(Map map) {
        tjb tjbVar = this.d;
        if (map == null) {
            Map singletonMap = Collections.singletonMap(a(), new vq8(Process.myPid(), (String) tjbVar.getValue()));
            singletonMap.getClass();
            return singletonMap;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.put(a(), new vq8(Process.myPid(), (String) tjbVar.getValue()));
        int size = linkedHashMap.size();
        if (size == 0) {
            return d44.a;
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
