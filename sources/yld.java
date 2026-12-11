// default package

import j$.util.Objects;
import java.util.AbstractMap;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class yld extends hkd {
    public final /* synthetic */ cmd r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yld(cmd cmdVar) {
        super((byte) 2);
        this.r = cmdVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        cmd cmdVar = this.r;
        kjf.a(i, cmdVar.w);
        Object[] objArr = cmdVar.s;
        int i2 = i << 1;
        Object obj = objArr[i2];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i2 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.r.w;
    }
}
