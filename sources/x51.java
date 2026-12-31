// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class x51 {
    public static volatile x51[] e = new x51[4];
    public static final Object[] f = new Object[4];
    public final int a;
    public final ArrayList b = new ArrayList();
    public boolean c = false;
    public boolean d = false;

    static {
        for (int i = 0; i < 4; i++) {
            f[i] = new Object();
        }
    }

    public x51(int i) {
        this.a = i;
    }

    public static x51 d(int i) {
        x51 x51Var;
        x51 x51Var2 = e[i];
        if (x51Var2 != null) {
            return x51Var2;
        }
        synchronized (f[i]) {
            x51Var = e[i];
            if (x51Var == null) {
                x51[] x51VarArr = e;
                x51 x51Var3 = new x51(i);
                x51VarArr[i] = x51Var3;
                x51Var = x51Var3;
            }
        }
        return x51Var;
    }

    public final void a(t51 t51Var, String str) {
        lnb c = c(str);
        if (c != null) {
            ArrayList arrayList = this.b;
            int indexOf = arrayList.indexOf(c);
            arrayList.remove(c);
            ws7.f(this.a).k(ws7.L1, new Object[0]);
            byte b = 8;
            j41.b0(t51Var).U(rf6.M0(2131752658, null), true, new rg7(this, indexOf, c, b), new zv0(this, str, c, b)).j();
        }
    }

    public final void b(lnb lnbVar, yzb yzbVar, fw1 fw1Var) {
        gwd gwdVar = new gwd();
        gwdVar.slug = lnbVar.link;
        if (!yzbVar.entities.isEmpty()) {
            yzbVar.flags |= 1;
        }
        if (!TextUtils.isEmpty(yzbVar.title)) {
            yzbVar.flags |= 2;
        }
        gwdVar.link = yzbVar;
        ConnectionsManager.getInstance(this.a).sendRequest(gwdVar, new wo0((Object) this, (Object) lnbVar, (Object) fw1Var, (byte) 9));
    }

    public final lnb c(String str) {
        lnb lnbVar;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return null;
            }
            lnbVar = (lnb) arrayList.get(i);
            if (!TextUtils.equals(lnbVar.link, str)) {
                if (!TextUtils.equals(lnbVar.link, "https://" + str)) {
                    if (!TextUtils.equals(lnbVar.link, "https://t.me/m/" + str)) {
                        if (TextUtils.equals(lnbVar.link, "tg://message?slug=" + str)) {
                            break;
                        }
                        i++;
                    } else {
                        break;
                    }
                } else {
                    break;
                }
            } else {
                break;
            }
        }
        return lnbVar;
    }

    public final void e(boolean z, boolean z2) {
        if (this.c) {
            return;
        }
        if (!this.d || (z2 && !z)) {
            this.c = true;
            int i = this.a;
            if (z) {
                wi7 c0 = wi7.c0(i);
                c0.a.b(new kd7((Object) this, (Object) c0, z2, (byte) 6));
            } else {
                ConnectionsManager.getInstance(i).sendRequest(new ewd((byte) 4), new v51(this, (byte) 0));
            }
        }
    }

    public final void f() {
        ArrayList arrayList = new ArrayList(this.b);
        wi7 c0 = wi7.c0(this.a);
        c0.a.b(new w51(c0, arrayList, (byte) 0));
    }
}
