// default package

import android.content.Context;
import android.os.Looper;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class w54 {
    public static final short E;
    public static final boolean F;
    public boolean A;
    public final String B;
    public boolean C;
    public final boolean D;
    public final Context a;
    public final peb b;
    public fdb c;
    public fdb d;
    public fdb e;
    public fdb f;
    public final r10 g;
    public final p41 h;
    public Looper i;
    public final int j;
    public final h10 k;
    public final boolean l;
    public final boolean m;
    public final ry9 n;
    public final yu9 o;
    public final short p;
    public final short q;
    public final short r;
    public final zb3 s;
    public final short t;
    public final short u;
    public int v;
    public int w;
    public int x;
    public final int y;
    public boolean z;

    static {
        E = ojf.S() ? (short) 30000 : (short) 10000;
        F = true;
    }

    public w54(Context context, fdb fdbVar, fdb fdbVar2) {
        r10 r10Var = new r10(context, (byte) 4);
        i60 i60Var = new i60((byte) 3);
        r10 r10Var2 = new r10(context, (byte) 5);
        p41 p41Var = new p41((byte) 6);
        context.getClass();
        this.a = context;
        this.c = fdbVar;
        this.d = fdbVar2;
        this.e = r10Var;
        this.f = i60Var;
        this.g = r10Var2;
        this.h = p41Var;
        this.i = ojf.B();
        this.k = h10.i;
        this.l = true;
        this.m = true;
        this.n = ry9.f;
        this.p = (short) 5000;
        this.q = (short) 15000;
        this.r = (short) 3000;
        this.o = yu9.b;
        this.s = new zb3(ojf.X(20L), ojf.X(500L));
        this.b = peb.a;
        this.t = (short) 500;
        this.u = (short) 2000;
        this.v = 600000;
        int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
        boolean z = F;
        this.w = z ? E : (short) 2147483647;
        this.x = z ? 60000 : i;
        this.y = 600000;
        this.z = true;
        this.B = "";
        this.j = -1000;
        new cj2();
        this.C = true;
        this.D = true;
    }

    public final m64 a() {
        d7i.q(!this.A);
        this.A = true;
        return new m64(this);
    }

    public final void b() {
        d7i.q(!this.A);
        this.C = false;
    }

    public final void c(bc3 bc3Var) {
        d7i.q(!this.A);
        bc3Var.getClass();
        this.f = new ec3(bc3Var, (byte) 1);
    }

    public final void d(md3 md3Var) {
        d7i.q(!this.A);
        md3Var.getClass();
        this.e = new ec3(md3Var, (byte) 3);
    }

    public w54(Context context, mb9 mb9Var) {
        this(context, new ec3(mb9Var, (byte) 5), new r10(context, (byte) 1));
    }

    public w54(Context context) {
        this(context, new r10(context, (byte) 2), new r10(context, (byte) 3));
    }
}
