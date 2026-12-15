// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class xc6 {
    public StringBuilder d;
    public String e;
    public String f;
    public char g;
    public StringBuilder h;
    public int a = 1;
    public final StringBuilder b = new StringBuilder();
    public final ArrayList c = new ArrayList();
    public boolean i = false;

    public final void a() {
        if (this.i) {
            String a = r74.a(this.f);
            StringBuilder sb = this.h;
            String a2 = sb != null ? r74.a(sb.toString()) : null;
            String str = this.e;
            wc6 wc6Var = new wc6();
            wc6Var.g = str;
            wc6Var.h = a;
            wc6Var.i = a2;
            this.c.add(wc6Var);
            this.d = null;
            this.i = false;
            this.e = null;
            this.f = null;
            this.h = null;
        }
    }
}
