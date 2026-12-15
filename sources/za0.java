// default package

import java.util.HashMap;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class za0 {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e = new x1c();
    public Object f;
    public Object g;
    public Object h;
    public Object i;
    public Object j;

    public za0(o94 o94Var, j94 j94Var, pqb pqbVar, int i, int i2, int i3, int i4) {
        this.a = o94Var;
        this.c = j94Var;
        this.d = pqbVar;
        this.f = pqbVar.a(o94Var.t, new nr3(this, (byte) 2));
        this.g = new pnb(this, i);
        this.h = new qnb(this, i2);
        this.i = new rnb(this, i3);
        this.j = new snb(this, i4);
        j40 j40Var = new j40(this, (byte) 3);
        this.b = j40Var;
        o94Var.m.a(j40Var);
    }

    public final void a(String str, String str2) {
        HashMap hashMap = (HashMap) this.h;
        if (hashMap != null) {
            hashMap.put(str, str2);
        } else {
            irb.b("Property \"autoMetadata\" has not been set");
        }
    }

    public final ab0 b() {
        String str = ((String) this.a) == null ? " transportName" : "";
        if (((h64) this.e) == null) {
            str = str.concat(" encodedPayload");
        }
        if (((Long) this.f) == null) {
            str = str.concat(" eventMillis");
        }
        if (((Long) this.g) == null) {
            str = str.concat(" uptimeMillis");
        }
        if (((HashMap) this.h) == null) {
            str = str.concat(" autoMetadata");
        }
        if (str.isEmpty()) {
            return new ab0((String) this.a, (Integer) this.c, (h64) this.e, ((Long) this.f).longValue(), ((Long) this.g).longValue(), (HashMap) this.h, (Integer) this.d, (String) this.b, (byte[]) this.i, (byte[]) this.j);
        }
        irb.b("Missing required properties:".concat(str));
        return null;
    }
}
