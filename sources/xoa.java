// default package

import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class xoa implements gf3 {
    public final char a;
    public int b = 0;
    public final LinkedList c = new LinkedList();

    public xoa(char c) {
        this.a = c;
    }

    @Override // gf3
    public final void a(ure ureVar, ure ureVar2, int i) {
        gf3 gf3Var;
        LinkedList linkedList = this.c;
        Iterator it = linkedList.iterator();
        while (true) {
            if (!it.hasNext()) {
                gf3Var = (gf3) linkedList.getFirst();
                break;
            } else {
                gf3Var = (gf3) it.next();
                if (gf3Var.c() <= i) {
                    break;
                }
            }
        }
        gf3Var.a(ureVar, ureVar2, i);
    }

    @Override // gf3
    public final char b() {
        return this.a;
    }

    @Override // gf3
    public final int c() {
        return this.b;
    }

    @Override // gf3
    public final int d(ff3 ff3Var, ff3 ff3Var2) {
        gf3 gf3Var;
        int i = ff3Var.g;
        LinkedList linkedList = this.c;
        Iterator it = linkedList.iterator();
        while (true) {
            if (!it.hasNext()) {
                gf3Var = (gf3) linkedList.getFirst();
                break;
            }
            gf3Var = (gf3) it.next();
            if (gf3Var.c() <= i) {
                break;
            }
        }
        return gf3Var.d(ff3Var, ff3Var2);
    }

    @Override // gf3
    public final char e() {
        return this.a;
    }

    public final void f(gf3 gf3Var) {
        int c = gf3Var.c();
        LinkedList linkedList = this.c;
        ListIterator listIterator = linkedList.listIterator();
        while (listIterator.hasNext()) {
            int c2 = ((gf3) listIterator.next()).c();
            if (c > c2) {
                listIterator.previous();
                listIterator.add(gf3Var);
                return;
            } else if (c == c2) {
                throw new IllegalArgumentException("Cannot add two delimiter processors for char '" + this.a + "' and minimum length " + c);
            }
        }
        linkedList.add(gf3Var);
        this.b = c;
    }
}
