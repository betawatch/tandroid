// default package

import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class vj3 {
    public final byte a;
    public String b;
    public final ArrayList c;
    public final boolean[] d;
    public boolean[] e;
    public boolean f;
    public final int g;
    public int h;
    public int i;
    public final /* synthetic */ wj3 j;

    /* JADX WARN: Multi-variable type inference failed */
    public vj3(wj3 wj3Var, int i, ArrayList arrayList) {
        this.j = wj3Var;
        this.a = i;
        int size = arrayList.size();
        this.g = size;
        this.i = 0;
        if (size > 0) {
            this.c = arrayList;
            this.d = new boolean[size];
            this.f = true;
            i();
        }
    }

    public final boolean a() {
        boolean[] zArr;
        for (int i = 0; i < this.g; i++) {
            if (!this.d[i] || ((zArr = this.e) != null && !zArr[i])) {
                return false;
            }
        }
        return true;
    }

    public final void b(bwc bwcVar) {
        for (int i = 0; i < this.g; i++) {
            boolean[] zArr = this.e;
            if (zArr == null || zArr[i]) {
                bwcVar.b(i, (TLObject) this.c.get(i));
            }
        }
    }

    public final void c(bwc bwcVar) {
        boolean[] zArr;
        for (int i = 0; i < this.g; i++) {
            if (this.d[i] && ((zArr = this.e) == null || zArr[i])) {
                bwcVar.b(i, (TLObject) this.c.get(i));
            }
        }
    }

    public final boolean d() {
        return (this.e != null ? this.h : this.g) > 1;
    }

    public final boolean e() {
        return (this.e != null ? this.h : this.g) > 0;
    }

    public final void f() {
        boolean[] zArr;
        boolean[] zArr2;
        boolean z = false;
        int i = 0;
        while (true) {
            int i2 = this.g;
            zArr = this.d;
            if (i >= i2) {
                break;
            }
            if (!zArr[i] || ((zArr2 = this.e) != null && !zArr2[i])) {
                i++;
            }
        }
        z = true;
        Arrays.fill(zArr, !z);
        h();
        this.j.R1.O(true);
    }

    public final void g(int i) {
        boolean[] zArr = this.e;
        if (zArr == null || zArr[i]) {
            boolean[] zArr2 = this.d;
            boolean z = zArr2[i];
            zArr2[i] = !z;
            int i2 = this.i;
            if (z) {
                this.i = i2 - 1;
            } else {
                this.i = i2 + 1;
            }
            this.j.R1.O(true);
        }
    }

    public final void h() {
        this.i = 0;
        this.h = 0;
        for (int i = 0; i < this.g; i++) {
            boolean[] zArr = this.e;
            boolean[] zArr2 = this.d;
            if (zArr == null) {
                if (zArr2[i]) {
                    this.i++;
                }
            } else if (zArr[i]) {
                this.h++;
                if (zArr2[i]) {
                    this.i++;
                }
            }
        }
    }

    public final void i() {
        TLObject tLObject;
        int i = this.g;
        if (i != 0) {
            for (int i2 = 0; i2 < i; i2++) {
                boolean[] zArr = this.e;
                if (zArr == null || zArr[i2]) {
                    tLObject = (TLObject) this.c.get(i2);
                    break;
                }
            }
            tLObject = null;
            String l = tLObject instanceof TLRPC.User ? muc.l((TLRPC.User) tLObject) : gz2.o(tLObject);
            byte b = this.a;
            if (b == 0) {
                this.b = on6.M0(2131751461, null);
                return;
            }
            if (b == 1) {
                this.b = d() ? on6.M0(2131751541, null) : on6.a0(null, null, 2131751546, l);
                return;
            }
            if (b == 3) {
                this.b = d() ? on6.M0(2131751536, null) : on6.a0(null, null, 2131751537, l);
            } else if (b == 2) {
                if (this.j.a2) {
                    this.b = d() ? on6.M0(2131751459, null) : on6.a0(null, null, 2131751460, l);
                } else {
                    this.b = d() ? on6.M0(2131751526, null) : on6.a0(null, null, 2131751527, l);
                }
            }
        }
    }
}
