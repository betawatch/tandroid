// default package

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class xd9 implements fq7 {
    public final int a;
    public final long b;
    public final eva c;
    public final pd9 d;
    public u55 e;
    public final td9 f = new td9(this, (byte) 6);
    public ud9 h;
    public boolean n;

    public xd9(int i, long j) {
        this.a = i;
        this.b = j;
        eva evaVar = new eva(i, 0L, false);
        this.c = evaVar;
        evaVar.p = j;
        pd9 pd9Var = new pd9(i, j, new w57(this, (byte) 29));
        pd9Var.z = true;
        this.d = pd9Var;
    }

    public final void a() {
        if (this.n) {
            return;
        }
        jq7.f(this.a).b(this, jq7.M3);
        this.c.a();
        this.d.r(false);
        if (rd7.w1(this.a).r4.D0.f) {
            u55 D = c.F(this.a).D();
            this.e = D;
            td9 td9Var = this.f;
            ArrayList arrayList = D.d;
            if (!arrayList.contains(td9Var)) {
                arrayList.add(td9Var);
            }
            this.e.f();
        }
        this.n = true;
    }

    public final void b() {
        if (this.n) {
            jq7.f(this.a).n(this, jq7.M3);
            this.c.f();
            this.d.i();
            u55 u55Var = this.e;
            if (u55Var != null) {
                u55Var.d.remove(this.f);
                this.e = null;
            }
            this.n = false;
        }
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ud9 ud9Var;
        if (i == jq7.M3 && objArr[1] == this.c && (ud9Var = this.h) != null) {
            ud9Var.run();
        }
    }
}
