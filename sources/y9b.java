// default package

import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class y9b implements el3 {
    public final char a;
    public int b = 0;
    public final LinkedList c = new LinkedList();

    public y9b(char c) {
        this.a = c;
    }

    @Override // el3
    public final void a(a5c a5cVar, a5c a5cVar2, int i) {
        el3 el3Var;
        LinkedList linkedList = this.c;
        Iterator it = linkedList.iterator();
        while (true) {
            if (!it.hasNext()) {
                el3Var = (el3) linkedList.getFirst();
                break;
            } else {
                el3Var = (el3) it.next();
                if (el3Var.c() <= i) {
                    break;
                }
            }
        }
        el3Var.a(a5cVar, a5cVar2, i);
    }

    @Override // el3
    public final char b() {
        return this.a;
    }

    @Override // el3
    public final int c() {
        return this.b;
    }

    @Override // el3
    public final int d(dl3 dl3Var, dl3 dl3Var2) {
        el3 el3Var;
        int i = dl3Var.g;
        LinkedList linkedList = this.c;
        Iterator it = linkedList.iterator();
        while (true) {
            if (!it.hasNext()) {
                el3Var = (el3) linkedList.getFirst();
                break;
            }
            el3Var = (el3) it.next();
            if (el3Var.c() <= i) {
                break;
            }
        }
        return el3Var.d(dl3Var, dl3Var2);
    }

    @Override // el3
    public final char e() {
        return this.a;
    }

    public final void f(el3 el3Var) {
        int c = el3Var.c();
        LinkedList linkedList = this.c;
        ListIterator listIterator = linkedList.listIterator();
        while (listIterator.hasNext()) {
            int c2 = ((el3) listIterator.next()).c();
            if (c > c2) {
                listIterator.previous();
                listIterator.add(el3Var);
                return;
            } else if (c == c2) {
                throw new IllegalArgumentException("Cannot add two delimiter processors for char '" + this.a + "' and minimum length " + c);
            }
        }
        linkedList.add(el3Var);
        this.b = c;
    }
}
