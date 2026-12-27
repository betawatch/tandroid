// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class vfg extends beg {
    public final /* synthetic */ bgg r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vfg(bgg bggVar) {
        super((byte) 5);
        this.r = bggVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        bgg bggVar = this.r;
        uch.a(i, bggVar.x);
        Object[] objArr = bggVar.w;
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
