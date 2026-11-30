// default package

import j$.util.Objects;
import java.util.AbstractMap;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class xfd extends hed {
    public final /* synthetic */ bgd r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xfd(bgd bgdVar) {
        super((byte) 2);
        this.r = bgdVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        bgd bgdVar = this.r;
        ccf.a(i, bgdVar.w);
        Object[] objArr = bgdVar.s;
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
