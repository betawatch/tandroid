// default package

import java.io.Serializable;
import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class wr5 extends x1 {
    public final /* synthetic */ byte a;
    public final hn0 b;
    public final Serializable c;

    public wr5() {
        this.a = (byte) 1;
        this.b = new u16();
        this.c = new ArrayList();
    }

    @Override // x1
    public final void a(CharSequence charSequence) {
        switch (this.a) {
            case 1:
                ((ArrayList) this.c).add(charSequence);
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003f A[LOOP:2: B:19:0x003b->B:21:0x003f, LOOP_END] */
    @Override // x1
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
                    ((u16) this.b).g = sb.toString();
                    break;
                } while (i2 == -1);
                StringBuilder sb2 = new StringBuilder();
                while (i < size + 1) {
                }
                ((u16) this.b).g = sb2.toString();
                break;
        }
    }

    @Override // x1
    public final hn0 e() {
        byte b = this.a;
        hn0 hn0Var = this.b;
        switch (b) {
            case 0:
                return (vr5) hn0Var;
            default:
                return (u16) hn0Var;
        }
    }

    @Override // x1
    public final void g(d26 d26Var) {
        switch (this.a) {
            case 0:
                d26Var.a((String) this.c, (vr5) this.b);
                break;
        }
    }

    @Override // x1
    public final fp2 h(gw3 gw3Var) {
        switch (this.a) {
            case 0:
                return null;
            default:
                if (gw3Var.g >= 4) {
                    return new fp2(-1, gw3Var.c + 4, false);
                }
                if (gw3Var.h) {
                    return fp2.a(gw3Var.e);
                }
                return null;
        }
    }

    public wr5(int i, String str) {
        this.a = (byte) 0;
        vr5 vr5Var = new vr5();
        this.b = vr5Var;
        vr5Var.g = i;
        this.c = str;
    }
}
