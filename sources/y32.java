// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class y32 extends t99 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public x32 f;
    public int h;
    public final /* synthetic */ c42 n;

    public y32(c42 c42Var, Context context) {
        this.n = c42Var;
        this.c = context;
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        return xa9Var.f == 0;
    }

    public final Object E(int i) {
        int i2 = i - 1;
        if (i2 < 0 || i2 >= this.d.size()) {
            return null;
        }
        return this.d.get(i2);
    }

    @Override // aa9
    public final int b() {
        return this.d.size() + 2;
    }

    @Override // aa9
    public final int d(int i) {
        if (i == 0) {
            return 1;
        }
        return i == b() - 1 ? 2 : 0;
    }

    @Override // aa9
    public final void f() {
        super.f();
        this.n.R();
    }

    @Override // aa9
    public final void t(xa9 xa9Var, int i) {
        TLRPC.User user;
        if (xa9Var.f == 0) {
            b42 b42Var = (b42) xa9Var.a;
            boolean z = i != b() + (-2);
            Object E = E(i);
            if (E instanceof ow2) {
                ow2 ow2Var = (ow2) E;
                user = ow2Var.m;
                if (user == null) {
                    b42Var.setCurrentId(ow2Var.a);
                    b42Var.a(null, (CharSequence) this.e.get(i - 1), new u32(ow2Var, (byte) 1), z);
                    user = null;
                }
            } else {
                user = (TLRPC.User) E;
            }
            if (user != null) {
                b42Var.a(user, (CharSequence) this.e.get(i - 1), new v32(user, (byte) 1), z);
            }
            boolean containsKey = this.n.x.containsKey(s32.a(E));
            vh2 vh2Var = b42Var.d;
            if (vh2Var.getVisibility() != 0) {
                vh2Var.setVisibility(0);
            }
            vh2Var.a(containsKey, false);
        }
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        View b42Var;
        Context context = this.c;
        if (i == 0) {
            b42Var = new b42(context, this.n.a);
        } else if (i != 1) {
            b42Var = new View(context);
            b42Var.setTag(-33024);
        } else {
            b42Var = new View(context);
            b42Var.setLayoutParams(new ja9(-1, hm.L(56.0f)));
            b42Var.setTag(-33024);
        }
        return new e99(b42Var);
    }
}
