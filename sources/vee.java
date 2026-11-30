// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class vee extends bde {
    public final /* synthetic */ bfe r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vee(bfe bfeVar) {
        super((byte) 5);
        this.r = bfeVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        bfe bfeVar = this.r;
        yaf.a(i, bfeVar.x);
        Object[] objArr = bfeVar.w;
        int i2 = i << 1;
        Object obj = objArr[i2];
        obj.getClass();
        Object obj2 = objArr[i2 + 1];
        obj2.getClass();
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.r.x;
    }
}
