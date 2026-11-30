// default package

import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class zsa implements ye3 {
    public final char a;
    public int b = 0;
    public final LinkedList c = new LinkedList();

    public zsa(char c) {
        this.a = c;
    }

    @Override // ye3
    public final void a(fnb fnbVar, fnb fnbVar2, int i) {
        ye3 ye3Var;
        LinkedList linkedList = this.c;
        Iterator it = linkedList.iterator();
        while (true) {
            if (!it.hasNext()) {
                ye3Var = (ye3) linkedList.getFirst();
                break;
            } else {
                ye3Var = (ye3) it.next();
                if (ye3Var.c() <= i) {
                    break;
                }
            }
        }
        ye3Var.a(fnbVar, fnbVar2, i);
    }

    @Override // ye3
    public final char b() {
        return this.a;
    }

    @Override // ye3
    public final int c() {
        return this.b;
    }

    @Override // ye3
    public final int d(xe3 xe3Var, xe3 xe3Var2) {
        ye3 ye3Var;
        int i = xe3Var.g;
        LinkedList linkedList = this.c;
        Iterator it = linkedList.iterator();
        while (true) {
            if (!it.hasNext()) {
                ye3Var = (ye3) linkedList.getFirst();
                break;
            }
            ye3Var = (ye3) it.next();
            if (ye3Var.c() <= i) {
                break;
            }
        }
        return ye3Var.d(xe3Var, xe3Var2);
    }

    @Override // ye3
    public final char e() {
        return this.a;
    }

    public final void f(ye3 ye3Var) {
        int c = ye3Var.c();
        LinkedList linkedList = this.c;
        ListIterator listIterator = linkedList.listIterator();
        while (listIterator.hasNext()) {
            int c2 = ((ye3) listIterator.next()).c();
            if (c > c2) {
                listIterator.previous();
                listIterator.add(ye3Var);
                return;
            } else if (c == c2) {
                throw new IllegalArgumentException("Cannot add two delimiter processors for char '" + this.a + "' and minimum length " + c);
            }
        }
        linkedList.add(ye3Var);
        this.b = c;
    }
}
