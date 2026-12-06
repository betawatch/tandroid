// default package

import java.io.Serializable;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class yj5 extends y1 {
    public final /* synthetic */ byte a;
    public final ll0 b;
    public final Serializable c;

    public yj5() {
        this.a = (byte) 1;
        this.b = new tt5();
        this.c = new ArrayList();
    }

    @Override // y1
    public final void a(CharSequence charSequence) {
        switch (this.a) {
            case 1:
                ((ArrayList) this.c).add(charSequence);
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003f A[LOOP:2: B:19:0x003b->B:21:0x003f, LOOP_END] */
    @Override // y1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d() {
        int i;
        int i2;
        switch (this.a) {
            case 1:
                ArrayList arrayList = (ArrayList) this.c;
                int size = arrayList.size();
                do {
                    size--;
                    if (size >= 0) {
                        CharSequence charSequence = (CharSequence) arrayList.get(size);
                        int length = charSequence.length();
                        i2 = 0;
                        while (true) {
                            if (i2 < length) {
                                char charAt = charSequence.charAt(i2);
                                if (charAt != ' ') {
                                    switch (charAt) {
                                    }
                                }
                                i2++;
                            } else {
                                i2 = -1;
                            }
                        }
                    }
                    StringBuilder sb = new StringBuilder();
                    for (i = 0; i < size + 1; i++) {
                        sb.append((CharSequence) arrayList.get(i));
                        sb.append('\n');
                    }
                    ((tt5) this.b).g = sb.toString();
                    break;
                } while (i2 == -1);
                StringBuilder sb2 = new StringBuilder();
                while (i < size + 1) {
                }
                ((tt5) this.b).g = sb2.toString();
                break;
        }
    }

    @Override // y1
    public final ll0 e() {
        byte b = this.a;
        ll0 ll0Var = this.b;
        switch (b) {
            case 0:
                return (xj5) ll0Var;
            default:
                return (tt5) ll0Var;
        }
    }

    @Override // y1
    public final void g(cu5 cu5Var) {
        switch (this.a) {
            case 0:
                cu5Var.a((String) this.c, (xj5) this.b);
                break;
        }
    }

    @Override // y1
    public final lm2 h(tr3 tr3Var) {
        switch (this.a) {
            case 0:
                return null;
            default:
                if (tr3Var.g >= 4) {
                    return new lm2(-1, tr3Var.c + 4, false);
                }
                if (tr3Var.h) {
                    return lm2.a(tr3Var.e);
                }
                return null;
        }
    }

    public yj5(int i, String str) {
        this.a = (byte) 0;
        xj5 xj5Var = new xj5();
        this.b = xj5Var;
        xj5Var.g = i;
        this.c = str;
    }
}
