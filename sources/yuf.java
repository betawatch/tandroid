// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class yuf extends vtf {
    public final /* synthetic */ evf r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yuf(evf evfVar) {
        super((byte) 4);
        this.r = evfVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        mvf mvfVar = this.r.s;
        return new AbstractMap.SimpleImmutableEntry(mvfVar.c.x.get(i), mvfVar.d.get(i));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.r.s.d.size();
    }
}
