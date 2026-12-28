// default package

import android.content.Context;
import android.os.Process;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ww8 {
    public final Context a;
    public final yob b;
    public final int c;
    public final yob d;
    public final yob e;
    public boolean f;

    public ww8(Context context, j8f j8fVar) {
        context.getClass();
        j8fVar.getClass();
        this.a = context;
        final byte b = 0;
        this.b = new yob(new uw4(this) { // from class: vw8
            public final /* synthetic */ ww8 b;

            {
                this.b = this;
            }

            @Override // uw4
            public final Object invoke() {
                byte b2 = b;
                ww8 ww8Var = this.b;
                switch (b2) {
                    case 0:
                        return ((yw8) ww8Var.e.getValue()).a;
                    default:
                        return t4.g(ww8Var.a);
                }
            }
        });
        this.c = Process.myPid();
        this.d = new yob(new cs2(j8fVar, (byte) 2));
        final byte b2 = 1;
        this.e = new yob(new uw4(this) { // from class: vw8
            public final /* synthetic */ ww8 b;

            {
                this.b = this;
            }

            @Override // uw4
            public final Object invoke() {
                byte b22 = b2;
                ww8 ww8Var = this.b;
                switch (b22) {
                    case 0:
                        return ((yw8) ww8Var.e.getValue()).a;
                    default:
                        return t4.g(ww8Var.a);
                }
            }
        });
    }

    public final String a() {
        return (String) this.b.getValue();
    }

    public final Map b(Map map) {
        yob yobVar = this.d;
        if (map == null) {
            Map singletonMap = Collections.singletonMap(a(), new uw8(Process.myPid(), (String) yobVar.getValue()));
            singletonMap.getClass();
            return singletonMap;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.put(a(), new uw8(Process.myPid(), (String) yobVar.getValue()));
        int size = linkedHashMap.size();
        if (size == 0) {
            return d64.a;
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
