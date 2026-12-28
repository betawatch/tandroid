// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class z8g extends j9g {
    public final transient j9g r;

    public z8g(j9g j9gVar) {
        super((byte) 3);
        this.r = j9gVar;
    }

    @Override // j9g, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i) {
        j9g j9gVar = this.r;
        d9i.a(i, j9gVar.size());
        return j9gVar.get((j9gVar.size() - 1) - i);
    }

    @Override // j9g, java.util.List
    public final int indexOf(Object obj) {
        int lastIndexOf = this.r.lastIndexOf(obj);
        if (lastIndexOf >= 0) {
            return (r1.size() - 1) - lastIndexOf;
        }
        return -1;
    }

    @Override // j9g, java.util.List
    public final int lastIndexOf(Object obj) {
        int indexOf = this.r.indexOf(obj);
        if (indexOf >= 0) {
            return (r1.size() - 1) - indexOf;
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.r.size();
    }

    @Override // j9g
    public final j9g y() {
        return this.r;
    }

    @Override // j9g, java.util.List
    /* renamed from: z */
    public final j9g subList(int i, int i2) {
        j9g j9gVar = this.r;
        d9i.b(i, i2, j9gVar.size());
        return j9gVar.subList(j9gVar.size() - i2, j9gVar.size() - i).y();
    }
}
